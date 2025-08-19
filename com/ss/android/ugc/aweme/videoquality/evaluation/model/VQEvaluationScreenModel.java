package com.ss.android.ugc.aweme.videoquality.evaluation.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class VQEvaluationScreenModel implements Serializable {
    public final long captureLoopDelay;
    public final long mistakeThreshold;
    public final VQEvaluationResultModel resultModel;
    public final List<Long> timePoints;
    public final String workspace;

    public final Object[] LIZ() {
        return new Object[]{this.workspace, this.timePoints, Long.valueOf(this.mistakeThreshold), Long.valueOf(this.captureLoopDelay), this.resultModel};
    }

    public final VQEvaluationScreenModel copy(String workspace, List<Long> timePoints, long j, long j2, VQEvaluationResultModel resultModel) {
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(timePoints, "timePoints");
        Intrinsics.checkNotNullParameter(resultModel, "resultModel");
        return new VQEvaluationScreenModel(workspace, timePoints, j, j2, resultModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VQEvaluationScreenModel) {
            return CheckNpe.checkEqual(((VQEvaluationScreenModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VQEvaluationScreenModel:%s,%s,%s,%s,%s", LIZ());
    }

    public final long getCaptureLoopDelay() {
        return this.captureLoopDelay;
    }

    public final long getMistakeThreshold() {
        return this.mistakeThreshold;
    }

    public final VQEvaluationResultModel getResultModel() {
        return this.resultModel;
    }

    public final List<Long> getTimePoints() {
        return this.timePoints;
    }

    public final String getWorkspace() {
        return this.workspace;
    }

    public VQEvaluationScreenModel() {
        this("", new ArrayList(), 500L, 32L, new VQEvaluationResultModel("", "", ""));
    }

    public VQEvaluationScreenModel(String workspace, List<Long> timePoints, long j, long j2, VQEvaluationResultModel resultModel) {
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(timePoints, "timePoints");
        Intrinsics.checkNotNullParameter(resultModel, "resultModel");
        this.workspace = workspace;
        this.timePoints = timePoints;
        this.mistakeThreshold = j;
        this.captureLoopDelay = j2;
        this.resultModel = resultModel;
    }
}
