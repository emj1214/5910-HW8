package files;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import users.*;
import courses.*;

/**
 * Tests the intelligence class
 * 
 * @author: Hammans Stallings
 * @author: Emma Johnson
 * @author: Yongling Wu
 */
class IntelligenceTests {

	private Intelligence intel;
	
	
	@BeforeEach
	void setup() throws Exception {
	
	    // Initialize objects before each test
	    intel = new Intelligence();
	
	}
	
	/***
	 * Tests that students are added, removed, and retrieved correctly.
	 */
	@Test
	void testStudentData() {
		
		// some fake students:
		Student student1 = new Student("name_1", "1", "username_1", "password", intel);
		Student student2 = new Student("name_2", "2", "username_2", "password", intel);
		Student student3 = new Student("name_3", "3", "username_3", "password", intel);
		
		// getStudents size should be zero for empty intel
		assertEquals(0, intel.getStudents().size());
		
		// add student
		intel.addStudent(student1);
		
		// size should be one
		assertEquals(1, intel.getStudents().size());
		
		// add student 
		intel.addStudent(student2);
		
		// size should be two
		assertEquals(2, intel.getStudents().size());
		
		// add student 
		intel.addStudent(student3);
		
		// size should be three
		assertEquals(3, intel.getStudents().size());
		
		// remove student 
		intel.removeStudent(student3);
		
		// size should be two
		assertEquals(2, intel.getStudents().size());
		
		// confirm we removed the right student
		assertTrue(intel.getStudents().contains(student1));
		assertTrue(intel.getStudents().contains(student2));
		assertFalse(intel.getStudents().contains(student3));
		
		
		// remove student 
		intel.removeStudent(student2);
		
		// size should be one
		assertEquals(1, intel.getStudents().size());
		
		// confirm we removed the right student
		assertTrue(intel.getStudents().contains(student1));
		assertFalse(intel.getStudents().contains(student2));
		
	}
	
	@Test
	void testGetProfessors() {
		
		// some fake profs:
		Professor prof1 = new Professor("name_1", "1", "username_1", "password", intel);
		Professor prof2 = new Professor("name_2", "2", "username_2", "password", intel);
		Professor prof3 = new Professor("name_3", "3", "username_3", "password", intel);
		
		// getProfessors size should be zero for empty intel
		assertEquals(0, intel.getProfessors().size());
		
		// add prof
		intel.addProfessor(prof1);
		
		// size should be one
		assertEquals(1, intel.getProfessors().size());
		
		// add prof 
		intel.addProfessor(prof2);
		
		// size should be two
		assertEquals(2, intel.getProfessors().size());
		
		// add prof 
		intel.addProfessor(prof3);
		
		// size should be three
		assertEquals(3, intel.getProfessors().size());
		
		// remove prof 
		intel.removeProfessor(prof3);
		
		// size should be two
		assertEquals(2, intel.getProfessors().size());
		
		// confirm we removed the right prof
		assertTrue(intel.getProfessors().contains(prof1));
		assertTrue(intel.getProfessors().contains(prof2));
		assertFalse(intel.getProfessors().contains(prof3));
		
		// remove prof 
		intel.removeProfessor(prof2);
		
		// size should be one
		assertEquals(1, intel.getProfessors().size());
		
		// confirm we removed the right prof
		assertTrue(intel.getProfessors().contains(prof1));
		assertFalse(intel.getProfessors().contains(prof2));
		
	}
	
	@Test
	void testGetAdmins() {
		
		// some fake admins:
		Admin admin1 = new Admin("name_1", "1", "username_1", "password", intel);
		Admin admin2 = new Admin("name_2", "2", "username_2", "password", intel);
		Admin admin3 = new Admin("name_3", "3", "username_3", "password", intel);
		
		// getAdmins size should be zero for empty intel
		assertEquals(0, intel.getAdmins().size());
		
		// add admin
		intel.addAdmin(admin1);
		
		// size should be one
		assertEquals(1, intel.getAdmins().size());
		
		// add admin 
		intel.addAdmin(admin2);
		
		// size should be two
		assertEquals(2, intel.getAdmins().size());
		
		// add admin 
		intel.addAdmin(admin3);
		
		// size should be three
		assertEquals(3, intel.getAdmins().size());
		
		// remove admin 
		intel.removeAdmin(admin3);
		
		// size should be two
		assertEquals(2, intel.getAdmins().size());
		
		// confirm we removed the right admin
		assertTrue(intel.getAdmins().contains(admin1));
		assertTrue(intel.getAdmins().contains(admin2));
		assertFalse(intel.getAdmins().contains(admin3));
		
		// remove admin 
		intel.removeAdmin(admin2);
		
		// size should be one
		assertEquals(1, intel.getAdmins().size());
		
		// confirm we removed the right admin
		assertTrue(intel.getAdmins().contains(admin1));
		assertFalse(intel.getAdmins().contains(admin2));
		
	}
	
