import files.Intelligence;
import users.*;
import files.FileInfoReader;

import java.util.ArrayList;
import java.util.Scanner;
import courses.Course;

public class Controller {
	
	/*
	 * 1. Start program
	 * 2. Show main menu
	 * 3. Show student menu
	 * 4. Show professor menu
	 * 5. Show admin menu
	 * 6. Log user in
	 * 7. Read what user types
	 */
	
	// INSTANCE VARS
	Intelligence intel;
	FileInfoReader fileInfoReader;
	Scanner scanner;
	
	// a line to make reading easier
	private String dash25 = "-------------------------\n";
	
	// CONSTRUCTOR
	protected Controller() {
		intel = new Intelligence();
		fileInfoReader = new FileInfoReader();
		scanner = new Scanner(System.in);
	}
	
	/***
	 * Runs the program. It calls each menu with a while loop so that the user is prompted for input until they explicitly quit.
	 */
	private void run() {
		
		// calls fileinforeader, which reads the input files when constructed
		fileInfoReader.processFiles("src/studentInfo.txt", "src/professorInfo.txt", "src/adminInfo.txt", "src/courseInfo.txt", intel);
				
		// waiting for valid input flag, for confirming input is valid
		boolean waitForInput = true;
		
		// while we are waiting for a valid input...
		while (waitForInput) {
			
			//print main menu
			printMainMenu();
			
			// read input from user
			String response = scanner.nextLine();
			
			if (response.strip().equalsIgnoreCase("1")) {
				studentMenu();
			}
			else if (response.strip().equalsIgnoreCase("2")) {
				profMenu();
			}
			else if (response.strip().equalsIgnoreCase("3")) {
				adminMenu();
			}
			else if (response.strip().equalsIgnoreCase("Q")) {
				System.out.println("Goodbye!\n");
				waitForInput=false;
			}
			else {
				System.out.println("Sorry, that was not a valid input. Please try again.\n");
			}
			
		}
		
		return;
		
	}
	
	/***
	 * Helper function to print main menu. No inputs or outputs.
	 */
	private void printMainMenu() {
		System.out.println("\n\n" + dash25
				+ "Student Management System\n"
				+ dash25
				+ "1 -- Login as Student\n"
				+ "2 -- Login as Professor\n"
				+ "3 -- Login as Admin\n"
				+ "Q -- quit\n"
				+ "\n"
				+ "Please enter your option: "
				);
	}
	
	/***
	 * Loops through the give object list to find the object with the matching username and password. Makes use of generics 
	 * @param userList: the list of objects with usernames and passwords. 
	 * 		Intended for use with Intelligence object to provide the list of objects.
	 */
	private <Type extends User> Type login(ArrayList<Type> userList) {
		
		// waiting for input? 
		boolean waitForLogin = true;
		Type user = null;
		
		// prompt for username
		while (waitForLogin) {
			System.out.println("Please enter your username, or type 'q' to quit.");
			String username = scanner.nextLine();
			username = username.strip();
			
			// if the input was "q", back out to main menu
			if (username.equalsIgnoreCase("q")) {
				System.out.println("Exiting login prompt\n");
				return null;
			}
			
			//loop through objectList for find object with username
			for (int i=0; i<userList.size(); i++) {
				
				// if we find a username match, set user and exit loop
				if (userList.get(i).getUserName().equalsIgnoreCase(username)) {
					user = userList.get(i);
					break;
				}
			}
			// if we haven't updated the user with a new match
			if (user==null) {
				System.out.println(username + " is not a valid username.\n");
			}
			else {
				// break out of while loop because we have a username
				waitForLogin = false;
			}
			
		}
		
		// reset login wait
		waitForLogin = true ;
		
		// prompt for password
		while (waitForLogin) {
			System.out.println("Please enter your password, or type 'q' to quit.");
			String password = scanner.nextLine();
			password = password.strip();
			
			// if input was "q", back out to main menu
			if (password.equalsIgnoreCase("q")) {
				System.out.println("Exiting login prompt.\n");
				return null;
			}
			// if it's a match, we break while loop and continue to the user return below
			else if (user.passwordsMatch(password)) {
				waitForLogin = false;
			}
			// if not a match, stay in while loop to reprompt
			else {
				System.out.println("Password was not a match.\n");
			}
			
		}
		
		return user;
	}
	
