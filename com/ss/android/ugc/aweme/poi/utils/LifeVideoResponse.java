package com.ss.android.ugc.aweme.poi.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LifeVideoResponse implements Serializable {

    @SerializedName("meta_info")
    public final LifeRateVideoStruct playInfo;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final LifeVideoResponse copy(int i, String str, LifeRateVideoStruct lifeRateVideoStruct) {
        return new LifeVideoResponse(i, str, lifeRateVideoStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeVideoResponse)) {
            return false;
        }
        LifeVideoResponse lifeVideoResponse = (LifeVideoResponse) obj;
        return this.statusCode == lifeVideoResponse.statusCode && Intrinsics.areEqual(this.statusMsg, lifeVideoResponse.statusMsg) && Intrinsics.areEqual(this.playInfo, lifeVideoResponse.playInfo);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        LifeRateVideoStruct lifeRateVideoStruct = this.playInfo;
        return iHashCode + (lifeRateVideoStruct != null ? lifeRateVideoStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeVideoResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", playInfo=");
        sb.append(this.playInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LifeRateVideoStruct getPlayInfo() {
        return this.playInfo;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public LifeVideoResponse() {
        this(0, null, null);
    }

    public LifeVideoResponse(int i, String str, LifeRateVideoStruct lifeRateVideoStruct) {
        this.statusCode = i;
        this.statusMsg = str;
        this.playInfo = lifeRateVideoStruct;
    }
}
