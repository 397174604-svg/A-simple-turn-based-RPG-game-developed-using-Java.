//用于逻辑
import java.util.ArrayList;//创建动态数组
import java.util.List;//接口，定义了操作数据的方法
import java.util.Random;//生成随机数
import java.util.Scanner;//读取用户输入
import javax.swing.*;

// Unit类，表示部队单位
class Unit {
    private String name;      // 单位名称
    private int health;       // 健康值
    private int attackPower;  // 攻击力

    // 构造方法
    public Unit(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
    }

    // 攻击目标
    public void attack(Unit target) {
        if (target.health > 0) {
            target.health -= this.attackPower; // 减少目标健康值
            if (target.health < 0) {
                target.health = 0; // 确保健康值不会为负
            }
        }
    }

    // 获取健康值
    public int getHealth() {
        return health;
    }

    // 获取单位名称
    public String getName() {
        return name;
    }
    public int getattackPower(){
        return attackPower;
    }

    // 检查单位是否存活
    public boolean isAlive() {
        return health > 0;
    }
}

// Commander类，表示指挥官
class Commander {
    private String name;            // 指挥官名称
    private List<Unit> units;       // 指挥的部队
    private Random random;
    private Unit attacker;         //用于战斗模式选择if语句中
    private Unit target;

    // 构造方法
    public Commander(String name) {
        this.name = name;
        this.units = new ArrayList<>();//创建了一个新的ArrayList对象,Arraylis支持动态数组功能,允许运行是增,减元素个数,无需提前设定数组的大小
        this.random = new Random();//初始化random,生成了随机数
    }

    // 添加单位
    public void addUnit(Unit unit) {
        units.add(unit);
    }
    // 获取指挥官名称
    public String getName() {
        return name;
    }
    // 获取单位列表
    public List<Unit> getUnits() {
        return units;
    }

    // 随机攻击方法
    public void attack(Commander enemyCommander) {  //方法重载
        if (units.isEmpty()) {//检测本方单位是否为空,.isEmpty()用于检测列表是否为空
            return;
        }

        //随机产生己方攻击者
        int attackerIndex = random.nextInt(units.size());// random.nextInt(units.size())随机生成在0(包含)--unitself.size(不包含)之间的数
        attacker = units.get(attackerIndex);//在列表units中获取get(引索)中的元素
        // 随机选择敌方单位作为攻击目标 target：目标
        int targetIndex = random.nextInt(enemyCommander.units.size());
        target = enemyCommander.units.get(targetIndex);

        // 输出攻击信息
        System.out.println(attacker.getName() + " 攻击了 " + target.getName() +
                " 对其造成了 " + attacker.getattackPower() + "点伤害!");
        //执行攻击攻击动作
        attacker.attack(target);//引用Unit类中的 attack方法----------------------------------------------------------------------------------

        // 如果目标单位被击败，则将其从敌方单位列表中移除
        if (!target.isAlive()) { //Unit类中的方法，判断是否存活
            System.out.println(target.getName() + " 被击败！");
            enemyCommander.units.remove(target);
        }

        // 输出当前健康值
        if (units.isEmpty()) {//.isEmpty()判断列表中是否为空，等价于units.size()==0
            System.out.println("当前" + getName() + " 阵营无存活单位,"+enemyCommander.getName()+" 阵营胜利！");
        } else {
            System.out.println("当前" + getName() + " 阵营健康值: ");
            for (int i = 0; i < units.size(); i++) {
                System.out.println(units.get(i).getName() + " = " + units.get(i).getHealth());
            }
        }
        if (enemyCommander.units.size()==0) {
            System.out.println("当前" + enemyCommander.getName() + " 阵营无存活单位，"+getName()+" 阵营胜利！");
        } else {
            System.out.println("当前" + enemyCommander.getName() + " 阵营健康值: ");
            for (int i = 0; i < enemyCommander.units.size(); i++) {
                System.out.println(enemyCommander.units.get(i).getName() + " = " + enemyCommander.units.get(i).getHealth());
            }
            System.out.println();
        }
    }

