package team5;

import java.awt.Color;
import java.awt.Graphics;

public class Player {
    private int x_pos; // 플레이어의 x 좌표
    private int y_pos; // 플레이어의 y 좌표
    private int min_x; // x 좌표의 최소값 (왼쪽 경계)
    private int max_x; // x 좌표의 최대값 (오른쪽 경계)
    private Color color;
    private int speedBoost = 0;

    // 생성자: 플레이어의 초기 위치와 이동 가능한 x 좌표 범위를 설정
    public Player(int x, int y, int min_x, int max_x) {
        x_pos = x; // 초기 x 좌표
        y_pos = y; // 초기 y 좌표
        this.min_x = min_x; // 이동 가능한 x 좌표의 최소값
        this.max_x = max_x; // 이동 가능한 x 좌표의 최대값
        this.color = Color.red;
    }

    // 플레이어를 주어진 속도로 좌우로 이동시키는 메소드
    public void moveX(int speed) {
        x_pos += speed + (speed > 0 ? speedBoost : -speedBoost); // 속도 증가값을 양수일 때와 음수일 때 다르게 적용

        if (x_pos < min_x) {
            x_pos = min_x;
        } else if (x_pos > max_x) {
            x_pos = max_x;
        }
    }

    // 플레이어의 현재 x 좌표를 반환하는 메소드
    public int getX() {
        return x_pos;
    }

    // 플레이어의 현재 y 좌표를 반환하는 메소드
    public int getY() {
        return y_pos;
    }

    // 플레이어가 발사하는 총알을 생성하는 메소드
    // 세 개의 총알을 생성: 하나는 위로, 하나는 왼쪽 대각선으로, 하나는 오른쪽 대각선으로
    public Shot[] generateShots() {
        Shot[] shots = new Shot[3]; // 총알 배열 생성
        shots[0] = new Shot(x_pos, y_pos, 0, -5); // 직선으로 위로 발사되는 총알
        shots[1] = new Shot(x_pos, y_pos, -2, -5); // 왼쪽 대각선으로 발사되는 총알
        shots[2] = new Shot(x_pos, y_pos, 2, -5); // 오른쪽 대각선으로 발사되는 총알
        return shots; // 총알 배열 반환
    }

    // 플레이어를 그리는 메소드
    public void drawPlayer(Graphics g) {
        int[] x_poly = {x_pos, x_pos - 10, x_pos, x_pos + 10};
        int[] y_poly = {y_pos, y_pos + 15, y_pos + 10, y_pos + 15};
        g.setColor(color);
        g.fillPolygon(x_poly, y_poly, 4); // 다각형을 채워서 플레이어 그리기
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void increaseSpeedBoost() {
        this.speedBoost += 2; // 속도 증가 값을 2씩 증가
    }
}

