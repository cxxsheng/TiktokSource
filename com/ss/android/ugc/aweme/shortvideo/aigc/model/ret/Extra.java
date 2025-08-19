package com.ss.android.ugc.aweme.shortvideo.aigc.model.ret;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Extra {

    @SerializedName("log_id")
    public final String logId;

    private Object[] getObjects() {
        return new Object[]{this.logId};
    }

    public final Extra copy(String logId) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        return new Extra(logId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Extra) {
            return CheckNpe.checkEqual(((Extra) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Extra:%s", getObjects());
    }

    public final String getLogId() {
        return this.logId;
    }

    public Extra(String logId) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        this.logId = logId;
    }
}
