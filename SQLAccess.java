import java.lang.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;


public class SQLAccess{

		private Connection _con = null;
		private Statement _cmd = null;
		private ResultSet _res = null;
		private String _constr;

		public SQLAccess(String drivername) throws ClassNotFoundException{

			Class.forName(drivername);	

		}

		public boolean open(String constr) throws SQLException{
		
			_constr = constr;
			_con = DriverManager.getConnection(_constr);
			return true;
		}

		public ResultSet execute(String SQL) throws SQLException{
		
			if(_con == null)
				return null;
		
			if(_cmd!=null)
				_cmd.close();

			_cmd = _con.createStatement();

			if(_res!=null)
				_res.close();

			_res = _cmd.executeQuery(SQL);
				return _res;
		}

		public boolean executeNonQuery(String SQL){

			if(_con==null)
				return false;

			try{

				if(_cmd!=null)
					_cmd.close();


				_cmd = _con.createStatement();
				_cmd.executeUpdate(SQL);
				return true;
			}

			catch(Exception e){
				e.toString();
				return false;
			}

		}

		public boolean close() throws SQLException{

			if(_cmd!=null){
				_cmd.close();
				_cmd=null;
			}

			if (_con!=null){

				_con.close();
				_con=null;
			}

		return true;
		}


}
