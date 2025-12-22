package commonSMS;

import java.util.ArrayList;
import java.util.List;

public class iStudentImplement implements iStudentReadable, iStudentWriteable {
	
	private List<Student> students = new ArrayList<Student>();
	
	public iStudentImplement() {
		students.add(new Student("1", "Phùng Tuấn Đạt"));
		students.add(new Student("2", "A"));
		students.add(new Student("3", "B"));
	}
	
	@Override
	public List<Student> findAll(){
		return students;
	}
	
	@Override
	public Student findMsv(String msv) {
		for(Student s : students) {
			if(s.getMsv().equals(msv)) {
				return s;
			}
		}
		return null;
	}
	
	@Override
	public void add(Student stu){
		students.add(stu);
	}
	
	@Override
	public void modify(String msv, String newName) {
		Student s = findMsv(msv);
		if(s != null ) {
			s.setFullname(newName);
		} 
	}
}
