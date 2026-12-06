import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// 방향키로 플레이하는 2048 (게임 로직은 C2048 클래스를 그대로 사용)
// 조작: 방향키 = 이동, R = 다시 시작, ESC = 종료
public class C2048GUI extends JPanel {
	static final int TILE = 100;
	static final int GAP = 12;
	static final int TOP = 80;
	static final int BOARD = C2048.SIZE * TILE + (C2048.SIZE + 1) * GAP;

	C2048 game = new C2048();

	C2048GUI() {
		setPreferredSize(new Dimension(BOARD, BOARD + TOP));
		setBackground(new Color(0xFAF8EF));
		setFocusable(true);
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				handleKey(e.getKeyCode());
			}
		});
	}

	void handleKey(int code) {
		int dir;
		switch (code) {
		case KeyEvent.VK_LEFT:  dir = C2048.LEFT;  break;
		case KeyEvent.VK_RIGHT: dir = C2048.RIGHT; break;
		case KeyEvent.VK_UP:    dir = C2048.UP;    break;
		case KeyEvent.VK_DOWN:  dir = C2048.DOWN;  break;
		case KeyEvent.VK_R:
			game.init();
			repaint();
			return;
		case KeyEvent.VK_ESCAPE:
			System.exit(0);
			return;
		default:
			return;
		}
		if (game.isGameOver())
			return;
		if (game.move(dir))
			game.update(); // 실제로 움직였을 때만 새 타일 생성
		repaint();
	}

	static Color tileColor(int v) {
		switch (v) {
		case 0:    return new Color(0xCDC1B4);
		case 2:    return new Color(0xEEE4DA);
		case 4:    return new Color(0xEDE0C8);
		case 8:    return new Color(0xF2B179);
		case 16:   return new Color(0xF59563);
		case 32:   return new Color(0xF67C5F);
		case 64:   return new Color(0xF65E3B);
		case 128:  return new Color(0xEDCF72);
		case 256:  return new Color(0xEDCC61);
		case 512:  return new Color(0xEDC850);
		case 1024: return new Color(0xEDC53F);
		default:   return new Color(0xEDC22E);
		}
	}

	static void drawCentered(Graphics2D g, String s, int cx, int cy) {
		FontMetrics fm = g.getFontMetrics();
		g.drawString(s, cx - fm.stringWidth(s) / 2, cy + (fm.getAscent() - fm.getDescent()) / 2);
	}

	@Override
	protected void paintComponent(Graphics g0) {
		super.paintComponent(g0);
		Graphics2D g = (Graphics2D) g0;
		g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

		// 상단: 제목 / 점수 / 도움말
		g.setColor(new Color(0x776E65));
		g.setFont(new Font("SansSerif", Font.BOLD, 34));
		g.drawString("2048", GAP, 42);
		g.setFont(new Font("SansSerif", Font.BOLD, 20));
		String sc = "점수: " + game.score;
		g.drawString(sc, BOARD - GAP - g.getFontMetrics().stringWidth(sc), 40);
		g.setFont(new Font("SansSerif", Font.PLAIN, 13));
		g.drawString("방향키: 이동   R: 다시 시작   ESC: 종료", GAP, 68);

		// 보드
		g.setColor(new Color(0xBBADA0));
		g.fillRoundRect(0, TOP, BOARD, BOARD, 12, 12);

		for (int i = 0; i < C2048.SIZE; i++) {
			for (int j = 0; j < C2048.SIZE; j++) {
				int v = game.value[i][j];
				int x = GAP + j * (TILE + GAP);
				int y = TOP + GAP + i * (TILE + GAP);
				g.setColor(tileColor(v));
				g.fillRoundRect(x, y, TILE, TILE, 8, 8);
				if (v != 0) {
					g.setColor(v <= 4 ? new Color(0x776E65) : Color.WHITE);
					int size = v < 100 ? 40 : (v < 1000 ? 34 : 28);
					g.setFont(new Font("SansSerif", Font.BOLD, size));
					drawCentered(g, String.valueOf(v), x + TILE / 2, y + TILE / 2);
				}
			}
		}

		// 게임 오버 / 승리 표시
		if (game.isGameOver()) {
			g.setColor(new Color(238, 228, 218, 190));
			g.fillRoundRect(0, TOP, BOARD, BOARD, 12, 12);
			g.setColor(new Color(0x776E65));
			g.setFont(new Font("SansSerif", Font.BOLD, 44));
			drawCentered(g, "게임 오버", BOARD / 2, TOP + BOARD / 2 - 14);
			g.setFont(new Font("SansSerif", Font.PLAIN, 16));
			drawCentered(g, "R 키로 다시 시작", BOARD / 2, TOP + BOARD / 2 + 28);
		} else if (game.won) {
			g.setColor(new Color(0x776E65));
			g.setFont(new Font("SansSerif", Font.BOLD, 14));
			g.drawString("2048 달성! 계속 플레이할 수 있어요", GAP + 90, 42);
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			JFrame f = new JFrame("2048");
			C2048GUI panel = new C2048GUI();
			f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			f.add(panel);
			f.pack();
			f.setResizable(false);
			f.setLocationRelativeTo(null);
			f.setVisible(true);
			panel.requestFocusInWindow();
		});
	}
}
