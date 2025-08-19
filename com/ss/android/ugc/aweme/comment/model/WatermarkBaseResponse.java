package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class WatermarkBaseResponse {

    @SerializedName("code")
    public final int code;

    @SerializedName("data")
    public final WatermarkResponse data;

    @SerializedName("msg")
    public final String msg;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WatermarkBaseResponse)) {
            return false;
        }
        WatermarkBaseResponse watermarkBaseResponse = (WatermarkBaseResponse) obj;
        return this.code == watermarkBaseResponse.code && Intrinsics.areEqual(this.msg, watermarkBaseResponse.msg) && Intrinsics.areEqual(this.data, watermarkBaseResponse.data);
    }

    public final int hashCode() {
        int i = this.code * 31;
        String str = this.msg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        WatermarkResponse watermarkResponse = this.data;
        return iHashCode + (watermarkResponse != null ? watermarkResponse.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WatermarkBaseResponse(code=");
        sb.append(this.code);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final WatermarkResponse LIZ() {
        return this.data;
    }

    public WatermarkBaseResponse() {
        this(0, null, null);
    }

    public WatermarkBaseResponse(int i, String str, WatermarkResponse watermarkResponse) {
        this.code = i;
        this.msg = str;
        this.data = watermarkResponse;
    }
}
