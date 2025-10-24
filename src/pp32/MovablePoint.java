package pp32;

public class MovablePoint implements Movable{
int x;
int y;
int xSpeed;
int ySpeed;

    public MovablePoint(int x, int x1, int xSpeed, int ySpeed) {
        this.x = x;
        this.x = x1;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    @Override
    public String toString() {
        return "MovablePoint{" +
                "x=" + x +
                ", x=" + x +
                ", xSpeed=" + xSpeed +
                ", ySpeed=" + ySpeed +
                '}';
    }

    @Override
    public void moveUp() {
        this.y = this.y+this.ySpeed;
    }

    @Override
    public void moveDown() {
        this.y = this.y-this.ySpeed;
    }

    @Override
    public void moveLeft() {
        this.x = this.x-this.xSpeed;
    }

    @Override
    public void moveRight() {
        this.x = this.x+this.xSpeed;
 }
}