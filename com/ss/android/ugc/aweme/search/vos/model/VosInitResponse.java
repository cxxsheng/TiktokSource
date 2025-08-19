package com.ss.android.ugc.aweme.search.vos.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VosInitResponse implements Serializable {

    @SerializedName("data")
    public final VosInitData data;

    @SerializedName("error_code")
    public final Integer errorCode;

    @SerializedName("message")
    public final String message;

    public final VosInitResponse copy(VosInitData vosInitData, Integer num, String str) {
        return new VosInitResponse(vosInitData, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VosInitResponse)) {
            return false;
        }
        VosInitResponse vosInitResponse = (VosInitResponse) obj;
        return Intrinsics.areEqual(this.data, vosInitResponse.data) && Intrinsics.areEqual(this.errorCode, vosInitResponse.errorCode) && Intrinsics.areEqual(this.message, vosInitResponse.message);
    }

    public int hashCode() {
        VosInitData vosInitData = this.data;
        int iHashCode = (vosInitData == null ? 0 : vosInitData.hashCode()) * 31;
        Integer num = this.errorCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.message;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VosInitResponse(data=");
        sb.append(this.data);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VosInitData getData() {
        return this.data;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getMessage() {
        return this.message;
    }

    public VosInitResponse() {
        this(null, null, null);
    }

    public VosInitResponse(VosInitData vosInitData, Integer num, String str) {
        this.data = vosInitData;
        this.errorCode = num;
        this.message = str;
    }
}
