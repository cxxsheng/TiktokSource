package com.bytedance.liko.memoryexplorer.analyse.trace;

import com.bytedance.liko.memoryexplorer.report.model.ExplorerAnalysisResult;

/* loaded from: classes49.dex */
public class LeakInfo {
    public ExplorerAnalysisResult.ResultBigObjectNode bigObjectNode;
    public ExplorerAnalysisResult.ResultBitmapNode bitmapNode;
    public ExplorerAnalysisResult.ResultClassNode classNode;
    public LeakTrace leakTrace;

    public LeakInfo(LeakTrace leakTrace) {
        this.leakTrace = leakTrace;
    }

    public LeakInfo(ExplorerAnalysisResult.ResultClassNode resultClassNode) {
        this.classNode = resultClassNode;
    }

    public LeakInfo(LeakTrace leakTrace, ExplorerAnalysisResult.ResultBitmapNode resultBitmapNode) {
        this.leakTrace = leakTrace;
        this.bitmapNode = resultBitmapNode;
    }

    public LeakInfo(LeakTrace leakTrace, ExplorerAnalysisResult.ResultBigObjectNode resultBigObjectNode) {
        this.leakTrace = leakTrace;
        this.bigObjectNode = resultBigObjectNode;
    }
}
