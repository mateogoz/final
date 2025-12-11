package gonzalez;

public class myMain {

	public static void main(String[] args) {

		// TASK 1: CREATE THE CANVAS FOR THE GAME WORLD
		Canvas canvas = new Canvas();
		canvas.requestFocus(); // ENSURE CANVAS CAN RECEIVE KEYBOARD INPUT

		// TASK 2: CREATE FOUR TYPE_D_GAMEOBJECTS, EACH WITH A DIFFERENT BEHAVIOR

		// Behaves as Type A (moves up and down)
		GameObject typeA = new Type_D_GameObject(100, 100, Type_D_GameObject.TYPE_A);

		// Behaves as Type B (moves in all four directions)
		GameObject typeB = new Type_D_GameObject(300, 150, Type_D_GameObject.TYPE_B);

		// Behaves as Type C (moves left and right)
		GameObject typeC = new Type_D_GameObject(500, 250, Type_D_GameObject.TYPE_C);

		// Behaves as Type D (pure user-controlled movement)
		GameObject typeD = new Type_D_GameObject(200, 400, Type_D_GameObject.TYPE_D);

		// TASK 3: ADD ALL GAMEOBJECTS TO THE CANVAS
		canvas.addGameObject(typeA);
		canvas.addGameObject(typeB);
		canvas.addGameObject(typeC);
		canvas.addGameObject(typeD);
	}

}
