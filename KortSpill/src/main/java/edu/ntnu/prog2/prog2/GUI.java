package edu.ntnu.prog2.prog2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.stream.Collectors;

import static javafx.application.Application.launch;

public class GUI extends Application {

  private DeckOfCards deck = new DeckOfCards();
  private Hand thisHand;

  @Override
  public void start(Stage stage) {

    TextArea cardArea = new TextArea();
    cardArea.setPrefHeight(150);
    cardArea.setEditable(false);

    TextField sumField = new TextField();
    sumField.setEditable(false);
    TextField heartField = new TextField();
    heartField.setEditable(false);
    TextField flushField = new TextField();
    flushField.setEditable(false);
    TextField spadeQueenField = new TextField();
    spadeQueenField.setEditable(false);

    Button dealButton = new  Button("Deal hand");
    Button checkButton = new Button("Check hand");

    HBox sumHeartRow = new HBox(10, new Label("Sum of cards:"), sumField,
                                      new Label ("Hearts:"), heartField);

    HBox flushQueenRow = new HBox(10, new Label("Does hand contain a flush?"), flushField,
                                        new Label("Does hand contain queen of spades?"), spadeQueenField);

    HBox buttonRow = new HBox(10, dealButton, checkButton);


    dealButton.setOnAction(e -> {
      thisHand = deck.dealHand(5);

      String cardsText = thisHand.getCards().stream()
              .map(Card::toString)
              .collect(Collectors.joining(" "));

      cardArea.setText(cardsText);

      sumField.clear();
      heartField.clear();
      flushField.clear();
      spadeQueenField.clear();
    });

    checkButton.setOnAction(e -> {
      if (thisHand == null) return;

      sumField.setText(String.valueOf(thisHand.sumHand()));
      heartField.setText(String.valueOf(thisHand.showHearts()));
      flushField.setText(thisHand.isFlush() ? "Yes" : "No");
      spadeQueenField.setText(thisHand.containsQueenOfSpades() ? "Yes" : "No");

    });

    VBox root = new VBox(15, cardArea, sumHeartRow, flushQueenRow, buttonRow);
    root.setPadding(new Insets(20));

    Scene scene = new Scene(root, 800, 400);

    stage.setTitle("Kortspæll!");
    stage.setScene(scene);
    stage.show();
  }

}
