package lms.model;

public class DVD extends LibraryItem {
    private int durationMinutes;

    public DVD(String id, String title, int durationMinutes) {
        super(id, title);
        setDurationMinutes(durationMinutes);
    }

    public int getDurationMinutes() { return durationMinutes; }

    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        this.durationMinutes = durationMinutes;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 25.0;
    }

    @Override
    public String toString() {
        return "DVD{id='" + getId() + "', title='" + getTitle() + "', durationMinutes=" + durationMinutes + ", borrowed=" + isBorrowed() + "}";
    }
}