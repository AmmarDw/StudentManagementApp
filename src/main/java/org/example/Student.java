package org.example;

import lombok.Getter;
import lombok.Setter;

/**
 * Student entity class.
 * - Uses Lombok to generate getters/setters (except for studentId which is final).
 * - Automatically assigns a unique studentId using a static counter.
 * - grade is restricted to values from GradesEnum.
 */
@Getter
@Setter
public class Student {

    /**
     * Global counter used to generate unique IDs.
     * It is static so that deleted students do not affect the next ID value.
     */
    private static int NEXT_ID = 1;

    /**
     * Unique identifier for the student.
     * It is assigned automatically and never changed.
     */
    private final int studentId;

    /**
     * Student name; validated to not contain numbers when created.
     */
    private String name;

    /**
     * Student grade; must be one of the values in GradesEnum.
     */
    private GradesEnum grade;

    /**
     * Constructs a new Student with an auto-generated ID.
     * @param name  validated student name.
     * @param grade chosen grade from GradesEnum.
     */
    public Student(String name, GradesEnum grade) {
        this.studentId = NEXT_ID++;
        this.name = name;
        this.grade = grade;
    }

    /**
     * Full string representation used when printing the student.
     * NOTE: ID appears at the beginning as requested.
     */
    @Override
    public String toString() {
        return "Id: " + studentId +
                " | Name: " + name +
                " | Grade: " + grade.getLabel();
    }
}

