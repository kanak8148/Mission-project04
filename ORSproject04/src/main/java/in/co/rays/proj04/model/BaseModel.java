package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import in.co.rays.proj04.bean.BaseBean;
import in.co.rays.proj04.expection.ApplicationException;
import in.co.rays.proj04.expection.DatabaseException;
import in.co.rays.proj04.expection.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

//BaseModel class mein Generics (<T extends BaseBean>) ka use isliye kiya hai taaki ek hi BaseModel class ko different Beans aur Models ke saath reuse kar sakein, bina baar-baar code likhe.
public abstract class BaseModel<T extends BaseBean> {

	public abstract long add(T bean) throws ApplicationException, DuplicateRecordException;

	public abstract void update(T bean) throws ApplicationException, DuplicateRecordException;

	public abstract String getTable();

	public abstract T getBean();
	
	public abstract String getWhereClause(T bean);

	public Integer nextPK() throws DatabaseException {

		Connection conn = null;
		int pk = 0;

		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("SELECT MAX(ID) FROM " + getTable());
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				pk = rs.getInt(1);
				System.out.println("max id is: " + pk);

			}
			rs.close();

		} catch (SQLException e) {
			e.printStackTrace();
			throw new DatabaseException("Exception : Exception in getting PK");
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return pk + 1;

	}
	public T findByPK(long pk) throws ApplicationException {

		T bean = null;
		Connection conn = null;

		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("select * from " + getTable() + " where id = ?");
			pstmt.setLong(1, pk);
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bean = getBean();
				bean.setResultset(rs);
			}
			rs.close();
		} catch (Exception e) {
			e.printStackTrace();
			throw new ApplicationException("Exception : Exception in getting User by pk");
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return bean;
	} 

	public void delete(int id) throws DatabaseException {
		Connection conn = null;

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("delete from " + getTable() + " where id = ?");
			pstmt.setInt(1, id);
			int i = pstmt.executeUpdate();
			System.out.println("record deleted: " + i);
			conn.commit();
		} catch (SQLException e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}
		
		public T findByUniqueColumn(String column, String value) throws ApplicationException {

			
			StringBuffer sql = new StringBuffer("SELECT * FROM " + getTable() + " WHERE " + column + "='" + value + "'");

			T bean = null;

			Connection conn = null;
			try {
				conn = JDBCDataSource.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql.toString());
				ResultSet rs = pstmt.executeQuery();
				while (rs.next()) {
					bean = getBean();//Bean Ka object Create Kiya 
					bean.setResultset(rs);// Resultset se data nikala Or bean mey store kiya
				}
				rs.close();
			} catch (Exception e) {
				
				throw new ApplicationException("Exception : Exception in getting User by emailId");
			} finally {
				JDBCDataSource.closeConnection(conn);
			}
			
			return bean;
		
		}
		//Serch Method with pagination + with filter
		public List<T> search(T bean, int pageNo, int pageSize) throws ApplicationException {

			ArrayList<T> list = new ArrayList<T>();
			Connection conn = null;
			StringBuffer sql = new StringBuffer("select * from " + getTable() + " where 1=1");

			// add search filter from child
		sql.append(this.getWhereClause(bean));

			if (pageSize > 0) {
				pageNo = (pageNo - 1) * pageSize; // <==== index formula
				sql.append(" Limit " + pageNo + ", " + pageSize);
			}
			System.out.println("sql===> " + sql.toString());
			try {
				conn = JDBCDataSource.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql.toString());
				ResultSet rs = pstmt.executeQuery();
				while (rs.next()) {
					bean = getBean();
					bean.setResultset(rs);
					list.add(bean);
				}
				rs.close();
			} catch (Exception e) {
				e.printStackTrace();
				throw new ApplicationException("Exception : Exception in search(bean, pageNo, pageSize)");
			} finally {
				JDBCDataSource.closeConnection(conn);
			}

			return list;
		}
		
		//Serch Method with pagination
		public List<T> list(int pageNo, int pageSize) throws ApplicationException {

			ArrayList<T> list = new ArrayList<T>();
			Connection conn = null;

			StringBuffer sql = new StringBuffer("select * from " + getTable());

			if (pageSize > 0) {
				pageNo = (pageNo - 1) * pageSize;
				sql.append(" limit " + pageNo + "," + pageSize);
			}

			try {
				conn = JDBCDataSource.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql.toString());
				ResultSet rs = pstmt.executeQuery();
				while (rs.next()) {
					T bean = getBean();
					bean.setResultset(rs);
					list.add(bean);
				}
				rs.close();
			} catch (Exception e) {
				e.printStackTrace();
				throw new ApplicationException("Exception : Exception in getting list of users");
			} finally {
				JDBCDataSource.closeConnection(conn);
			}
			return list;

		}
		//list methos without pagination or filter 
		public List<T> list() throws ApplicationException {
			return list(0, 0);
		}

}
