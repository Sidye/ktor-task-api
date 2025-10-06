# Task API на Ktor

REST API для управления задачами, созданный с использованием Ktor.

## Запуск проекта

1. Клонируйте репозиторий
2. Откройте проект в IntelliJ IDEA
3. Запустите `Application.kt`
4. Сервер будет доступен на http://localhost:8080

## API Endpoints

### GET /tasks
Получить список всех задач
- Query параметры: `status` (completed/active)

### GET /tasks/{id}
Получить задачу по ID

### POST /tasks
Создать новую задачу
```json
{
  "title": "Название задачи",
  "description": "Описание"
}