package com.ss.android.ugc.aweme.sticker.preset.effectugc;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MaterialGetPreciseUserInfoResponse implements Serializable {

    @SerializedName("data")
    public final String data;

    @SerializedName("message")
    public final String message;

    @SerializedName("status_code")
    public final int statusCode;

    public final MaterialGetPreciseUserInfoResponse copy(int i, String str, String str2) {
        return new MaterialGetPreciseUserInfoResponse(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialGetPreciseUserInfoResponse)) {
            return false;
        }
        MaterialGetPreciseUserInfoResponse materialGetPreciseUserInfoResponse = (MaterialGetPreciseUserInfoResponse) obj;
        return this.statusCode == materialGetPreciseUserInfoResponse.statusCode && Intrinsics.areEqual(this.message, materialGetPreciseUserInfoResponse.message) && Intrinsics.areEqual(this.data, materialGetPreciseUserInfoResponse.data);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.message;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.data;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialGetPreciseUserInfoResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public MaterialGetPreciseUserInfoResponse() {
        this(-1, null, null);
    }

    public MaterialGetPreciseUserInfoResponse(int i, String str, String str2) {
        this.statusCode = i;
        this.message = str;
        this.data = str2;
    }
}
