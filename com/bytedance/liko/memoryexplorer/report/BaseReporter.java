package com.bytedance.liko.memoryexplorer.report;

import com.bytedance.liko.memoryexplorer.report.model.ExplorerAnalysisResult;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

/* loaded from: classes49.dex */
public abstract class BaseReporter implements IReporter {
    public ExplorerAnalysisResult mAnalysisResult;

    public static class ResultType {
    }

    public List<ExplorerAnalysisResult.ResultLeakNode> getResultList() {
        int resultType = getResultType();
        if (resultType != 1) {
            if (resultType != 2) {
                if (resultType != 3) {
                    if (resultType != 4) {
                        return Collections.emptyList();
                    }
                    return this.mAnalysisResult.instance_count_node;
                }
                return this.mAnalysisResult.bitmap_node;
            }
            return this.mAnalysisResult.activity_node;
        }
        return this.mAnalysisResult.object_node;
    }

    public BaseReporter(ExplorerAnalysisResult explorerAnalysisResult) {
        this.mAnalysisResult = explorerAnalysisResult;
    }

    public double getHeapSize(long j) {
        return new BigDecimal(j).divide(new BigDecimal(1024), 2, 4).doubleValue();
    }
}
