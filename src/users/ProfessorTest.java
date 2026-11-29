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
 * Tests the professor class
 * 
 * Resources used outside course materials: I used Claude for conceptual help around determining
 * what would be shared and what could remain in the child classes. It helped me find relevant
 * examples from class and other sources for methods. ChatGPT helped me get GitHub set up.
 */

class ProfessorTest {


	/**
	 * The Intelligence object that each test uses
	 */
	Intelligence testIntel;

	/**
	 * The first test professor
	 */
	Professor professor1;


	/**
	 * The second test professor
	 */
	Professor professor2;

	/**
	 * The first test student
	 */
	Student student1;

	/**
	 * Generates the content used for testing
	 * @throws Exception
	 */
	@BeforeEach
	void setUp() throws Exception {

		this.testIntel = new Intelligence();

		this.testIntel.addCourse(new Course("CIT590",
						"Programming Languages and Techniques", "Brandon L Krakowsky",
						"MW", "16:30", "18:00", 110));

		this.testIntel.addCourse(new Course("CIT591",
						"Introduction to Software Development", "Arvind Bhusnurmath",
						"MW", "12:00", "13:30", 120));

		this.professor1 = new Professor("Brandon L Krakowsky", "01", "bKrakowsky",
						"smart1", testIntel);

		this.professor2 = new Professor("Arvind Bhusnurmath", "11", "aBhusnurmath",
						"smart2", testIntel);

		this.student1 = new Student("Taylor Stallings", "123", "tstall",
						"password@@", testIntel);

		this.student1.addCourseToSchedule("CIT591");
	}

	/**
	 * Tests to ensure viewCourses method works
	 */
	@org.junit.jupiter.api.Test
	void testViewCourses() {

		//testing to make sure professor1 has 1 class after setup
		assertEquals(1, this.professor1.viewCourses().size());

		//testing to make sure professor2 has CIT591 as his first course
		assertEquals("CIT591", this.professor2.viewCourses().get(0).getCourseId());

		//testing to make sure professor2 has 1 class after setup
		assertEquals(1, this.professor2.viewCourses().size());

		//testing to make sure professor1 has CIT590 as his first course
		assertEquals("CIT590", this.professor1.viewCourses().get(0).getCourseId());
	}

	/**
	 * Tests to ensure viewStudentList method works
	 */
	@org.junit.jupiter.api.Test
	void testViewStudentList() {

		//testing to ensure professor2 has one student in his class "CIT591" at setup
		assertEquals(1, this.professor2.viewStudentList("CIT591").size());

		//testing to make sure professor2 has a student named "Taylor Stallings" in his
		//"CIT591" class
		assertEquals("Taylor Stallings",
						this.professor2.viewStudentList("CIT591").get(0).getName());

		//testing to ensure professor2 has zero students in his class "CIT591" once student1
		//has dropped the course
		this.student1.dropCourse("CIT591");
		assertEquals(0, this.professor2.viewStudentList("CIT591").size());
	}
}