import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Review05 {

	public static void main(String[] args) {

		//3 データベース接続と結果保持のための変数宣言

		Connection con = null;

		PreparedStatement pstmt = null;

		ResultSet rs = null;


		try {

			//1　ドライバのクラスをjavaで読み込む

			Class.forName("com.mysql.cj.jdbc.Driver");

			//2　DBと接続
			con = DriverManager.getConnection(

					"jdbc:mysql://localhost/kadaidb?useSSL=false&allowPublicKeyRetrieval=true",
					"root",
					"gsx400skatana"

	                 );


			//4 DBとのやりとりする窓口
			String sql = "SELECT * FROM person WHERE id = ?";

			pstmt = con.prepareStatement(sql);


			//5.6 Select文の実行と結果を格納/代入
			System.out.print("検索キーワードを入力してください　>");

			String input = keyIn();

			pstmt.setInt(1, Integer.parseInt (input));

			rs = pstmt.executeQuery();

			//7 結果を表示する

			while(rs.next()) {

				// Nameの列の値を取得

				String name = rs.getString("name");

				// ageの列の値を取得
				int age = rs.getInt("age");

                // 取得した値を表示
				System.out.println(name);
				System.out.println(age);


			}
		  }  catch (ClassNotFoundException e) {

			  System.err.println("JDBCドライバのロードに失敗しました。");

			  e.printStackTrace();

		  }  catch (SQLException e) {
			  System.err.println("データベースに異常が発生しました。");

			  e.printStackTrace();

		  } finally{

			  //8接続を閉じる

			  if (rs != null) {
				  try {

					  rs.close();
				  } catch (SQLException e) {
					  System.err.println("ResultSetを閉じるときにエラーが発生しました");
					  e.printStackTrace();


				  }
			  }

			  if(pstmt !=null) {

				  try {
					  pstmt.close();
				  }catch(SQLException e) {
					  System.err.println("PreparedStatmentを閉じるときにエラーが発生しました");
					  e.printStackTrace();
				  }
			  }

			  if(con !=null) {
				  try {
					  con.close();
				  } catch (SQLException e) {
					  System.err.println("データベース切断時にエラーが発生しました");

				  }
			  }



		}

	}

	private  static String keyIn() {

		String line = null;

		try {

			BufferedReader key = new BufferedReader(new InputStreamReader(System.in));

			line = key.readLine();

		} catch (IOException e) {


		}

		return line;
		}

}
