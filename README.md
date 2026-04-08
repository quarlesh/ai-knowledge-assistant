# AI Knowledge Assistant (Java)

## Features
- Spring Boot REST API
- OpenAI LLM integration via Spring AI
- Basic query endpoint

## Endpoints

### Health Check
GET /api/health

### Query LLM
POST /api/query
{
"query": "What is AI?"
}

## Run

export OPENAI_API_KEY=your_key

./mvnw spring-boot:run