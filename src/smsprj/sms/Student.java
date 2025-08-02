package smsprj.sms;

public class Student {
private int stdId;
private String stdName;
private String stdusn;
private int stdSem;
private String stdemail;
private long stdContact;
private Dept stdDept;
public Student(int stdId, String stdName, String stdusn, int stdSem, String stdemail, long stdContact, Dept stdDept) {
	super();
	this.stdId = stdId;
	this.stdName = stdName;
	this.stdusn = stdusn;
	this.stdSem = stdSem;
	this.stdemail = stdemail;
	this.stdContact = stdContact;
	this.stdDept = stdDept;
}
@Override
public String toString() {
	return "Student [stdId=" + stdId + ", stdName=" + stdName + ", stdusn=" + stdusn + ", stdSem=" + stdSem
			+ ", stdemail=" + stdemail + ", stdContact=" + stdContact + ", stdDept=" + stdDept + "]";
}
public int getStdId() {
	return stdId;
}
public String getStdName() {
	return stdName;
}
public String getStdusn() {
	return stdusn;
}
public int getStdSem() {
	return stdSem;
}
public String getStdemail() {
	return stdemail;
}
public long getStdContact() {
	return stdContact;
}
public Dept getStdDept() {
	return stdDept;
}


}
