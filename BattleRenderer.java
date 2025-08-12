import java.util.List;

// BattleRenderer接口，定义渲染战斗场景的方法
public interface BattleRenderer {
    // 初始化渲染器
    void initialize();

    // 更新战斗状态
    void updateBattleState(Commander commanderA, Commander commanderB);

    // 显示战斗结果
    void showBattleResult(String winner);

    // 清理资源
    void cleanup();
}
