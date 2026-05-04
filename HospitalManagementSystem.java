import java.util.*;

// ===================== PATIENT CLASS =====================
class Patient {
    private int id;
    private String name;
    private int age;

    public Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Age: " + age);
    }
}

// ===================== HOSPITAL CLASS =====================
class Hospital {

    private LinkedList<Patient> patientList = new LinkedList<>();
    private Queue<Patient> consultationQueue = new LinkedList<>();
    private Stack<Patient> treatedStack = new Stack<>();

    // Add patient
    public void addPatient(int id, String name, int age) {
        patientList.add(new Patient(id, name, age));
        System.out.println("Patient registered successfully.");
    }

    // Display all patients
    public void displayPatients() {
        if (patientList.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }

        System.out.println("\n--- Patient Records ---");
        for (Patient p : patientList) {
            p.display();
        }
    }

    // Search patient
    public Patient searchPatient(int id) {
        for (Patient p : patientList) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // Add to queue
    public void addToQueue(int id) {
        Patient p = searchPatient(id);
        if (p != null) {
            consultationQueue.add(p);
            System.out.println("Patient added to consultation queue.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    // Treat patient
    public void treatPatient() {
        if (consultationQueue.isEmpty()) {
            System.out.println("No patients in queue.");
            return;
        }

        Patient p = consultationQueue.poll();
        treatedStack.push(p);

        System.out.println("\nPatient treated:");
        p.display();
    }

    // Show treated patients
    public void showHistory() {
        if (treatedStack.isEmpty()) {
            System.out.println("No treated patients yet.");
            return;
        }

        System.out.println("\n--- Recently Treated Patients ---");
        for (Patient p : treatedStack) {
            p.display();
        }
    }
}

// ===================== MAIN CLASS =====================
public class HospitalManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hospital hospital = new Hospital();

        while (true) {
            System.out.println("\n====== HOSPITAL MENU ======");
            System.out.println("1. Register Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Add Patient to Queue");
            System.out.println("5. Treat Patient");
            System.out.println("6. View Treated Patients");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    hospital.addPatient(id, name, age);
                    break;

                case 2:
                    hospital.displayPatients();
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int sid = sc.nextInt();

                    Patient p = hospital.searchPatient(sid);
                    if (p != null) {
                        System.out.println("Patient found:");
                        p.display();
                    } else {
                        System.out.println("Patient not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    int qid = sc.nextInt();
                    hospital.addToQueue(qid);
                    break;

                case 5:
                    hospital.treatPatient();
                    break;

                case 6:
                    hospital.showHistory();
                    break;

                case 7:
                    System.out.println("Exiting system...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}