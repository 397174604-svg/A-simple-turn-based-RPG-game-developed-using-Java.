import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.List;
import java.util.Random;
import java.awt.Desktop;

// HtmlRenderer类，实现BattleRenderer接口，使用HTML进行渲染
public class HtmlRenderer implements BattleRenderer {
    private Commander commanderA;
    private Commander commanderB;
    private String htmlFilePath;
    private Random random;
    private String[] backgroundImages = {
        "./image/2679460_3366.jpg",
        "./image/2679460_3419.jpg",
        "./image/2679460_3434.jpg",
        "./image/2679460_3437.jpg",
        "./image/2679460_3458.jpg"
    };
    private String selectedBackground;

    // 构造方法
    public HtmlRenderer() {
        random = new Random();
        htmlFilePath = "battle.html";
        int bgIndex = random.nextInt(backgroundImages.length);
        selectedBackground = backgroundImages[bgIndex];
    }

    @Override
    public void initialize() {
        // 创建初始HTML文件
        generateHtml();

        // 尝试在默认浏览器中打开HTML文件
        try {
            File htmlFile = new File(htmlFilePath);
            Desktop.getDesktop().browse(htmlFile.toURI());
        } catch (IOException e) {
            System.out.println("无法自动打开浏览器，请手动打开 " + htmlFilePath);
            e.printStackTrace();
        }
    }

    @Override
    public void updateBattleState(Commander commanderA, Commander commanderB) {
        this.commanderA = commanderA;
        this.commanderB = commanderB;
        generateHtml();
    }

