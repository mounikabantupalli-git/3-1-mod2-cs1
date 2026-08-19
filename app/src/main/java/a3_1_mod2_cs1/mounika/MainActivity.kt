package a3_1_mod2_cs1.mounika

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnStartChat: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnStartChat = findViewById(R.id.btnStartChat)
        btnStartChat.setOnClickListener {
            startActivity(Intent(this, ChatActivity::class.java))
        }
    }
}