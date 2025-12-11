package gonzalez;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Graphics;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.Timer;

public class Canvas extends JComponent implements ActionListener, KeyListener {

	// DEFAULT SERIAL NUMBER
	private static final long serialVersionUID = 1L;

	// APPLICATION ELEMENTS
	private JFrame frame;
	private Timer gameLoopTimer;
	private List<GameObject> gameObjectList;
	private int highlighted; // index of currently selected GameObject

	public Canvas() {

		// TASK 1: CREATE A LIST OF GAMEOBJECTS THAT WILL APPEAR ON THE CANVAS
		gameObjectList = new LinkedList<GameObject>();
		highlighted = 0;

		// TASK 2: CREATE A WINDOW FOR THE APPLICATION
		frame = new JFrame("Game World");
		frame.setSize(800, 800);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.add(this);

		// TASK 3: CONSTRUCT A TIMER FOR GAME LOOP
		gameLoopTimer = new Timer(25, this);
		gameLoopTimer.start();

		// PREPARE FOR KEYBOARD INPUT
		setFocusable(true);
		setFocusTraversalKeysEnabled(false); // allow TAB to go to KeyListener
		addKeyListener(this);

		// TASK 4: MAKE THE WINDOW VISIBLE
		frame.setVisible(true);
	}

	// ADD A GAMEOBJECT TO THE CANVAS
	public synchronized void addGameObject(GameObject sprite) {
		gameObjectList.add(sprite);

		// FIRST GAMEOBJECT ADDED IS SELECTED BY DEFAULT
		if (gameObjectList.size() == 1) {
			highlighted = 0;
			sprite.setSelected(true);
		}
	}

	// DRAW ALL GAMEOBJECTS AND HIGHLIGHT SELECTED ONE
	public synchronized void paint(Graphics g) {
		super.paint(g);

		for (GameObject s : gameObjectList) {
			s.draw(this, g);
		}

		if (!gameObjectList.isEmpty()) {
			GameObject selected = gameObjectList.get(highlighted);
			int x = selected.getX();
			int y = selected.getY();
			int w = selected.getCurrentImage().getIconWidth();
			int h = selected.getCurrentImage().getIconHeight();
			g.drawRect(x - 2, y - 2, w + 4, h + 4);
		}
	}

	// TIMER EVENT: MOVE ALL GAMEOBJECTS
	public synchronized void actionPerformed(ActionEvent e) {
		for (GameObject gameObject : gameObjectList) {
			gameObject.move(this);
		}
		repaint();
	}

	// KEYLISTENER METHODS

	public void keyTyped(KeyEvent e) {
		// NOT USED
	}

	public void keyPressed(KeyEvent e) {
		if (gameObjectList.isEmpty()) {
			return;
		}

		GameObject selected = gameObjectList.get(highlighted);
		int code = e.getKeyCode();

		// ARROW KEYS SET DIRECTION, BUT ONLY IF THAT DIRECTION IS ALLOWED
		if (code == KeyEvent.VK_UP && selected.canMoveUp()) {
			selected.setDirection(Direction.UP);
		} else if (code == KeyEvent.VK_DOWN && selected.canMoveDown()) {
			selected.setDirection(Direction.DOWN);
		} else if (code == KeyEvent.VK_LEFT && selected.canMoveLeft()) {
			selected.setDirection(Direction.LEFT);
		} else if (code == KeyEvent.VK_RIGHT && selected.canMoveRight()) {
			selected.setDirection(Direction.RIGHT);
		}
	}

	public void keyReleased(KeyEvent e) {
		if (gameObjectList.isEmpty()) {
			return;
		}

		int code = e.getKeyCode();

		if (code == KeyEvent.VK_TAB) {
			// SWITCH HIGHLIGHT TO NEXT GAMEOBJECT
			gameObjectList.get(highlighted).setSelected(false);
			highlighted++;
			if (highlighted >= gameObjectList.size()) {
				highlighted = 0;
			}
			gameObjectList.get(highlighted).setSelected(true);
		} else if (code == KeyEvent.VK_UP || code == KeyEvent.VK_DOWN || code == KeyEvent.VK_LEFT
				|| code == KeyEvent.VK_RIGHT) {
			// STOP MOVEMENT WHEN ARROW KEY IS RELEASED
			GameObject selected = gameObjectList.get(highlighted);
			selected.setDirection(Direction.NONE);
		}
	}

	public Integer getGameObjectCount() {
		// TODO Auto-generated method stub
		return null;
	}

}
