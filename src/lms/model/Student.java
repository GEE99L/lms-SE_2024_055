package lms.model;

public class Student extends Member {
    private static final int DEFAULT_LIMIT = 3;

    public Student(String memberId, String name) {
        super(memberId, name, DEFAULT_LIMIT);
    }
}