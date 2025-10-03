package com.example.dimabirthday;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Timer;
import java.util.TimerTask;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Path;

public class HelloController {

    @FXML
    public ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    public ImageView heart0;

    @FXML
    public ImageView heart1;

    @FXML
    public ImageView heart10;

    @FXML
    public ImageView heart11;

    @FXML
    public ImageView heart12;

    @FXML
    public ImageView heart13;

    @FXML
    public ImageView heart14;

    @FXML
    public ImageView heart15;

    @FXML
    public ImageView heart16;

    @FXML
    public ImageView heart17;

    @FXML
    public ImageView heart18;

    @FXML
    public ImageView heart19;

    @FXML
    public ImageView heart2;

    @FXML
    public ImageView heart3;

    @FXML
    public ImageView heart4;

    @FXML
    public ImageView heart5;

    @FXML
    public ImageView heart6;

    @FXML
    public ImageView heart7;

    @FXML
    public ImageView heart8;

    @FXML
    public ImageView heart9;

    @FXML
    private Button heartClick;

    @FXML
    private Button heartClick1;

    @FXML
    private Button heartClick10;

    @FXML
    private Button heartClick11;

    @FXML
    private Button heartClick12;

    @FXML
    private Button heartClick13;

    @FXML
    private Button heartClick14;

    @FXML
    private Button heartClick15;

    @FXML
    private Button heartClick16;

    @FXML
    private Button heartClick17;

    @FXML
    private Button heartClick18;

    @FXML
    private Button heartClick19;

    @FXML
    private Button heartClick2;

    @FXML
    private Button heartClick3;

    @FXML
    private Button heartClick4;

    @FXML
    private Button heartClick5;

    @FXML
    private Button heartClick6;

    @FXML
    private Button heartClick7;

    @FXML
    private Button heartClick8;

    @FXML
    private Button heartClick9;

    @FXML
    public Label compliments;

    @FXML
    void click(ActionEvent event) {
        String buttonSource = event.getSource().toString();
        System.out.println(buttonSource);
        int number = 0;

        while (number <= 19) {
            ButtonId buttonId = new ButtonId();
            TheAppearanceOfHearts theAppearanceOfHearts = new TheAppearanceOfHearts();
            System.out.println(buttonId.sendingId(buttonSource));
            if (buttonId.sendingId(buttonSource).equals("heartClick0")){
                File file = new File("C:\\Users\\1\\IdeaProjects\\" + theAppearanceOfHearts.orderHearts() + ".png");
                System.out.println(file);
                heart0.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick1")){
                File file = new File("C:\\Users\\1\\IdeaProjects\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart1.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick2")){
                File file = new File("C:\\Users\\1\\IdeaProjects\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart2.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick3")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart3.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick4")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart4.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick5")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart5.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick6")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart6.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick7")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart7.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick8")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart8.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick9")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart9.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick10")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart10.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick11")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart11.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick12")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart12.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick13")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart13.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick14")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart14.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick15")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart15.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick16")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart16.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick17")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart17.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick18")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart18.setImage(new Image(file.toString()));
            }
            if (buttonId.sendingId(buttonSource).equals("heartClick19")){
                File file = new File("C:\\Users\\1\\Downloads\\" + theAppearanceOfHearts.orderHearts() + ".png");
                heart19.setImage(new Image(file.toString()));
            }
            number = number + 1;
        }
    }

    @FXML
    void initialize() {
        assert heart0 != null : "fx:id=\"heart\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart1 != null : "fx:id=\"heart1\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart10 != null : "fx:id=\"heart10\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart11 != null : "fx:id=\"heart11\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart12 != null : "fx:id=\"heart12\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart13 != null : "fx:id=\"heart13\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart14 != null : "fx:id=\"heart14\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart15 != null : "fx:id=\"heart15\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart16 != null : "fx:id=\"heart16\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart17 != null : "fx:id=\"heart17\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart18 != null : "fx:id=\"heart18\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart19 != null : "fx:id=\"heart19\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart2 != null : "fx:id=\"heart2\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart3 != null : "fx:id=\"heart3\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart4 != null : "fx:id=\"heart4\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart5 != null : "fx:id=\"heart5\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart6 != null : "fx:id=\"heart6\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart7 != null : "fx:id=\"heart7\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart8 != null : "fx:id=\"heart8\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heart9 != null : "fx:id=\"heart9\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick != null : "fx:id=\"heartClick\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick1 != null : "fx:id=\"heartClick1\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick10 != null : "fx:id=\"heartClick10\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick11 != null : "fx:id=\"heartClick11\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick12 != null : "fx:id=\"heartClick12\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick13 != null : "fx:id=\"heartClick13\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick14 != null : "fx:id=\"heartClick14\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick15 != null : "fx:id=\"heartClick15\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick16 != null : "fx:id=\"heartClick16\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick17 != null : "fx:id=\"heartClick17\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick18 != null : "fx:id=\"heartClick18\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick19 != null : "fx:id=\"heartClick19\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick2 != null : "fx:id=\"heartClick2\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick3 != null : "fx:id=\"heartClick3\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick4 != null : "fx:id=\"heartClick4\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick5 != null : "fx:id=\"heartClick5\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick6 != null : "fx:id=\"heartClick6\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick7 != null : "fx:id=\"heartClick7\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick8 != null : "fx:id=\"heartClick8\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert heartClick9 != null : "fx:id=\"heartClick9\" was not injected: check your FXML file 'hello-view.fxml'.";

    }

}
