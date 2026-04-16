import java.sql.*;

public class ConexionOracle {
    public static void main(String[] args) {

        String url ="jdbc:oracle:thin:@localhost:1521:xe";
        String usuario = "RIBERA";
        String contraseña = "ribera";

        try(Connection conn = DriverManager.getConnection(url, usuario, contraseña);
            Statement statement = conn.createStatement();){

            String sql = "SELECT * FROM EJEMPLOCONEXION";
            ResultSet rs = statement.executeQuery(sql);

            while(rs.next()){

                int id=rs.getInt("id");
                String nombre=rs.getString("nombre");
                Double salario=rs.getDouble("salario");
                if (id % 2 != 0){
                    System.out.println("ID: " + id + " Nombre: " + nombre + " Salario: " + salario);
                }
            }



        }catch(SQLException e ){
            System.out.println("Error al conectar" + e.getMessage());
        }

    }
}