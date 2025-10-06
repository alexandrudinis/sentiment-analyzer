# Sentiment Classifier (Quarkus)

This project is a Quarkus-based REST API for text classification using Hugging Face models. It acts as a microservice that forwards text to a Hugging Face model endpoint and returns the classification result (such as sentiment or emotion) to the client.

## Features
- REST endpoint for text classification
- Integration with Hugging Face Inference API via MicroProfile REST Client
- Configurable model and authentication
- Error handling and logging
- Designed for easy deployment as a microservice

## Technologies Used
- Java 21
- Quarkus
- Jakarta REST (JAX-RS)
- MicroProfile REST Client
- Maven
- Hugging Face API

## How It Works
1. The client sends a POST request with text to classify.
2. The API receives the request and forwards it to the configured Hugging Face model endpoint.
3. The Hugging Face API processes the text and returns a classification result.
4. The API responds to the client with the classification outcome.

## Getting Started

### Prerequisites
- Java 21 or newer
- Maven
- A Hugging Face API token

### Setup
1. Clone the repository:
   ```sh
   git clone <repository-url>
   cd sentiment-classifier
   ```
2. Configure your Hugging Face API token and model in `src/main/resources/application.properties`:
   ```properties
   hf-rest-client/mp-rest/url=https://api-inference.huggingface.co
   hf.model=j-hartmann/emotion-english-distilroberta-base
   hf.token=hf_...your_token... - you should obtain your own token here
   ```
3. Build the project:
   ```sh
   ./mvnw clean install
   ```
4. Run the application in dev mode:
   ```sh
   ./mvnw quarkus:dev
   ```

## API Usage

### Endpoint
```
POST /api/classify
```

### Request Example
```json
{
  "inputs": "I am really excited about this project!"
}
```

### Response Example
```json
{
  "label": "positive",
  "score": 0.97
}
```

## Configuration
- Set the Hugging Face API base URL, model, and token in `application.properties`.
- You can change the model to any supported by Hugging Face.

## License
This project is licensed under the MIT License.

