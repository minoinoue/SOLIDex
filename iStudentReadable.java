package commonSMS;
import java.util.List;

interface iStudentReadable {
	List<Student> findAll();
	Student findMsv(String id);
}
