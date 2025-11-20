package testingTutorial;

public class Lecturer {
	private int id;
	private String firstName;
	private String name;

	public Lecturer(int id, String firstName, String name) {
		this.id = id;
		this.firstName = firstName;
		this.name = name;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Lecturer lecturer = (Lecturer) o;
		// equals 仅判断 id 和 firstName
		return id == lecturer.id && firstName.equals(lecturer.firstName);
	}

	@Override
	public int hashCode() {
		// hashCode 包含 name（与 equals 逻辑不一致，打破契约）
		int result = id;
		result = 31 * result + firstName.hashCode();
		result = 31 * result + name.hashCode(); // 新增 name 参与计算
		return result;
	}
}