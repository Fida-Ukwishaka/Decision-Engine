package org.example.decisionengine;

public class Mapper {
    public static UserContext toEntity(UserContextDTO dto) {
        UserContext context = new UserContext();
        context.setFreeTime(dto.getFreeTime());
        context.setTired(dto.getTired());
        context.setHasExam(dto.getHasExam());
        return context;
    }
}
