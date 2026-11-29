package users;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import files.Intelligence;

/**
 * @author Hammans Stallings
 * @author Emma Johnson
 * @author Yongling Wu
 *
 * tests the user class
 * 
 * Resources used outside course materials: I used Claude for conceptual help around determining
 * what would be shared and what could remain in the child classes. It helped me find relevant
 * examples from class and other sources for methods. ChatGPT helped me get GitHub set up.
 */

class UserTest {

	/**
	 * A Student class variable named testStudent
	 */
	Student testStudent;

	/**
	 * A Professor class variable named testProfessor
	 */
	Professor testProfessor;

	/**
	 * An Admin class variable named testAdmin
	 */
	Admin testAdmin;

	/**
	 * Creates test student, professor, and admin to enable other tests
	 *
	 * @throws Exception
	 */
	@BeforeEach
	void setUp() throws Exception {

		//creates a new Intelligence object named testIntel
		Intelligence testIntel = new Intelligence();

		//setup variables and their content
		testStudent = new Student("Hammans Stallings", "101", "HStallings",
						"456123", testIntel);
		testProfessor = new Professor("Emma Johnson", "102", "EJohnson",
						"DEFABC", testIntel);
		testAdmin = new Admin("Yongling Wu", "103", "YWu",
						"OPQLMN", testIntel);
	}

	/**
	 * Tests to ensure the userType method works correctly
	 */
	@org.junit.jupiter.api.Test
	void testUserType() {

		//tests to ensure testStudent, testProfessor, and testAdmin are
		//associated with correct userTypes
		assertEquals("student", testStudent.userType());
		assertEquals("professor", testProfessor.userType());
		assertEquals("admin", testAdmin.userType());

	}

	/**
	 * Tests to ensure idsMatch is working correctly based on expected inputs
	 */
	@org.junit.jupiter.api.Test
	void testIDsMatch() {

		//tests to evaluate input type and functionality across user types
		assertTrue(this.testStudent.idsMatch("101"));
		assertFalse(this.testStudent.idsMatch("one hundred and one"));
		assertTrue(this.testProfessor.idsMatch("102"));
		assertTrue(this.testAdmin.idsMatch("103"));
	}

	/**
	 * Tests to ensure passwordsMatch is working correctly based on expected inputs
	 */
	@org.junit.jupiter.api.Test
	void testPasswordsMatch() {

		//tests to ensure passwordsMatch functionality working for numeric String input
		assertTrue(this.testStudent.passwordsMatch("456123"));

		//tests to ensure passwordsMatch functionality does not work for text numeric String input
		assertFalse(this.testStudent.passwordsMatch("four five six " +
						"one two three"));

		//tests to ensure passwordsMatch functionality working for alphabetic String input
		//also tests to ensure functionality extends to work for Professors
		assertTrue(this.testProfessor.passwordsMatch("DEFABC"));

		//tests to ensure functionality extends to work for Admins
		assertTrue(this.testAdmin.passwordsMatch("OPQLMN"));
	}

	/**
	 * Test to ensure equals functionality properly evaluates both name and ID to confirm matches
	 */
	@org.junit.jupiter.api.Test
	void testEquals() {

		//creates a new Intelligence object named testIntel
		Intelligence testIntel = new Intelligence();

		//creates a Student with the same name and ID as testStudent
		Student twin = new Student("Hammans Stallings", "101", "HStallings",
						"456123", testIntel);

		//evaluates whether the testStudent and twin are the same
		//they should be the same because they have the same name and ID
		assertTrue(this.testStudent.equals(twin));

		//creates a Student with the same name but a different ID as testStudent
		Student notTwin = new Student("Hammans Stallings", "102", "HStallings",
						"456123", testIntel);

		//evaluates whether the testStudent and notTwin are the same
		//they should not be the same because notTwin has a different ID
		assertFalse(this.testStudent.equals(notTwin));

		//evaluates whether the testStudent and testProfessor are the same person
		//they should not be the same because they have different names and IDs
		assertFalse(this.testStudent.equals(testProfessor));

		//creates a Student with the different name but same ID as testStudent
		Student notTwin2 = new Student("James Stallings", "101", "HStallings",
						"456123", testIntel);

		//evaluates whether the testStudent and notTwin2 are the same
		//they should not be the same because notTwin2 has a different name
		assertFalse(this.testStudent.equals(notTwin2));

	}
}