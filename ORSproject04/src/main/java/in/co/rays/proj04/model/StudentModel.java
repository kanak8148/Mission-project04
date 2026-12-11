package in.co.rays.proj04.model;

import in.co.rays.proj04.bean.StudentBean;
import in.co.rays.proj04.expection.ApplicationException;
import in.co.rays.proj04.expection.DuplicateRecordException;

public class StudentModel extends BaseModel<StudentBean> {

	@Override
	public long add(StudentBean bean) throws ApplicationException, DuplicateRecordException {
		// TODO Auto-generated method stub
		StudentBean existbean = findbyemail(bean.getEmail());
		
		if(existbean != null) {
			throw new DuplicateRecordException("");
		}

		return 0;

	}

	@Override
	public void update(StudentBean bean) throws ApplicationException, DuplicateRecordException {
		// TODO Auto-generated method stub

	}

	@Override
	public String getTable() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public StudentBean getBean() {
		// TODO Auto-generated method stub
		return new StudentBean();
	}

	@Override
	public String getWhereClause(StudentBean bean) {
		// TODO Auto-generated method stub
		return null;
	}

	public StudentBean findbyemail(String email) {
		StudentBean bean = findByUniqueColumn(email, "email");
		return bean;

	}

}
