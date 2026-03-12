import java.util.*;

// Class to represent a Gym Member
class Member {
    int id;
    String name;
    String plan;

    // Constructor to initialize member details [cite: 2, 3]
    Member(int id, String name, String plan) {
        this.id = id;
        this.name = name;
        this.plan = plan;
    }

    // Overriding toString for easy printing [cite: 4]
    @Override
    public String toString() {
        return id + " - " + name + " (" + plan + ")";
    }
}

public class GymManagementDSA {

    // Data Structures used for management:
    // 1. ArrayList for dynamic member storage 
    static ArrayList<Member> members = new ArrayList<>();
    
    // 2. Stack for Undo functionality (Last-In-First-Out) 
    static Stack<String> actionStack = new Stack<>();
    
    // 3. Queue for Member Check-ins (First-In-First-Out) 
    static Queue<Member> checkinQueue = new LinkedList<>();

    static int idCounter = 1;

    // Function to add a new member [cite: 8]
    static void addMember(String name, String plan) {
        Member m = new Member(idCounter++, name, plan);
        members.add(m); // [cite: 9]
        actionStack.push("Added member: " + name); // Record action for undo
        System.out.println("Member Added: " + m); // [cite: 10]
    }

    // Function to display all registered members [cite: 11]
    static void showMembers() {
        System.out.println("\n--- Member List ---");
        for (Member m : members) {
            System.out.println(m); // [cite: 12]
        }
    }

    // Function to check a member into the gym [cite: 13]
    static void checkIn(int id) {
        for (Member m : members) {
            if (m.id == id) {
                checkinQueue.add(m); // Enqueue the member
                System.out.println(m.name + " checked in.");
                return;
            }
        }
        System.out.println("Member ID " + id + " not found."); // [cite: 14]
    }

    // Function to check a member out (removes them from the queue) [cite: 15]
    static void checkOut() {
        if (!checkinQueue.isEmpty()) {
            Member m = checkinQueue.poll(); // Dequeue the member
            System.out.println(m.name + " checked out.");
        } else {
            System.out.println("No one is currently in the gym (Queue empty)."); // [cite: 16]
        }
    }

    // Function to undo the last 'addMember' action [cite: 17]
    static void undoAction() {
        if (!actionStack.isEmpty()) {
            System.out.println("Undo: " + actionStack.pop());
        } else {
            System.out.println("No actions to undo."); // [cite: 18]
        }
    }

    public static void main(String[] args) {
        // Initializing the system with some members [cite: 19]
        addMember("Arjun", "Gold");
        addMember("Rahul", "Silver");
        addMember("Sneha", "Platinum");

        // Displaying current members
        showMembers();

        // Simulating Check-in activity
        System.out.println("\n--- Check-in Activity ---");
        checkIn(1);
        checkIn(2);

        // Simulating Check-out activity
        System.out.println("\n--- Check-out Activity ---");
        checkOut();

        // Demonstrating Stack undo
        System.out.println("\n--- Undo System ---");
        undoAction();
    }
}