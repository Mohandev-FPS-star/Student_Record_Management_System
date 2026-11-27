import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main{

     private static final String FILE_NAME = "students.csv";

    public static void main(String[] args) {
        ArrayList<Student> students = loadFromFile();

        // If no saved file exists yet, load your initial 10 students and save them

        if (!new File(FILE_NAME).exists()) {
            students.add(new Student(1, "MIT0425001", "26BCA001", "Ramesh", "BCA First Year", 19, "Male", "Suresh", "Latha Suresh", "88 Nehru Avenue bangalurKarnataka-678412", "ramesh123@gmail.com", "8765467800", "8798998978"));
            students.add(new Student(2, "MIT0425025", "26BCA002", "Karthik", "BCA First Year", 18, "Male", "Ram Kumar", "Seetha", "32 silk store street Ecr chennai 600008 Tamilnadu", "karthiksiva123@gmail.com", "7678980567", "9876789808"));
            students.add(new Student(3, "MIT0425008", "26BCA003", "Ramya", "BCA First year", 19, "Female", "Sekar", "Sudha", "34 illayaraja Street karur 638182", "ramya123@gmail.com", "6768796738", "9477767786"));
            students.add(new Student(4, "MIT0425012", "26BCA004", "Ramesh", "BCA First Year", 19, "Male", "Kumar", "Roja", "88 Nehru Avenue Kollam kerala-678476", "roja123@gmail.com", "8765467888", "9876560090"));
            students.add(new Student(5, "MIT0425034", "26BCA005", "mukesh", "BCA First Year", 19, "Male", "kavin", "kavitha", "98 Guru Avenue bangalurKarnataka-678412", "kavin123@gmail.com", "8765476800", "9876587890"));
            students.add(new Student(6, "MIT0425067", "26BCA006", "Karthik raj", "BCA First Year", 18, "Male", "Ram raj", "Seetha", "32 milk store street velachery chennai 600014 Tamilnadu", "ramraj123@gmail.com", "7777980567", "9876777808"));
            students.add(new Student(7, "MIT0425023", "26BCA007", "Ramya priya", "BCA First year", 19, "Female", "Sekar", "Sudha", "44 raja Street karur 630434", "sekar123@gmail.com", "6768777738", "9477767786"));
            students.add(new Student(8, "MIT0425017", "26BCA008", "Ramesh kumar", "BCA First Year", 19, "Male", "Kumar", "Rani", "18 Nehru street Kollam kerala-678456", "rani123@gmail.com", "8765444888", "9976560000"));
            saveToFile(students);
        }

        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (choice != 6) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            choice = readInt(sc, "Enter choice (1-6): ");

            if (choice == 1) {
                int id = readInt(sc, "Enter ID: ");
                if (findById(students, id) != null) {
                    System.out.println("Error: Student ID " + id + " already exists!");
                    continue;
                }
                System.out.print("Register Number: ");
                String reg = sc.nextLine();
                System.out.print("Roll Number: ");
                String roll = sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Class: ");
                String sClass = sc.nextLine();
                int age = readInt(sc, "Age: ");
                System.out.print("Gender: ");
                String gender = sc.nextLine();
                System.out.print("Father Name: ");
                String fName = sc.nextLine();
                System.out.print("Mother Name: ");
                String mName = sc.nextLine();
                System.out.print("Address: ");
                String addr = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Mobile: ");
                String mob = sc.nextLine();
                System.out.print("Alt Mobile: ");
                String altMob = sc.nextLine();

                students.add(new Student(id, reg, roll, name, sClass, age, gender, fName, mName, addr, email, mob, altMob));
                saveToFile(students);
                System.out.println("Student added and saved!");

            } else if (choice == 2) {
                if (students.isEmpty()) {
                    System.out.println("No student records found.");
                } else {
                    for (Student s : students) {
                        System.out.println(s);
                    }
                }

            } else if (choice == 3) {
                System.out.print("Search by ID, Roll Number, or Name: ");
                String query = sc.nextLine().trim().toLowerCase();
                boolean found = false;

                for (Student s : students) {
                    if (String.valueOf(s.getId()).equals(query) ||
                            s.getRoll_number().toLowerCase().contains(query) ||
                            s.getName().toLowerCase().contains(query)) {
                        System.out.println(s);
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println("No matching student found.");
                }

            } else if (choice == 4) {
                int id = readInt(sc, "Enter Student ID to update: ");
                Student s = findById(students, id);

                if (s == null) {
                    System.out.println("Student ID not found.");
                } else {
                    System.out.println("(Press Enter to keep the current value)");
                    System.out.print("New Name [" + s.getName() + "]: ");
                    String name = sc.nextLine();
                    if (!name.isEmpty()) s.setName(name);

                    System.out.print("New Class [" + s.getStudent_Class() + "]: ");
                    String sClass = sc.nextLine();
                    if (!sClass.isEmpty()) s.setStudent_Class(sClass);

                    System.out.print("New Address [" + s.getAddress() + "]: ");
                    String addr = sc.nextLine();
                    if (!addr.isEmpty()) s.setAddress(addr);

                    System.out.print("New Email [" + s.getEmail() + "]: ");
                    String email = sc.nextLine();
                    if (!email.isEmpty()) s.setEmail(email);

                    System.out.print("New Mobile [" + s.getMobile_Phone() + "]: ");
                    String mob = sc.nextLine();
                    if (!mob.isEmpty()) s.setMobile_Phone(mob);

                    saveToFile(students);
                    System.out.println("Student updated and saved!");
                }

            } else if (choice == 5) {
                int id = readInt(sc, "Enter Student ID to delete: ");
                boolean removed = students.removeIf(s -> s.getId() == id);
                if (removed) {
                    saveToFile(students);
                    System.out.println("Student deleted and file updated!");
                } else {
                    System.out.println("Student ID not found.");
                }

            } else if (choice == 6) {
                System.out.println("THANK YOU!");
            } else {
                System.out.println("Please enter a valid option (1-6).");
            }
        }
        sc.close();
    }

    // Safely reads integers without crashing on invalid input
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter digits only.");
            }
        }
    }

    private static Student findById(ArrayList<Student> students, int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    // Saves all students to students.csv
    private static void saveToFile(ArrayList<Student> students) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                pw.println(
                        s.getId() + "|" +
                                s.getRegister_number() + "|" +
                                s.getRoll_number() + "|" +
                                s.getName() + "|" +
                                s.getStudent_Class() + "|" +
                                s.getAge() + "|" +
                                s.getGender() + "|" +
                                s.getFather_Name() + "|" +
                                s.getMother_Name() + "|" +
                                s.getAddress() + "|" +
                                s.getEmail() + "|" +
                                s.getMobile_Phone() + "|" +
                                s.getAlternate_Mobile_Phone()
                );
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // Loads students from students.csv on startup
    private static ArrayList<Student> loadFromFile() {
        ArrayList<Student> list = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|",
                        -1);
                if (parts.length == 13) {
                    list.add(new Student(
                            Integer.parseInt(parts[0]),
                            parts[1], parts[2], parts[3], parts[4],
                            Integer.parseInt(parts[5]),
                            parts[6], parts[7], parts[8], parts[9],
                            parts[10], parts[11], parts[12]
                    ));

                }
            }
        } catch (IOException |
                NumberFormatException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
        return list;
    }
}
}
