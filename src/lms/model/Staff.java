package lms.model;

public class Staff extends Member {
    private static final int DEFAULT_LIMIT = 10;

    public Staff(String memberId, String name) {
        super(memberId, name, DEFAULT_LIMIT);
    }
}