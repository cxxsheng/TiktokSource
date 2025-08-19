package com.ss.android.ugc.aweme.ad.feed.localpromote;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LocalAdUrlResponse implements Serializable {

    @SerializedName("data")
    public final LocalAdUrlData data;

    @SerializedName("message")
    public final String message;

    @SerializedName("status_code")
    public final Integer statusCode;

    public final LocalAdUrlResponse copy(Integer num, String str, LocalAdUrlData localAdUrlData) {
        return new LocalAdUrlResponse(num, str, localAdUrlData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalAdUrlResponse)) {
            return false;
        }
        LocalAdUrlResponse localAdUrlResponse = (LocalAdUrlResponse) obj;
        return Intrinsics.areEqual(this.statusCode, localAdUrlResponse.statusCode) && Intrinsics.areEqual(this.message, localAdUrlResponse.message) && Intrinsics.areEqual(this.data, localAdUrlResponse.data);
    }

    public int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LocalAdUrlData localAdUrlData = this.data;
        return iHashCode2 + (localAdUrlData != null ? localAdUrlData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalAdUrlResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LocalAdUrlData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public LocalAdUrlResponse(Integer num, String str, LocalAdUrlData localAdUrlData) {
        this.statusCode = num;
        this.message = str;
        this.data = localAdUrlData;
    }
}