    //手动攻击方法
    public void attack2(Commander enemyCommander) {

        if (units.isEmpty()) {//检测本方单位是否为空,.isEmpty()用于检测列表是否为空
            return;
        }

        //手动选择己方攻击者
        Scanner scanner = new Scanner(System.in);
        for (int i=0;i< units.size();i++){

                    System.out.println("请选择己方攻击者：输入"+(i+1)+"选择"+units.get(i).getName());
        }

        boolean validInput = false;//用于安全性检测，是否输入正确

        while (!validInput) {
            int gjz = scanner.nextInt();
        if(gjz<=units.size() && gjz>0){ //equals是用于判读字符串是否一致，注意字符串""
            attacker = units.get(gjz-1);
            validInput = true; // 输入有效，退出循环
        }else{
            System.out.println("输入无效，请重新输入");
        }
        }
        //手动选择被攻击者
        Scanner scanner1 = new Scanner(System.in);
        for (int i=0;i< enemyCommander.units.size();i++){

            System.out.println("请选择敌方单位：输入"+(i+1)+"选择"+enemyCommander.units.get(i).getName());
        }

        boolean validInput1 = false;//用于安全性检测，是否输入正确

        while (!validInput1) {
            int bgjz = scanner1.nextInt();//用于读取用户输入的整形
            if (bgjz<=enemyCommander.units.size() && bgjz>0 ) { //equals是用于判读字符串是否一致，注意字符串""
                target = enemyCommander.units.get(bgjz-1);
                validInput1 = true; // 输入有效，退出循环
            }else {
                System.out.println("输入无效，请重新输入");
            }
        }
        // 输出攻击信息
        System.out.println(attacker.getName() + " 攻击了 " + target.getName() +
                " 对其造成了 " + attacker.getattackPower() + "点伤害!");

        //执行攻击攻击动作
        attacker.attack(target);//引用Unit类中的 attack方法----------------------------------------------------------------------------------

        // 如果目标单位被击败，则将其从敌方单位列表中移除
        if (!target.isAlive()) {
            System.out.println(target.getName() + " 被击败！");
            enemyCommander.units.remove(target);
        }

        // 输出当前健康值
        if (units.isEmpty()) {//.isEmpty()判断列表中是否为空，等价于units.size()==0
            System.out.println("当前" + getName() + " 阵营无存活单位,"+enemyCommander.getName()+" 阵营胜利！");
        } else {
            System.out.println("当前" + getName() + " 阵营健康值: ");
            for (int i = 0; i < units.size(); i++) {
                System.out.println(units.get(i).getName() + " = " + units.get(i).getHealth());
            }
        }
        if (enemyCommander.units.size()==0) {
            System.out.println("当前" + enemyCommander.getName() + " 阵营无存活单位，"+getName()+" 阵营胜利！");
        } else {
            System.out.println("当前" + enemyCommander.getName() + " 阵营健康值: ");
            for (int i = 0; i < enemyCommander.units.size(); i++) {
                System.out.println(enemyCommander.units.get(i).getName() + " = " + enemyCommander.units.get(i).getHealth());
            }
            System.out.println();
        }
    }
}

// Battlefield类，用于管理战斗场景
class Battlefield {
    private Commander commanderA; // 指挥官 A
    private Commander commanderB; // 指挥官 B

    // 构造方法
    public Battlefield(Commander commanderA, Commander commanderB) {
        this.commanderA = commanderA;
        this.commanderB = commanderB;
    }

    // 获取指挥官 A
    public Commander getCommanderA() {
        return commanderA;
    }

    // 获取指挥官 B
    public Commander getCommanderB() {
        return commanderB;
    }

