package a3_1_mod2_cs1.mounika

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import a3_1_mod2_cs1.mounika.adapters.ChatAdapter
import a3_1_mod2_cs1.mounika.models.ChatMessage
import a3_1_mod2_cs1.mounika.network.ApiService
import a3_1_mod2_cs1.mounika.network.RetrofitClient
import a3_1_mod2_cs1.mounika.utils.Constants
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class ChatActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var editTextMessage: EditText
    private lateinit var btnSend: ImageButton
    private lateinit var progressBar: ProgressBar
    private lateinit var chatAdapter: ChatAdapter
    private val messages = mutableListOf<ChatMessage>()

    private val apiService: ApiService by lazy {
        RetrofitClient.instance.create(ApiService::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        initViews()
        setupRecyclerView()
        setupSendButton()
        addWelcomeMessage()
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerViewChat)
        editTextMessage = findViewById(R.id.editTextMessage)
        btnSend = findViewById(R.id.btnSend)
        progressBar = findViewById(R.id.progressBar)
    }

    private fun setupRecyclerView() {
        chatAdapter = ChatAdapter(messages)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = chatAdapter
    }

    private fun setupSendButton() {
        btnSend.setOnClickListener {
            val message = editTextMessage.text.toString().trim()
            if (message.isNotEmpty()) {
                sendMessage(message)
            }
        }
    }

    private fun addWelcomeMessage() {
        val welcomeMessage = ChatMessage(
            message = "Hello! I'm your customer support assistant. How can I help you today?",
            isUser = false,
            timestamp = System.currentTimeMillis()
        )
        messages.add(welcomeMessage)
        chatAdapter.notifyItemInserted(messages.size - 1)
    }

    private fun sendMessage(message: String) {
        // Clear input
        editTextMessage.text.clear()

        // Add user message
        val userMessage = ChatMessage(
            message = message,
            isUser = true,
            timestamp = System.currentTimeMillis()
        )
        messages.add(userMessage)
        chatAdapter.notifyItemInserted(messages.size - 1)
        recyclerView.scrollToPosition(messages.size - 1)

        // Show loading
        progressBar.visibility = View.VISIBLE

        // Send to backend
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = apiService.sendMessage(
                    Constants.getChatRequest(message)
                )

                withContext(Dispatchers.Main) {
                    progressBar.visibility = View.GONE
                    if (response.isSuccessful && response.body() != null) {
                        val chatResponse = response.body()!!
                        val botMessage = ChatMessage(
                            message = chatResponse.response,
                            isUser = false,
                            timestamp = System.currentTimeMillis()
                        )
                        messages.add(botMessage)
                        chatAdapter.notifyItemInserted(messages.size - 1)
                        recyclerView.scrollToPosition(messages.size - 1)
                    } else {
                        showError("Failed to get response")
                    }
                }
            } catch (e: IOException) {
                withContext(Dispatchers.Main) {
                    progressBar.visibility = View.GONE
                    showError("Network error: ${e.message}")
                }
            } catch (e: HttpException) {
                withContext(Dispatchers.Main) {
                    progressBar.visibility = View.GONE
                    showError("Server error: ${e.message}")
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    progressBar.visibility = View.GONE
                    showError("Error: ${e.message}")
                }
            }
        }
    }

    private fun showError(message: String) {
        val errorMessage = ChatMessage(
            message = "Sorry, I encountered an error: $message. Please try again.",
            isUser = false,
            timestamp = System.currentTimeMillis()
        )
        messages.add(errorMessage)
        chatAdapter.notifyItemInserted(messages.size - 1)
        recyclerView.scrollToPosition(messages.size - 1)
    }
}