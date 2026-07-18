import java.util.Scanner;

// ==========================================
// 1. LINKED LIST: Dynamic Course Enrollment
// ==========================================
class CourseNode {
    String courseCode;
    float marks;
    CourseNode next;

    public CourseNode(String courseCode, float marks) {
        this.courseCode = courseCode;
        this.marks = marks;
        this.next = null;
    }
}

// ==========================================
// 2. BINARY SEARCH TREE (BST): Primary Database
// ==========================================
class StudentNode {
    int studentID;
    String name;
    CourseNode enrolledCourses; // Head pointer for the Linked List
    StudentNode left, right;    // Pointers for the BST

    public StudentNode(int studentID, String name) {
        this.studentID = studentID;
        this.name = name;
        this.enrolledCourses = null;
        this.left = null;
        this.right = null;
    }
}

// ==========================================
// 3. STACK: Undo History Feature
// ==========================================
class StackNode {
    StudentNode savedStudent;
    StackNode next;

    public StackNode(StudentNode savedStudent) {
        this.savedStudent = savedStudent;
        this.next = null;
    }
}

// ==========================================
// MAIN SYSTEM CONTROLLER
// ==========================================
class StudentRecordSystem {
    private StudentNode bstRoot;
    private StackNode undoStackTop;

    public StudentRecordSystem() {
        this.bstRoot = null;
        this.undoStackTop = null;
    }

    // --- ALGORITHM 1: BST Insertion (Add Student) ---
    public void addStudent(int id, String name) {
        bstRoot = insertToBST(bstRoot, id, name);
    }

    private StudentNode insertToBST(StudentNode root, int id, String name) {
        if (root == null) {
            System.out.println("Success: " + name + " added to the system.");
            return new StudentNode(id, name);
        }
        if (id < root.studentID) {
            root.left = insertToBST(root.left, id, name);
        } else if (id > root.studentID) {
            root.right = insertToBST(root.right, id, name);
        } else {
            System.out.println("Error: Student ID " + id + " already exists.");
        }
        return root;
    }

    // --- ALGORITHM 2: Linked List Insertion (Add Course) ---
    public void addCourseToStudent(int studentId, String courseCode, float marks) {
        StudentNode student = searchBST(bstRoot, studentId);
        
        if (student == null) {
            System.out.println("Error: Student ID " + studentId + " not found.");
            return;
        }

        // Insert at the head of the linked list O(1)
        CourseNode newCourse = new CourseNode(courseCode, marks);
        newCourse.next = student.enrolledCourses;
        student.enrolledCourses = newCourse;
        
        System.out.println("Success: Course " + courseCode + " added to Student " + studentId);
    }

    // --- HELPER: Search BST ---
    private StudentNode searchBST(StudentNode root, int id) {
        if (root == null || root.studentID == id) return root;
        if (id < root.studentID) return searchBST(root.left, id);
        return searchBST(root.right, id);
    }

    // --- ALGORITHM 3: BST Deletion (Delete Student) ---
    public void deleteStudent(int id) {
        StudentNode target = searchBST(bstRoot, id);
        
        if (target == null) {
            System.out.println("Error: Student ID " + id + " not found.");
            return;
        }

        // Save a clean copy to the Undo Stack before deleting
        StudentNode savedNode = new StudentNode(target.studentID, target.name);
        savedNode.enrolledCourses = target.enrolledCourses; // Preserve courses
        pushToUndoStack(savedNode); 

        // Execute deletion
        bstRoot = deleteFromBST(bstRoot, id);
        System.out.println("Success: Student " + id + " deleted. You can undo this action.");
    }

    private StudentNode deleteFromBST(StudentNode root, int id) {
        if (root == null) return root;

        if (id < root.studentID) {
            root.left = deleteFromBST(root.left, id);
        } else if (id > root.studentID) {
            root.right = deleteFromBST(root.right, id);
        } else {
            // Node found
            if (root.left == null) return root.right;
            else if (root.right == null) return root.left;

            // Two children: Get inorder successor
            StudentNode successor = findMinNode(root.right);
            
            root.studentID = successor.studentID;
            root.name = successor.name;
            root.enrolledCourses = successor.enrolledCourses;

            root.right = deleteFromBST(root.right, successor.studentID);
        }
        return root;
    }

    private StudentNode findMinNode(StudentNode root) {
        StudentNode minNode = root;
        while (minNode.left != null) {
            minNode = minNode.left;
        }
        return minNode;
    }

    // --- ALGORITHM 4: Stack Push & Pop (Undo Delete) ---
    private void pushToUndoStack(StudentNode deletedStudent) {
        StackNode newNode = new StackNode(deletedStudent);
        newNode.next = undoStackTop;
        undoStackTop = newNode;
    }

    public void undoLastDelete() {
        if (undoStackTop == null) {
            System.out.println("Error: Nothing to undo.");
            return;
        }
        
        // Pop from stack and restore
        StudentNode restoredStudent = undoStackTop.savedStudent;
        undoStackTop = undoStackTop.next;
        
        // The insert function handles putting them back in the correct BST location
        bstRoot = insertToBST(bstRoot, restoredStudent.studentID, restoredStudent.name);
        
        // Re-attach their courses
        StudentNode newlyInserted = searchBST(bstRoot, restoredStudent.studentID);
        newlyInserted.enrolledCourses = restoredStudent.enrolledCourses;
        
        System.out.println("Success: Restored student " + restoredStudent.studentID);
    }

    // --- HELPER: Display Student Data ---
    public void displayStudent(int studentId) {
        StudentNode student = searchBST(bstRoot, studentId);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        
        System.out.println("\n--- Record for " + student.name + " (ID: " + student.studentID + ") ---");
        CourseNode current = student.enrolledCourses;
        if (current == null) {
            System.out.println("No courses enrolled yet.");
        } else {
            System.out.println("Enrolled Courses:");
            while (current != null) {
                System.out.println("- " + current.courseCode + " (Marks: " + current.marks + ")");
                current = current.next;
            }
        }
        System.out.println("----------------------------------");
    }

    // ==========================================
    // INTERACTIVE CONSOLE MENU
    // ==========================================
    public static void main(String[] args) {
        StudentRecordSystem system = new StudentRecordSystem();
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        System.out.println("Welcome to the Student Record Management System");

        while (isRunning) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Add a New Student");
            System.out.println("2. Add a Course to a Student");
            System.out.println("3. Display a Student's Record");
            System.out.println("4. Delete a Student");
            System.out.println("5. Undo Last Deletion");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1-6): ");

            int choice = -1;
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear bad input
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID (Number): ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();
                    system.addStudent(id, name);
                    break;

                case 2:
                    System.out.print("Enter Student ID to add course to: ");
                    int targetId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Course Code (e.g., ICT143): ");
                    String courseCode = scanner.nextLine();
                    System.out.print("Enter Marks: ");
                    float marks = scanner.nextFloat();
                    scanner.nextLine();
                    system.addCourseToStudent(targetId, courseCode, marks);
                    break;

                case 3:
                    System.out.print("Enter Student ID to display: ");
                    int displayId = scanner.nextInt();
                    scanner.nextLine();
                    system.displayStudent(displayId);
                    break;

                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();
                    system.deleteStudent(deleteId);
                    break;

                case 5:
                    system.undoLastDelete();
                    break;

                case 6:
                    System.out.println("Exiting System. Goodbye!");
                    isRunning = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6.");
            }
        }
        scanner.close();
    }
}
