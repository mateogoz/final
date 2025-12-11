package testing;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import gonzalez.Type_D_GameObject;
import gonzalez.Direction;

public class TestGameObjectBasics {

    @Test
    public void testSettersAndGetters() {
        Type_D_GameObject obj = new Type_D_GameObject(50, 75, Type_D_GameObject.TYPE_A);

        obj.setVelocity(15);
        obj.setDirection(Direction.DOWN);

        assertEquals(50, obj.getX());
        assertEquals(75, obj.getY());
        assertEquals(15, obj.getVelocity());
        assertEquals(Direction.DOWN, obj.getDirection());
    }

    @Test
    public void testImageIndexWrapAround() {
        Type_D_GameObject obj = new Type_D_GameObject(50, 50, Type_D_GameObject.TYPE_A);

        int size = obj.imageList.size(); // inherited protected variable

        obj.currentImage = size - 1;
        obj.setImage();   // should wrap to 0

        assertEquals(0, obj.currentImage);
    }
}

