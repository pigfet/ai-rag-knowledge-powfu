curl http://127.0.0.1:11434/api/generate \
  -H "Content-Type: application/json" \
  -d '{
        "model": "deepseek-r1:1.5b",
        "prompt": "用中文向我做个自我介绍吧",
        "stream": false
      }'
