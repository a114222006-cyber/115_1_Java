# 第九週 AI 使用與驗證紀錄

姓名／學號：黃于甄／A114222006  
工具及來源：ChatGPT（chatgpt.com 對話，2026-12-08 至 2026-12-09）

## 一、AI 使用與驗證紀錄

| 來源與目的 | 人工草案與 Prompt 摘要 | 回覆摘要與採納理由 | 人工驗證與最小修正 |
|---|---|---|---|
| 課堂模擬審查：共用報表的參數設計 | 呼叫者為 SampleReportDemo，必要操作為讀取探測車與樣本盒的樣本數。我規劃使用無參數且回傳整數的 getSamples() 方法，限制為讀取時不能改變物件狀態。驗收案例為重型探測車、樣本盒及空樣本盒，預期樣本數分別為 6、4、0。 | 若使用 Rover 作為報表的參數型態，雖然能接收探測車，但無法接收沒有繼承 Rover 的 SampleTray。因此應使用 SampleSource 共同介面，讓不同種類的物件都能使用同一個報表方法。 | 預測：使用 Rover 作為參數時，探測車可以傳入，但樣本盒無法傳入。最小修正為將參數型態改成 SampleSource，並讓 Rover 與 SampleTray 實作介面。預期重測結果為 6、4、0 三行。課堂實際審查與驗證結果依本人紀錄補充。 |
| 真實 AI：ChatGPT，確認本週作業範圍 | 提供老師給的全部 12 個 Java 程式，詢問 AI 哪些檔案需要修改，並要求按照 TODO 順序逐步提供程式，每完成一項後才進入下一項。 | 採納。確認需要修改 StandardRover、Rover、SampleSource、SampleTray、SampleReport、SampleReportDemo 共六個檔案，其餘六個程式維持原樣。理由：本週重點為抽象類別與介面，不需要重新撰寫前幾週已完成的行動規則。 | 預期：修改範圍與老師標註的 TODO 一致。實際：對照各檔案的 TODO 註解，確認六個待修改檔案及七個實作步驟。 |
| 真實 AI：ChatGPT，完成 TODO 1（StandardRover.java） | 詢問如何覆寫 exploreYield()，使一般探測車每次探索取得 2 份樣本，並保留原本的建構子及繼承關係。 | 採納。使用 protected int exploreYield() 並回傳 2，加上 @Override。理由：方法名稱、回傳型態及存取權限與父類別一致，且不需要重寫探索流程。 | 預期：一般車探索一次取得 2 份樣本，重型車仍取得 3 份樣本。程式證據：StandardRover 的 exploreYield() 回傳 2，HeavyRover 的 exploreYield() 回傳 3。 |
| 真實 AI：ChatGPT，完成 TODO 2（Rover.java） | 詢問如何將 Rover 改為抽象類別，以及如何修改 exploreYield()，同時保留原本能源、樣本及行動規則。 | 採納。將類別宣告改為 public abstract class Rover，並將原本具有方法主體的 exploreYield() 改為 protected abstract int exploreYield();。理由：Rover 只負責共同流程，實際探索產量應由具體子類別決定。 | 預期：不能直接使用 new Rover() 建立物件，但仍可使用 Rover 型態的變數操作 StandardRover 與 HeavyRover。程式證據：兩個子類別皆已覆寫 exploreYield()，Mission 與 CompareMissions 不需修改。 |
| 真實 AI：ChatGPT，完成 TODO 3a（SampleSource.java） | 詢問如何建立探測車與樣本盒共同使用的介面，讓報表能取得樣本數而不修改物件狀態。 | 採納。在 SampleSource 中宣告 int getSamples();。理由：介面只需要規定共同的讀取能力，不需要保存資料或提供方法主體。 | 預期：SampleSource 提供共同的樣本讀取方法。實際：一開始誤將介面程式碼貼入 SampleReport.java，出現公開介面與檔案名稱不一致的錯誤。最小修正為還原 SampleReport.java，並將介面程式碼移至 SampleSource.java。 |
| 真實 AI：ChatGPT，完成 TODO 3b（Rover.java） | 詢問如何讓 Rover 實作 SampleSource，並利用原本已存在的 getSamples() 方法，避免重複撰寫程式。 | 採納。加入 implements SampleSource，並在既有的 getSamples() 上加入 @Override。理由：Rover 原本就具備讀取樣本數的能力，不需要新增重複的欄位或方法。 | 預期：Rover 及其子類別都具備 SampleSource 的能力。實際：@Override 曾出現錯誤，SampleReport 也出現找不到 getSamples() 的問題。依 AI 建議重新檢查 SampleSource 的方法宣告及檔案內容，修正後確認問題已解決。 |
| 真實 AI：ChatGPT，完成 TODO 3c（SampleTray.java） | 詢問如何讓沒有繼承 Rover 的 SampleTray 實作共同介面，同時保留原本的 final 樣本欄位與建構子。 | 採納。加入 implements SampleSource，並新增 public int getSamples()，回傳 samples。理由：樣本盒不需要繼承探測車，只需要遵守相同的介面約定。 | 預期：SampleTray(4) 回傳 4，SampleTray(0) 回傳 0，讀取過程不改變樣本數。程式證據：samples 維持 private final，getSamples() 只回傳欄位數值。 |
| 真實 AI：ChatGPT，完成 TODO 4（SampleReport.java） | 詢問如何建立共用的 static print 方法，使一般車、重型車與樣本盒都能使用相同的報表方法。 | 採納。使用 public static void print(SampleSource source)，透過 source.getSamples() 取得樣本數。理由：使用介面型態作為參數，可以避免依照物件種類分別撰寫方法，也不需要使用 if 或 instanceof 判斷車種。 | 預期：三種實作 SampleSource 的物件皆可傳入同一方法。程式證據：print() 的參數為 SampleSource，而非 Rover 或 SampleTray。報表只讀取樣本數，不修改來源物件。 |
| 真實 AI：ChatGPT，完成 TODO 4（SampleReportDemo.java） | 詢問如何使用同一個報表方法依序讀取 heavy、tray、empty，並移除原本「尚未完成」的提示文字。 | 採納。依序呼叫 SampleReport.print(heavy)、SampleReport.print(tray)、SampleReport.print(empty)。理由：三個物件都具備 SampleSource 的能力，可以使用同一個方法印出樣本數。 | 預期：重型車執行兩次探索後取得 6 份樣本，第三個掃描指令被略過，另外兩個樣本盒分別為 4 與 0。已於另一個 ChatGPT 對話中進行測試，實際執行結果：與預期相符。 |
| 真實 AI：ChatGPT，整體編譯與錯誤診斷 | 完成所有 TODO 後，詢問如何在 Mac 的 VS Code 終端機編譯及執行 Java 程式。 | 部分採納。AI 最初提供的編譯指令包含 starter 資料夾，但我已將全部 12 個 Java 檔案集中放在 homework，因此原本的指令不適用。確認資料夾結構後，改為只編譯 homework 內的 Java 程式，並將編譯結果輸出至 out。 | 預期：只編譯 homework，避免同名類別衝突。實際：第一次編譯出現 file not found: starter/HeavyRover.java，後續執行出現 ClassNotFoundException。最小修正為移除 starter 路徑，改用 javac -encoding UTF-8 -d out homework/*.java。後續已在另一個 ChatGPT 對話中進行測試，實際執行結果：與預期相符。 |

## 二、本人預測與人工判斷

### E1：抽象類別與抽象方法

本人預測：若將 Rover 改為抽象類別，並將 exploreYield() 改為抽象方法，但 StandardRover 沒有覆寫 exploreYield()，則 StandardRover 將無法正常編譯。

理由：StandardRover 是具體類別，必須實作從父類別繼承的抽象方法。因此應先完成 StandardRover 的 TODO 1，再將 Rover 改為抽象類別，避免因缺少抽象方法實作而造成編譯錯誤。

完成後，一般探測車的探索產量為 2，重型探測車的探索產量為 3，而共同的扣除能源、增加樣本及計算行動次數等流程仍由 Rover 負責。

### E2：共同介面與報表參數

本人預測：若 SampleReport 的 print() 方法將參數宣告為 Rover，則可以接收 StandardRover 與 HeavyRover，但無法接收 SampleTray。

理由：SampleTray 並不是 Rover 的子類別，因此不能直接當成 Rover 傳入方法。若將參數改為 SampleSource，並讓 Rover 與 SampleTray 都實作該介面，就可以使用同一個方法讀取不同物件的樣本數。

因此，報表只需要知道來源具備 getSamples() 的能力，不需要知道物件的實際種類，也不需要修改來源物件的狀態。

### E3：任務執行結果預測

依照腳本 {1, 1, 2} 推算：

一般探測車第一次探索消耗 6 格能源並取得 2 份樣本，第二次探索再取得 2 份樣本，此時能源剩下 8 格、樣本數為 4，尚未達標，因此繼續執行掃描，消耗 2 格能源並取得 1 份樣本，最後能源為 6、樣本數為 5、行動次數為 3。

重型探測車第一次探索取得 3 份樣本，第二次探索再取得 3 份樣本，此時樣本數已達到 6，符合任務成功條件，因此第三個掃描指令不會執行，也不會進入任務日誌。最後能源為 8、樣本數為 6、行動次數為 2、略過指令為 1。

因此，SampleReportDemo 的三個樣本來源預期分別印出 6、4、0。

## 三、TODO 1～4 補強 Prompt

我的 Java 第九週作業共有四個 TODO：StandardRover 覆寫 exploreYield()、Rover 改為抽象類別與抽象方法、建立 SampleSource 介面並讓 Rover 與 SampleTray 實作，以及建立共用的 SampleReport 報表方法。請依照我提供的完整程式，按照 TODO 1～4 的順序逐步說明修改位置與理由，等我確認完成後再進入下一題，不要修改老師已完成的程式邏輯。請比較抽象類別與介面的差異，並說明為什麼 SampleReport 應使用 SampleSource 而非 Rover 作為參數。每題都要提供預期結果，讓我能透過 SampleReportDemo、CompareMissions 與 HeavyRoverTry 進行驗證。若發生編譯或執行錯誤，請先確認方法簽名、介面宣告、檔案名稱及資料夾路徑，再提出最小修正方式。

prompt
![TODO1 — StandardRover.java](https://picgocloud.com/m/vgrf38qv/bd1683ca-a909-43a7-ac07-7c2080688d3a.png)
![TODO2 — Rover.java 抽象類別與方法](https://picgocloud.com/m/vgrf38qv/0b52e59c-1b58-430a-9fb5-d8a514a62a3c.png)
![TODO3a — SampleSource.java](https://picgocloud.com/m/vgrf38qv/42c9e84c-038b-4344-b22c-063f07bde4bb.png)
![TODO3b — Rover.java 實作介面](https://picgocloud.com/m/vgrf38qv/4d89f12b-3366-4097-b86b-afc57f7d29c5.png)
![TODO3c — SampleTray.java](https://picgocloud.com/m/vgrf38qv/69de1970-6f2a-4664-b6fb-80e4d15193ba.png)
![TODO4-1 — SampleReport.java](https://picgocloud.com/m/vgrf38qv/e4293ac3-9acb-4f42-81f2-bd9ba53f06e7.png)
![TODO4-2 — SampleReportDemo.java](https://picgocloud.com/m/vgrf38qv/5a6aaf48-d2af-43fb-9d01-8101a5d6f844.png)
terminal
![SRD、CM](https://picgocloud.com/m/vgrf38qv/46d87756-a243-4bdb-9b29-8f5169115ce2.png)
![HeavyRoverTry](https://picgocloud.com/m/vgrf38qv/3d948a24-55f4-496b-aae3-7a7c13f3ebb3.png)

