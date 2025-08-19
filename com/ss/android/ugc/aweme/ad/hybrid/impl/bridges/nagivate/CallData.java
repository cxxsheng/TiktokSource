package com.ss.android.ugc.aweme.ad.hybrid.impl.bridges.nagivate;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CallData implements Serializable {

    @SerializedName("raw_ad_data")
    public final String rawAdData;

    @SerializedName("slideable")
    public final Boolean slideAble;

    @SerializedName("web_title")
    public final String webTitle;

    public final CallData copy(String str, Boolean bool, String str2) {
        return new CallData(str, bool, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallData)) {
            return false;
        }
        CallData callData = (CallData) obj;
        return Intrinsics.areEqual(this.webTitle, callData.webTitle) && Intrinsics.areEqual(this.slideAble, callData.slideAble) && Intrinsics.areEqual(this.rawAdData, callData.rawAdData);
    }

    public int hashCode() {
        String str = this.webTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.slideAble;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.rawAdData;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CallData(webTitle=");
        sb.append(this.webTitle);
        sb.append(", slideAble=");
        sb.append(this.slideAble);
        sb.append(", rawAdData=");
        sb.append(this.rawAdData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getRawAdData() {
        return this.rawAdData;
    }

    public final Boolean getSlideAble() {
        return this.slideAble;
    }

    public final String getWebTitle() {
        return this.webTitle;
    }

    public CallData() {
        this("", null, "");
    }

    public CallData(String str, Boolean bool, String str2) {
        this.webTitle = str;
        this.slideAble = bool;
        this.rawAdData = str2;
    }
}
