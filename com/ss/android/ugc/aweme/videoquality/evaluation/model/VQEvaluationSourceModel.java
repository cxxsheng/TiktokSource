package com.ss.android.ugc.aweme.videoquality.evaluation.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class VQEvaluationSourceModel implements Serializable {
    public final List<String> videoPaths;

    public final VQEvaluationSourceModel copy(List<String> videoPaths) {
        Intrinsics.checkNotNullParameter(videoPaths, "videoPaths");
        return new VQEvaluationSourceModel(videoPaths);
    }

    public final List<String> getVideoPaths() {
        return this.videoPaths;
    }

    public VQEvaluationSourceModel() {
        this(new ArrayList());
    }

    public int hashCode() {
        return Objects.hash(this.videoPaths);
    }

    public String toString() {
        return CheckNpe.toStringFormat("VQEvaluationSourceModel:%s", this.videoPaths);
    }

    public VQEvaluationSourceModel(List<String> videoPaths) {
        Intrinsics.checkNotNullParameter(videoPaths, "videoPaths");
        this.videoPaths = videoPaths;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VQEvaluationSourceModel)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((VQEvaluationSourceModel) obj).videoPaths}, new Object[]{this.videoPaths});
    }
}