	/***
	 * Helper function to print student menu. No inputs or outputs.
	 */
	private void printStudentMenu(String name) {
		System.out.println("\n" + dash25
				+ "Student Menu for: " + name + "\n"
				+ dash25
				+ "1 -- View all Courses\n"
				+ "2 -- Add courses to your list\n"
				+ "3 -- View enrolled courses\n"
				+ "4 -- Drop courses in your list\n"
				+ "5 -- View grades\n"
				+ "Q -- Return to previous menu\n"
				+ "\n"
				+ "Please enter your option: "
				);
	}
	
	/***
	 * Helper function to print student menu. No inputs or outputs.
	 */
	private void printProfessorMenu(String name) {
		System.out.println("\n" + dash25
				+ "Professor Menu for: " + name + "\n"
				+ dash25
				+ "1 -- View given courses\n"
				+ "2 -- View student list of the given course\n"
				+ "Q -- Return to previous menu\n"
				+ "\n"
				+ "Please enter your option: "
				);
	}
	
	/***
	 * Helper function to print student menu. No inputs or outputs.
	 */
	private void printAdminMenu(String name) {
		System.out.println("\n" + dash25
				+ "Admin Menu for: " + name + "\n"
				+ dash25
				+ "1 -- View all courses\n"
				+ "2 -- Add new course\n"
				+ "3 -- Delete course\n"
				+ "4 -- Add new professor\n"
				+ "5 -- Delete professor\n"
				+ "6 -- Add new student\n"
				+ "7 -- Delete student\n"
				+ "Q -- Return to previous menu\n"
				+ "\n"
				+ "Please enter your option: "
				);
	}

	//TODO add comments/javadocs

