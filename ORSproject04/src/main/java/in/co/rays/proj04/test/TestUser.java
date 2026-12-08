package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import in.co.rays.proj04.bean.UserBean;
import in.co.rays.proj04.model.UserModel;

public class TestUser {

	public static void main(String[] args) throws ParseException {

		registeruser();

	}

	private static void registeruser() throws ParseException {
		// TODO Auto-generated method stub

		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		bean.setFirstName("Kanak");
		bean.setLastName("Soni");
		bean.setLogin("navedahmedchowdhary27@gmail.com");
		bean.setPassword("kanak");
		bean.setDob(sdf.parse("2002-02-02"));
		bean.setMobileNo("9876543210");
		bean.setRoleId(2L);
		bean.setGender("Female");

		bean.setCreatedBy("Admin");
		bean.setModifiedBy("Admin");

		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
		model.register(bean);

	}

}