	@Test
	void testGetCourses() {
		
		// some fake courses:
		Course course1 = new Course("id_1", "name_1", "lecturer_1", "days_1", "04:30", "06:30", 0);
		Course course2 = new Course("id_2", "name_2", "lecturer_2", "days_2", "04:30", "06:30", 0);
		Course course3 = new Course("id_3", "name_3", "lecturer_3", "days_3", "04:30", "06:30", 0);
		
		// getCourses size should be zero for empty intel
		assertEquals(0, intel.getCourses().size());
		
		// add course
		intel.addCourse(course1);
		
		// size should be one
		assertEquals(1, intel.getCourses().size());
		
		// add course 
		intel.addCourse(course2);
		
		// size should be two
		assertEquals(2, intel.getCourses().size());
		
		// remove course 
		intel.removeCourse(course2);
		
		// size should be one
		assertEquals(1, intel.getCourses().size());
		
	}
	
	// DUPLICATE TESTS (make sure we aren't silently preventing dupes
	
	/***
	 * Confirm we aren't silently preventing duplicate students
	 */
	@Test
	void testDuplicateStudents() {
	    Student student = new Student("name", "id", "username", "password", intel);

	    // add the same twice	
	    intel.addStudent(student);
	    intel.addStudent(student);

	    assertEquals(2, intel.getStudents().size());
	}
	
	/***
	 * Confirm we aren't silently preventing duplicate students
	 */
	@Test
	void testDuplicateProfs() {
	    Professor prof = new Professor("name", "id", "username", "password", intel);

	    // add the same twice
	    intel.addProfessor(prof);
	    intel.addProfessor(prof);

	    assertEquals(2, intel.getProfessors().size());
	}
	
	/***
	 * Confirm we aren't silently preventing duplicate students
	 */
	@Test
	void testDuplicateAdmins() {
	    Admin admin = new Admin("name", "id", "username", "password", intel);

	    // add the same twice
	    intel.addAdmin(admin);
	    intel.addAdmin(admin);

	    assertEquals(2, intel.getAdmins().size());
	}
	
	/***
	 * Confirm we aren't silently preventing duplicate students
	 */
	@Test
	void testDuplicateCourses() {
	    Course course = new Course("id", "name", "lecturer", "days", "00:00", "00:00", 0);

	    // add the same twice	
	    intel.addCourse(course);
	    intel.addCourse(course);

	    assertEquals(2, intel.getCourses().size());
	}
	
	// CONTAINS TESTS
	
	@Test
	void testContainsStudent() {
		
		// some fake students: 
	    Student student1 = new Student("name_1", "1", "username_1", "password", intel);
	    Student student2 = new Student("name_2", "2", "username_2", "password", intel);
	    Student student3 = new Student("name_3", "3", "username_3", "password", intel);

	    // none should exist initially
	    assertFalse(intel.containsStudent(student1));
	    assertFalse(intel.containsStudent(student2));
	    assertFalse(intel.containsStudent(student3));

	    // add all three
	    intel.addStudent(student1);
	    intel.addStudent(student2);
	    intel.addStudent(student3);

	    // all should now exist
	    assertTrue(intel.containsStudent(student1));
	    assertTrue(intel.containsStudent(student2));
	    assertTrue(intel.containsStudent(student3));

	    // remove student 2
	    intel.removeStudent(student2);

	    // only student 2 should be missing
	    assertTrue(intel.containsStudent(student1));
	    assertFalse(intel.containsStudent(student2));
	    assertTrue(intel.containsStudent(student3));

	    // remove remaining students
	    intel.removeStudent(student1);
	    intel.removeStudent(student3);

	    // none should exist
	    assertFalse(intel.containsStudent(student1));
	    assertFalse(intel.containsStudent(student2));
	    assertFalse(intel.containsStudent(student3));
	
	}
	
