package gonzalez;
import java.util.LinkedList;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Type_D_GameObject extends GameObject {

	// BEHAVIOR TYPES
	public static final int TYPE_A = 1; // up / down
	public static final int TYPE_B = 2; // up, down, left, right
	public static final int TYPE_C = 3; // left / right
	public static final int TYPE_D = 4; // user controlled only

	private int behaviorType;

	// CONSTRUCTOR: BEHAVIOR ADAPTER IS CHOSEN BY behaviorType
	public Type_D_GameObject(int x, int y, int behaviorType) {
		super(x, y);
		this.behaviorType = behaviorType;
		setVelocity(5);

		// CONFIGURE IMAGES AND MOVEMENT CAPABILITIES
		configureForBehavior();
	}

	private void configureForBehavior() {

		imageList = new LinkedList<Icon>();

		if (behaviorType == TYPE_A) {
			// TYPE A: moves up / down
			imageList.add(new ImageIcon("images/Type_A_Up.png")); // 0
			imageList.add(new ImageIcon("images/Type_A_Down.png")); // 1
			currentImage = 1;
			canMoveUp = true;
			canMoveDown = true;
			canMoveLeft = false;
			canMoveRight = false;
			setDirection(Direction.DOWN); // automatic start
		} else if (behaviorType == TYPE_B) {
			// TYPE B: moves in all 4 directions
			imageList.add(new ImageIcon("images/Type_B__Up.png")); // 0
			imageList.add(new ImageIcon("images/Type_B_Down.png")); // 1
			imageList.add(new ImageIcon("images/Type_B_Left.png")); // 2
			imageList.add(new ImageIcon("images/Type_B_Right.png")); // 3
			currentImage = 3;
			canMoveUp = true;
			canMoveDown = true;
			canMoveLeft = true;
			canMoveRight = true;
			setDirection(Direction.RIGHT); // automatic start
		} else if (behaviorType == TYPE_C) {
			// TYPE C: moves left / right
			imageList.add(new ImageIcon("images/Type_C_Left.png")); // 0
			imageList.add(new ImageIcon("images/Type_C_Right.png")); // 1
			currentImage = 1;
			canMoveUp = false;
			canMoveDown = false;
			canMoveLeft = true;
			canMoveRight = true;
			setDirection(Direction.RIGHT); // automatic start
		} else {
			// TYPE D: user controlled
			imageList.add(new ImageIcon("images/Type_D_Up.png")); // 0
			imageList.add(new ImageIcon("images/Type_D_Down.png")); // 1
			imageList.add(new ImageIcon("images/Type_D_Left.png")); // 2
			imageList.add(new ImageIcon("images/Type_D_Right.png")); // 3
			currentImage = 1;
			canMoveUp = true;
			canMoveDown = true;
			canMoveLeft = true;
			canMoveRight = true;
			setDirection(Direction.NONE); // stays still until user moves it
		}
	}

	// MAIN MOVE METHOD: DELEGATES TO THE "TYPE" BEHAVIOR
	public void move(Canvas c) {
		if (behaviorType == TYPE_A) {
			moveTypeA(c);
		} else if (behaviorType == TYPE_B) {
			moveTypeB(c);
		} else if (behaviorType == TYPE_C) {
			moveTypeC(c);
		} else if (behaviorType == TYPE_D) {
			moveTypeD(c);
		}
	}

	// ******************************
	// TYPE A BEHAVIOR: UP / DOWN
	private void moveTypeA(Canvas c) {
		int canvasHeight = (int) c.getSize().getHeight();
		int h = getCurrentImage().getIconHeight();

		if (isSelected()) {
			// USER CONTROL – ONLY UP/DOWN RESPECTED
			if (getDirection() == Direction.UP) {
				setY(getY() - getVelocity());
			} else if (getDirection() == Direction.DOWN) {
				setY(getY() + getVelocity());
			}
		} else {
			// AUTOMATIC BOUNCE
			if (getDirection() == Direction.NONE) {
				setDirection(Direction.DOWN);
			}
			if (getDirection() == Direction.DOWN) {
				setY(getY() + getVelocity());
				if (getY() + h > canvasHeight) {
					setY(canvasHeight - h);
					setDirection(Direction.UP);
				}
			} else if (getDirection() == Direction.UP) {
				setY(getY() - getVelocity());
				if (getY() < 0) {
					setY(0);
					setDirection(Direction.DOWN);
				}
			}
		}

		// CLAMP
		if (getY() < 0)
			setY(0);
		if (getY() + h > canvasHeight)
			setY(canvasHeight - h);

		setImage();
	}

	// ******************************
	// TYPE C BEHAVIOR: LEFT / RIGHT
	private void moveTypeC(Canvas c) {
		int canvasWidth = (int) c.getSize().getWidth();
		int w = getCurrentImage().getIconWidth();

		if (isSelected()) {
			// USER CONTROL – ONLY LEFT/RIGHT RESPECTED
			if (getDirection() == Direction.LEFT) {
				setX(getX() - getVelocity());
			} else if (getDirection() == Direction.RIGHT) {
				setX(getX() + getVelocity());
			}
		} else {
			// AUTOMATIC BOUNCE
			if (getDirection() == Direction.NONE) {
				setDirection(Direction.RIGHT);
			}
			if (getDirection() == Direction.RIGHT) {
				setX(getX() + getVelocity());
				if (getX() + w > canvasWidth) {
					setX(canvasWidth - w);
					setDirection(Direction.LEFT);
				}
			} else if (getDirection() == Direction.LEFT) {
				setX(getX() - getVelocity());
				if (getX() < 0) {
					setX(0);
					setDirection(Direction.RIGHT);
				}
			}
		}

		if (getX() < 0)
			setX(0);
		if (getX() + w > canvasWidth)
			setX(canvasWidth - w);

		setImage();
	}

	// ******************************
	// TYPE B BEHAVIOR: ALL 4 DIRECTIONS, AUTO "SQUARE" WHEN NOT SELECTED
	private void moveTypeB(Canvas c) {
		int canvasWidth = (int) c.getSize().getWidth();
		int canvasHeight = (int) c.getSize().getHeight();
		Icon icon = getCurrentImage();
		int w = icon.getIconWidth();
		int h = icon.getIconHeight();

		if (isSelected()) {
			// FULL 4-DIR USER CONTROL
			if (getDirection() == Direction.UP) {
				setY(getY() - getVelocity());
			} else if (getDirection() == Direction.DOWN) {
				setY(getY() + getVelocity());
			} else if (getDirection() == Direction.LEFT) {
				setX(getX() - getVelocity());
			} else if (getDirection() == Direction.RIGHT) {
				setX(getX() + getVelocity());
			}
		} else {
			// AUTOMATIC “SQUARE” PATH
			if (getDirection() == Direction.NONE) {
				setDirection(Direction.RIGHT);
			}

			if (getDirection() == Direction.RIGHT) {
				setX(getX() + getVelocity());
				if (getX() + w > canvasWidth) {
					setX(canvasWidth - w);
					setDirection(Direction.DOWN);
				}
			} else if (getDirection() == Direction.DOWN) {
				setY(getY() + getVelocity());
				if (getY() + h > canvasHeight) {
					setY(canvasHeight - h);
					setDirection(Direction.LEFT);
				}
			} else if (getDirection() == Direction.LEFT) {
				setX(getX() - getVelocity());
				if (getX() < 0) {
					setX(0);
					setDirection(Direction.UP);
				}
			} else if (getDirection() == Direction.UP) {
				setY(getY() - getVelocity());
				if (getY() < 0) {
					setY(0);
					setDirection(Direction.RIGHT);
				}
			}
		}

		// CLAMP
		if (getX() < 0)
			setX(0);
		if (getX() + w > canvasWidth)
			setX(canvasWidth - w);
		if (getY() < 0)
			setY(0);
		if (getY() + h > canvasHeight)
			setY(canvasHeight - h);

		setImage();
	}

	// ******************************
	// TYPE D BEHAVIOR: PURE USER CONTROL, NO AUTO MOVE
	private void moveTypeD(Canvas c) {
		if (!isSelected()) {
			// NOT SELECTED: STAY STILL
			setImage();
			return;
		}

		int canvasWidth = (int) c.getSize().getWidth();
		int canvasHeight = (int) c.getSize().getHeight();
		Icon icon = getCurrentImage();
		int w = icon.getIconWidth();
		int h = icon.getIconHeight();

		if (getDirection() == Direction.UP) {
			setY(getY() - getVelocity());
		} else if (getDirection() == Direction.DOWN) {
			setY(getY() + getVelocity());
		} else if (getDirection() == Direction.LEFT) {
			setX(getX() - getVelocity());
		} else if (getDirection() == Direction.RIGHT) {
			setX(getX() + getVelocity());
		}

		// CLAMP
		if (getX() < 0)
			setX(0);
		if (getX() + w > canvasWidth)
			setX(canvasWidth - w);
		if (getY() < 0)
			setY(0);
		if (getY() + h > canvasHeight)
			setY(canvasHeight - h);

		setImage();
	}

	// UPDATE IMAGE BASED ON CURRENT DIRECTION
	public void setImage() {

	    // ******** TYPE A (unchanged) ********
	    if (behaviorType == TYPE_A) {
	        if (getDirection() == Direction.UP) {
	            currentImage = 0;
	        } else if (getDirection() == Direction.DOWN) {
	            currentImage = 1;
	        }
	    }

	    // ******** TYPE C (LEFT/RIGHT BUT FLIPPED) ********
	    else if (behaviorType == TYPE_C) {
	        if (getDirection() == Direction.LEFT) {
	            // FLIPPED IMAGE: moving LEFT shows RIGHT-facing sprite
	            currentImage = 1;  
	        } 
	        else if (getDirection() == Direction.RIGHT) {
	            // FLIPPED IMAGE: moving RIGHT shows LEFT-facing sprite
	            currentImage = 0;  
	        }
	    }

	    // ******** TYPE B (4-DIR BUT LEFT/RIGHT FLIPPED) ********
	    else if (behaviorType == TYPE_B) {

	        if (getDirection() == Direction.UP) {
	            currentImage = 0;
	        } 
	        else if (getDirection() == Direction.DOWN) {
	            currentImage = 1;
	        }
	        else if (getDirection() == Direction.LEFT) {
	            // FLIPPED
	            currentImage = 3;  // use RIGHT-facing image
	        }
	        else if (getDirection() == Direction.RIGHT) {
	            // FLIPPED
	            currentImage = 2;  // use LEFT-facing image
	        }
	    }

	    // ******** TYPE D (user-controlled only, keep normal) ********
	    else if (behaviorType == TYPE_D) {
	        if (getDirection() == Direction.UP) {
	            currentImage = 0;
	        } else if (getDirection() == Direction.DOWN) {
	            currentImage = 1;
	        } else if (getDirection() == Direction.LEFT) {
	            currentImage = 2;
	        } else if (getDirection() == Direction.RIGHT) {
	            currentImage = 3;
	        }
	    }
	}


}
