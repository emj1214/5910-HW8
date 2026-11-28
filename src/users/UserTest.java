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
 * Resources used outside course materials: I used Claude for conceptual help around determining
 * what would be shared and what could remain in the child classes. It helped me find relevant
 * examples from class and other sources for methods. ChatGPT helped me get GitHub set up.
 */

class UserTest {

	Student testStudent;

	Professor testProfessor;

	Admin testAdmin;

	@BeforeEach
	void setUp() throws Exception {

		//creates a new Intelligence object named testIntel
		Intelligence testIntel = new Intelligence();

		testStudent = new Student("Hammans Stallings", "101", "HStallings",
						"456123", testIntel);
		testProfessor = new Professor("Emma Johnson", "102", "EJohnson",
						"DEFABC", testIntel);
		testAdmin = new Admin("Yongling Wu", "103", "YWu",
						"OPQLMN", testIntel);
	}

	@org.junit.jupiter.api.Test
	void testUserType() {

		assertEquals("student", testStudent.userType());
		assertEquals("professor", testProfessor.userType());
		assertEquals("admin", testAdmin.userType());

	}

	@org.junit.jupiter.api.Test
	void testIDsMatch() {

		assertTrue(this.testStudent.idsMatch("101"));
		assertFalse(this.testStudent.idsMatch("one hundred and one"));
		assertTrue(this.testProfessor.idsMatch("102"));
		assertTrue(this.testAdmin.idsMatch("103"));
	}

	@org.junit.jupiter.api.Test
	void testPasswordsMatch() {

		assertTrue(this.testStudent.passwordsMatch("456123"));

		assertFalse(this.testStudent.passwordsMatch("four five six " +
						"one two three"));

		assertTrue(this.testProfessor.passwordsMatch("DEFABC"));

		assertTrue(this.testAdmin.passwordsMatch("OPQLMN"));
	}

	@org.junit.jupiter.api.Test
	void testToString() {

		assertEquals("Hammans Stallings (id: 101)", this.testStudent.toString());
		assertEquals("Emma Johnson (id: 102)", this.testProfessor.toString());
		assertEquals("Yongling Wu (id: 103)", this.testAdmin.toString());
	}

	@org.junit.jupiter.api.Test
	void testEquals() {

		//creates a new Intelligence object named testIntel
		Intelligence testIntel = new Intelligence();

		//creates a Student with the same name and ID as testStudent
		Student twin = new Student("Hammans Stallings", "101", "HStallings",
						"456123", testIntel);

		//evaluates whether the testStudent and twin are the same
		//they should be the same because they have the smae name and ID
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