package org.example.decisionengine;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class UserContext {
    @GeneratedValue
    @Id
    private Long id;
    private int freeTime;
    private boolean tired;
    private boolean hasExam;
}
