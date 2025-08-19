package com.bytedance.liko.memoryexplorer.report;

import com.bytedance.liko.memoryexplorer.analyse.trace.LeakInfo;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakTrace;
import com.bytedance.liko.memoryexplorer.report.model.ExplorerAnalysisResult;

/* loaded from: classes49.dex */
public class BigObjectReporter extends BaseReporter {
    @Override // com.bytedance.liko.memoryexplorer.report.IReporter
    public int getResultType() {
        return 1;
    }

    public BigObjectReporter(ExplorerAnalysisResult explorerAnalysisResult) {
        super(explorerAnalysisResult);
    }

    @Override // com.bytedance.liko.memoryexplorer.report.IReporter
    public void onReport(LeakInfo leakInfo) {
        LeakTrace leakTrace;
        if (leakInfo != null && leakInfo.bigObjectNode != null && (leakTrace = leakInfo.leakTrace) != null && leakTrace.getLeakedElement() != null) {
            leakInfo.bigObjectNode.retained_heap_size = getHeapSize(leakInfo.leakTrace.getLeakedElement().retainedHeapSize);
            leakInfo.bigObjectNode.object_class = leakInfo.leakTrace.getLeakedElement().className;
            leakInfo.bigObjectNode.object_trace = leakInfo.leakTrace.format(false);
            leakInfo.bigObjectNode.shallow_heap_size = getHeapSize(leakInfo.leakTrace.getLeakedElement().getUsedHeapSize);
            leakInfo.bigObjectNode.objectId = leakInfo.leakTrace.getLeakedElement().objectId;
            getResultList().add(leakInfo.bigObjectNode);
        }
    }
}
