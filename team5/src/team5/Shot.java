package team5;

import java.awt.*;

public class Shot {
    private int x_pos; // 총알의 x 좌표
    private int y_pos; // 총알의 y 좌표
    private int x_speed; // 총알의 x 축 속도
    private int y_speed; // 총알의 y 축 속도
    private boolean alive;  // 총알이 살아있는지 여부
    private final int collision_distance = 10;

    // 생성자: 총알의 초기 위치와 속도를 설정
    public Shot(int x, int y, int x_speed, int y_speed) {
        x_pos = x; // 초기 x 좌표
        y_pos = y; // 초기 y 좌표
        this.x_speed = x_speed; // x 축 속도 설정
        this.y_speed = y_speed; // y 축 속도 설정
        alive = true;  // 초기 상태는 살아있는 상태로 설정
    }

    // 총알을 이동시키는 메소드
    public void moveShot() {
        x_pos += x_speed; // x 좌표를 x_speed 만큼 이동
        y_pos += y_speed; // y 좌표를 y_speed 만큼 이동
    }

    // 총알의 현재 x 좌표를 반환하는 메소드
    public int getX() {
        return x_pos;
    }

    // 총알의 현재 y 좌표를 반환하는 메소드
    public int getY() {
        return y_pos;
    }
   

    // 총알을 그리는 메소드
    public void drawShot(Graphics g) {
        if (alive) { // 총알이 살아있는 경우에만 그리기
            g.setColor(Color.white); // 총알의 색상을 흰색으로 설정
            g.fillRect(x_pos, y_pos, 2, 5); // 총알을 직사각형으로 그리기
        }
    }

    // 총알이 충돌한 경우 호출되는 메소드
    public void collided() {
        alive = false; // 총알의 상태를 죽은 상태로 설정
    }

    // 총알이 살아있는지 여부를 반환하는 메소드
    public boolean isAlive() {
        return alive;
    }
}