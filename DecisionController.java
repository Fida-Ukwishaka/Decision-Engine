package org.example.decisionengine;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/decision")
public class DecisionController {
    @Autowired
    private DecisionService service;

    @PostMapping
    public DecisionDTO getDecision(@Valid @RequestBody UserContextDTO dto) {

        UserContext context = Mapper.toEntity(dto);
        String result = service.makeDecision(context);

        return new DecisionDTO(result);

    }
    @GetMapping("/admin")
    public  String adminOnly() {
        return "Only admins can see this";
    }
}
