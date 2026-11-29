package users;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import courses.*;
import files.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * @author Hammans Stallings
 * @author Emma Johnson
 * @author Yongling Wu
 *
 * Tests the student class
 *
 * Resources used outside course materials: I used Claude for conceptual help around determining
 * what would be shared and what could remain in the child classes. It helped me find relevant
 * examples from class and other sources for methods. ChatGPT helped me get GitHub set up.
 */

class StudentTest {

	/**
	 * The Intelligence object that each test uses
	 */
	Intelligence testIntel;


	/**
	 * The first test student
	 */
	Student student1;

	/**
	 * The second test student
	 */
	Student student2;

	/**
	 * Generates the content used for testing
	 *
	 * @throws Exception
	 */
	@BeforeEach
	void setUp() throws Exception {

		//makes a new Intelligence object and stores it in the variable testIntel
		this.testIntel = new Intelligence();

		this.testIntel.addCourse(new Course("CIT590",
						"Programming Languages and Techniques", "Brandon L Krakowsky",
						"MW", "16:30", "18:00", 110));

		this.testIntel.addCourse(new Course("CIT591",
						"Introduction to Software Development", "Arvind Bhusnurmath",
						"MW", "16:30", "18:00", 110));

		this.testIntel.addCourse(new Course("CIS192",
						"Mathematical Foundations of Computer Science", "Clayton Greenberg",
						"TR", "10:00", "12:00", 1));

		this.student1 = new Student("Hammans Stallings", "101", "HStallings",
						"456123", testIntel);

		this.student2 = new Student("Emma Johnson", "102", "EJohnson",
						"DEFABC", testIntel);

		this.student2.addCourseToSchedule("CIS192");
	}

	/**
	 * Tests to ensure getAllCourses works correctly
	 */
	@org.junit.jupiter.api.Test
	void testGetAllCourses() {

		//checks how many courses there are. setup() includes 3
		assertEquals(3, this.student1.getAllCourses().size());

		//checks which course was added first
		//get(0) shows the class in place 1
		assertEquals("CIT590", this.student1.getAllCourses().get(0).getCourseId());

		//checks which course was added third
		//get(2) shows the class in place 3
		assertEquals("CIS192", this.student1.getAllCourses().get(2).getCourseId());
	}

	/**
	 * Tests to ensure addCourseToSchedule works correctly
	 */
	@org.junit.jupiter.api.Test
	void testAddCourseToSchedule() {

		//tests adding a course that should fit
		assertEquals("Course added successfully", this.student1
						.addCourseToSchedule("CIT590"));

		//testing that signing up for one class leads to one class being in a student's schedule
		assertEquals(1, this.student1.getEnrolledCourses().size());

		//tests adding a course that is already full
		assertEquals("CIS192 is full.", this.student1
						.addCourseToSchedule("CIS192"));

		//tests adding a course that is already in a student's list
		assertEquals("The course you selected is already in your list",
						this.student1.addCourseToSchedule("CIT590"));

		//tests adding a course that is not in the school registry system
		assertEquals("No class with ID CIS199 found in the course registry.",
						this.student1.addCourseToSchedule("CIS199"));

		//tests adding a course that has a time conflict with an existing course
		//in the student's schedule
		assertEquals("The course you selected has time conflict with CIT590 Programming " +
										"Languages and Techniques.",
						this.student1.addCourseToSchedule("CIT591"));

		//testing that the previous "no" checks did not add any classes to the student's schedule
		assertEquals(1, this.student1.getEnrolledCourses().size());
	}

	/**
	 * Tests to ensure dropCourse is working correctly
	 */
	@org.junit.jupiter.api.Test
	void testDropCourse() {

		//testing that student already has a class on his/her schedule
		assertEquals(1, this.student2.getEnrolledCourses().size());

		//test case where student drops class that is not in schedule
		assertEquals("The course isn't in your schedule.",
						this.student2.dropCourse("CIT591"));

		//testing that dropping a class that is not on a student's schedule
		//does not change count of classes on schedule
		assertEquals(1, this.student2.getEnrolledCourses().size());

		//test case where student successfully drops a class
		assertEquals("Course dropped successfully",
						this.student2.dropCourse("CIS192"));

		//testing that dropping a class reduces schedule by 1
		assertEquals(0, this.student2.getEnrolledCourses().size());

		//testing that dropping a class reduces the number of students in the class by one
		//CIS192 was added third so we use get(2)
		assertEquals(0, this.testIntel.getCourses().get(2).
						getEnrolledStudents().size());
	}

	/**
	 * Tests to ensure getEnrolledCourses is working correctly
	 */
	@org.junit.jupiter.api.Test
	void testGetEnrolledCourses() {

		//checks the list of enrolled courses for student1
		//this should be 0 because this student has not had any added
		assertEquals(0, this.student1.getEnrolledCourses().size());

		//checks the list of enrolled courses for student2
		//this should be 1 because this student was set up with one already
		assertEquals(1, this.student2.getEnrolledCourses().size());

		//this tests whether we can add a course and have it show up properly to be retrieved by
		//getEnrolledCourses. get(0) gives us the first course of the student's enrolled classes
		this.student1.addCourseToSchedule("CIT590");
		assertEquals("CIT590", this.student1.getEnrolledCourses().get(0).getCourseId());
	}

	/**
	 * Tests to ensure pastGrades is working correctly
	 */
	@org.junit.jupiter.api.Test
	void testPastGrades() {

		//checks that student1 does not yet have any past grades
		assertEquals(0, this.student1.getPastClasses().size());

		//adds one past course and grade
		this.student1.addPastCourses("CIT590", "A");

		//checks that student1 now has a past grade
		assertEquals(1, this.student1.getPastClasses().size());

		//Checks the text of the line letter for letter for the added class
		assertEquals("Grade of CIT590 Programming Languages and Techniques: A",
						this.student1.pastGrades().get(0));
	}

	/**
	 * Tests to ensure addPastCourses is working
	 */
	@org.junit.jupiter.api.Test
	void testAddPastCourses() {

		//checks that student1 has not taken CIT590 yet
		assertFalse(this.student1.getPastClasses().containsKey("CIT590"));

		//calls the method addPastCourses to add CIT590 and an A for student1
		this.student1.addPastCourses("CIT590", "A");

		//tests to ensure student1 now shows they have taken CIT590
		assertTrue(this.student1.getPastClasses().containsKey("CIT590"));

		//tests to ensure student1's grade in CIT590 is an A
		assertEquals("A", this.student1.getPastClasses().get("CIT590"));

	}
}