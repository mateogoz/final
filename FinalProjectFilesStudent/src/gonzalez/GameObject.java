package gonzalez;
import java.awt.Component;
import java.awt.Graphics;
import java.util.List;
import javax.swing.Icon;

public abstract class GameObject {

	// DATA MEMBERS
	private int x;
	private int y;
	private int velocity;
	private int direction;

	// IMAGE LIST FOR SPRITE ANIMATION
	public List<Icon> imageList;
	public int currentImage;

	// SELECTED STATE (HIGHLIGHTED BY USER)
	private boolean selected;

	// MOVEMENT CAPABILITIES
	protected boolean canMoveUp;
	protected boolean canMoveDown;
	protected boolean canMoveLeft;
	protected boolean canMoveRight;

	// CONSTRUCTOR
	public GameObject(int x, int y) {
		this.x = x;
		this.y = y;
		velocity = 0;
		direction = Direction.NONE;
		currentImage = 0;
		selected = false;
	}

	// DRAW METHOD
	public void draw(Component c, Graphics g) {
		if (imageList != null && !imageList.isEmpty()) {
			imageList.get(currentImage).paintIcon(c, g, x, y);
		}
	}

	// SETTERS AND GETTERS

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getVelocity() {
		return velocity;
	}

	public void setVelocity(int velocity) {
		this.velocity = velocity;
	}

	public int getDirection() {
		return direction;
	}

	public void setDirection(int direction) {
		this.direction = direction;
	}

	public boolean isSelected() {
		return selected;
	}

	public void setSelected(boolean selected) {
		this.selected = selected;
	}

	public boolean canMoveUp() {
		return canMoveUp;
	}

	public boolean canMoveDown() {
		return canMoveDown;
	}

	public boolean canMoveLeft() {
		return canMoveLeft;
	}

	public boolean canMoveRight() {
		return canMoveRight;
	}

	public Icon getCurrentImage() {
		return imageList.get(currentImage);
	}

	// ABSTRACT METHODS FOR CONCRETE GAMEOBJECTS
	public abstract void move(Canvas c);

	public abstract void setImage();

}
