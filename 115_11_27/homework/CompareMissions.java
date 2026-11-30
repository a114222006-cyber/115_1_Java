/**
 * @date 2026-11-29
 * @author 黃于甄
 * @project 115_1_Java / 115_11_27 CompareMissions
 *
 * problem:  比較一般探測車與重型探測車執行同一份任務腳本的結果；
 *           兩台車都用 Rover 型態的變數操作，同樣的 Mission 程式會因實際車種得到不同產量。
 * interface: main(String[] args)
 *            show(String label, Rover rover, Mission mission, int scriptLength)
 * strategy: 固定腳本 {1, 1, 2}，每台車各配一個新的 Mission、各 run 一次；
 *           一般車用 new Rover，重型車用 new HeavyRover，變數型態都宣告為 Rover（多型），
 *           執行後呼叫 show 印出報表。
 *
 * By claude
 */
public class CompareMissions {
    // main：程式進入點。準備固定腳本 {1, 1, 2}，讓兩台新車各執行一次任務並印出報表。
    public static void main(String[] args) {
        int[] script = {1, 1, 2};

        // TODO 3：一般車與重型車各建立 Rover 型態參考、新車與新 Mission，各 run 同一份 script 一次。
        Rover normal = new Rover(20, 0);
        Mission normalMission = new Mission(normal);
        normalMission.run(script);
        show("一般探測車", normal, normalMission, script.length);

        Rover heavy = new HeavyRover(20, 0);
        Mission heavyMission = new Mission(heavy);
        heavyMission.run(script);
        show("重型探測車", heavy, heavyMission, script.length);
    }

    // show：印出一台車的完整報表：標題、任務回放、指令次數、摘要、最終狀態與電量百分比。
    // 已提供；這裡不判斷車種，也不執行行動，只讀取資料。
    static void show(String label, Rover rover, Mission mission, int scriptLength) {
        System.out.println("=== " + label + " ===");
        MissionLog.printReplay(mission);
        System.out.println("指令次數[0..3]="
                + java.util.Arrays.toString(mission.countCommands()));
        MissionLog.printSummary(scriptLength, mission);
        System.out.println("最終能源=" + rover.getEnergy()
                + ", 樣本數=" + rover.getSamples()
                + ", 行動次數=" + rover.getActionCount()
                + " -> " + mission.getOutcome());
        System.out.println("電量百分比=" + rover.getEnergy() / 20.0 * 100);
    }
}