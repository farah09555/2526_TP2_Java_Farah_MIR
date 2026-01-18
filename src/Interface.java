import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.scene.PerspectiveCamera;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.PickResult;

public class Interface extends Application {

    private World world;
    private double previousY;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Hello world");

        world = new World();   // ton constructeur

        Earth earth = new Earth();
        Pane pane = new Pane(earth);
        pane.setPickOnBounds(false); // IMPORTANT pour capter les clics

        Scene theScene = new Scene(pane, 800, 600, true);

        // Caméra
        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-1200);
        camera.setNearClip(0.1);
        camera.setFarClip(5000);
        camera.setFieldOfView(35);
        theScene.setCamera(camera);

        // ZOOM AVANT / ARRIÈRE
        theScene.addEventHandler(MouseEvent.ANY, event -> {
            if (event.getEventType() == MouseEvent.MOUSE_PRESSED) {
                previousY = event.getSceneY();
            }
            if (event.getEventType() == MouseEvent.MOUSE_DRAGGED) {
                double delta = event.getSceneY() - previousY;
                camera.setTranslateZ(camera.getTranslateZ() + delta * 2);
                previousY = event.getSceneY();
            }
        });

        // CLIC DROIT → aéroport + sphère rouge
        theScene.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            if (event.getButton() == MouseButton.SECONDARY) {

                PickResult pick = event.getPickResult();

                if (pick != null && pick.getIntersectedNode() != null) {

                    // Coordonnées 3D du point cliqué
                    double x = pick.getIntersectedPoint().getX();
                    double y = pick.getIntersectedPoint().getY();
                    double z = pick.getIntersectedPoint().getZ();

                    // Conversion XYZ → latitude / longitude
                    double R = 300;
                    double lat = Math.toDegrees(Math.asin(-y / R));
                    double lon = Math.toDegrees(Math.atan2(x, -z));

                    Aeroport nearest = world.findNearest(lat, lon);
                    System.out.println("Nearest airport: " + nearest);

                    earth.displayRedSphere(nearest);
                }
            }
        });

        primaryStage.setScene(theScene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
