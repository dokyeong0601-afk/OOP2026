import java.util.ArrayList;

public class C2048 {
	static final int SIZE = 4;
	static final int LEFT = 0, RIGHT = 1, UP = 2, DOWN = 3;

	int value[][] = new int[SIZE][SIZE];
	int score = 0;
	boolean won = false;          // 2048 타일을 만들었는지
	boolean winAnnounced = false; // 승리 메시지를 이미 출력했는지

	C2048() {
		init();
	}

	void init() {
		value = new int[SIZE][SIZE];
		score = 0;
		won = false;
		winAnnounced = false;
		// 서로 다른 빈 칸에 타일 2개 생성 (기존 코드는 같은 칸에 겹칠 수 있었음)
		addRandomTile();
		addRandomTile();
	}

	// 빈 칸 중 무작위로 하나를 골라 2(90%) 또는 4(10%) 생성
	boolean addRandomTile() {
		ArrayList<int[]> empty = new ArrayList<>();
		for (int i = 0; i < SIZE; i++)
			for (int j = 0; j < SIZE; j++)
				if (value[i][j] == 0)
					empty.add(new int[] { i, j });
		if (empty.isEmpty())
			return false;
		int[] pos = empty.get((int) (Math.random() * empty.size()));
		value[pos[0]][pos[1]] = (Math.random() < 0.9) ? 2 : 4;
		return true;
	}

	// 한 줄을 왼쪽 방향으로 밀고 합친 결과를 반환 (한 번의 이동에서 타일은 한 번만 합쳐짐)
	int[] slideLine(int[] line) {
		int[] result = new int[SIZE];
		int idx = 0;
		int prev = 0; // 직전에 놓았지만 아직 합쳐지지 않은 값
		for (int n = 0; n < SIZE; n++) {
			int v = line[n];
			if (v == 0)
				continue;
			if (prev == v) {
				result[idx - 1] = v * 2;
				score += v * 2;
				if (v * 2 == 2048)
					won = true;
				prev = 0; // 합쳐진 타일은 다시 합쳐지지 않음
			} else {
				result[idx++] = v;
				prev = v;
			}
		}
		return result;
	}

	// 방향에 따라 보드를 이동. 실제로 변화가 있었으면 true
	boolean move(int dir) {
		boolean moved = false;
		for (int r = 0; r < SIZE; r++) {
			int[] line = new int[SIZE];
			for (int c = 0; c < SIZE; c++)
				line[c] = get(dir, r, c);
			int[] result = slideLine(line);
			for (int c = 0; c < SIZE; c++) {
				if (line[c] != result[c])
					moved = true;
				set(dir, r, c, result[c]);
			}
		}
		return moved;
	}

	// 방향별로 "r번째 줄의 c번째 칸"을 실제 보드 좌표로 변환
	private int get(int dir, int r, int c) {
		switch (dir) {
		case LEFT:  return value[r][c];
		case RIGHT: return value[r][SIZE - 1 - c];
		case UP:    return value[c][r];
		default:    return value[SIZE - 1 - c][r];
		}
	}

	private void set(int dir, int r, int c, int v) {
		switch (dir) {
		case LEFT:  value[r][c] = v; break;
		case RIGHT: value[r][SIZE - 1 - c] = v; break;
		case UP:    value[c][r] = v; break;
		default:    value[SIZE - 1 - c][r] = v; break;
		}
	}

	// 이동 후 처리: 새 타일 생성
	void update() {
		addRandomTile();
	}

	// 더 이상 움직일 수 없으면 true
	boolean isGameOver() {
		for (int i = 0; i < SIZE; i++) {
			for (int j = 0; j < SIZE; j++) {
				if (value[i][j] == 0)
					return false; // 빈 칸이 있으면 게임 계속
				if (j + 1 < SIZE && value[i][j] == value[i][j + 1])
					return false;
				if (i + 1 < SIZE && value[i][j] == value[i + 1][j])
					return false;
			}
		}
		return true;
	}

	private void play(int dir, String name) {
		System.out.println(name);
		if (move(dir))
			update();
		else
			System.out.println("그 방향으로는 움직일 수 없습니다.");
		display();
	}

	void left() {
		play(LEFT, "Left");
	}

	void right() {
		play(RIGHT, "Right");
	}

	void up() {
		play(UP, "Up");
	}

	void down() {
		play(DOWN, "Down");
	}

	void display() {
		for (int i = 0; i < SIZE; i++) {
			for (int j = 0; j < SIZE; j++)
				System.out.printf("%5d ", value[i][j]);
			System.out.println();
		}
		System.out.println("점수: " + score);
		System.out.println();
		if (won && !winAnnounced) {
			System.out.println("*** 2048 달성! 축하합니다! (계속 플레이할 수 있어요) ***");
			System.out.println();
			winAnnounced = true;
		}
	}
}