package testingTutorial;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class TestMaps {

    @Test
    void testIdentityHashMapBehavior() {
        // 构造两个 equals 为 true 但引用不同的 Lecturer
        Lecturer key1 = new Lecturer(101, "Alice", "Smith");
        Lecturer key2 = new Lecturer(101, "Alice", "Johnson");

        Map<Lecturer, String> identityMap = new IdentityHashMap<>();
        identityMap.put(key1, "Data Structure Lecturer");

        // IdentityHashMap 基于引用相等，key2 无法获取值（预期失败）
        String value = identityMap.get(key2);
        assertNull(value, "IdentityHashMap 基于引用相等，key2 应无法获取值（此测试应失败）");
    }

    @Test
    void testHashMapBehavior() {
        // 构造两个 equals 为 true 但引用不同的 Lecturer
        Lecturer key1 = new Lecturer(101, "Alice", "Smith");
        Lecturer key2 = new Lecturer(101, "Alice", "Johnson");

        Map<Lecturer, String> hashMap = new HashMap<>();
        hashMap.put(key1, "Data Structure Lecturer");

        // HashMap 基于 equals 判断，key2 可获取值（预期通过）
        String value = hashMap.get(key2);
        assertEquals("Data Structure Lecturer", value, "HashMap 基于 equals 可通过 key2 获取值");
    }
}