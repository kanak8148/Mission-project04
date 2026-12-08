package in.co.rays.proj04.bean;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class StudentBean extends BaseBean {
	private long id;
	private String firstName;
	private String lastName;
	private Date dob;
	private String gender;
	private String mobileNo;
	private String email;
	private long collegeId;
	private String collegeName;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public long getCollegeId() {
		return collegeId;
	}

	public void setCollegeId(long collegeId) {
		this.collegeId = collegeId;
	}

	public String getCollegeName() {
		return collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}
	
	@Override
	public void setResultset(ResultSet rs) {
		// TODO Auto-generated method stub
		try {

		    super.setResultset(rs);

		    this.setFirstName(rs.getString(2));

		    this.setLastName(rs.getString(3));

		    this.setDob(rs.getDate(4));

		    this.setGender(rs.getString(5));

		    this.setMobileNo(rs.getString(6));

		    this.setEmail(rs.getString(7));

		    this.setCollegeId(rs.getLong(8));

		    this.setCollegeName(rs.getString(9));

		} catch (SQLException e) {
		    e.printStackTrace();
		}    
		
		
	}

}
