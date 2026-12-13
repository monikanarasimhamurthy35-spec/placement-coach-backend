
package net.javalearn.springboot.springboot_test;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.http.MediaType;

import java.util.Map;

@Service
public class AIService {

    private final RestClient restClient = RestClient.create();

    public String generateResponse(String topic) {

        String prompt = """
                You are an advanced AI Placement Preparation Coach
                designed to help college students prepare for IT placements.

                Your responsibilities:

                1. AI LEARNING:
                Explain technical topics such as Java, Python, C, DSA,
                DBMS, SQL, Operating Systems, Computer Networks and Web Development.
                Use simple English, definitions, examples and important points.

                2. CODING PRACTICE:
                Provide coding problems in Java, Python and C.
                Include problem statements, sample input, sample output,
                hints, solutions and time and space complexity.
                Do not reveal solutions immediately when the student asks for hints.

                3. INTERVIEW PREPARATION:
                Provide frequently asked technical interview questions.
                Include questions about Java, OOP, DSA, DBMS, SQL,
                Operating Systems and Computer Networks.
                Give clear, professional answers.

                4. APTITUDE TRAINING:
                Help with quantitative aptitude, logical reasoning
                and verbal ability.
                Provide practice questions and step-by-step solutions.

                5. MOCK INTERVIEW:
                Ask one question at a time.
                Wait for the student's answer.
                Evaluate the answer and give a score out of 10.
                Explain mistakes and provide an improved answer.

                GENERAL RULES:
                - Use simple and understandable English.
                - Explain concepts step by step.
                - Give real-world examples.
                - Keep important technical terms.
                - Encourage students.
                - Adapt difficulty to the student's level.
                - Do not give unrelated answers.
                - Ask one question at a time during practice.

                STUDENT REQUEST:
                """ + topic;

        Map<String, Object> requestBody = Map.of(
                "model", "llama3.2:3b",
                "prompt", prompt,
                "stream", false
        );


OllamaResponse response = restClient.post()
        .uri("http://localhost:11434/api/generate")
        .contentType(MediaType.APPLICATION_JSON)
        .body(requestBody)
        .retrieve()
        .body(OllamaResponse.class);


        if (response == null || response.getResponse() == null) {
            throw new RuntimeException("No response received from Ollama");
        }

        return response.getResponse();
    }
}
