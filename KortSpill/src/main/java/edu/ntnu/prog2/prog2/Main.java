package edu.ntnu.prog2.prog2;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

  @Override
  public void start(Stage stage) {
    new GUI().start(stage);
  }

  public static void main(String[] args) {
    launch(args);
  }
}
