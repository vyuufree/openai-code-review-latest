curl -X POST \
        -H "Authorization: Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiIsInNpZ25fdHlwZSI6IlNJR04ifQ.eyJhcGlfa2V5IjoiZmNkYjdmYTQyZjlmZDU4ZmZlZThkZDk0MzU2M2I1ZjEiLCJleHAiOjE3MjYwMjQ0NDczMTgsInRpbWVzdGFtcCI6MTcyNjAyMjY0NzMyM30.efPIsb2ZG7rDEOd91kIGkdpAkhSgrbYmhIoNvjhy9ew"
        -H "Content-Type: application/json" \
        -H "User-Agent: Mozilla/4.0 (compatible; MSIE 5.0; Windows NT; DigExt)" \
        -d '{
          "model":"glm-4",
          "stream": "true",
          "messages": [
              {
                  "role": "user",
                  "content": "1+1"
              }
          ]
        }' \
  https://open.bigmodel.cn/api/paas/v4/chat/completions
