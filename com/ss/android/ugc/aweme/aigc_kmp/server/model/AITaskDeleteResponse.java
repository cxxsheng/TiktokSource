package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AITaskDeleteResponse implements Serializable {

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final AITaskDeleteResponse copy(int i, String str) {
        return new AITaskDeleteResponse(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AITaskDeleteResponse)) {
            return false;
        }
        AITaskDeleteResponse aITaskDeleteResponse = (AITaskDeleteResponse) obj;
        return this.statusCode == aITaskDeleteResponse.statusCode && Intrinsics.areEqual(this.statusMsg, aITaskDeleteResponse.statusMsg);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AITaskDeleteResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getStatusCodeImpl() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final String getStatusMsgImpl() {
        return this.statusMsg;
    }

    public AITaskDeleteResponse() {
        this(-1, (String) null);
    }

    public final Integer getStatusCode() {
        return Integer.valueOf(this.statusCode);
    }

    public AITaskDeleteResponse(int i, String str) {
        this.statusCode = i;
        this.statusMsg = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AITaskDeleteResponse(Integer num, String str) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        this(iIntValue, str);
    }
}
