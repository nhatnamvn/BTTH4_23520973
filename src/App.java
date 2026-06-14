import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import models.Product;
import views.MainView;
import java.util.ArrayList;
import java.util.List;

public class App extends Application 
{
    @Override
    public void start(Stage stage) 
    {
        List<Product> data = new ArrayList<>();
        try (java.sql.Connection conn = models.DatabaseConnection.getConnection();
             java.sql.PreparedStatement stmt = conn.prepareStatement("SELECT * FROM product");
             java.sql.ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                data.add(new Product(
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getString("brand"),
                    rs.getString("description"),
                    rs.getString("image")
                ));
            }
        } catch (java.sql.SQLException e) {
            System.out.println("Lỗi tải dữ liệu sản phẩm: " + e.getMessage());
        }
        MainView mainView = new MainView(data);
        Scene scene = new Scene(mainView, 1000,600); 
        stage.setScene(scene);
        stage.setTitle("Shoe");
        stage.setMinWidth(1000); 
        stage.setMinHeight(700);
        stage.setMaximized(true); 
        stage.show();
    }
    public static void main(String[] args) 
    {
        launch(args); 
    }
}