	@Test
	void testContainsProfessor() {
		
		// some fake profs:
	    Professor prof1 = new Professor("name_1", "1", "username_1", "password", intel);
	    Professor prof2 = new Professor("name_2", "2", "username_2", "password", intel);
	    Professor prof3 = new Professor("name_3", "3", "username_3", "password", intel);

	    // none should exist initially
	    assertFalse(intel.containsProfessor(prof1));
	    assertFalse(intel.containsProfessor(prof2));
	    assertFalse(intel.containsProfessor(prof3));

	    // add all three
	    intel.addProfessor(prof1);
	    intel.addProfessor(prof2);
	    intel.addProfessor(prof3);

	    // all should now exist
	    assertTrue(intel.containsProfessor(prof1));
	    assertTrue(intel.containsProfessor(prof2));
	    assertTrue(intel.containsProfessor(prof3));

	    // remove professor 2
	    intel.removeProfessor(prof2);

	    // only professor 2 should be missing
	    assertTrue(intel.containsProfessor(prof1));
	    assertFalse(intel.containsProfessor(prof2));
	    assertTrue(intel.containsProfessor(prof3));

	    // remove remaining professors
	    intel.removeProfessor(prof1);
	    intel.removeProfessor(prof3);

	    // none should exist
	    assertFalse(intel.containsProfessor(prof1));
	    assertFalse(intel.containsProfessor(prof2));
	    assertFalse(intel.containsProfessor(prof3));
	    
	}
	
	@Test
	void testContainsAdmin() {
		
		// some fake admins:
	    Admin admin1 = new Admin("name_1", "1", "username_1", "password", intel);
	    Admin admin2 = new Admin("name_2", "2", "username_2", "password", intel);
	    Admin admin3 = new Admin("name_3", "3", "username_3", "password", intel);

	    // None should exist initially
	    assertFalse(intel.containsAdmin(admin1));
	    assertFalse(intel.containsAdmin(admin2));
	    assertFalse(intel.containsAdmin(admin3));

	    // add all three
	    intel.addAdmin(admin1);
	    intel.addAdmin(admin2);
	    intel.addAdmin(admin3);

	    // all should now exist
	    assertTrue(intel.containsAdmin(admin1));
	    assertTrue(intel.containsAdmin(admin2));
	    assertTrue(intel.containsAdmin(admin3));

	    // remove admin 2
	    intel.removeAdmin(admin2);

	    // only admin 2 should be missing
	    assertTrue(intel.containsAdmin(admin1));
	    assertFalse(intel.containsAdmin(admin2));
	    assertTrue(intel.containsAdmin(admin3));

	    // remove remaining admins
	    intel.removeAdmin(admin1);
	    intel.removeAdmin(admin3);

	    // none should exist
	    assertFalse(intel.containsAdmin(admin1));
	    assertFalse(intel.containsAdmin(admin2));
	    assertFalse(intel.containsAdmin(admin3));
	    
	}
	
	@Test
	void testContainsCourse() {
		
		// some fake courses
	    Course course1 = new Course("id_1", "name_1", "lecturer_1", "days_1", "04:30", "06:30", 0);
	    Course course2 = new Course("id_2", "name_2", "lecturer_2", "days_2", "04:30", "06:30", 0);
	    Course course3 = new Course("id_3", "name_3", "lecturer_3", "days_3", "04:30", "06:30", 0);

	    // none should exist initially
	    assertFalse(intel.containsCourse(course1));
	    assertFalse(intel.containsCourse(course2));
	    assertFalse(intel.containsCourse(course3));

	    // add all three
	    intel.addCourse(course1);
	    intel.addCourse(course2);
	    intel.addCourse(course3);

	    // all should now exist
	    assertTrue(intel.containsCourse(course1));
	    assertTrue(intel.containsCourse(course2));
	    assertTrue(intel.containsCourse(course3));

	    // remove course 2
	    intel.removeCourse(course2);

	    // only course 2 should be missing
	    assertTrue(intel.containsCourse(course1));
	    assertFalse(intel.containsCourse(course2));
	    assertTrue(intel.containsCourse(course3));

	    // remove remaining courses
	    intel.removeCourse(course1);
	    intel.removeCourse(course3);

	    // none should exist
	    assertFalse(intel.containsCourse(course1));
	    assertFalse(intel.containsCourse(course2));
	    assertFalse(intel.containsCourse(course3));
	    
	}
	
}
