package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj04.bean.UserBean;
import in.co.rays.proj04.expection.ApplicationException;
import in.co.rays.proj04.expection.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class UserModel extends BaseModel<UserBean> {

	@Override
	public long add(UserBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		conn = JDBCDataSource.getConnection();
		UserBean existBean = findByLogin(bean.getLogin());

		if (existBean != null) {
			throw new DuplicateRecordException("Login id already exists");
		}
		try {
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn
					.prepareStatement("INSERT INTO " + getTable() + " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)");

			pstmt.setInt(1, nextPK());
			pstmt.setString(2, bean.getFirstName());
			pstmt.setString(3, bean.getLastName());
			pstmt.setString(4, bean.getLogin());
			pstmt.setString(5, bean.getPassword());
			pstmt.setDate(6, new java.sql.Date(bean.getDob().getTime()));
			pstmt.setString(7, bean.getMobileNo());
			pstmt.setLong(8, bean.getRoleId());
			pstmt.setString(9, bean.getGender());
			pstmt.setString(10, bean.getCreatedBy());
			pstmt.setString(11, bean.getModifiedBy());
			pstmt.setTimestamp(12, bean.getCreatedDatetime());
			pstmt.setTimestamp(13, bean.getModifiedDatetime());

			pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			e.printStackTrace();
			// TODO Auto-generated catch block
			JDBCDataSource.trnRollBack(conn);

		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return bean.getId();
	}

	@Override
	public void update(UserBean bean) throws ApplicationException, DuplicateRecordException {
		// TODO Auto-generated method stub

	}

	@Override
	public String getTable() {
		// TODO Auto-generated method stub
		return "st_user";
	}

	@Override
	public UserBean getBean() {
		// TODO Auto-generated method stub
		return new UserBean();
	}

	@Override
	public String getWhereClause(UserBean bean) {
		// TODO Auto-generated method stub
		return null;
	}

	public UserBean authenticate(String login, String password) {
		UserBean bean = findByLogin(login);

		if (bean != null && bean.getPassword().equals(password)) {
			return bean;

		} else {

			return null;
		}
	}

	public Long registerUser(UserBean bean) {

		long id = add(bean);
		System.out.println("userRegister succesfully");

		return id;

	}

	public UserBean findByLogin(String login) {
		UserBean bean = findByUniqueColumn("login", login);
		return bean;

	}

}