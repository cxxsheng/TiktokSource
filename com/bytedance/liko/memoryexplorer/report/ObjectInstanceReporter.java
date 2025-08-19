package com.bytedance.liko.memoryexplorer.report;

import com.bytedance.liko.memoryexplorer.analyse.trace.LeakInfo;
import com.bytedance.liko.memoryexplorer.report.model.ExplorerAnalysisResult;

/* loaded from: classes49.dex */
public class ObjectInstanceReporter extends BaseReporter {
    @Override // com.bytedance.liko.memoryexplorer.report.IReporter
    public int getResultType() {
        return 4;
    }

    public ObjectInstanceReporter(ExplorerAnalysisResult explorerAnalysisResult) {
        super(explorerAnalysisResult);
    }

    @Override // com.bytedance.liko.memoryexplorer.report.IReporter
    public void onReport(LeakInfo leakInfo) {
        if (leakInfo != null && leakInfo.classNode != null) {
            getResultList().add(leakInfo.classNode);
        }
    }
}
