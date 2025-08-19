package com.ss.android.ugc.aweme.account.business.network;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BaseResp implements Serializable {

    @SerializedName("StatusCode")
    public Integer statusCode;

    @SerializedName("StatusMessage")
    public String statusMessage;

    public final BaseResp copy(Integer num, String str) {
        return new BaseResp(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseResp)) {
            return false;
        }
        BaseResp baseResp = (BaseResp) obj;
        return Intrinsics.areEqual(this.statusCode, baseResp.statusCode) && Intrinsics.areEqual(this.statusMessage, baseResp.statusMessage);
    }

    public int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.statusMessage;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseResp(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMessage=");
        sb.append(this.statusMessage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public BaseResp() {
        this(null, null);
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public final void setStatusMessage(String str) {
        this.statusMessage = str;
    }

    public BaseResp(Integer num, String str) {
        this.statusCode = num;
        this.statusMessage = str;
    }
}
