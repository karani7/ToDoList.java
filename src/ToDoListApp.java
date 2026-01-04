import java.io.*;
import java.util.*;

class Task implements Serializable{
    private static final long serialVersionUID = 1L;
    private int id;
    private String title;
    private String description;
    private boolean completed;
    private String priority;

    public  Task(int id, String title, String description, String priority){
        this.id = id;
        this.title =title;
        this.description = description;
        this.completed = false;
        this.priority = priority;
    }
    public int getId(){return id;}
    public void setId(int id){this.id = id;}
    public String getTitle(){return title;}
    public void setTitle(String title){this.title =title;}
    public String getDescription(){return description;}
    public void setDescription(String description){this.description = description;}
    public boolean isCompleted(){return completed;}
    public void setCompleted(boolean completed){this.completed  =completed;}
    public String getPriority(){return priority;}
    public void setPriority(String priority){this.priority =priority;}
    @Override
    public String toString(){
        String status = completed ? "[✓]":"[ ]";
        return String.format("ID:%d | %s %s | Priority:%s\n Description:%s",id , status, title, priority, description);
    }
}
class ToDoListApp{
    private static List<Task> tasks = new ArrayList<>();
    private static int nextId = 1;
    private static final String FILE_NAME ="tasks.dat";
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        loadTasks();
        while (true) {
            displayMenu();
            int choice = getIntInput("Enter your choice:");

            switch (choice) {
                case 1:
                    createTask();
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    updateTask();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    markTaskComplete();
                    break;
                case 6:
                    saveTasks();
                    System.out.println("\n✓ Tasks saved successfully!");
                    break;
                case 7:
                    saveTasks();
                    System.out.println("\nGoodbye! Your tasks have been saved.");
                    System.exit(0);
                default:
                    System.out.println("\n✕ Invalid choice. Please try again.");

            }
        }
    }
    private static void displayMenu(){
            System.out.println("\n"+"=".repeat(50));
            System.out.println("         TO-DO LIST APPLICATION");
            System.out.println("=".repeat(50));
            System.out.println("1.Create New Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Mark Task as Complete");
            System.out.println("6. Save Tasks");
            System.out.println("7. Exit");
            System.out.println("=".repeat(50));
        }
        private static void createTask(){
            System.out.print("\n--- CREATE NEW TASK ---");
            System.out.print("Enter task title:");
            String title = scanner.nextLine();
            System.out.print("Enter task description:");
            String description =  scanner.nextLine();
            System.out.print("Enter priority(High/Medium/Low:");
            String priority = scanner.nextLine();
            Task task = new Task(nextId++, title, description, priority);
            tasks.add(task);
            System.out.print("\n✓ Task created successfully!");
        }
        private static void viewTasks(){
            System.out.println("\n--- ALL TASKS ---");
            if (tasks.isEmpty()){
                System.out.println("No tasks available!");
                return;
            }
            for(Task task : tasks){
                System.out.println("\n"+task);
                System.out.println("-".repeat(50));
            }
        }
        private static void updateTask(){
            System.out.println("\n--- UPDATE TASK ---");
            viewTasks();

            if (tasks.isEmpty())return;
            int id = getIntInput("\nEnter task ID to update:");
            Task task = findTaskById(id);
            if(task == null){
                System.out.println("✕ Task not found!");
                return;
            }
            System.out.print("Enter new title (press Enter to skip):");
            String description = scanner.nextLine();
            if (!description.isEmpty()){
                task.setDescription(description);
            }
            System.out.print("Enter new priority (press Enter to skip):");
            String priority = scanner.nextLine();
            if (!priority.isEmpty()){
                task.setPriority(priority);
            }
            System.out.print("\n✓ Task updated successfully!");

        }
        private static void deleteTask(){
            System.out.println("--- DELETE TASK ---");
            viewTasks();
            if (tasks.isEmpty())return;
            int id = getIntInput("\nEnter task ID to delete:");
            Task task =findTaskById(id);
            if (task == null){
                System.out.println("✕ Task not found!");
                return;
            }
            tasks.remove(task);
            System.out.println("\n✓ Task deleted successfully!");

        }
        private static void markTaskComplete(){
            System.out.println("\n--- MARK TASK AS COMPLETED ---");
            viewTasks();
            if (tasks.isEmpty())return;
            int id  = getIntInput("\nEnter task ID to mark as complete:");
            Task task = findTaskById(id);
            if (task == null){
                System.out.println("✕ Task not found!");
                return;
            }
            task.setCompleted(true);
            System.out.println("\n✓ Task marked as complete!");
        }
        private static Task findTaskById(int id){
            for (Task task : tasks){
                if(task.getId() == id){
                    return task;
                }
            }
            return null;
        }
        private static void saveTasks(){
            try(ObjectOutputStream oos =  new ObjectOutputStream(new FileOutputStream(FILE_NAME))){
                oos.writeObject(tasks);
                oos.writeInt(nextId);
            }catch(IOException e){
                System.out.println("✕ Error saving tasks:"+ e.getMessage());

            }
        }
        @SuppressWarnings("unchecked")
                private static void loadTasks(){
            File file = new File(FILE_NAME);
            if(!file.exists()){
                return;
            }
            try (ObjectInputStream ois = new ObjectInputStream (new FileInputStream(FILE_NAME))){
                tasks = (List<Task>) ois.readObject();
                nextId =ois.readInt();
                System.out.println("✓ Tasks loaded successfully!");
            }catch(IOException | ClassNotFoundException e){
                System.out.println("✕ Error loading tasks:"+ e.getMessage());
            }
        }
        private static int getIntInput(String prompt){
            while(true){
                try{
                    System.out.print(prompt);
                    String input = scanner.nextLine();
                    return Integer.parseInt(input);
                }catch(NumberFormatException e){
                    System.out.println("✕ Please enter a valid number.");
                }
            }
        }
    }
