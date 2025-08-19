package com.ss.android.ugc.aweme.diversion.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BaseResp {

    @SerializedName("StatusCode")
    public final int statusCode;

    @SerializedName("StatusMessage")
    public final String statusMessage;

    public final BaseResp copy(int i, String str) {
        return new BaseResp(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseResp)) {
            return false;
        }
        BaseResp baseResp = (BaseResp) obj;
        return this.statusCode == baseResp.statusCode && Intrinsics.areEqual(this.statusMessage, baseResp.statusMessage);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMessage;
        return i + (str == null ? 0 : str.hashCode());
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

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public BaseResp() {
        this(-1, "");
    }

    public BaseResp(int i, String str) {
        this.statusCode = i;
        this.statusMessage = str;
    }
}
