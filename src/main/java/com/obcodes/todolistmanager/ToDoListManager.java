/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.obcodes.todolistmanager;
import java.util.Scanner;
/**
 *
 * @author Obakeng Phale
 */
public class ToDoListManager {
    // Constants and global variables
    private static final int LENGTH = 10;
    private static String[] todoList = new String[LENGTH];
    private static int taskCount = 0; // Tracks how many tasks we currently have
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Main program loop - keeps running until user chooses to exit
        while (true) {
            System.out.println("\n=== TO-DO LIST MANAGER ===");
            System.out.println("What do you want to do?");
            System.out.println("1. Add task");
            System.out.println("2. Remove task");
            System.out.println("3. Update task");
            System.out.println("4. View tasks");
            System.out.println("5. Exit");
            System.out.print("Choose by number "
                    + "(e.g., 1 for add): ");
            
            short option = input.nextShort();
            input.nextLine(); // Consume the newline character
            
            switch (option) {
                case 1:
                    addTask(input);
                    break;
                case 2:
                    removeTask(input);
                    break;
                case 3:
                    updateTask(input);
                    break;
                case 4:
                    displayList();
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    input.close();
                    return; // Exit the program
                default:
                    System.out.println("Invalid option! Please choose 1-5.");
            }
        }
    }
    
    /**
     * Adds a new task to the to-do list
     */
    public static void addTask(Scanner input) {
        // Check if list is full
        if (taskCount >= LENGTH) {
            System.out.println("To-do list is full!"
                    + " Cannot add more tasks.");
            return;
        }
        
        System.out.print("Enter task description: ");
        String task = input.nextLine();
        
        // Add task to the next available position
        todoList[taskCount] = task;
        taskCount++; // Increase our task count
        System.out.println("Task added successfully! "
                + "Total tasks: " + taskCount);
    }
    
    /**
     * Removes a task from the to-do list
     */
    public static void removeTask(Scanner input) {
        // First, show the current list so user knows what to remove
        if (taskCount == 0) {
            System.out.println("Your to-do list is empty! "
                    + "Nothing to remove.");
            return;
        }
        
        displayList(); // Show current tasks
        
        System.out.print("Enter the task number"
                + " to remove: ");
        int taskNumber = input.nextInt();
        input.nextLine(); // Consume newline
        
        // Validate the task number
        if (taskNumber < 1 || taskNumber > taskCount) {
            System.out.println("Invalid task number! "
                    + "Please choose between 1 and " + taskCount);
            return;
        }
        
        // Remember which task we're removing for the message
        String removedTask = todoList[taskNumber - 1];
        
        // Shift all tasks after the removed one to fill the gap
        // Example: If we remove task 2 (index 1), we move task 3 to position 2, task 4 to position 3, etc.
        for (int i = taskNumber - 1; i < taskCount - 1; i++) {
            todoList[i] = todoList[i + 1];
        }
        
        // Clear the last position and decrease task count
        todoList[taskCount - 1] = null;
        taskCount--;
        
        System.out.println("Task removed: " 
                + removedTask);
    }
    
    /**
     * Updates an existing task
     */
    public static void updateTask(Scanner input) {
        if (taskCount == 0) {
            System.out.println("Your to-do list is empty! "
                    + "Nothing to update.");
            return;
        }
        
        displayList(); // Show current tasks
        
        System.out.print("Enter the task number "
                + "to update: ");
        int taskNumber = input.nextInt();
        input.nextLine(); // Consume newline
        
        // Validate the task number
        if (taskNumber < 1 || taskNumber > taskCount) {
            System.out.println("Invalid task number! "
                    + "Please choose between 1 and " 
                    + taskCount);
            return;
        }
        
        System.out.print("Enter new task description: ");
        String newDescription = input.nextLine();
        
        // Update the task (remember: arrays are 0-based, user input is 1-based)
        String oldTask = todoList[taskNumber - 1];
        todoList[taskNumber - 1] = newDescription;
        
        System.out.println("Task updated from '" + oldTask + "' to '" + newDescription + "'");
    }
    
    /**
     * Displays all current tasks
     */
    public static void displayList() {
        if (taskCount == 0) {
            System.out.println("Your to-do list is empty!");
            return;
        }
        
        System.out.println("\n=== YOUR TO-DO LIST ===");
        for (int i = 0; i < taskCount; i++) {
            System.out.println((i + 1) + ". " + todoList[i]);
        }
        System.out.println("=======================");
    }
}