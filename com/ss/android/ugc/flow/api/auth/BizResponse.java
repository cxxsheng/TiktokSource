package com.ss.android.ugc.flow.api.auth;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BizResponse {

    @SerializedName("code")
    public final long code;

    @SerializedName("data")
    public final String data;

    @SerializedName("msg")
    public final String msg;

    @SerializedName("payload")
    public final String payload;

    public final BizResponse copy(long j, String str, String str2, String str3) {
        return new BizResponse(j, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BizResponse)) {
            return false;
        }
        BizResponse bizResponse = (BizResponse) obj;
        return this.code == bizResponse.code && Intrinsics.areEqual(this.msg, bizResponse.msg) && Intrinsics.areEqual(this.payload, bizResponse.payload) && Intrinsics.areEqual(this.data, bizResponse.data);
    }

    public int hashCode() {
        long j = this.code;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.msg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.payload;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.data;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizResponse(code=");
        sb.append(this.code);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", payload=");
        sb.append(this.payload);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCode() {
        return this.code;
    }

    public final String getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getPayload() {
        return this.payload;
    }

    public BizResponse() {
        this(0L, "", "", null);
    }

    public final boolean isSuccess() {
        if (this.code == 0) {
            return true;
        }
        return false;
    }

    public BizResponse(long j, String str, String str2, String str3) {
        this.code = j;
        this.msg = str;
        this.payload = str2;
        this.data = str3;
    }
}
