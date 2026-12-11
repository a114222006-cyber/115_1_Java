# 第十週 AI 使用與驗證紀錄

姓名／學號：黃于甄／A114222006  
工具及來源：ChatGPT（chatgpt.com 對話，2026-12-11）

## 一、AI 使用與驗證紀錄

| 來源與目的 | 人工草案與 Prompt 摘要 | 回覆摘要與採納理由 | 人工驗證與最小修正 |
|---|---|---|---|
| 課堂模擬審查：方法過載 | 規劃使用 SampleSource、Rover 與 int 三種參數型態建立報表，且不得改變物件狀態。 | 新增 Rover 版後，原本使用 Rover 參考的報表會優先選擇較具體的方法，因此需要使用 SampleSource 參考維持舊報表格式。 | 預期：同一台探測車使用不同宣告型態的參考，會選擇不同的過載方法。課堂實際結果依本人紀錄補充。 |
| 真實 AI：ChatGPT，完成 TODO 1（SampleReport.java） | 詢問如何新增 Rover 版 print 過載方法，同時顯示標籤、樣本數及能源。 | 採納。透過 getSamples() 與 getEnergy() 讀取資料，保留原本 SampleSource 版本，不修改探測車狀態。 | 預期：重型探測車顯示樣本數 6、能源 8，另外兩行維持樣本數 4、0。實際結果待補截圖。 |
| 真實 AI：ChatGPT，完成 TODO 2（SampleReportDemo.java） | 詢問如何讓舊報表三行都只顯示樣本數，不重新建立探測車。 | 採納。新增 SampleSource source = heavy;，並將 source 傳入 print。理由：方法過載依引數的編譯期型態決定。 | 預期：三行只顯示樣本數 6、4、0。原本物件及任務腳本不變。實際結果待補截圖。 |
| 真實 AI：ChatGPT，完成 TODO 3（SampleReport.java） | 詢問如何新增 int 版 print，並讓 SampleSource 版轉交 int 版。 | 採納。使用 print(label, source.getSamples());，統一共用報表的輸出格式，避免重複程式碼。 | 預期：舊報表仍輸出 6、4、0，Rover 版仍可顯示能源。實際結果待補截圖。 |
| 真實 AI：ChatGPT，完成 TODO 4（SampleOverloadDemo.java） | 詢問如何依序使用 Rover、SampleSource、兩個樣本盒及兩個整數呼叫六次 print。 | 採納。建立同一台車的 SampleSource 參考，依序完成六次呼叫。因未提供講義 C，暫用樣本盒 4 份、手動清點 10 份及示範標籤。 | 預期：輸出六行，樣本數依序為 6、6、4、0、10、0，只有第一行顯示能源 8。實際結果待補截圖。 |
| 真實 AI：ChatGPT，程式版本與整體驗證 | 詢問如何編譯、執行程式及取得終端機截圖。 | 採納。確認 SampleReport 保留三種過載方法，再編譯並執行 SampleReportDemo 與 SampleOverloadDemo。 | AI 發現後續上傳的 SampleReport 仍為起始版本，因此提供整合版本，避免遺漏先前完成的 TODO。實際編譯結果待補。 |

## 二、本人預測與人工判斷

### E1：方法過載與宣告型態

本人預測：新增 Rover 版 print 後，使用 Rover 型態參考呼叫報表時，編譯器會優先選擇 Rover 版，因此額外顯示能源。

理由：方法過載（Overloading）依編譯期型態選擇方法，而方法覆寫（Overriding）則依物件的實際型態，在執行階段決定方法。

### E2：介面參考與舊報表

本人預測：使用 SampleSource source = heavy; 後，雖然實際物件仍為 HeavyRover，但編譯器會選擇 SampleSource 版。

因此不需要重新建立探測車，也能讓舊報表恢復三行共用格式，樣本數分別為 6、4、0。

### E3：方法轉交與程式碼重用

本人預測：將 SampleSource 版改為：

```java
print(label, source.getSamples());
```

即可將輸出工作轉交 int 版，避免重複撰寫相同的輸出格式。

理由：getSamples() 回傳 int，因此編譯器會選擇 int 版。未來若要修改共用報表格式，只需修改一個方法，符合 DRY 原則。

### E4：六次報表與任務結果

依照任務腳本 {1, 1, 2}，重型探測車執行兩次探索後，樣本數為 6、能源為 8、行動次數為 2，第三個掃描指令被略過。

預期六行輸出如下（暫用示範標籤及數值）：

```text
重型探測車詳報 樣本數=6 能源=8
重型探測車共用報表 樣本數=6
樣本盒 樣本數=4
空盒 樣本數=0
手動清點 樣本數=10
手動零份 樣本數=0
```

第一行使用 Rover 版，第二至四行使用 SampleSource 版並轉交 int 版，第五、六行直接使用 int 版。

報表只透過 Getter 讀取資料，因此預期不會改變樣本數、能源、行動次數及任務狀態。

## 三、TODO 1～4 補強 Prompt

我的 Java 第十週作業共有四個 TODO：新增 Rover 版 print 過載、使用 SampleSource 參考修正舊報表、新增 int 版並完成方法轉交，以及完成六次報表呼叫。

請依照我提供的程式，按照 TODO 1～4 的順序逐步修改，保留老師原本的程式架構、建構子及任務腳本。請說明方法過載與方法覆寫的差異，以及編譯器如何依宣告型態選擇過載方法。

不得使用 instanceof 或強制型態轉換，也不可修改探測車狀態。若未提供講義 C，請標註自訂的示範數值。每題提供完整程式及預期結果，並透過 SampleReportDemo 與 SampleOverloadDemo 進行驗證。若發生錯誤，請先檢查方法簽名、程式版本及檔案路徑，再提出最小修正方式。

## 四、AI 對話與驗證截圖
![1](https://picgocloud.com/m/vgrf38qv/ac98b25b-8c12-4f0a-9264-4392f85cbdb4.png)
![2](https://picgocloud.com/m/vgrf38qv/3707da09-28a7-4793-943d-318a1cfd6452.png)
![3](https://picgocloud.com/m/vgrf38qv/6231d07e-997d-44cb-ab2f-5644de1e6fd3.png)
![4](https://picgocloud.com/m/vgrf38qv/c652cf05-6682-4fd8-aa1d-230f6fd6c564.png)
![5](https://picgocloud.com/m/vgrf38qv/425dcb09-8c6c-4264-98ea-2df2d80d5fc8.png)
![6](https://picgocloud.com/m/vgrf38qv/892831ae-6ffd-4302-a83b-c0c532790372.png)
![7](https://picgocloud.com/m/vgrf38qv/03acec80-f1a6-494b-8ef5-5dd7ee3a7346.png)
![8](https://picgocloud.com/m/vgrf38qv/0f11d242-d9ef-4de9-b479-0cbc4b6f4756.png)
![9](https://picgocloud.com/m/vgrf38qv/9e689b99-fb2e-4c1b-af69-68f40333f90f.png)
![10](https://picgocloud.com/m/vgrf38qv/c652cf05-6682-4fd8-aa1d-230f6fd6c564.png)

### prompt

![TODO1 — SampleReport.java](圖片網址)

![TODO2 — SampleReportDemo.java](圖片網址)

![TODO3 — SampleReport.java](圖片網址)

![TODO4 — SampleOverloadDemo.java](圖片網址)


### terminal

![TODO1 — Rover 版報表](圖片網址)

![TODO2 — 舊報表修正](圖片網址)

![TODO3 — 方法轉交驗證](圖片網址)

![TODO4 — 六種過載比較](圖片網址)

