package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.util.List;

import in.co.rays.proj04.bean.RoleBean;
import in.co.rays.proj04.model.RoleModel;

public class Testrole {

	public static void main(String[] args) {

		// add();
		// delete();

		// serch();
		findbypk();

	}

	private static void findbypk() {
		// TODO Auto-generated method stub
		RoleBean bean = new RoleBean();
		RoleModel md = new RoleModel();
		bean = md.findByPK(2);

		System.out.println(bean.getName());

	}

	private static void serch() {
		// TODO Auto-generated method stub

		RoleBean bean = new RoleBean();
		RoleModel md = new RoleModel();

		List<RoleBean> list = md.list();

		for (RoleBean role : list) {
			System.out.println("ID: " + role.getId());
			System.out.println("Name: " + role.getName());
			System.out.println("Name: " + role.getDescription());
			System.out.println("-------------------");
		}
	}

	private static void delete() {
		RoleBean bean = new RoleBean();
		RoleModel md = new RoleModel();

		md.delete(1);

	}

	private static void add() {
		// TODO Auto-generated method stub

		RoleBean bean = new RoleBean();
		RoleModel md = new RoleModel();

		bean.setName("Admin");
		bean.setDescription("Admin");

		bean.setCreatedBy("Admin");
		bean.setModifiedBy("Admin");

		bean.setCreatedDatetime(new Timestamp(System.currentTimeMillis()));
		bean.setModifiedDatetime(new Timestamp(System.currentTimeMillis()));

		md.add(bean);
		System.out.println("Add Role Successfully");
	}

}
