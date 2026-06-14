package views;

import javafx.animation.FadeTransition;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;
import models.Product;
import java.util.List;

public class MainView extends BorderPane 
{
    private VBox leftPane;
    private FlowPane flowPane;
    private ImageView mainImg;
    private Label mainName, mainPrice, mainDesc;

    public MainView(List<Product> products) 
    {
        this.setStyle("-fx-background-color: white;");

        leftPane = new VBox(15);
        leftPane.setPadding(new Insets(30));
        leftPane.setPrefWidth(380); 
        leftPane.setMinWidth(380);

        mainImg = new ImageView(); 
        mainImg.setFitWidth(320); 
        mainImg.setPreserveRatio(true);
        
        mainName = new Label(); 
        mainName.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        mainName.setWrapText(true); 

        mainPrice = new Label(); 
        mainPrice.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        mainDesc = new Label(); 
        mainDesc.setWrapText(true); 
        mainDesc.setStyle("-fx-text-fill: #aaa;");
        mainDesc.setFont(Font.font("Arial",FontWeight.BOLD,15));
        
        javafx.scene.layout.Region line = new javafx.scene.layout.Region(); 
        line.setPrefHeight(1); 
        line.setMinHeight(1);
        line.setMaxHeight(1); 
        line.setPrefWidth(300);
        line.setMinWidth(300);
        line.setMaxWidth(300); 
        line.setStyle("-fx-background-color: #636262;");
        VBox.setMargin(line, new Insets(-35, 0, 25, 0));
        
        Label lblBrandLeft = new Label("Adidas");
        lblBrandLeft.setFont(Font.font("Arial", FontWeight.BOLD, 11)); 
        lblBrandLeft.setStyle("-fx-text-fill: #888;"); 

        leftPane.getChildren().addAll(mainImg, line, mainName, mainPrice, lblBrandLeft, mainDesc);
        this.setLeft(leftPane);

        flowPane = new FlowPane();
        flowPane.setHgap(20);
        flowPane.setVgap(20);
        flowPane.setPadding(new Insets(20));
        flowPane.setStyle("-fx-background-color: white;");

        for (Product p : products) 
        {
            ProductCard card = new ProductCard(p);
            card.setOnMouseClicked(e -> updateDisplay(p, card));
            flowPane.getChildren().add(card);
        }

        ScrollPane scrollPane = new ScrollPane(flowPane);
        scrollPane.setFitToWidth(true); 
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); 
        scrollPane.setStyle("-fx-background-color:white; -fx-background:white; -fx-border-color:transparent;");        
        this.setCenter(scrollPane);
        if (!products.isEmpty()) updateDisplay(products.get(0), null);
    }

    private void updateDisplay(Product p, ProductCard card) 
    {
        if (card != null) 
        {
            flowPane.getChildren().forEach(n -> n.setStyle("-fx-background-color: #f2f2f2; -fx-background-radius: 15;"));
            card.setStyle("-fx-background-color: #f2f2f2; -fx-background-radius: 15; -fx-border-color: #3b9bff; -fx-border-width: 2; -fx-border-radius: 15;");
        }

        FadeTransition ft = new FadeTransition(Duration.millis(300), leftPane);
        ft.setFromValue(0.5); ft.setToValue(1.0); ft.play();

        mainImg.setImage(new Image(getClass().getResourceAsStream("/assets/" + p.getImagePath())));
        mainName.setText(p.getName().toUpperCase()); // HIỆN TÊN ĐẦY ĐỦ
        mainPrice.setText("$" + String.format("%.2f", p.getPrice()));
        mainDesc.setText(p.getDescription());
    }
}