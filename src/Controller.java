import files.Intelligence;
import users.*;
import files.FileInfoReader;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import courses.Course;

/**
 * Launches and runs the console-based Student Management System: shows the menus, logs users in,
 * reads user input and calls the Student / Professor / Admin operations.
 *
 * @author Hammans Stallings
 * @author Emma Johnson
 * @author Yongling Wu
 */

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

			// call the selected submenu
			if (response.strip().equalsIgnoreCase("1")) {
				studentMenu();
			}
			else if (response.strip().equalsIgnoreCase("2")) {
				profMenu();
			}
			else if (response.strip().equalsIgnoreCase("3")) {
				adminMenu();
			}
			// or quit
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
		System.out.println("\n" + dash25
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


	/***
	 * Prompts the student to login, then prints the student menu and waits for valid user input. 
	 * Once User selects an option, the appropriate method is called. 
	 * @param none
	 * @return none
	 */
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
				// view all courses in system
				System.out.println("\nAll Courses:\n.........");
				for (Course course : intel.getCourses()) {
					System.out.println(course);
				}
			}

			//adds courses to the student's schedule if they select option "2"
			else if (response.strip().equalsIgnoreCase("2")) {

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
						System.out.println("Do you want to add another course? (y to continue, or any key to exit)");

						// read input from user
						String yn = scanner.nextLine().strip();
						if (!yn.equalsIgnoreCase("y")) {
							waitForCourse = false;
						}
					}
				}
			}
			// view all courses student is enrolled in
			else if (response.strip().equalsIgnoreCase("3")) {

				//keep the list that getEnrolledCourses hands back as "mine"
				ArrayList<Course> mine = currentStudent.getEnrolledCourses();
				System.out.println("Your courses:\n.........");
				//prints a line with a courseID for each
				if (mine.size()==0) {
					System.out.println("You are not enrolled in any courses.");
				}
				else {
					for (int i = 0; i < mine.size(); i++) {
						System.out.println(mine.get(i).getCourseId());
					}
				}
			}
			// drop courses enrolled in
			else if (response.strip().equalsIgnoreCase("4")) {

				// setup wait for valid input
				boolean waitingForDropCourseInput = true;

				while (waitingForDropCourseInput) {

					// prompt for input
					System.out.println("Type a courseID, or q to quit course dropper:");

					String courseID = scanner.nextLine().strip().toUpperCase();

					// if the user asked to quit, quit
					if (courseID.equalsIgnoreCase("q")) {
						waitingForDropCourseInput = false;
					} else {
						// attempt to drop course.
						// if the course ID is valid, it will be dropped and answer states this
						// if not, answer explains the course was not dropped
						String answer = currentStudent.dropCourse((courseID));

						System.out.println(answer);


						// ask if the user wants to continue here or go do something else
						System.out.println("Drop another course? y to continue, or any key to exit:");

						String done = scanner.nextLine().strip();

						if (!done.equalsIgnoreCase("y")) {

							waitingForDropCourseInput = false;
						}

					}
				}
			}
			// view grades
			else if (response.strip().equalsIgnoreCase("5")) {

				// a list to hold past grades
				ArrayList<String> lines = currentStudent.pastGrades();

				System.out.println("Your past grades:");

				// print each grade
				for (int i = 0; i < lines.size(); i++) {
					System.out.println(lines.get(i));
				}

			}
			else if (response.strip().equalsIgnoreCase("Q")) {
				// if response was quit, logout!
				System.out.println("Logging you out!\n");
				currentStudent = null;
				waitForInput=false;
			}
			else {
				System.out.println("Sorry, that was not a valid input. Please try again.\n");
			}

			// extra line for formatting
			System.out.println("");

		}

		return;

	}

	/***
	 * Prompts the professor to login, then prints the professor menu and waits for valid user input. 
	 * Once User selects an option, the appropriate method is called. 
	 * @param none
	 * @return none
	 */
	private void profMenu() {
		// prompt login and set current professor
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

			if (response.strip().equalsIgnoreCase("1")) { 
				// show the prof's courses
				System.out.println("\nYour courses:\n.........");

				// get courses as list
				ArrayList<Course> courseList = currentProf.viewCourses();

				// if no courses, print friendly message
				if (courseList.size()==0) {
					System.out.println("You do not have any courses.");
				}
				// otherwise, print each course in loop
				else {
					for (int i=0; i<courseList.size(); i++) {
						String courseName = courseList.get(i).getCourseName();
						String courseID = courseList.get(i).getCourseId().toUpperCase();
						System.out.println(courseID + ": " + courseName);
					}
				}				
			}
			else if (response.strip().equalsIgnoreCase("2")) { 
				// show the students for a given course

				// take input 
				System.out.println("Enter course ID: ");
				String courseID = scanner.nextLine().strip().toUpperCase();

				// printing...
				System.out.println("\nStudents in " + courseID + ":\n.........");
				ArrayList<Student> studentList = currentProf.viewStudentList(courseID);

				// if the course doesn't exist, the student list will not be initialized and is therefore null
				if (studentList==null) {
					System.out.println("Hmm... it doesn't look like you teach this course. Contact an admin for help.");
				}
				// if no students, print friendly message
				else if (studentList.size()==0) {
					System.out.println("There are no students in this course.");
				}
				// otherwise loop through and print each student
				else {
					for (int i=0; i<studentList.size(); i++) {
						String studentName = studentList.get(i).getName();
						System.out.println(studentName);
					}
				}
			}
			else if (response.strip().equalsIgnoreCase("Q")) {
				// if user asks to quit, leave this menu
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


	/***
	 * Prompts the admin to login, then prints the admin menu and waits for valid user input. 
	 * Once User selects an option, the appropriate method is called. 
	 * @param none
	 * @return none
	 */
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

			if (response.strip().equalsIgnoreCase("1")) { // view all courses
				for (Course course : currentAdmin.viewCourses()) {
					System.out.println(course);
				}
			}

			else if (response.strip().equalsIgnoreCase("2")) {
				// create a course

				// get course ID and name. loop for valid input
				boolean waitForCourseDetails = true;
				String courseId = null;
				String courseName = null;
				while (waitForCourseDetails) {

					// prompt for inputs
					System.out.println("Enter course ID: ");
					courseId = scanner.nextLine().strip().toUpperCase();

					System.out.println("Enter course name (case sensitive): ");
					courseName = scanner.nextLine().strip();

					// confirm course ID and course name are only letters and numbers and spaces
					if (!courseId.matches("^[a-zA-Z0-9 ]+$") || !courseName.matches("^[a-zA-Z0-9 ]+$")) {
						System.out.println("Invalid format: Course ID and Name must be letters, numbers and spaces only.\n");
					}
					// the course ID must not already exist in the system
					else if (intel.containsCourse(new Course(courseId, courseName, "", "", "00:00", "00:00", 0))) {
						System.out.println("The course " + courseId + " already exists. Please enter a different course ID.\n");
					}
					else {
						waitForCourseDetails=false;
					}
				}

				// get Professor. loop until valid input (or 'q' to cancel)
				String lecturer = "";
				boolean professorExists = false;
				boolean cancelled = false;

				while (!professorExists) {

					// collect professor name
					System.out.println("Enter professor name (or q to cancel): ");
					lecturer = scanner.nextLine().strip();

					// let the admin back out instead of being stuck if the professor does not exist
					if (lecturer.equalsIgnoreCase("q")) {
						cancelled = true;
						break;
					}

					// confirm professor exists
					for (Professor professor : currentAdmin.viewProfessors()) {
						if (professor.getName().equalsIgnoreCase(lecturer)) {
							lecturer = professor.getName();
							professorExists = true;
							break;
						}
					}

					if (!professorExists) {
						System.out.println("Professor does not exist. Please try again, or add the Professor before creating this course.");
					}
				}

				// admin cancelled: go back to the admin menu without creating the course
				if (cancelled) {
					System.out.println("Course creation cancelled.");
					continue;
				}

				// Meeting days
				String days = "";
				boolean validDays = false;

				// loop until valid days are given
				while (!validDays) {
					System.out.println("Enter meeting days (M/T/W/R/F): ");
					days = scanner.nextLine().strip().toUpperCase();

					// confirm any input was given
					validDays = days.length() > 0;

					// check: are all letters valid days? 
					for (int i = 0; i < days.length(); i++) {
						char day = days.charAt(i);

						// if it's not a valid day or it's a duplicate
						if ("MTWRF".indexOf(day) == -1 || days.indexOf(day) != i) {
							validDays = false;
							break;
						}
					}

					// if all chars are valid days, sort letters in day order
					// loop through letters. If letter exists in input, add to output
					String tempDays = ""; 
					String mtwrf = "MTWRF";
					for (int i = 0; i < mtwrf.length(); i++) {
						char weekday = mtwrf.charAt(i);

						// this weekday is in our days string, add to temp string
						if (days.indexOf(weekday) != -1) {
							tempDays = tempDays + weekday;
						}
					}
					// take our sorted temp string and replace the existing days input
					days = tempDays;

					// if invalid, reloop and print friendly message
					if (!validDays) {
						System.out.println("Invalid meeting days. Please try again.");
					}
				}

				String startTime = "";
				boolean validStartTime = false;

				// Start Time
				while (!validStartTime) {
					// take input
					System.out.println("Enter start time in 24h format (HH:mm): ");
					startTime = scanner.nextLine().strip();

					// validate format (length, :, that characters are valid for 24hr format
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
					System.out.println("Enter end time in 24h format (HH:mm): ");
					endTime = scanner.nextLine().strip();

					// validate format (length, :, that characters are valid for 24hr format
					if (endTime.length() == 5) {
						if (endTime.charAt(2) == ':' && endTime.charAt(0) >= '0' && endTime.charAt(0) <= '2' && endTime.charAt(1) >= '0' && endTime.charAt(1) <= '9' 
								&& endTime.charAt(3) >= '0' && endTime.charAt(3) <= '5' && endTime.charAt(4) >= '0' && endTime.charAt(4) <= '9') {

							if (endTime.charAt(0) != '2'
									|| endTime.charAt(1) <= '3') {
								validEndTime = true;
							}
						}
					}

					// if start and end times are valid, put it back together for comparing and saving
					if (validEndTime) {
						String[] startParts = startTime.split(":");
						String[] endParts = endTime.split(":");

						int startMinutes = Integer.parseInt(startParts[0]) * 60
								+ Integer.parseInt(startParts[1]);

						int endMinutes = Integer.parseInt(endParts[0]) * 60
								+ Integer.parseInt(endParts[1]);

						// double check that start is before end
						if (endMinutes <= startMinutes) {
							validEndTime = false;
							System.out.println("End time must be after start time.");
						}
					}

					if (!validEndTime) {
						System.out.println("Invalid end time. Please try again.");
					}
				}


				// take input for capacity, and confirm it's a valid input
				boolean validCapacity = false;

				while (!validCapacity) {
					System.out.println("Enter course capacity: ");
					String capacityInput = scanner.nextLine().strip();

					try {
						// try to cast to int. Invalid formats will fail
						int capacity = Integer.parseInt(capacityInput);

						// if capacity is 0 or negative, say so
						if (capacity <= 0) {
							System.out.println("Invalid capacity.");
						} else {
							// otherwise, we have all inputs! Try to create course
							validCapacity = true;

							Course newCourse = new Course(courseId, courseName, lecturer, days, startTime, endTime, capacity);

							// if adding the course succeeded/failed, notify the user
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
				// delete a course

				// accept user input
				System.out.println("Enter course ID: ");
				String courseId = scanner.nextLine().strip().toUpperCase();

				// if we can successfully find and delete the course, inform user
				if (currentAdmin.deleteCourse(courseId)) {
					System.out.println("Course deleted successfully.");
				} else {
					System.out.println("Unable to delete course.");
				}
			}

			else if (response.strip().equalsIgnoreCase("4")) {
				// creating a new professor
				String name = null;
				String id = null;
				String userName = null;
				String password = null;


				boolean waitForProfDetails = true;

				// prompt for prof name
				while (waitForProfDetails) {
					System.out.println("Enter professor name (case sensitive): ");
					name = scanner.nextLine().strip();

					// confirm letters/numbers/spaces only
					if (name.matches("^[a-zA-Z0-9 ]+$")) {
						waitForProfDetails = false;
					}
					else {
						System.out.println("Sorry, names must be letters, numbers, and spaces only.\n");
					}
				}

				// prompt for prof ID
				waitForProfDetails = true;
				while (waitForProfDetails) {
					System.out.println("Enter professor ID (case sensitive): ");
					id = scanner.nextLine().strip();

					// confirm letters/numbers/spaces only
					if (id.matches("^[a-zA-Z0-9 ]+$")) {
						waitForProfDetails = false;
					}
					else {
						System.out.println("Sorry, ids must be letters, numbers, and spaces only.\n");
					}
				}

				// prompt for prof username
				waitForProfDetails = true;
				while (waitForProfDetails) {
					System.out.println("Enter username (case sensitive): ");
					userName = scanner.nextLine().strip();

					// confirm letters/numbers/spaces only
					if (userName.matches("^[a-zA-Z0-9 ]+$")) {
						waitForProfDetails = false;
					}
					else {
						System.out.println("Sorry, usernames must be letters, numbers, and spaces only.\n");
					}
				}


				// prompt for prof password
				waitForProfDetails = true;
				while (waitForProfDetails) {
					System.out.println("Enter password (Case sensitive): ");
					password = scanner.nextLine().strip();

					// confirm a password was entered at all
					if (password.length()>0) {
						waitForProfDetails = false;
					}
					else {
						System.out.println("Sorry, passwords are required, and they can't just be spaces.");
					}
				}

				// create the prof object
				Professor newProfessor = new Professor(name, id, userName, password, intel);

				// try to add, report success
				if (currentAdmin.addProfessor(newProfessor)) {
					System.out.println("Professor added successfully.");
				} else {
					System.out.println("Unable to add professor.");
				}
			}

			else if (response.strip().equalsIgnoreCase("5")) {

				// delete a professor
				System.out.println("Enter professor ID (case sensitive): ");

				// take user input 
				String professorId = scanner.nextLine().strip();

				// if we can find and delete professor, report back success
				if (currentAdmin.deleteProfessor(professorId)) {
					System.out.println("Professor deleted successfully.");
				} else {
					System.out.println("Unable to delete professor.");
				}
			}

			else if (response.strip().equalsIgnoreCase("6")) {
				// add a new student
				String name = null;
				String id = null;
				String userName = null;
				String password = null;

				boolean waitForStudentDetails = true;

				// prompt for student name
				while (waitForStudentDetails) {
					System.out.println("Enter student name (case sensitive): ");
					name = scanner.nextLine().strip();

					// confirm letters/numbers/spaces only
					if (name.matches("^[a-zA-Z0-9 ]+$")) {
						waitForStudentDetails = false;
					}
					else {
						System.out.println("Sorry, names must be letters, numbers, and spaces only.\n");
					}
				}

				// prompt for student ID
				waitForStudentDetails = true;
				while (waitForStudentDetails) {
					System.out.println("Enter student ID (case sensitive): ");
					id = scanner.nextLine().strip();

					// confirm letters/numbers/spaces only
					if (id.matches("^[a-zA-Z0-9 ]+$")) {
						waitForStudentDetails = false;
					}
					else {
						System.out.println("Sorry, IDs must be letters, numbers, and spaces only.\n");
					}
				}

				// prompt for student username
				waitForStudentDetails = true;
				while (waitForStudentDetails) {
					System.out.println("Enter username (case sensitive): ");
					userName = scanner.nextLine().strip();

					// confirm letters/numbers/spaces only
					if (userName.matches("^[a-zA-Z0-9 ]+$")) {
						waitForStudentDetails = false;
					}
					else {
						System.out.println("Sorry, usernames must be letters, numbers, and spaces only.\n");
					}
				}

				// prompt for student password
				waitForStudentDetails = true;
				while (waitForStudentDetails) {
					System.out.println("Enter password (case sensitive): ");
					password = scanner.nextLine().strip();

					// confirm a password was entered at all
					if (password.length()>0) {
						waitForStudentDetails = false;
					}
					else {
						System.out.println("Sorry, passwords are required, and they can't just be spaces.");
					}
				}

				// create student!
				Student newStudent = new Student(name, id, userName, password, intel);

				// if student created, report success
				if (currentAdmin.addStudent(newStudent)) {
					System.out.println("Student added successfully.");
				} else {
					System.out.println("Unable to add student.");
				}
			}

			else if (response.strip().equalsIgnoreCase("7")) {
				// delete student
				// take user input
				System.out.println("Enter student ID: ");
				String studentId = scanner.nextLine().strip();

				// if we can find and delete student, report success.
				if (currentAdmin.deleteStudent(studentId)) {
					System.out.println("Student deleted successfully.");
				} else {
					System.out.println("Unable to delete student.");
				}
			}
			// if user enters "q" from admin menu, logout	
			else if (response.strip().equalsIgnoreCase("Q")) {
				System.out.println("Logging you out!\n");
				currentAdmin = null;
				waitForInput=false;
			}
			// reprompt for valid input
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