	private void studentMenu() {		
		
		// prompt login and set current student
		Student currentStudent = login(intel.getStudents());
		
		// if current student returns as null, return from student program because no valid student was logged in
		if (currentStudent==null) {return;}
		
		// print menu and handle input
		// waiting for valid input flag, for confirming input is valid
		boolean waitForInput = true;
		
		// while we are waiting for a valid input...
		while (waitForInput) {
			
			//print main menu
			printStudentMenu(currentStudent.getName());
			
			// read input from user
			String response = scanner.nextLine();
			
			if (response.strip().equalsIgnoreCase("1")) {
    			for (Course course : intel.getCourses()) {
        			System.out.println(course);
    			}
			}

			//adds courses to the student's schedule if they select option "2"
			else if (response.strip().equalsIgnoreCase("2")) {

				//TODO prompt for course ID, loop for valid input or quit

				//call method to add
				boolean waitForCourse = true;
				
				while (waitForCourse) {

					// prompt for course
					System.out.println("Enter a course ID (or q to exit): ");

					// read input from user
					String courseID = scanner.nextLine().strip().toUpperCase();

					// if q, quit
					if (courseID.equalsIgnoreCase("q")) {

						System.out.println("Exiting the course adder.\n");

						waitForCourse = false;

					} else {

						//keeps the text that addCourseToSchedule hands back in the variable "message"
						//then prints it
						String message = currentStudent.addCourseToSchedule(courseID);
						System.out.println(message);

						// try again?
						System.out.println("Do you want to add another course? (y to continue, or any key to exit) \n");

						// read input from user
						String yn = scanner.nextLine().strip();
						if (!yn.equalsIgnoreCase("y")) {
							waitForCourse = false;
						}
					}
				}
			}
			else if (response.strip().equalsIgnoreCase("3")) {

				//TODO add comments

				//keep the list that getEnrolledCourses hands back as "mine"
				ArrayList<Course> mine = currentStudent.getEnrolledCourses();
				System.out.println("Your classes:");
				//prints a line with a courseID for each
				for (int i = 0; i < mine.size(); i++) {
					System.out.println(mine.get(i).getCourseId());
				}
			}
			//
			else if (response.strip().equalsIgnoreCase("4")) {

				//TODO add comments

				boolean waitingForDropCourseInput = true;

				while (waitingForDropCourseInput) {

					System.out.println("Type a courseID, or q:");

					String courseID = scanner.nextLine().strip().toUpperCase();

					if (courseID.equalsIgnoreCase("q")) {
						waitingForDropCourseInput = false;
					} else {

						String answer = currentStudent.dropCourse((courseID));

						System.out.println(answer);

						System.out.println("Done? y to end, or any key to continue:");

						String done = scanner.nextLine().strip();

						if (done.equalsIgnoreCase("y")) {

							waitingForDropCourseInput = false;
						}

					}
				}
			}

			else if (response.strip().equalsIgnoreCase("5")) {

				//TODO add comments

				ArrayList<String> lines = currentStudent.pastGrades();

				System.out.println("Your past grades:");

				for (int i = 0; i < lines.size(); i++) {

					System.out.println(lines.get(i));
				}

			}
			else if (response.strip().equalsIgnoreCase("Q")) {
				System.out.println("Logging you out!\n");
				currentStudent = null;
				waitForInput=false;
			}
			else {
				System.out.println("Sorry, that was not a valid input. Please try again.\n");
			}
			
			// extra lines for formatting
			System.out.println("\n\n");
			
		}
		
		return;
		
	}
	
	private void profMenu() {
		// prompt login and set current student
		Professor currentProf = login(intel.getProfessors());
		
		// if current professor returns as null, return from professor program  because no valid prof was logged in
		if (currentProf==null) {return;}
		
		// print menu and handle input
		// waiting for valid input flag, for confirming input is valid
		boolean waitForInput = true;
		
		// while we are waiting for a valid input...
		while (waitForInput) {
			
			//print main menu
			printProfessorMenu(currentProf.getName());
			
			// read input from user
			String response = scanner.nextLine();
			
			if (response.strip().equalsIgnoreCase("1")) { // show the prof's courses
				System.out.println("\nYour courses:\n.........");
				ArrayList<Course> courseList = currentProf.viewCourses();
				if (courseList.size()==0) {
					System.out.println("You do not have any courses.");
				}
				else {
					for (int i=0; i<courseList.size(); i++) {
						String courseName = courseList.get(i).getCourseName();
						String courseID = courseList.get(i).getCourseId().toUpperCase();
						System.out.println(courseID + ": " + courseName);
					}
				}				
			}
			else if (response.strip().equalsIgnoreCase("2")) { // show the students for a given course
				System.out.println("Enter course ID: ");
				String courseID = scanner.nextLine().strip().toUpperCase();
				
				System.out.println("\nStudents in " + courseID + ":\n.........");
				ArrayList<Student> studentList = currentProf.viewStudentList(courseID);
				if (studentList.size()==0) {
					System.out.println("There are no students in this course.");
				}
				else {
					for (int i=0; i<studentList.size(); i++) {
						String studentName = studentList.get(i).getName();
						System.out.println(studentName);
					}
				}
			}
			else if (response.strip().equalsIgnoreCase("Q")) {
				System.out.println("Logging you out!\n");
				currentProf = null;
				waitForInput=false;
			}
			else {
				System.out.println("Sorry, that was not a valid input. Please try again.\n");
			}
			
		}
		
		return;
	}
	
