# Spring AI: Zero to Production - Cohort 1.0

Class code for the DhruvTechBytes Spring AI live cohort. Each folder is its own Spring Boot project: open that folder in IntelliJ and run it.

| Class | Folder | What we built |
| --- | --- | --- |
| Class 01 - Generative AI & LLM Fundamentals | [llm-fundamentals](llm-fundamentals) | A Spring Boot API that calls an LLM with RestClient, without Spring AI |
| Class 02 - Spring AI Fundamentals & Chat Models | [class02](class02) | The same chat API with Spring AI: ChatModel, ChatClient, OpenAI and Groq, and streaming |

## Requirements

- Java 27
- An API key from [Groq](https://console.groq.com/keys)
- Class 02 also needs an [OpenAI](https://platform.openai.com/api-keys) API key

Maven is not needed separately, each project has the Maven wrapper (`mvnw`).

## Run Class 01

Set two environment variables in your IntelliJ run configuration (or terminal):

| Name | Value |
| --- | --- |
| `API_KEY` | Your Groq API key |
| `LLM_MODEL` | A model name from your Groq account |

Start `LlmFundamentalsApplication`, then call:

```
GET http://localhost:8080/api/v1/chat?query=Explain HashMap in Java with an example
```

## Run Class 02

Set two environment variables:

| Name | Value |
| --- | --- |
| `GROQ_API_KEY` | Your Groq API key |
| `OPENAI_API_KEY` | Your OpenAI API key |

Start `Class02Application`, then call:

```
GET http://localhost:8080/api/v1/ai?query=Explain HashMap in Java with an example
GET http://localhost:8080/api/v1/ai/stream?query=Explain HashMap in Java with an example
```

Both endpoints use OpenAI. To use Groq, change `openAiChatClient` to `groqChatClient` in `ChatService`.

Never write your API key in the code or in `application.yaml`.
