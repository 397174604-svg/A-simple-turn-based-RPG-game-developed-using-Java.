import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Random;

// SwingRenderer类，实现BattleRenderer接口，使用Swing进行渲染
public class SwingRenderer implements BattleRenderer {
    private JFrame frame;
    private JTextArea statusArea;
    private BufferedImage backgroundImage;
    private BufferedImage zs1Image, fs1Image, zs2Image, fs2Image, mzbjImage;
    private Battlefield battlefield;
    private Random random;

    // 构造方法
    public SwingRenderer() {
        random = new Random();
    }

    @Override
    public void initialize() {
        // 创建JFrame窗口
        frame = new JFrame("军事对抗游戏");
        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setAlwaysOnTop(true);

        // 初始化状态文本框
        statusArea = new JTextArea();
        statusArea.setEditable(false);
        statusArea.setFont(new Font("Monospaced", Font.PLAIN, 15));
        JScrollPane scrollPane = new JScrollPane(statusArea);
        scrollPane.setPreferredSize(new Dimension(50, 172));
        frame.add(scrollPane, BorderLayout.SOUTH);

        // 加载背景图片
        try {
            int hue = random.nextInt(6);
            switch (hue) {
                case 0:
                    backgroundImage = ImageIO.read(new File("./image/2515020_3191.jpg"));
                    break;
                case 1:
                    backgroundImage = ImageIO.read(new File("./image/2679460_3366.jpg"));
                    break;
                case 2:
                    backgroundImage = ImageIO.read(new File("./image/2679460_3419.jpg"));
                    break;
                case 3:
                    backgroundImage = ImageIO.read(new File("./image/2679460_3434.jpg"));
                    break;
                case 4:
                    backgroundImage = ImageIO.read(new File("./image/2679460_3458.jpg"));
                    break;
                case 5:
                    backgroundImage = ImageIO.read(new File("./image/2679460_3437.jpg"));
                    break;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // 加载单位图像
        loadImages();

        // 创建自定义JPanel用于绘制
        JPanel gamePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // 绘制背景图片
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }

                if (battlefield != null) {
                    // 绘制指挥官 A 的单位
                    drawUnits(g, battlefield.getCommanderA().getUnits(), 50, 170);

                    // 绘制指挥官 B 的单位
                    drawUnits(g, battlefield.getCommanderB().getUnits(), 500, 170);
                }
            }
        };

        frame.add(gamePanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    private void loadImages() {
        try {
            zs1Image = ImageIO.read(new File("./image/战士1.png"));
            fs1Image = ImageIO.read(new File("./image/法师1.png"));
            zs2Image = ImageIO.read(new File("./image/战士2.png"));
            fs2Image = ImageIO.read(new File("./image/法师2.png"));
            mzbjImage = ImageIO.read(new File("./image/名字背景.jpg"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void drawUnits(Graphics g, List<Unit> units, int startX, int startY) {
        int xOffset = 0;

        for (Unit unit : units) {
            if (unit.isAlive()) {
                // 根据单位类型绘制
                if (unit.getName().startsWith("战士1")) {
                    if (zs1Image != null) {
                        g.drawImage(zs1Image, startX + xOffset, startY, 166, 170, null);
                    }
                } else if (unit.getName().startsWith("法师1")) {
                    if (fs1Image != null) {
                        g.drawImage(fs1Image, startX + xOffset, startY, 166, 170, null);
                    }
                } else if (unit.getName().startsWith("战士2")) {
                    if (zs2Image != null) {
                        g.drawImage(zs2Image, startX + xOffset, startY, 166, 170, null);
                    }
                } else if (unit.getName().startsWith("法师2")) {
                    if (fs2Image != null) {
                        g.drawImage(fs2Image, startX + xOffset, startY, 166, 170, null);
                    }
                }

                // 绘制名字背景
                g.drawImage(mzbjImage, startX + xOffset, startY + 130, 100, 25, null);

                // 绘制单位名称
                g.setColor(Color.red);
                g.setFont(new Font("Monospaced", Font.BOLD | Font.ITALIC, 20));
                g.drawString(unit.getName(), startX + xOffset + 5, startY + 150);

                // 绘制健康值条
                g.setColor(Color.RED);
                g.fillRect(startX + xOffset, startY + 155, 130, 14);
                g.setColor(Color.GREEN);
                g.fillRect(startX + xOffset, startY + 155, 130 * unit.getHealth() / 100, 14);

                // 绘制血量文字
                g.setColor(Color.blue);
                String healthText = unit.getHealth() + "/100";
                g.setFont(new Font("Monospaced", Font.BOLD | Font.ITALIC, 20));
                g.drawString(healthText, startX + xOffset + 5, startY + 169);

                xOffset += 170;
            }
        }
    }

    private void updateStatusArea() {
        if (battlefield == null) return;

        StringBuilder statusText = new StringBuilder();
        statusText.append("指挥官 A 的单位:\n");
        for (Unit unit : battlefield.getCommanderA().getUnits()) {
            statusText.append(unit.getName())
                    .append(" - 健康值: ")
                    .append(unit.getHealth())
                    .append("\n");
        }

        statusText.append("\n指挥官 B 的单位:\n");
        for (Unit unit : battlefield.getCommanderB().getUnits()) {
            statusText.append(unit.getName())
                    .append(" - 健康值: ")
                    .append(unit.getHealth())
                    .append("\n");
        }

        statusArea.setText(statusText.toString());
    }

    @Override
    public void updateBattleState(Commander commanderA, Commander commanderB) {
        if (battlefield == null) {
            battlefield = new Battlefield(commanderA, commanderB);
        }

        updateStatusArea();
        frame.repaint();
    }

    @Override
    public void showBattleResult(String winner) {
        JOptionPane.showMessageDialog(frame, winner + " 获胜！");
    }

    @Override
    public void cleanup() {
        frame.dispose();
    }
}
