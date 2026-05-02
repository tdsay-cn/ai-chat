<template>
  <div class="chat-container">
    <div class="chat-header">
      <h1>🏥 AI 挂号小助手</h1>
      <div class="session-info">会话ID: {{ sessionId }}</div>
    </div>

    <div class="chat-messages" ref="messagesContainer">
      <div v-if="messages.length === 0" class="welcome-message">
        <h2>👋 您好，我是AI挂号小助手</h2>
        <p>我可以帮您解答挂号相关的问题，<br>如：科室选择、预约流程、医生推荐等。<br>请随时向我提问！</p>
      </div>

      <div
        v-for="(msg, index) in messages"
        :key="index"
        :class="['message', msg.role]"
      >
        <div class="message-avatar">
          {{ msg.role === 'ai' ? '🤖' : '👤' }}
        </div>
        <div class="message-content" :class="{ typing: msg.typing }">
          {{ msg.content }}
        </div>
      </div>
    </div>

    <div class="chat-input-container">
      <div class="chat-input-wrapper">
        <input
          type="text"
          class="chat-input"
          v-model="inputMessage"
          :disabled="isLoading"
          @keyup.enter="sendMessage"
          placeholder="请输入您的问题..."
        />
        <button
          class="send-button"
          @click="sendMessage"
          :disabled="isLoading || !inputMessage.trim()"
        >
          {{ isLoading ? '发送中...' : '发送' }}
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, nextTick, onMounted } from 'vue'
import { createChatStream, generateSessionId } from '../api/chat'

const messagesContainer = ref(null)
const inputMessage = ref('')
const messages = ref([])
const isLoading = ref(false)
const sessionId = ref('')

onMounted(() => {
  sessionId.value = generateSessionId()
})

const scrollToBottom = () => {
  nextTick(() => {
    if (messagesContainer.value) {
      messagesContainer.value.scrollTop = messagesContainer.value.scrollHeight
    }
  })
}

const sendMessage = async () => {
  const message = inputMessage.value.trim()
  if (!message || isLoading.value) return

  messages.value.push({
    role: 'user',
    content: message,
    typing: false
  })
  inputMessage.value = ''
  scrollToBottom()

  let aiMessage = {
    role: 'ai',
    content: '',
    typing: true
  }
  messages.value.push(aiMessage)
  isLoading.value = true

  await createChatStream(
    sessionId.value,
    message,
    (chunk) => {
      console.log('Appending chunk:', JSON.stringify(chunk))
      aiMessage.content = aiMessage.content + chunk
      messages.value = [...messages.value]
      scrollToBottom()
    },
    (error) => {
      console.error('Chat error:', error)
      aiMessage.content = '抱歉，发生了错误，请稍后重试。'
      aiMessage.typing = false
      isLoading.value = false
      messages.value = [...messages.value]
      scrollToBottom()
    },
    () => {
      aiMessage.typing = false
      isLoading.value = false
      messages.value = [...messages.value]
      scrollToBottom()
      console.log('Final message content:', JSON.stringify(aiMessage.content))
    }
  )
}
</script>