    // 开始战斗
    public void startBattle(BattleRenderer renderer) {
        new Thread(() -> {//开启双线程
            Scanner scanner = new Scanner(System.in);
            System.out.println("请选择交互模式：输入 1.自动战斗、2.手动战斗");
            boolean validInput = false;//用于安全性检测，是否输入正确
            while (!validInput) {
                String ms = scanner.nextLine();//读取用户输入

                if (ms.equals("1")) {
                    while (true) {
                        // 指挥官 A 攻击
                        commanderA.attack(commanderB);//自动攻击方法
                        renderer.updateBattleState(commanderA, commanderB); // 更新渲染状态
                        if (commanderB.getUnits().isEmpty()) {
                            renderer.showBattleResult(commanderA.getName() + " 获胜！");
                            break;
                        }

                        // 指挥官 B 攻击
                        commanderB.attack(commanderA);
                        renderer.updateBattleState(commanderA, commanderB); // 更新渲染状态
                        if (commanderA.getUnits().isEmpty()) {
                            renderer.showBattleResult(commanderB.getName() + " 获胜！");
                            break;
                        }

                        // 休眠一段时间以使战斗过程可视化
                        try {
                            Thread.sleep(1000); // 暂停1秒
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    validInput = true;

                } else if (ms.equals("2")) {
                    while (true) {
                        // 指挥官 A 攻击
                        commanderA.attack2(commanderB);
                        renderer.updateBattleState(commanderA, commanderB); // 更新渲染状态
                        if (commanderB.getUnits().isEmpty()) {
                            renderer.showBattleResult(commanderA.getName() + " 获胜！");
                            break;
                        }
                        System.out.println("轮到敌方回合");
                        Scanner scanner2 = new Scanner(System.in);
                        System.out.println("按回车键继续...");
                        // 等待用户输入回车
                        scanner2.nextLine();//含义是等待读取用户一行文本

                        try {
                            Thread.sleep(1000); // 暂停1秒
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        // 指挥官 B 攻击
                        commanderB.attack(commanderA);
                        renderer.updateBattleState(commanderA, commanderB); // 更新渲染状态
                        if (commanderA.getUnits().isEmpty()) {
                            renderer.showBattleResult(commanderB.getName() + " 获胜！");
                            break;
                        }

                        // 休眠一段时间以使战斗过程可视化
                        try {
                            Thread.sleep(1000); // 暂停1秒
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    validInput = true;

                } else {
                    System.out.println("输入无效指令，请重新输入");
                }
            }

        }).start();
    }
}

// 主类，不再继承JFrame，而是使用BattleRenderer接口
public class MilitaryBattleGame {
    private BattleRenderer renderer;
    private Battlefield battlefield;
    private Random random;

    // 构造方法，接受渲染器类型参数
    public MilitaryBattleGame(String rendererType) {
        random = new Random();
        
        // 根据用户选择创建渲染器
        if ("html".equalsIgnoreCase(rendererType)) {
            renderer = new HtmlRenderer();
        } else {
            renderer = new SwingRenderer();
        }
        
        // 初始化渲染器
        renderer.initialize();
    }

    public void startGame() {
        Commander commanderA = new Commander("指挥官 A");
        commanderA.addUnit(new Unit("战士1", 100, 20));
        commanderA.addUnit(new Unit("法师1", 100, 50));

        Commander commanderB = new Commander("指挥官 B");
        commanderB.addUnit(new Unit("战士2", 100, 20));
        commanderB.addUnit(new Unit("法师2", 100, 50));

        battlefield = new Battlefield(commanderA, commanderB);
        renderer.updateBattleState(commanderA, commanderB);
        battlefield.startBattle(renderer);
    }

    public static void main(String[] args) {
        // 提示用户选择渲染器类型
        String rendererType = JOptionPane.showInputDialog(
            null, 
            "请选择显示模式：\n输入 'swing' 使用图形界面\n输入 'html' 使用HTML输出", 
            "选择显示模式", 
            JOptionPane.QUESTION_MESSAGE
        );
        
        // 如果用户取消，默认使用Swing
        if (rendererType == null || rendererType.trim().isEmpty()) {
            rendererType = "swing";
        }
        
        MilitaryBattleGame game = new MilitaryBattleGame(rendererType);
        game.startGame();
    }
}