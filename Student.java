import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Student {
    private String firstName;
    private String lastName;
    private String studentId; // unique, format like STU101
    private final Map<Course, Double> registeredCourses = new HashMap<>(); // courseCode -> Grade
   
    public Student(String firstName, String lastName, String studentId) {
        setFirstName(firstName);
        setLastName(lastName);
        setStudentId(studentId);
    }
    public Map<Course, Double> getStudentRegisteredCourses() {
        return new HashMap<>(registeredCourses);
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("firstName cannot be null or empty");
        }
        this.firstName = firstName.trim();
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("lastName cannot be null or empty");
        }
        this.lastName = lastName.trim();
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        if (studentId == null || !studentId.matches("STU\\d+")) {
            throw new IllegalArgumentException("studentId must match pattern STU###");
        }
        this.studentId = studentId;
    }

    
    public void enrollCourse(Course course) {
        if(course == null){
            throw new IllegalArgumentException("course cannot be null");
        }
        if (registeredCourses.containsKey(course)) {
            throw new IllegalArgumentException("Already enrolled in course: " + course.getCourseCode());
        }
        registeredCourses.put(course, null);

    }
    public void assignGrade(Course course, double grade){
        if(course == null){
            throw new IllegalArgumentException("course cannot be null");
        }
        if(!registeredCourses.containsKey(course)){
            throw new IllegalArgumentException("Student is not enrolled in course: " + course.getCourseCode());
        }
        registeredCourses.put(course, grade);
    }


    //implemnt a calculate 
    public double calculateGPA(HashMap<String, Course> allcourses) {
        int totalCreditHours = 0;
        double totalGradePoints = 0.0;
        for(Map.Entry<Course, Double> entry : this.registeredCourses.entrySet()){
            Course course = entry.getKey();
            Double grade = entry.getValue();
            if(grade == null){
                continue; // skip courses without grades
            }
            if(course == null){
                throw new IllegalArgumentException("Course not found: ");
            }
            totalGradePoints += grade * course.getCreditHours();
            totalCreditHours += course.getCreditHours();
            
        }
        double gpa = totalGradePoints/totalCreditHours;
        return gpa;
    }


   
   

    @Override
    public String toString() {
        return String.format("Student[%s: %s %s, courses=%d]", studentId, firstName, lastName, registeredCourses.size());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student other = (Student) o;
        return Objects.equals(studentId, other.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(studentId);
    }

}