    @Override
    public void showBattleResult(String winner) {
        try {
            FileWriter writer = new FileWriter(htmlFilePath);
            writer.write(generateHtmlContent(winner));
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void cleanup() {
        // 可以选择删除HTML文件或保留作为记录
    }

    private void generateHtml() {
        try {
            FileWriter writer = new FileWriter(htmlFilePath);
            writer.write(generateHtmlContent(null));
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String generateHtmlContent(String winner) {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html lang=\"zh-CN\">\n");
        html.append("<head>\n");
        html.append("    <meta charset=\"UTF-8\">\n");
        html.append("    <meta http-equiv=\"X-UA-Compatible\" content=\"IE=edge\">\n");
        html.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
        html.append("    <title>军事对抗游戏</title>\n");

        // 如果战斗还在进行中，设置自动刷新
        if (winner == null) {
            html.append("    <meta http-equiv=\"refresh\" content=\"2\">\n");
        }

        // CSS样式
        html.append("<style>\n");
        html.append("body {\n");
        html.append("    margin: 0;\n");
        html.append("    padding: 0;\n");
        html.append("    font-family: 'Arial', sans-serif;\n");
        html.append("    background-image: url('").append(selectedBackground).append("');\n");
        html.append("    background-size: cover;\n");
        html.append("    background-position: center;\n");
        html.append("    height: 100vh;\n");
        html.append("    color: white;\n");
        html.append("}\n");

        html.append(".container {\n");
        html.append("    display: flex;\n");
        html.append("    flex-direction: column;\n");
        html.append("    height: 100vh;\n");
        html.append("}\n");

        html.append(".battlefield {\n");
        html.append("    display: flex;\n");
        html.append("    justify-content: space-between;\n");
        html.append("    padding: 20px;\n");
        html.append("    flex-grow: 1;\n");
        html.append("}\n");

        html.append(".team {\n");
        html.append("    display: flex;\n");
        html.append("    flex-direction: column;\n");
        html.append("    width: 45%;\n");
        html.append("}\n");

        html.append(".team-title {\n");
        html.append("    text-align: center;\n");
        html.append("    font-size: 24px;\n");
        html.append("    margin-bottom: 20px;\n");
        html.append("    background-color: rgba(0, 0, 0, 0.7);\n");
        html.append("    padding: 10px;\n");
        html.append("    border-radius: 5px;\n");
        html.append("}\n");

        html.append(".units {\n");
        html.append("    display: flex;\n");
        html.append("    flex-wrap: wrap;\n");
        html.append("    gap: 20px;\n");
        html.append("}\n");

        html.append(".unit {\n");
        html.append("    background-color: rgba(0, 0, 0, 0.7);\n");
        html.append("    border-radius: 10px;\n");
        html.append("    padding: 15px;\n");
        html.append("    width: 200px;\n");
        html.append("    text-align: center;\n");
        html.append("}\n");

        html.append(".unit-image {\n");
        html.append("    width: 150px;\n");
        html.append("    height: 150px;\n");
        html.append("    object-fit: contain;\n");
        html.append("    margin-bottom: 10px;\n");
        html.append("}\n");

        html.append(".unit-name {\n");
        html.append("    font-size: 18px;\n");
        html.append("    font-weight: bold;\n");
        html.append("    margin-bottom: 10px;\n");
        html.append("    color: #ff5555;\n");
        html.append("}\n");

        html.append(".health-bar {\n");
        html.append("    background-color: #ff0000;\n");
        html.append("    height: 20px;\n");
        html.append("    border-radius: 5px;\n");
        html.append("    margin-bottom: 5px;\n");
        html.append("    position: relative;\n");
        html.append("    overflow: hidden;\n");
        html.append("}\n");

        html.append(".health-fill {\n");
        html.append("    background-color: #00ff00;\n");
        html.append("    height: 100%;\n");
        html.append("    transition: width 0.5s ease;\n");
        html.append("}\n");

        html.append(".health-text {\n");
        html.append("    position: absolute;\n");
        html.append("    top: 0;\n");
        html.append("    left: 0;\n");
        html.append("    width: 100%;\n");
        html.append("    text-align: center;\n");
        html.append("    color: white;\n");
        html.append("    font-weight: bold;\n");
        html.append("    line-height: 20px;\n");
        html.append("}\n");

        html.append(".status-area {\n");
        html.append("    background-color: rgba(0, 0, 0, 0.8);\n");
        html.append("    padding: 15px;\n");
        html.append("    height: 150px;\n");
        html.append("    overflow-y: auto;\n");
        html.append("    font-family: monospace;\n");
        html.append("    white-space: pre;\n");
        html.append("}\n");

        html.append(".winner {\n");
        html.append("    position: fixed;\n");
        html.append("    top: 50%;\n");
        html.append("    left: 50%;\n");
        html.append("    transform: translate(-50%, -50%);\n");
        html.append("    background-color: rgba(0, 0, 0, 0.9);\n");
        html.append("    padding: 30px;\n");
        html.append("    border-radius: 15px;\n");
        html.append("    font-size: 36px;\n");
        html.append("    color: gold;\n");
        html.append("    text-align: center;\n");
        html.append("    z-index: 100;\n");
        html.append("    box-shadow: 0 0 50px gold;\n");
        html.append("}\n");

        html.append("</style>\n");
        html.append("</head>\n");
        html.append("<body>\n");

        html.append("<div class=\"container\">\n");

        // 如果有获胜者，显示获胜信息
        if (winner != null) {
            html.append("    <div class=\"winner\">").append(winner).append(" 获胜！</div>\n");
        }

        html.append("    <div class=\"battlefield\">\n");

        // 指挥官A的单位
        html.append("        <div class=\"team\">\n");
        html.append("            <div class=\"team-title\">指挥官 A</div>\n");
        html.append("            <div class=\"units\">\n");

        if (commanderA != null) {
            for (Unit unit : commanderA.getUnits()) {
                html.append(generateUnitHtml(unit, "A"));
            }
        }

        html.append("            </div>\n");
        html.append("        </div>\n");

        // 指挥官B的单位
        html.append("        <div class=\"team\">\n");
        html.append("            <div class=\"team-title\">指挥官 B</div>\n");
        html.append("            <div class=\"units\">\n");

        if (commanderB != null) {
            for (Unit unit : commanderB.getUnits()) {
                html.append(generateUnitHtml(unit, "B"));
            }
        }

        html.append("            </div>\n");
        html.append("        </div>\n");
        html.append("    </div>\n");

        // 状态区域
        html.append("    <div class=\"status-area\">\n");

        if (commanderA != null && commanderB != null) {
            html.append("指挥官 A 的单位:\n");
            for (Unit unit : commanderA.getUnits()) {
                html.append(unit.getName())
                    .append(" - 健康值: ")
                    .append(unit.getHealth())
                    .append("\n");
            }

            html.append("\n指挥官 B 的单位:\n");
            for (Unit unit : commanderB.getUnits()) {
                html.append(unit.getName())
                    .append(" - 健康值: ")
                    .append(unit.getHealth())
                    .append("\n");
            }
        }

        html.append("    </div>\n");
        html.append("</div>\n");

        html.append("</body>\n");
        html.append("</html>");

        return html.toString();
    }

    private String generateUnitHtml(Unit unit, String team) {
        StringBuilder unitHtml = new StringBuilder();
        unitHtml.append("                <div class=\"unit\">\n");

        // 根据单位类型选择图像
        String imagePath = "";
        if (unit.getName().startsWith("战士1")) {
            imagePath = "./image/战士1.png";
        } else if (unit.getName().startsWith("法师1")) {
            imagePath = "./image/法师1.png";
        } else if (unit.getName().startsWith("战士2")) {
            imagePath = "./image/战士2.png";
        } else if (unit.getName().startsWith("法师2")) {
            imagePath = "./image/法师2.png";
        }

        unitHtml.append("                    <img src=\"").append(imagePath).append("\" class=\"unit-image\" alt=\"").append(unit.getName()).append("\">\n");
        unitHtml.append("                    <div class=\"unit-name\">").append(unit.getName()).append("</div>\n");
        unitHtml.append("                    <div class=\"health-bar\">\n");
        unitHtml.append("                        <div class=\"health-fill\" style=\"width: ").append(unit.getHealth()).append("%\"></div>\n");
        unitHtml.append("                        <div class=\"health-text\">").append(unit.getHealth()).append("/100</div>\n");
        unitHtml.append("                    </div>\n");
        unitHtml.append("                </div>\n");

        return unitHtml.toString();
    }
}
