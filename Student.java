package commonSMS;

public class Student {
	private String msv;
	private String fullName;
	
	public Student(String msv, String fullname) {
		this.msv = msv;
		this.fullName = fullname;
	}
	
	public String getMsv() {
		return msv;
	}

	public void setMsv(String msv) {
		this.msv = msv;
	}

	public String getFullname() {
		return fullName;
	}

	public void setFullname(String fullname) {
		this.fullName = fullname;
	}

	
	@Override
	public String toString() {
		return "Mã sinh viên: " + msv + "| Họ và tên sinh viên: " + fullName;
	}
}
