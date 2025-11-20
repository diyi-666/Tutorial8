package testingTutorial;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class TestUnmodfiableLists {

    @Test
    void testAddThrowsException() {
        List<String> originalList = new ArrayList<>();
        originalList.add("JUnit5");
        originalList.add("Testing");

        List<String> unmodList = Collections.unmodifiableList(originalList);

        assertThrows(UnsupportedOperationException.class,
                () -> unmodList.add("Failed"),
                "不可修改列表调用 add() 应抛出异常"
        );
    }

    @Test
    void testIsIterable() {
        List<Integer> originalList = new ArrayList<>();
        originalList.add(10);
        originalList.add(20);

        List<Integer> unmodList = Collections.unmodifiableList(originalList);

        assertTrue(unmodList instanceof Iterable, "不可修改列表应实现 Iterable 接口");

        int count = 0;
        for (int num : unmodList) {
            count++;
        }
        assertEquals(2, count, "迭代后应获取到所有原始元素");
    }
}