import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Main.java
 * Entry point and console menu for the Smart Career Guidance System.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();
    private static final CareerDAO careerDAO = new CareerDAO();
    private static final RecommendationEngine engine = new RecommendationEngine();

    private static final List<String> AVAILABLE_SKILLS = Arrays.asList(
            "Programming", "Math", "Analytical Thinking", "Problem Solving",
            "Creativity", "Design", "Communication", "Writing",
            "Leadership", "Networking", "Statistics"
    );

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=================================================");
        System.out.println("     SMART CAREER GUIDANCE SYSTEM");
        System.out.println("=================================================");

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: registerStudent(); break;
                case 2: viewAllStudents(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5: getCareerRecommendation(); break;
                case 6: viewAllCareers(); break;
                case 7: addCareer(); break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using the Smart Career Guidance System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        DBConnection.closeConnection();
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--------------------- MENU ---------------------");
        System.out.println("1. Register New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student Details");
        System.out.println("4. Delete Student");
        System.out.println("5. Get Career Recommendation");
        System.out.println("6. View All Careers");
        System.out.println("7. Add New Career (Admin)");
        System.out.println("0. Exit");
        System.out.println("--------------------------------------------------");
    }

    private static void registerStudent() {
        System.out.println("\n--- Register New Student ---");
        String name = readString("Name: ");
        String email = readString("Email: ");
        String phone = readString("Phone: ");
        String education = readString("Education Level (e.g. B.Tech, 12th, Diploma): ");
        String interestArea = readString("Interest Area (e.g. Software Development, Design): ");

        Student student = new Student(name, email, phone, education, interestArea);
        int id = studentDAO.addStudent(student);

        if (id != -1) {
            System.out.println("Student registered successfully! Student ID: " + id);
        } else {
            System.out.println("Failed to register student. Email might already exist.");
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n--- All Registered Students ---");
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        int id = readInt("Enter Student ID to update: ");
        Student existing = studentDAO.getStudentById(id);

        if (existing == null) {
            System.out.println("No student found with ID " + id);
            return;
        }

        System.out.println("Current details: " + existing);
        existing.setName(readString("New Name (" + existing.getName() + "): "));
        existing.setPhone(readString("New Phone (" + existing.getPhone() + "): "));
        existing.setEducationLevel(readString("New Education Level (" + existing.getEducationLevel() + "): "));
        existing.setInterestArea(readString("New Interest Area (" + existing.getInterestArea() + "): "));

        boolean updated = studentDAO.updateStudent(existing);
        System.out.println(updated ? "Student updated successfully!" : "Update failed.");
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int id = readInt("Enter Student ID to delete: ");
        boolean deleted = studentDAO.deleteStudent(id);
        System.out.println(deleted ? "Student deleted successfully!" : "Delete failed. ID may not exist.");
    }

    private static void viewAllCareers() {
        System.out.println("\n--- All Careers in Database ---");
        List<Career> careers = careerDAO.getAllCareers();
        if (careers.isEmpty()) {
            System.out.println("No careers found.");
            return;
        }
        for (Career c : careers) {
            System.out.println(c);
            System.out.println("--------------------------------------------------");
        }
    }

    private static void addCareer() {
        System.out.println("\n--- Add New Career (Admin) ---");
        String title = readString("Career Title: ");
        String field = readString("Field: ");
        String skills = readString("Required Skills (comma separated): ");
        String education = readString("Education Required: ");
        double salary = readDouble("Average Salary: ");
        String growth = readString("Growth Prospect (Low/Moderate/High/Very High): ");

        Career career = new Career(title, field, skills, education, salary, growth);
        int id = careerDAO.addCareer(career);
        System.out.println(id != -1 ? "Career added successfully! Career ID: " + id : "Failed to add career.");
    }

    private static void getCareerRecommendation() {
        System.out.println("\n--- Career Recommendation ---");
        int studentId = readInt("Enter your Student ID (register first if you haven't): ");
        Student student = studentDAO.getStudentById(studentId);

        if (student == null) {
            System.out.println("No student found with ID " + studentId + ". Please register first.");
            return;
        }

        System.out.println("\nAvailable skills/interests to choose from:");
        for (int i = 0; i < AVAILABLE_SKILLS.size(); i++) {
            System.out.println((i + 1) + ". " + AVAILABLE_SKILLS.get(i));
        }

        String input = readString("\nEnter the numbers of your top skills, comma separated (e.g. 1,3,5): ");
        List<String> chosenSkills = parseSkillChoices(input);

        if (chosenSkills.isEmpty()) {
            System.out.println("No valid skills selected.");
            return;
        }

        System.out.println("\nSelected skills: " + chosenSkills);
        List<Map.Entry<Career, Integer>> results = engine.recommend(chosenSkills, 3);

        System.out.println("\n=== Top Career Recommendations for " + student.getName() + " ===");
        boolean anyMatch = false;
        for (Map.Entry<Career, Integer> entry : results) {
            if (entry.getValue() > 0) {
                anyMatch = true;
                System.out.println(entry.getKey());
                System.out.println("Match Score: " + entry.getValue() + " / " + chosenSkills.size());
                System.out.println("--------------------------------------------------");
                engine.logRecommendation(studentId, entry.getKey().getCareerId(), entry.getValue());
            }
        }

        if (!anyMatch) {
            System.out.println("No strong matches found. Try selecting different skills.");
        }
    }

    private static List<String> parseSkillChoices(String input) {
        List<String> chosen = new ArrayList<>();
        String[] parts = input.split(",");

        for (String part : parts) {
            try {
                int index = Integer.parseInt(part.trim()) - 1;
                if (index >= 0 && index < AVAILABLE_SKILLS.size()) {
                    chosen.add(AVAILABLE_SKILLS.get(index));
                }
            } catch (NumberFormatException ignored) {
                // skip invalid entries
            }
        }
        return chosen;
    }

    // ---------- Input helper methods ----------

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
