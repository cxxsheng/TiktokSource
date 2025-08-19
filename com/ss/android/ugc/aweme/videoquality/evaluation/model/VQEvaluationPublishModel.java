package com.ss.android.ugc.aweme.videoquality.evaluation.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class VQEvaluationPublishModel implements Serializable {
    public final boolean enableHD;
    public final String outputPath;
    public final VQEvaluationResultModel resultModel;

    public final Object[] LIZ() {
        return new Object[]{this.outputPath, Boolean.valueOf(this.enableHD), this.resultModel};
    }

    public final VQEvaluationPublishModel copy(String outputPath, boolean z, VQEvaluationResultModel resultModel) {
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(resultModel, "resultModel");
        return new VQEvaluationPublishModel(outputPath, z, resultModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VQEvaluationPublishModel) {
            return CheckNpe.checkEqual(((VQEvaluationPublishModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VQEvaluationPublishModel:%s,%s,%s", LIZ());
    }

    public final boolean getEnableHD() {
        return this.enableHD;
    }

    public final String getOutputPath() {
        return this.outputPath;
    }

    public final VQEvaluationResultModel getResultModel() {
        return this.resultModel;
    }

    public VQEvaluationPublishModel() {
        this("", false, new VQEvaluationResultModel("", "", ""));
    }

    public VQEvaluationPublishModel(String outputPath, boolean z, VQEvaluationResultModel resultModel) {
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(resultModel, "resultModel");
        this.outputPath = outputPath;
        this.enableHD = z;
        this.resultModel = resultModel;
    }
}
