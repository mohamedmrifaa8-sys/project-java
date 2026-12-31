import java.util.*;
import java.io.*;
import javafx.application.Application;
import javafx.scene.*;
import javafx.stage.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
public class GUI extends Application {
    public void start(Stage primarystage) {
        Deanship itDeanship = new Deanship("ITCDeanship");
        Label gccNameL = new Label("GCC Name");
        Label gccEmailL = new Label("GCC Email");
        Label gccBranchL = new Label("GCC Branch");
        Label CourseCodeL = new Label("Course code");
        TextField gccNameTF = new TextField();
        TextField gccEmailTF = new TextField();
        TextField gccBranchTF = new TextField();
        TextField courseCOdeTF = new TextField();
        Button addB = new Button("AddGCC");
        GridPane pane = new GridPane();
        primarystage.setTitle("ITC Deanship");
        pane.addColumn(0, gccNameL, gccEmailL, gccBranchL, CourseCodeL, addB);
        pane.addColumn(1, gccNameTF, gccEmailTF, gccBranchTF, courseCOdeTF);
        Scene scene = new Scene(pane);
        primarystage.setScene(scene);
        primarystage.show();
        addB.setOnAction(e -> {
            String gccName = gccNameTF.getText();
            String gccEmail = gccEmailTF.getText();
            String gccBranch = gccBranchTF.getText();
            String courseCode = courseCOdeTF.getText();
            Professor p = new Professor(gccName, gccEmail, gccBranch);
            itDeanship.addGCC(courseCode, p);
            try (PrintWriter out = new PrintWriter(new FileWriter("file.txt", true))) {
                out.println(courseCode + "," + gccName + "," + gccEmail + "," + gccBranch);
                System.out.println("Saved");
            } catch (IOException ex) {
                System.out.println("Error");
            }
        });
    }
        public static void main (String[]args){
            launch(args);
        }
    }
