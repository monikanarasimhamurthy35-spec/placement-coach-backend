
package net.javalearn.springboot.springboot_test;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/placement")
public class PlacementCoachController {

    private final AIService aiService;

    public PlacementCoachController(AIService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/coach")
    public String coach(@RequestBody PlacementRequest request) {
        return aiService.generateResponse(request.getTopic());
    }
}
