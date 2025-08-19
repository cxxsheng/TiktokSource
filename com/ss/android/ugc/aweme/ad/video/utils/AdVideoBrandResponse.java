package com.ss.android.ugc.aweme.ad.video.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AdVideoBrandResponse implements Serializable {

    @SerializedName("code")
    public final Integer code;

    @SerializedName("data")
    public final AdItemVideoList data;

    @SerializedName("message")
    public final String message;

    public final AdVideoBrandResponse copy(Integer num, String str, AdItemVideoList adItemVideoList) {
        return new AdVideoBrandResponse(num, str, adItemVideoList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdVideoBrandResponse)) {
            return false;
        }
        AdVideoBrandResponse adVideoBrandResponse = (AdVideoBrandResponse) obj;
        return Intrinsics.areEqual(this.code, adVideoBrandResponse.code) && Intrinsics.areEqual(this.message, adVideoBrandResponse.message) && Intrinsics.areEqual(this.data, adVideoBrandResponse.data);
    }

    public int hashCode() {
        Integer num = this.code;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AdItemVideoList adItemVideoList = this.data;
        return iHashCode2 + (adItemVideoList != null ? adItemVideoList.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdVideoBrandResponse(code=");
        sb.append(this.code);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final AdItemVideoList getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public AdVideoBrandResponse() {
        this(null, null, null);
    }

    public AdVideoBrandResponse(Integer num, String str, AdItemVideoList adItemVideoList) {
        this.code = num;
        this.message = str;
        this.data = adItemVideoList;
    }
}
