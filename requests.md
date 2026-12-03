# Перевірка API

```bash
curl http://localhost:8080/api/books
curl -i http://localhost:8080/api/books/999
curl -i -X POST http://localhost:8080/api/books -H "Content-Type: application/json" -d '{"title":"Дюна","price":499,"imageUrl":"/images/dune.jpg","images":[],"description":"Наукова фантастика","genre":"Фантастика","characteristics":[]}'
curl -i -X POST http://localhost:8080/api/books -H "Content-Type: application/json" -d '{"title":"","price":-1,"genre":""}'
```

Для помилкових запитів API повертає структуровану відповідь із `status`, `error`, `message` і `details`.
