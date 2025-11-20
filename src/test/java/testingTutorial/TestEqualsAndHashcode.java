package testingTutorial;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestEqualsAndHashcode {

    @Test
    void testLecturerContractBroken() {
        Lecturer lect1 = new Lecturer(101, "Alice", "Smith");
        Lecturer lect2 = new Lecturer(101, "Alice", "Johnson");

        assertTrue(lect1.equals(lect2), "Lecturer 对象应相等（equals 仅判断 id 和 firstName）");
        // 因 hashCode 包含 name，此处预期失败（打破契约）
        assertEquals(lect1.hashCode(), lect2.hashCode(), "相等的 Lecturer 应具有相同 hashCode（此测试应失败）");
    }

    @Test
    void testStudentContractComplied() {
        Student stu1 = new Student(202, "Bob", "Williams");
        Student stu2 = new Student(202, "Bob", "Williams");

        assertTrue(stu1.equals(stu2), "Student 对象应相等");
        assertEquals(stu1.hashCode(), stu2.hashCode(), "相等的 Student 应具有相同 hashCode");
    }
}