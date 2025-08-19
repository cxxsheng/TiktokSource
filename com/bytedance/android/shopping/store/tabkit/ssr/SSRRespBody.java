package com.bytedance.android.shopping.store.tabkit.ssr;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SSRRespBody {

    @SerializedName("initData")
    public final String data;

    @SerializedName("message")
    public final String message;

    @SerializedName("ssrResult")
    public final String result;

    @SerializedName("status")
    public final int status;

    public final SSRRespBody copy(String str, String str2, int i, String str3) {
        return new SSRRespBody(str, str2, i, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SSRRespBody)) {
            return false;
        }
        SSRRespBody sSRRespBody = (SSRRespBody) obj;
        return Intrinsics.areEqual(this.result, sSRRespBody.result) && Intrinsics.areEqual(this.data, sSRRespBody.data) && this.status == sSRRespBody.status && Intrinsics.areEqual(this.message, sSRRespBody.message);
    }

    public int hashCode() {
        String str = this.result;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.data;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.status) * 31;
        String str3 = this.message;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SSRRespBody(result=");
        sb.append(this.result);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getResult() {
        return this.result;
    }

    public final int getStatus() {
        return this.status;
    }

    public SSRRespBody() {
        this(null, null, 1, null);
    }

    public SSRRespBody(String str, String str2, int i, String str3) {
        this.result = str;
        this.data = str2;
        this.status = i;
        this.message = str3;
    }
}
