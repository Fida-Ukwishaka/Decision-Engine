package org.example.decisionengine;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserContextDTO {
    @Min(value = 0, message = "Free time must be positive")
    private int freeTime;

    @NotNull(message = "Tired status is required")
    private Boolean tired;

    @NotNull(message = "Exam status is required")
    private Boolean hasExam;
}
