import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

public class App {
    public static void main(String[] args) {
       

        //List of sutdents for Class 2029
        List<Student> students = new ArrayList<>();
        HashMap<String, Course> courses = new HashMap<>();

        // Create two Student objects
        Student student1 = new Student("John", "Doe", "STU123");
        Student student2 = new Student("Jane", "Smith", "STU456");
        
        Course course1 = new Course("CS101", "Introduction to Computer Science", 3);
        Course course2 = new Course("MATH201", "Calculus I", 4);
        Course course3 = new Course("HIST301", "World History", 3);

        students.add(student1);
        students.add(student2);


        courses.put(course1.getCourseCode(), course1);
        courses.put(course2.getCourseCode(), course2);
        courses.put(course3.getCourseCode(), course3);

        courses.put(course1.getCourseCode(), course1);

        //enroll student1 in a course
        
        enrollStudentInCourse(courses, student1, "CS101");
        enrollStudentInCourse(courses, student1, "MATH201");
        enrollStudentInCourse(courses, student2, "HIST301");
        enrollStudentInCourse(courses, student2, "CS101");

        //assign grades to students
        student1.assignGrade(course1, 4.0);
        student1.assignGrade(course2, 3.0);
        student2.assignGrade(course3, 4.0);
        student2.assignGrade(course1, 3.5);

        //calculate GPA for each student
        double gpa1 = student1.calculateGPA(courses);
        double gpa2 = student2.calculateGPA(courses);
        System.out.println("GPA of " + student1.getFirstName() + " " + student1.getLastName() + ": " + gpa1);
        System.out.println("GPA of " + student2.getFirstName() + " "+ student2.getLastName() + ": " + gpa2);

        //calculate mean GPA for a course
        double meanGPA_CS101 = meanGPA(students, course1);
        System.out.println("Mean GPA for " + course1.getCourseCode() + ": " + meanGPA_CS101);

        //print transcript for each student
        printTranscript(student1, courses);
        printTranscript(student2, courses);
  

    }
    public static void enrollStudentInCourse(HashMap<String, Course> courses, Student student, String coursetoRegister) {
        if(!courses.containsKey(coursetoRegister)){
            throw new IllegalArgumentException("Course does not exist: " + coursetoRegister);
        }
        student.enrollCourse(courses.get(coursetoRegister));
    }
    public static double meanGPA(List<Student> students, Course course) {
        double totalGPA = 0.0;
        int count = 0;
        for(Student student : students){
            if(student.getStudentRegisteredCourses().containsKey(course)){
                totalGPA += student.getStudentRegisteredCourses().get(course);
                count++;
            }
        }
        return totalGPA / count; 
    }
    public static void printTranscript(Student student, HashMap<String, Course> courses) {
        System.out.println("************Transcript for " + student.getFirstName() + " " + student.getLastName() + ":");
        for (Course course : student.getStudentRegisteredCourses().keySet()) {
            double grade = student.getStudentRegisteredCourses().get(course);
            int creditHours = course.getCreditHours();
            System.out.println("Course: " + course.getTitle() + " (" + course.getCourseCode() + "), Grade: " + grade + ", Credit Hours: " + creditHours);
        
        }
        double totalGPA = student.calculateGPA(courses);
        System.out.println("Total GPA: " + totalGPA);

        System.out.println("************");
    }

}
