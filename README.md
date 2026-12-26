# Spring AI: Zero to Production - Cohort 1.0

Class code for the DhruvTechBytes Spring AI live cohort. Each folder is its own Spring Boot project: open that folder in IntelliJ and run it.

| Class | Folder | What we built |
| --- | --- | --- |
| Class 01 - Generative AI & LLM Fundamentals | [llm-fundamentals](llm-fundamentals) | A Spring Boot API that calls an LLM with RestClient, without Spring AI |

## Requirements

- Java 27
- An API key from [Groq](https://console.groq.com/keys)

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

Never write your API key in the code or in `application.yaml`.
