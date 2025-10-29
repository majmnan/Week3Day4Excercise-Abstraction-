//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MovablePoint mP = new MovablePoint(3,5,2,2);
        mP.moveUp();
        System.out.println(mP);
        mP.moveRight();
        System.out.println(mP);
        mP.moveRight();
        System.out.println(mP);
        mP.moveDown();
        System.out.println(mP);
        mP.moveLeft();
        System.out.println(mP);
    }
}