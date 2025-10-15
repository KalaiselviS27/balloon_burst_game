import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.animation.AnimationTimer;
import javafx.geometry.Insets;



import java.util.Random;

public class BalloonBurstGame extends Application {

    private static final int WINDOW_WIDTH = 1000;
    private static final int WINDOW_HEIGHT = 500;
    private static final int BALLOON_RADIUS = 20;

    private Pane gamePane;
    private Label scoreLabel;
    private int score = 0;

    private AnimationTimer gameLoop;
    private static final Background BACKGROUND_COLOR = new Background(new BackgroundFill(Color.LIGHTBLUE, CornerRadii.EMPTY, Insets.EMPTY));

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Balloon Burst Game");
        Button letsGoButton = new Button("Let's Go 👉");
    

        letsGoButton.setOnAction(event -> showLoginPage(primaryStage));

        Label gameNameLabel = new Label("🎈BALLOON BURST GAME🎈");

        StackPane firstPageLayout = new StackPane();
        firstPageLayout.getChildren().addAll(gameNameLabel, letsGoButton);
        StackPane.setAlignment(gameNameLabel, javafx.geometry.Pos.CENTER);
        StackPane.setAlignment(letsGoButton, javafx.geometry.Pos.BOTTOM_CENTER);

        Scene firstPageScene = new Scene(firstPageLayout, WINDOW_WIDTH, WINDOW_HEIGHT);

        primaryStage.setScene(firstPageScene);
        primaryStage.setTitle("Balloon Burst Game");
        primaryStage.show();
    }

    private void showLoginPage(Stage primaryStage) {
        // Login Page
        TextField usernameField = new TextField();
        PasswordField passwordField = new PasswordField();
        Button loginButton = new Button("Login");
        loginButton.setPrefSize(60,40);

        loginButton.setOnAction(event -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            if ("user".equals(username) && "pass".equals(password)) {
                age(primaryStage);
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Invalid credentials");
                alert.showAndWait();
            }
        });

        VBox loginPageLayout = new VBox(20);
        loginPageLayout.setBackground(BACKGROUND_COLOR);

        loginPageLayout.getChildren().addAll(new Label("Username:"), usernameField, new Label("Password:"), passwordField, loginButton);
        Scene loginPageScene = new Scene(loginPageLayout, WINDOW_WIDTH, WINDOW_HEIGHT);

        primaryStage.setScene(loginPageScene);
    }
  public void age(Stage primaryStage) {
    primaryStage.setTitle("Age Verification");

    // Create UI components
    Label usernameLabel = new Label("Player Name:");
    TextField usernameTextField = new TextField();

    Label ageLabel = new Label("Enter your age:");
    TextField ageTextField = new TextField();

    Button checkButton = new Button("SUBMIT");

    // Event handler for the button click
    checkButton.setOnAction(event -> {
        // Get the entered age as a string
        String ageText = ageTextField.getText();

        try {
            // Parse the age string to an integer
            int age = Integer.parseInt(ageText);

            // Check if the age is less than 10
            if (age < 10) {
                showAlert("Sorry,can't play. Age must be 10 or older.");
            } else {
                // Age is 10 or older, proceed to the begin method
                begin(primaryStage);
            }
        } catch (NumberFormatException e) {
            // Handle the case where the entered age is not a valid integer
            showAlert("Please enter a valid age as a number.");
        }
    });

    VBox agePageLayout = new VBox(20);
    agePageLayout.getChildren().addAll(usernameLabel, usernameTextField, ageLabel, ageTextField, checkButton);
    Scene agePageScene = new Scene(agePageLayout, WINDOW_WIDTH, WINDOW_HEIGHT);
    primaryStage.setScene(agePageScene);
}

// Method to display an alert with a given message
private void showAlert(String message) {
    Alert alert = new Alert(Alert.AlertType.WARNING);
    alert.setTitle("Age Verification Warning");
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
}

    
    public void begin(Stage primaryStage) {
        primaryStage.setTitle("Balloon Burst Game");
        Button startButton = new Button("Start 😊");
        startButton.setOnAction(event -> showGamePage(primaryStage));

        Label NameLabel = new Label("ARE YOU READY ❗❗");

        StackPane thirdPageLayout = new StackPane();
        thirdPageLayout.getChildren().addAll(NameLabel, startButton);
        thirdPageLayout.setBackground(BACKGROUND_COLOR);
        StackPane.setAlignment(NameLabel, javafx.geometry.Pos.CENTER);
        StackPane.setAlignment(startButton, javafx.geometry.Pos.BOTTOM_CENTER);

        Scene thirdPageScene = new Scene(thirdPageLayout, WINDOW_WIDTH, WINDOW_HEIGHT);

        primaryStage.setScene(thirdPageScene);
        primaryStage.setTitle("Balloon Burst Game");
        primaryStage.show();
    }

    public void showGamePage(Stage primaryStage) {
        // Game Page
        gamePane = new Pane();
        gamePane.setBackground(BACKGROUND_COLOR);

        scoreLabel = new Label("Score: 0");
        scoreLabel.setTextFill(Color.DARKBLUE);
        gamePane.getChildren().add(scoreLabel);

        Scene gamePageScene = new Scene(gamePane, WINDOW_WIDTH, WINDOW_HEIGHT);
        gamePageScene.setOnMouseClicked(event -> handleMouseClick(event.getX(), event.getY()));

        primaryStage.setScene(gamePageScene);

        // Initialize game loop
        initializeGameLoop();

        primaryStage.show();
    }

    private void initializeGameLoop() {
        Random random = new Random();
        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                createBalloon(random);
                moveBalloons();
            }
        };
        gameLoop.start();
    }

    private void createBalloon(Random random) {
        Circle balloon = new Circle(BALLOON_RADIUS, Color.RED);
        balloon.setCenterX(random.nextDouble()* (WINDOW_WIDTH -2050* BALLOON_RADIUS) + (50*BALLOON_RADIUS));
        balloon.setCenterY(WINDOW_HEIGHT - BALLOON_RADIUS);
        gamePane.getChildren().add(balloon);
    }

    private void moveBalloons() {
        for (int i = 0; i < gamePane.getChildren().size(); i++) {
            if (gamePane.getChildren().get(i) instanceof Circle) {
                Circle balloon = (Circle) gamePane.getChildren().get(i);
                balloon.setCenterY(balloon.getCenterY()-0.10);
                if (balloon.intersects(0, 0, WINDOW_WIDTH, WINDOW_HEIGHT *( 3 / 4))) {
                    gameOver();
                    return;
                }
            }
        }
    }


    private void handleMouseClick(double x, double y) {
        for (int i = 0; i < gamePane.getChildren().size(); i++) {
            if (gamePane.getChildren().get(i) instanceof Circle) {
                Circle balloon = (Circle) gamePane.getChildren().get(i);
                if (balloon.contains(x, y)) {
                    gamePane.getChildren().remove(i);
                    score += 1;
                    scoreLabel.setText("Score: " + score);
                    return;
                }
            }
        }
    }

    private void gameOver() {
        gameLoop.stop();
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Game Over😟!\nYour score: " + score +"  🎉");
        alert.setOnHidden(event -> System.exit(0));
        alert.show();
    }

    @Override
    public void stop() {
        if (gameLoop != null) {
            gameLoop.stop();
        }
    }
}