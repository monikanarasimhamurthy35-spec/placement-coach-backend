package net.javalearn.springboot.springboot_test;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;
@RestController
public class ChatController {
	
	@PostMapping("/api/chat")
	
    public Map<String, String> chat(
            @RequestBody Map<String, String> request) {

        String message = request.get("message");

        String reply = "Hello! You said: " + message;

        return Map.of("reply", reply);
    }
}
