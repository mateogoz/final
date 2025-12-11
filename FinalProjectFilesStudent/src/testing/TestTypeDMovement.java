package testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Dimension;

import javax.swing.JFrame;

import gonzalez.Canvas;
import gonzalez.Direction;
import gonzalez.Type_D_GameObject;

public class TestTypeDMovement {

    private Canvas canvas;

    @BeforeEach
    public void setup() {
        canvas = new Canvas();
        canvas.setSize(new Dimension(800, 600));  
    }

    @Test
    public void testTypeA_OnlyMovesVertically() {
        Type_D_GameObject obj = new Type_D_GameObject(200, 200, Type_D_GameObject.TYPE_A);

        obj.setVelocity(10);

        int originalX = obj.getX();
        obj.setDirection(Direction.UP);
        obj.move(canvas);

        assertEquals(originalX, obj.getX(), "TYPE_A must NOT change X when moving.");
        assertEquals(190, obj.getY());
    }

    @Test
    public void testTypeC_OnlyMovesHorizontally() {
        Type_D_GameObject obj = new Type_D_GameObject(300, 300, Type_D_GameObject.TYPE_C);
        obj.setVelocity(10);

        int originalY = obj.getY();
        obj.setDirection(Direction.LEFT);
        obj.move(canvas);

        assertEquals(originalY, obj.getY(), "TYPE_C must NOT change Y when moving.");
        assertEquals(290, obj.getX());
    }

    @Test
    public void testTypeB_MovesInAllDirections() {
        Type_D_GameObject obj = new Type_D_GameObject(400, 300, Type_D_GameObject.TYPE_B);
        obj.setVelocity(20);

        obj.setDirection(Direction.RIGHT);
        obj.move(canvas);

        assertEquals(420, obj.getX());
        assertEquals(300, obj.getY());

        obj.setDirection(Direction.DOWN);
        obj.move(canvas);

        assertEquals(420, obj.getX());
        assertEquals(320, obj.getY());
    }

    @Test
    public void testBoundaryClamping_LeftSide() {
        Type_D_GameObject obj = new Type_D_GameObject(0, 100, Type_D_GameObject.TYPE_C);
        obj.setVelocity(50);

        obj.setDirection(Direction.LEFT);
        obj.move(canvas);

        assertEquals(0, obj.getX(), "Should clamp at left bound");
    }

    @Test
    public void testBoundaryClamping_RightSide() {
        Type_D_GameObject obj = new Type_D_GameObject(790, 100, Type_D_GameObject.TYPE_C);
        obj.setVelocity(50);

        obj.setDirection(Direction.RIGHT);
        obj.move(canvas);

        // width of icon assumed small; you may adjust if needed
        assertTrue(obj.getX() <= 800, "Should clamp at right bound");
    }

    @Test
    public void testTypeD_NoMovementWithoutUserKey() {
        Type_D_GameObject obj = new Type_D_GameObject(200, 200, Type_D_GameObject.TYPE_D);
        obj.setVelocity(20);

        // TYPE_D's movement only happens when a key listener triggers direction
        int originalX = obj.getX();
        int originalY = obj.getY();

        obj.move(canvas);

        assertEquals(originalX, obj.getX(), "TYPE_D should not auto-move");
        assertEquals(originalY, obj.getY(), "TYPE_D should not auto-move");
    }
}
