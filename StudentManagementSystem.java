import java.util.ArrayList;
import java.util.Scanner;

class Student {
	private int id;
	private String name;
	private String grade;

	public Student(int id, String name, String grade) {
		this.id = id;
		this.name = name;
		this.grade = grade;
	}

	public int getId() {
		return id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	@Override
	public String toString() {
		return "ID: " + id + " | Name: " + name + " | Grade: " + grade;
	}
}

public class StudentManagementSystem {
	public static void main(String[] args) {
		ArrayList<Student> studentList = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		int choice;

		do {
			System.out.println("\n1. Add Student\n2. View All\n3. Update Student\n4. Delete Student\n5. Exit");
			System.out.print("Enter choice: ");
			choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.print("Enter ID: ");
				int id = sc.nextInt();
				sc.nextLine();
				System.out.print("Enter Name: ");
				String name = sc.nextLine();
				System.out.print("Enter Grade: ");
				String grade = sc.nextLine();
				studentList.add(new Student(id, name, grade));
				System.out.println("Student Added!");
				break;
			case 2:
				if (studentList.isEmpty())
					System.out.println("No records found.");
				else
					studentList.forEach(System.out::println);
				break;
			case 3:
				System.out.print("Enter ID to update: ");
				int upId = sc.nextInt();
				for (Student s : studentList) {
					if (s.getId() == upId) {
						sc.nextLine();
						System.out.print("Enter New Name: ");
						s.setName(sc.nextLine());
						System.out.print("Enter New Grade: ");
						s.setGrade(sc.nextLine());
						System.out.println("Updated successfully!");
					}
				}
				break;
			case 4:
				System.out.print("Enter ID to delete: ");
				int delId = sc.nextInt();
				studentList.removeIf(s -> s.getId() == delId);
				System.out.println("Student Deleted.");
				break;
			}
		} while (choice != 5);
		sc.close();
	}
}