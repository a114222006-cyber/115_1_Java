// 類別：Rover（探測車的共同部分，第 9 週起始版本）
// 意義：所有探測車共有的狀態（能源、樣本、行動次數）、行動規則與探索流程。
// 作用：本週要把它改成抽象類別，並宣告實作 SampleSource 介面。
// 建構契約保持 energy 0..20、samples >= 0，不自動修正契約外參數。
// TODO 2：完成 StandardRover 的覆寫後，將 Rover 與產量方法改為抽象。
// TODO 3b：宣告實作 SampleSource，讓編譯器檢查既有樣本讀取方法。

public abstract class Rover implements SampleSource {

    // energy：目前能源格數（0～20）。
    private int energy;

    // samples：目前已收集的樣本數。
    private int samples;

    // actionCount：成功行動的次數。
    private int actionCount;

    // 建構子
    public Rover(int energy, int samples) {
        this.energy = energy;
        this.samples = samples;
        actionCount = 0;
    }

    // getEnergy：回傳目前能源。
    public int getEnergy() { return energy; }

    // getSamples：回傳目前樣本數。
    @Override
    public int getSamples() { return samples; }

    // getActionCount：回傳成功行動次數。
    public int getActionCount() { return actionCount; }

    // isSuccess：樣本數是否已達 5 份。
    public boolean isSuccess() { return samples >= 5; }

    // isExhausted：能源是否已經用完。
    public boolean isExhausted() { return energy == 0; }

    // isStopped：成功或耗盡任一成立就停止。
    public boolean isStopped() {
        return isSuccess() || isExhausted();
    }

    // execute：執行指令並回傳結果字串。
    public String execute(int command) {
        if (isStopped()) { return "任務已停止"; }
        switch (command) {
            case 1: return explore();
            case 2: return scan();
            case 3: return charge();
            case 0: return "返回";
            default: return "無效指令";
        }
    }

    // spendEnergy：嘗試扣除 amount 格能源。
    protected boolean spendEnergy(int amount) {
        if (amount <= 0 || amount > energy) {
            return false;
        }
        energy -= amount;
        return true;
    }

    // addSamples：增加 amount 份樣本。
    protected void addSamples(int amount) {
        if (amount > 0) { samples += amount; }
    }

    // countAction：成功行動次數加 1。
    protected void countAction() {
        actionCount++;
    }

    // TODO 2：將探索產量改為抽象方法。
    // 由各子類別自行決定探索一次取得幾份樣本。
    protected abstract int exploreYield();

    // explore：探索，消耗 6 格能源。
    private String explore() {
        if (!spendEnergy(6)) { return "能源不足"; }
        addSamples(exploreYield());
        countAction();
        return "成功";
    }

    // scan：掃描，消耗 2 格能源，增加 1 份樣本。
    private String scan() {
        if (!spendEnergy(2)) { return "能源不足"; }
        addSamples(1);
        countAction();
        return "成功";
    }

    // charge：充電，增加 5 格能源，最多 20 格。
    private String charge() {
        if (energy == 20) { return "能源已滿"; }
        energy += 5;
        if (energy > 20) { energy = 20; }
        actionCount++;
        return "成功";
    }
}
