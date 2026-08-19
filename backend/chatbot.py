import json
import random
import re
from intent_handler import IntentHandler

class Chatbot:
    def __init__(self):
        self.intent_handler = IntentHandler()
        self.context = {}

    def get_response(self, message):
        """Get response for user message"""
        # Detect intent
        intent, confidence = self.intent_handler.detect_intent(message)

        # Get response based on intent
        response = self.get_response_by_intent(intent, message)

        return response, intent, confidence

    def get_response_by_intent(self, intent, message):
        """Generate response based on detected intent"""

        responses = {
            'greeting': [
                "Hello! How can I help you today?",
                "Hi there! What can I assist you with?",
                "Welcome! How may I help you?",
                "Good to see you! What brings you here today?"
            ],
            'product_inquiry': [
                "Our products are designed with quality and innovation in mind. Could you specify which product you're interested in?",
                "We have a wide range of products. Can you tell me what type of product you're looking for?",
                "I'd be happy to help you with product information. What would you like to know?",
                "Our product catalog includes various categories. Could you be more specific about what you're looking for?"
            ],
            'pricing': [
                "Our pricing varies by product and package. Would you like me to send you our current price list?",
                "We offer competitive pricing with flexible plans. Is there a specific product you're interested in?",
                "I can provide you with pricing details. What product or service are you interested in?",
                "We have different pricing tiers available. Can you tell me what you're looking for?"
            ],
            'support': [
                "I'm here to help with any issues you're experiencing. Could you describe the problem in detail?",
                "I understand you need support. Let me help you troubleshoot this issue.",
                "I'll do my best to resolve your issue. Can you provide more details about what happened?",
                "Support is my top priority. Please describe the problem and I'll assist you right away."
            ],
            'order_status': [
                "I can help you track your order. Could you provide your order number?",
                "Let me check your order status for you. Do you have your order ID ready?",
                "I'd be happy to update you on your order. Please share your order number.",
                "Order tracking is easy. Just give me your order number and I'll look it up."
            ],
            'feedback': [
                "Thank you for your feedback! We always appreciate hearing from our customers.",
                "Your feedback is valuable to us. Could you share more details about your experience?",
                "I appreciate you taking the time to share your thoughts. How can we improve?",
                "Thank you for your input. We'll use your feedback to make our service better."
            ],
            'goodbye': [
                "Thank you for chatting with us! Have a great day!",
                "Goodbye! Come back anytime if you need assistance.",
                "It was a pleasure helping you. Take care!",
                "Thank you for reaching out. Wishing you all the best!"
            ],
            'default': [
                "I understand you're asking about something. Could you please rephrase or be more specific?",
                "I want to help, but I need a bit more information. Could you clarify your question?",
                "I'm not quite sure I understand. Could you please elaborate on what you're looking for?",
                "That's an interesting question. Could you tell me more about what you need?"
            ]
        }

        # Get random response from appropriate category
        response_list = responses.get(intent, responses['default'])
        return random.choice(response_list)

    def extract_order_number(self, message):
        """Extract order number from message"""
        pattern = r'#?\d{8,}'
        match = re.search(pattern, message)
        return match.group() if match else None