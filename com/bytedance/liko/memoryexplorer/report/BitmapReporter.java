package com.bytedance.liko.memoryexplorer.report;

import com.bytedance.liko.memoryexplorer.analyse.trace.LeakInfo;
import com.bytedance.liko.memoryexplorer.analyse.trace.LeakTrace;
import com.bytedance.liko.memoryexplorer.report.model.ExplorerAnalysisResult;

/* loaded from: classes49.dex */
public class BitmapReporter extends BaseReporter {
    @Override // com.bytedance.liko.memoryexplorer.report.IReporter
    public int getResultType() {
        return 3;
    }

    public BitmapReporter(ExplorerAnalysisResult explorerAnalysisResult) {
        super(explorerAnalysisResult);
    }

    @Override // com.bytedance.liko.memoryexplorer.report.IReporter
    public void onReport(LeakInfo leakInfo) {
        if (leakInfo != null) {
            ExplorerAnalysisResult.ResultBitmapNode resultBitmapNode = new ExplorerAnalysisResult.ResultBitmapNode();
            LeakTrace leakTrace = leakInfo.leakTrace;
            if (leakTrace != null && leakTrace.getLeakedElement() != null) {
                resultBitmapNode.retained_heap_size = getHeapSize(leakInfo.leakTrace.getLeakedElement().retainedHeapSize);
                resultBitmapNode.object_class = leakInfo.leakTrace.getLeakedElement().className;
                resultBitmapNode.object_trace = leakInfo.leakTrace.format(false);
            }
            ExplorerAnalysisResult.ResultBitmapNode resultBitmapNode2 = leakInfo.bitmapNode;
            if (resultBitmapNode2 != null) {
                resultBitmapNode.height = resultBitmapNode2.height;
                resultBitmapNode.width = resultBitmapNode2.width;
            }
            getResultList().add(resultBitmapNode);
        }
    }
}
