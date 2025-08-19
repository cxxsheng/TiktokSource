package com.bytedance.android.shopping.orderlist.common.freq;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ConsumeResult implements Serializable {

    @SerializedName("self_show_id")
    public final String selfShowId;

    public final ConsumeResult copy(String selfShowId) {
        Intrinsics.checkNotNullParameter(selfShowId, "selfShowId");
        return new ConsumeResult(selfShowId);
    }

    public final String getSelfShowId() {
        return this.selfShowId;
    }

    public int hashCode() {
        return Objects.hash(this.selfShowId);
    }

    public String toString() {
        return CheckNpe.toStringFormat("ConsumeResult:%s", this.selfShowId);
    }

    public ConsumeResult(String selfShowId) {
        Intrinsics.checkNotNullParameter(selfShowId, "selfShowId");
        this.selfShowId = selfShowId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConsumeResult)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((ConsumeResult) obj).selfShowId}, new Object[]{this.selfShowId});
    }
}
