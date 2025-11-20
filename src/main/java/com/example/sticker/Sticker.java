package com.example.sticker;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Sticker extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Group group = new Group();

        // group.getChildren().addAll(head); , baseHat, Hat, leftEar, rightEar, leftEyebrow, rightEyebrow, leftEye, rightEye, leftEyelid, rigthEyelid, leftMuzzle, rightMuzzle, nose
        drawFreddyHead(200, 150, 50, group);

        Scene scene = new Scene(group, 400, 400);

        stage.setScene(scene);
        stage.setTitle("Sticker");
        stage.show();
    }

    public void drawFreddyHead(int x, int y, int size, Group group) {
        // freddy head
        Arc head = new Arc(x, y, size, size, 0, 180);

        // freddy head base
        Rectangle headBase = new Rectangle();
        headBase.setX(x-50);
        headBase.setY(y);
        headBase.setWidth(size+50);
        headBase.setHeight(28);

        // base hat
        Rectangle hatBase = new Rectangle();
        hatBase.setFill(Color.GREY);
        hatBase.setX(x-25);
        hatBase.setY(y-58);
        hatBase.setWidth(size);
        hatBase.setHeight(15);

        // hat
        Rectangle hat = new Rectangle();
        hat.setFill(Color.GREY);
        hat.setX(187);
        hat.setY(66);
        hat.setWidth(26);
        hat.setHeight(26);

        // left ear
        Arc leftEar = new Arc();
        leftEar.setCenterX(158);
        leftEar.setCenterY(122);
        leftEar.setRadiusX(size / 2.0);
        leftEar.setRadiusY(size / 2.0);
        leftEar.setStartAngle(52);
        leftEar.setLength(180);

        // right ear
        Arc rightEar = new Arc();
        rightEar.setCenterX(242);
        rightEar.setCenterY(122);
        rightEar.setRadiusX(size / 2.0);
        rightEar.setRadiusY(size / 2.0);
        rightEar.setStartAngle(306);
        rightEar.setLength(180);

        // left brow
        Rectangle leftBrow = new Rectangle();
        leftBrow.setFill(Color.GREY);
        leftBrow.setX(167);
        leftBrow.setY(127);
        leftBrow.setWidth(20);
        leftBrow.setHeight(7);

        // right brow
        Rectangle rightBrow = new Rectangle();
        rightBrow.setFill(Color.GREY);
        rightBrow.setX(210);
        rightBrow.setY(127);
        rightBrow.setWidth(20);
        rightBrow.setHeight(7);

        // left eye
        Ellipse leftEye = new Ellipse();
        leftEye.setFill(Color.WHITE);
        leftEye.setCenterX(178);
        leftEye.setCenterY(153);
        leftEye.setRadiusX(13);
        leftEye.setRadiusY(15);

        // right eye
        Ellipse rightEye = new Ellipse();
        rightEye.setFill(Color.WHITE);
        rightEye.setCenterX(220);
        rightEye.setCenterY(153);
        rightEye.setRadiusX(13);
        rightEye.setRadiusY(15);

        // left muzzle
        Ellipse leftMuzzle = new Ellipse();
        leftMuzzle.setFill(Color.GREY);
        leftMuzzle.setCenterX(179);
        leftMuzzle.setCenterY(183);
        leftMuzzle.setRadiusX(31);
        leftMuzzle.setRadiusY(18);

        // right muzzle
        Ellipse rightMuzzle = new Ellipse();
        rightMuzzle.setFill(Color.GREY);
        rightMuzzle.setCenterX(220);
        rightMuzzle.setCenterY(183);
        rightMuzzle.setRadiusX(31);
        rightMuzzle.setRadiusY(18);

        // nose
        Ellipse nose = new Ellipse();
        nose.setFill(Color.LIGHTGREY);
        nose.setCenterX(199);
        nose.setCenterY(167);
        nose.setRadiusX(13);
        nose.setRadiusY(7);

        // lower jaw
        Arc lowerJaw = new Arc(x, y, size, size, 0, -180);

        // add the child nodes
        group.getChildren().addAll(head, headBase, leftBrow, rightBrow, leftEar, rightEar, hatBase, hat, leftEye, rightEye, leftMuzzle, rightMuzzle, nose);
    }
}
