package views;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.OverrunStyle;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import models.Product;

public class ProductCard extends VBox 
{
    private Product product;

    public ProductCard(Product product) 
    {
        this.product = product;
        this.setPadding(new Insets(15));
        this.setSpacing(5);
        this.setPrefSize(210, 270); 
        this.setStyle("-fx-background-color: #f2f2f2; -fx-background-radius: 15; -fx-cursor: hand;");

        Label lblName = new Label(product.getName().toUpperCase());
        lblName.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        lblName.setPrefWidth(180);
        lblName.setTextOverrun(OverrunStyle.ELLIPSIS);

        Label lblSub = new Label(product.getDescription());
        lblSub.setStyle("-fx-text-fill: #aaa;");
        lblSub.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        lblSub.setPrefWidth(180); 
        lblSub.setWrapText(false); 
        lblSub.setTextOverrun(OverrunStyle.ELLIPSIS); 

        ImageView imgView = new ImageView(new Image(getClass().getResourceAsStream("/assets/" + product.getImagePath())));
        imgView.setFitWidth(150); imgView.setPreserveRatio(true);
        VBox imgBox = new VBox(imgView); imgBox.setAlignment(Pos.CENTER);
        VBox.setVgrow(imgBox, Priority.ALWAYS);

        Label lblBrand = new Label(product.getBrand());
        lblBrand.setStyle("-fx-text-fill: #888;");
        lblBrand.setFont(Font.font("Arial",FontWeight.BOLD,11));

        Region spacer = new Region(); HBox.setHgrow(spacer, Priority.ALWAYS);
        Label lblPrice = new Label("$" + String.format("%.2f", product.getPrice()));
        lblPrice.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        this.getChildren().addAll(lblName, lblSub, imgBox, new HBox(lblBrand, spacer, lblPrice));
    }
    
    public Product getProduct() 
    { 
        return product; 
    }
}