/**
 * @date 2026-11-29
 * @author 黃于甄
 * @project 115_1_Java / 115_11_27 HeavyRover
 *
 * problem:  重型探測車（extends Rover），探索一次得 3 份樣本（一般車得 2 份），
 *           並且能鑽探；任務腳本可以下指令 4 觸發鑽探。
 * interface: HeavyRover(int energy, int samples)
 *            exploreYield / execute / getDrillCount / drill
 * strategy: 覆寫 exploreYield() 固定回傳 3，沿用 Rover 的探索流程；
 *           覆寫 execute()，指令 4 交給 drill()，其他指令用 super.execute 交回父類別；
 *           drill() 自行檢查停止與能源，成功才更新能源、樣本、行動次數與鑽探次數。
 *
 * By claude
 */
public class HeavyRover extends Rover {
    // DRILL_COST：鑽探一次消耗的能源格數。
    public static final int DRILL_COST = 8;
    // DRILL_YIELD：鑽探一次取得的樣本份數。
    public static final int DRILL_YIELD = 3;

    // drillCount：這台重型車成功鑽探的次數；是子類別自己才有的欄位。
    // 能源、樣本、行動次數由父類別 Rover 保存，這裡不再重複宣告。
    private int drillCount;

    // 建構子：能源與樣本交給父類別 Rover 保存，鑽探次數從 0 開始。
    public HeavyRover(int energy, int samples) {
        super(energy, samples);
        drillCount = 0;
    }

    // TODO 2：覆寫探索產量，固定回傳 3。
    // 只回傳產量，不額外扣能源、增加樣本或計次。
    @Override
    protected int exploreYield() {
        return 3;
    }

    // TODO 4：覆寫 execute(int command)，讓任務腳本可以下指令 4（鑽探）。
    // 指令 4 交給 drill()；其他指令交回父類別原本的 execute 處理。
    @Override
    public String execute(int command) {
        if (command == 4) {
            return drill();
        }
        return super.execute(command);
    }

    // getDrillCount：回傳成功鑽探的次數。
    public int getDrillCount() { return drillCount; }

    // drill：鑽探一次，回傳結果字串（「成功」「能源不足」或「任務已停止」）。
    // 這條路不經過父類別 execute 的停止檢查，所以要自行檢查停止；只有成功才更新狀態。
    public String drill() {
        if (isStopped()) { return "任務已停止"; }
        if (!spendEnergy(DRILL_COST)) { return "能源不足"; }
        addSamples(DRILL_YIELD);
        countAction();
        drillCount++;
        return "成功";
    }
}