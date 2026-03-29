package org.example.decisionengine;

import org.springframework.stereotype.Service;

@Service
public  class DecisionService {
    public String makeDecision(UserContext context) {

        if (context.isHasExam() && context.getFreeTime() > 2) {
            return "Do intensive study session";
        }

        if (context.isHasExam() && context.isTired()) {
            return "Do light revision and rest";
        }

        if (!context.isHasExam() && context.isTired()) {
            return "Take a break or nap";
        }

        return "Use time for personal development";
    }
}
