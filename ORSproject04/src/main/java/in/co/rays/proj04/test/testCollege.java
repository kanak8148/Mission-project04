package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import in.co.rays.proj04.bean.CollegeBean;
import in.co.rays.proj04.model.CollegeModel;

public class testCollege {
	public static void main(String[] args) {

		// add();
		serch();

	}

	private static void serch() {
		// TODO Auto-generated method stub
		CollegeModel model = new CollegeModel();
		CollegeBean bean = new CollegeBean();
		List<CollegeBean> list = model.list(1, 5);
		for (CollegeBean college : list) {

			System.out.println(college.getName());
			System.out.println(college.getAddress());
			System.out.println(college.getCity());
			System.out.println(college.getPhoneNo());
			System.out.println("=============================================================");

		}
	}

	private static void add() {
		// TODO Auto-generated method stub

		CollegeModel model = new CollegeModel();
		CollegeBean bean = new CollegeBean();

		bean.setName("IPS Acadamy");
		bean.setAddress("PoloGround");
		bean.setPhoneNo("9752516152");
		bean.setCity("Indore");
		bean.setState("Madhay Pradesh");
		bean.setCreatedBy("Admin");
		bean.setModifiedBy("Admin");

		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
		model.add(bean);
		System.out.println("College Add Susscfully");
	}
}