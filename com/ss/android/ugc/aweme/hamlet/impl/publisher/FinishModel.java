package com.ss.android.ugc.aweme.hamlet.impl.publisher;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FinishModel implements Serializable {
    public final String result;

    public final FinishModel copy(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new FinishModel(result);
    }

    public final String getResult() {
        return this.result;
    }

    public int hashCode() {
        return Objects.hash(this.result);
    }

    public String toString() {
        return CheckNpe.toStringFormat("FinishModel:%s", this.result);
    }

    public FinishModel(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FinishModel)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((FinishModel) obj).result}, new Object[]{this.result});
    }
}
