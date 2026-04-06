import java.util.ArrayList;
import java.util.Scanner;

class Note {
    String title;
    String content;
    String label;

    Note(String title, String content, String label) {
        this.title = title;
        this.content = content;
        this.label = label;
    }
}

// Subject Class
class Subject {
    String name;
    ArrayList<Note> notes = new ArrayList<>();

    Subject(String name) {
        this.name = name;
    }
}

public class ReviewerSystem {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Subject> subjects = new ArrayList<>();

// Storage for account login
String savedStudentID = "";
String savedPass = "";

boolean exit = false;
boolean loggedIn = false;

while (!exit) {
    System.out.println("\n=== Welcome ===");
    System.out.println("1. Register");
    System.out.println("2. Login");
    System.out.println("3. Exit");
    System.out.print("Choose: ");

    int choice = sc.nextInt();
    sc.nextLine();

    if (choice == 1) {
        System.out.print("Register your Student ID: ");
        savedStudentID = sc.nextLine();

        System.out.print("Create Password: ");
        savedPass = sc.nextLine();

        System.out.println("✓ Registration Successful!");

    } else if (choice == 2) {

        if (savedStudentID.equals("")) {
            System.out.println("✗ No account found. Please register first.");
            continue;
        }

        int attempts = 0;

        while (attempts < 3) {
            System.out.print("Student ID: ");
            String StudentID = sc.nextLine();

            System.out.print("Password: ");
            String pass = sc.nextLine();

            if (StudentID.equals(savedStudentID) && pass.equals(savedPass)) {
                System.out.println("✓ Login Successful!");
                loggedIn = true;
                break;
            } else {
                attempts++;
                System.out.println("✗ Wrong credentials. Attempts left: " + (3 - attempts));
            }
        }

        if (!loggedIn) {
            System.out.println("Too many failed attempts.");
        } else {
            break; // proceed to main system
        }

    } else if (choice == 3) {
        System.out.println("Exiting...");
        return;
    } else {
        System.out.println("Invalid choice.");
    }
}

        // MAIN LOOP
        while (true) {
            System.out.println("\nWelcome to your Simple File Reviewer Organizer System! Please Make a Selection.");
            System.out.println("\n=== Main Menu ===");
            System.out.println("1. Add Subject");
            System.out.println("2. View Subjects");
            System.out.println("3. Open Subject");
            System.out.println("4. Show Stats");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter Subject Name: ");
                String name = sc.nextLine();
                subjects.add(new Subject(name));
                System.out.println("✓ Subject added!");

            } else if (choice == 2) {
                if (subjects.isEmpty()) {
                    System.out.println("No subjects found.");
                } else {
                    System.out.println("\n--- Subjects ---");
                    for (int i = 0; i < subjects.size(); i++) {
                        System.out.println((i + 1) + ". " + subjects.get(i).name);
                    }
                }

            } else if (choice == 3) {
                System.out.print("Enter subject number: ");
                int index = sc.nextInt();
                sc.nextLine();

                if (index > 0 && index <= subjects.size()) {
                    Subject selected = subjects.get(index - 1);

                    while (true) {
                        System.out.println("\n=== " + selected.name + " ===");
                        System.out.println("1. Add Note");
                        System.out.println("2. View Notes");
                        System.out.println("3. Delete Note");
                        System.out.println("4. Back");
                        System.out.print("Choose: ");

                        int subChoice = sc.nextInt();
                        sc.nextLine();

                        if (subChoice == 1) {
                            System.out.print("Title: ");
                            String title = sc.nextLine();

                            System.out.print("Content: ");
                            String content = sc.nextLine();

                            System.out.print("Label (Quiz/Exam/etc): ");
                            String label = sc.nextLine();

                            selected.notes.add(new Note(title, content, label));
                            System.out.println("✓ Note added!");

                        } else if (subChoice == 2) {
    if (selected.notes.isEmpty()) {
        System.out.println("No notes found.");
    } else {
        System.out.println("\n--- Notes ---");
        for (int i = 0; i < selected.notes.size(); i++) {
            Note n = selected.notes.get(i);

            System.out.println("\nNote #" + (i + 1));
            System.out.println("Title: " + n.title);
            System.out.println("Content: " + n.content);
            System.out.println("Label (quiz, exam, etc): " + n.label);
        }
    }
} else if (subChoice == 3) {
                        if (selected.notes.isEmpty()) {
                            System.out.println("No notes to delete.");
                        } else {
                            System.out.print("Enter note number to delete: ");
                            int noteIndex = sc.nextInt();
                            sc.nextLine();

                            if (noteIndex > 0 && noteIndex <= selected.notes.size()) {
                                selected.notes.remove(noteIndex - 1);
                                System.out.println("✓ Note deleted!");
                            } else {
                                System.out.println("Invalid note number.");
                            }
                        }

                    } else if (subChoice == 4) {
                        break; // go back to main menu
                    } else {
                        System.out.println("Invalid choice.");
                    }
                }

            } else {
                System.out.println("Invalid subject number.");
            }

        } else if (choice == 4) {
            int totalSubjects = subjects.size();
            int totalNotes = 0;

            for (Subject s : subjects) {
                totalNotes += s.notes.size();
            }

            System.out.println("\n=== Stats ===");
            System.out.println("Total Subjects: " + totalSubjects);
            System.out.println("Total Notes: " + totalNotes);

        } else if (choice == 5) {
            System.out.println("Exiting system...");
            break;

        } else {
            System.out.println("Invalid choice.");
        }
    }

    sc.close();
}
}