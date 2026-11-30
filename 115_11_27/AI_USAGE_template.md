# 第八週AI使用與驗證紀錄

姓名／學號：黃于甄／A114222006
工具及來源：Claude（claude.ai 對話，2026-11-29 至 2026-11-30）

## 精簡紀錄

| 步驟 | 使用目的與Prompt摘要（來源：Claude 對話） | 採納／拒絕與理由 | 本人驗證：預期與實際 |
|---|---|---|---|
| 1 | 先理解題目。貼上 starter 的程式，問 AI：老師給的作業還有哪裡要改？ | 採納。找出四個 TODO：Rover 的 TODO 1、HeavyRover 的 TODO 2 與 TODO 4、CompareMissions 的 TODO 3；drill() 是第七週已完成，不用動。 | 預期：TODO 數量與 starter 註解一致。實際：對照 starter 各檔的 TODO 註解，相符。 |
| 2 | 確認方法簽名。AI 一開始沒看到 Rover.java 就猜簽名，我改為貼出 Rover、Mission 等完整程式，請它依實際內容確認。 | 部分採納。AI 原本寫 `public int exploreYield()`，看過 Rover 後改成 `protected int exploreYield()`，與父類別一致；execute 回傳 String 由 DrillMissionTry 確認。理由：覆寫的簽名要與父類別一致，權限不縮小。 | 預期：加上 @Override 可編譯。實際：編譯成功，無錯誤訊息。 |
| 3 | 完成 Rover 的 TODO 1。問 AI：為什麼只改 Rover 的 explore，HeavyRover 的探索產量就會變？ | 採納。把 `addSamples(2)` 改成 `addSamples(exploreYield())`，其餘流程不動。理由：若不改，子類別覆寫 exploreYield 也不會有效果。 | 預期：一般車探索得 2 份，重型車得 3 份。實際：DrillMissionTry 重型車任務後狀態 6/6/2/1，一般車 14/2/1，皆相符。 |
| 4 | 完成 HeavyRover 的 TODO 2、TODO 4。問 AI：execute 覆寫要怎麼寫，才不用重抄父類別的 switch？ | 採納。指令 4 交給 drill()，其他指令用 `super.execute(command)` 交回父類別。理由：不重複父類別規則，也不修改 Rover 與 Mission。 | 預期：指令 4 得「成功」；能源不足得「能源不足」；已達標得「任務已停止」；無效指令 9 仍是「無效指令」。實際：DrillMissionTry 全部「相符」。 |
| 5 | 完成 CompareMissions 的 TODO 3，並請 AI 先推算預期結果。 | 採納，並更正一處。AI 一度說重型車後面的掃描「會被拒絕」，對照 Mission.run 後發現是「被略過」（達標就停止，不進日誌）。理由：run 在每一步前先檢查 isStopped。 | 預期：腳本 {1,1,2}，一般車能源 6、樣本 5、行動 3；重型車能源 8、樣本 6、行動 2、略過 1。實際：一般車 6/5/3、步數 3、略過 0、電量 30.0；重型車 8/6/2、步數 2、略過 1、電量 40.0，皆任務成功，與預期相符。 |
| 6 | 整體驗證。第一次在 VS Code 執行 DrillMissionTry，出現多行「不符」，問 AI 原因。 | 採納 AI 的診斷：VS Code 開的是整個 115_1_Java-main，ai、starter、homework 等資料夾有同名類別（Problems 面板顯示「The type HeavyRover is already defined」），執行時載入了舊的編譯結果。改成在終端機進入 homework 資料夾，只編譯並執行該資料夾的檔案，輸出放到 out/。 | 預期：全部「相符」。實際：VS Code 第一次，重型車指令 4 得「無效指令」、狀態 14/2/1/0，共 4 行不符；改用 `javac -encoding UTF-8 -d out *.java` 與 `java -cp out DrillMissionTry` 後，全部相符。 |
| 7 | 執行 HeavyRoverTry，出現 2 行「不符」，問 AI 原因。 | 採納 AI 的分析：實際值 6/6/2/1 正確（鑽探 3 份＋探索 3 份），不符的是預期值 6/5/2/1，那是第七週舊版檢查程式的算法（探索只得 2 份）。處理方式：把檢查程式的預期值改成 6/6/2/1，並用 `-d out` 重新編譯，確保執行的是新的 class。 | 預期：改完並重新編譯後全部「相符」。實際：用 `java -cp out HeavyRoverTry` 重跑，所有項目皆「相符」（探索後 6/6/2/1、完成後狀態維持 6/6/2/1 都與預期一致）。 |


本人E1預測：若只在 HeavyRover 覆寫 exploreYield() 回傳 3，但 Rover.explore() 仍寫 addSamples(2)，重型車探索一次仍然只得 2 份樣本。理由：explore() 沒有呼叫 exploreYield()，覆寫的方法不會被執行，多型要生效，父類別必須透過可覆寫的方法取得產量。依此推算，腳本 {1, 1, 2} 的重型車會是樣本 2+2+1=5、行動 3 次、步數 3、略過 0，結果會和一般車一樣，看不出差異。

![TODO1](https://picgocloud.com/m/vgrf38qv/1ba84de8-d45b-42dd-9db6-0a501a038487.png)
![TODO2](https://picgocloud.com/m/vgrf38qv/2dc614c3-164b-4252-908d-d28d6c06c22f.png)
![TODO2](https://picgocloud.com/m/vgrf38qv/de5465c4-1feb-4c0d-ad43-fd28384dd9df.png)
![TODO4](https://picgocloud.com/m/vgrf38qv/463b9b4d-f66a-4bff-aefb-a12125eee857.png)
![TODO4](https://picgocloud.com/m/vgrf38qv/95990f88-461b-42c5-a599-399afab06646.png)
![CompareMissions](https://picgocloud.com/m/vgrf38qv/3dbcdab1-a0e7-4748-9e48-d39da391518a.png)
![HeavyRoverTry](https://picgocloud.com/m/vgrf38qv/0758a6a3-f0e9-48c1-97b0-f2eda6e4f910.png)
![DrillMissionTry](https://picgocloud.com/m/vgrf38qv/87fd818b-e0c9-44ee-b94f-41631b2723c7.png)

## 三至五句補強 Prompt
我的 Java 作業有四個 TODO：Rover.explore() 改呼叫 exploreYield()、HeavyRover 覆寫 exploreYield() 與 execute()、CompareMissions 用 Rover 型態比較兩台車。請先依我貼上的完整程式列出每個 TODO 的修改位置與理由，不要猜方法簽名。每個答案都要附上預期輸出，讓我能對照 HeavyRoverTry 與 DrillMissionTry 驗證。如果你的推算和 Mission.run 的實際流程有出入，請明確指出並更正。

## 反思心得CompareMissions

這週我學到「多型」：Mission 與 CompareMissions 只把車當成 Rover 來操作，同一份腳本因為實際車種不同而得到不同結果（同樣是 {1, 1, 2}，一般車跑 3 步、重型車因為樣本提早達標只跑 2 步）。要讓子類別的覆寫生效，父類別也要配合，例如 Rover.explore() 必須呼叫 exploreYield()，否則只覆寫子類別不會改變產量。覆寫時方法簽名與權限要和父類別一致，並加上 @Override 讓編譯器幫忙檢查。另外，驗證時要確認檢查程式本身是不是最新版本，也要確認執行的是正確資料夾編譯出來的程式，我用終端機進到 homework 並用 `-d out` 輸出，避免 VS Code 把不同資料夾的同名類別混在一起。