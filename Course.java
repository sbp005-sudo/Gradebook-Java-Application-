public class Course {
    private String courseCode; // e.g., CS201
    private String title;      // e.g., Data Structures
    private int creditHours;   // e.g., 3 or 4

    public Course(String courseCode, String title, int creditHours) {
        setCourseCode(courseCode);
        setTitle(title);
        setCreditHours(creditHours);
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            throw new IllegalArgumentException("courseCode cannot be null or empty");
        }
        this.courseCode = courseCode.trim();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = (title == null) ? "" : title.trim();
    }

    public int getCreditHours() {
        return creditHours;
    }

    public void setCreditHours(int creditHours) {
        if (creditHours <= 0) throw new IllegalArgumentException("creditHours must be positive");
        this.creditHours = creditHours;
    }
    
    @Override
    public String toString() {
        return String.format("%s - %s (%dcr)", courseCode, title, creditHours);
    }


    
}
