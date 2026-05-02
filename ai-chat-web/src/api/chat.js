import axios from 'axios'

const apiClient = axios.create({
  baseURL: 'http://localhost:8081/api',
  timeout: 30000
})

export async function createChatStream(memoryId, message, onMessage, onError, onDone) {
  try {
    const url = `/api/ai/chat?memoryId=${memoryId}&message=${encodeURIComponent(message)}`
    console.log('Fetching URL:', url)
    const response = await fetch(url)
    
    if (!response.ok) {
      throw new Error(`HTTP ${response.status}`)
    }
    
    console.log('Response received, starting stream...')
    const reader = response.body.getReader()
    const decoder = new TextDecoder()
    let buffer = ''
    
    while (true) {
      const { done, value } = await reader.read()
      if (done) {
        console.log('Stream done')
        onDone()
        break
      }
      
      const chunk = decoder.decode(value, { stream: true })
      console.log('Received raw chunk:', JSON.stringify(chunk))
      buffer += chunk
      
      const lines = buffer.split('\n')
      buffer = lines.pop()
      
      for (const line of lines) {
        const trimmedLine = line.trim()
        if (!trimmedLine) continue
        
        if (trimmedLine.startsWith('data:')) {
          const data = trimmedLine.slice(5).trim()
          console.log('Parsed data:', JSON.stringify(data))
          if (data === '[DONE]') continue
          if (data) {
            onMessage(data)
          }
        } else if (trimmedLine) {
          console.log('Direct line:', JSON.stringify(trimmedLine))
          onMessage(trimmedLine)
        }
      }
    }
  } catch (error) {
    console.error('SSE Error:', error)
    onError(error)
  }
}

export function generateSessionId() {
  return Math.floor(Math.random() * 1000000) + 1
}

export default apiClient