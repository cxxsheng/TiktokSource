package com.ss.ugc.effectplatform.model.algorithm;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SingleAlgorithmModelResponse implements Serializable {
    public ModelInfo data;

    private Object[] getObjects() {
        return new Object[]{this.data};
    }

    public final SingleAlgorithmModelResponse copy(ModelInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new SingleAlgorithmModelResponse(data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SingleAlgorithmModelResponse) {
            return CheckNpe.checkEqual(((SingleAlgorithmModelResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SingleAlgorithmModelResponse:%s", getObjects());
    }

    public final ModelInfo getData() {
        return this.data;
    }

    public final void setData(ModelInfo modelInfo) {
        Intrinsics.checkNotNullParameter(modelInfo, "<set-?>");
        this.data = modelInfo;
    }

    public SingleAlgorithmModelResponse(ModelInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