	private void adminMenu() {
		// prompt login and set current admin
		Admin currentAdmin = login(intel.getAdmins());
		
		// if current admin returns as null, return from admin program  because no valid admin was logged in
		if (currentAdmin==null) {return;}
		
		// print menu and handle input
		// waiting for valid input flag, for confirming input is valid
		boolean waitForInput = true;
		
		// while we are waiting for a valid input...
		while (waitForInput) {
			
			//print main menu
			printAdminMenu(currentAdmin.getName());
			
			// read input from user
			String response = scanner.nextLine();
			
			if (response.strip().equalsIgnoreCase("1")) {
				for (Course course : currentAdmin.viewCourses()) {
					System.out.println(course);
				}
			}
				
			else if (response.strip().equalsIgnoreCase("2")) {
				System.out.println("Enter course ID: ");
				String courseId = scanner.nextLine().strip().toUpperCase();
				
				System.out.println("Enter course name: ");
				String courseName = scanner.nextLine().strip();

				// Professor
				String lecturer = "";
				boolean professorExists = false;

				while (!professorExists) {
				    System.out.println("Enter professor name: ");
				    lecturer = scanner.nextLine().strip();

				    for (Professor professor : currentAdmin.viewProfessors()) {
				        if (professor.getName().equalsIgnoreCase(lecturer)) {
				            lecturer = professor.getName();
				            professorExists = true;
				            break;
				        }
				    }

				    if (!professorExists) {
				        System.out.println("Professor does not exist. Please try again.");
				    }
				}
				
				// Meeting days
				String days = "";
				boolean validDays = false;

				while (!validDays) {
				    System.out.println("Enter meeting days (M/T/W/R/F): ");
				    days = scanner.nextLine().strip();

				    validDays = days.length() > 0;

				    for (int i = 0; i < days.length(); i++) {
				        char day = days.charAt(i);

				        if ("MTWRF".indexOf(day) == -1 || days.indexOf(day) != i) {
				            validDays = false;
				            break;
				        }
				    }

				    if (!validDays) {
				        System.out.println("Invalid meeting days. Please try again.");
				    }
				}

				String startTime = "";
				boolean validStartTime = false;

				// Start Time
				while (!validStartTime) {
				    System.out.println("Enter start time (HH:mm): ");
				    startTime = scanner.nextLine().strip();

				    if (startTime.length() == 5) {
				        if (startTime.charAt(2) == ':' && startTime.charAt(0) >= '0' && startTime.charAt(0) <= '2' && startTime.charAt(1) >= '0' && startTime.charAt(1) <= '9' 
				        		&& startTime.charAt(3) >= '0' && startTime.charAt(3) <= '5' && startTime.charAt(4) >= '0' && startTime.charAt(4) <= '9') {

				            if (startTime.charAt(0) != '2'
				                    || startTime.charAt(1) <= '3') {
				                validStartTime = true;
				            }
				        }
				    }

				    if (!validStartTime) {
				        System.out.println("Invalid start time. Please try again.");
				    }
				}

				// End Time
				String endTime = "";
				boolean validEndTime = false;

				while (!validEndTime) {
				    System.out.println("Enter end time (HH:mm): ");
				    endTime = scanner.nextLine().strip();

				    if (endTime.length() == 5) {
				        if (endTime.charAt(2) == ':' && endTime.charAt(0) >= '0' && endTime.charAt(0) <= '2' && endTime.charAt(1) >= '0' && endTime.charAt(1) <= '9' 
				        		&& endTime.charAt(3) >= '0' && endTime.charAt(3) <= '5' && endTime.charAt(4) >= '0' && endTime.charAt(4) <= '9') {

				            if (endTime.charAt(0) != '2'
				                    || endTime.charAt(1) <= '3') {
				                validEndTime = true;
				            }
				        }
				    }

				    if (validEndTime) {
				        String[] startParts = startTime.split(":");
				        String[] endParts = endTime.split(":");

				        int startMinutes = Integer.parseInt(startParts[0]) * 60
				                + Integer.parseInt(startParts[1]);

				        int endMinutes = Integer.parseInt(endParts[0]) * 60
				                + Integer.parseInt(endParts[1]);

				        if (endMinutes <= startMinutes) {
				            validEndTime = false;
				            System.out.println("End time must be after start time.");
				        }
				    }

				    if (!validEndTime) {
				        System.out.println("Invalid end time. Please try again.");
				    }
				}
				

				boolean validCapacity = false;

				while (!validCapacity) {
				    System.out.println("Enter course capacity: ");
				    String capacityInput = scanner.nextLine().strip();

				try {
					int capacity = Integer.parseInt(capacityInput);

					if (capacity <= 0) {
						System.out.println("Invalid capacity.");
					} else {
						
						validCapacity = true;
						
						Course newCourse = new Course(courseId, courseName, lecturer, days, startTime, endTime, capacity);

						if (currentAdmin.addCourse(newCourse)) {
							System.out.println("Course added successfully.");
						} else {
							System.out.println("Unable to add course.");
						}
					}

				} catch (NumberFormatException e) {
					System.out.println("Invalid capacity.");
				}
				}
			}
				
			else if (response.strip().equalsIgnoreCase("3")) {
				System.out.println("Enter course ID: ");
				String courseId = scanner.nextLine().strip().toUpperCase();

				if (currentAdmin.deleteCourse(courseId)) {
					System.out.println("Course deleted successfully.");
				} else {
					System.out.println("Unable to delete course.");
				}
			}
				
			else if (response.strip().equalsIgnoreCase("4")) {
				System.out.println("Enter professor name: ");
				String name = scanner.nextLine().strip();

				System.out.println("Enter professor ID: ");
				String id = scanner.nextLine().strip();

				System.out.println("Enter username: ");
				String userName = scanner.nextLine().strip();

				System.out.println("Enter password: ");
				String password = scanner.nextLine().strip();

				Professor newProfessor = new Professor(name, id, userName, password, intel);
				
				if (currentAdmin.addProfessor(newProfessor)) {
					System.out.println("Professor added successfully.");
				} else {
					System.out.println("Unable to add professor.");
				}
			}
				
			else if (response.strip().equalsIgnoreCase("5")) {
				System.out.println("Enter professor ID: ");
				
				String professorId = scanner.nextLine().strip();
				
				if (currentAdmin.deleteProfessor(professorId)) {
					System.out.println("Professor deleted successfully.");
				} else {
					System.out.println("Unable to delete professor.");
				}
			}
				
			else if (response.strip().equalsIgnoreCase("6")) {
				System.out.println("Enter student name: ");
				String name = scanner.nextLine().strip();
				
				System.out.println("Enter student ID: ");
				String id = scanner.nextLine().strip();

				System.out.println("Enter username: ");
				String userName = scanner.nextLine().strip();

				System.out.println("Enter password: ");
				String password = scanner.nextLine().strip();

				Student newStudent = new Student(name, id, userName, password, intel);

				if (currentAdmin.addStudent(newStudent)) {
					System.out.println("Student added successfully.");
				} else {
					System.out.println("Unable to add student.");
				}
			}
				
			else if (response.strip().equalsIgnoreCase("7")) {
				System.out.println("Enter student ID: ");
				String studentId = scanner.nextLine().strip();

				if (currentAdmin.deleteStudent(studentId)) {
					System.out.println("Student deleted successfully.");
				} else {
					System.out.println("Unable to delete student.");
				}
			}
				
			else if (response.strip().equalsIgnoreCase("Q")) {
				System.out.println("Logging you out!\n");
				currentAdmin = null;
				waitForInput=false;
			}
			else {
				System.out.println("Sorry, that was not a valid input. Please try again.\n");
			}
			
		}
		
		return;
	}


	public static void main(String[] args) {
		
		Controller controller = new Controller();
		controller.run();
		return;
	}

}
