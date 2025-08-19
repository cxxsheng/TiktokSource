package com.bytedance.android.shopping.anchorv4.bottom;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BottomTipMeta implements Serializable {

    @SerializedName("count_down_template")
    public final String countDownTemplate;

    @SerializedName("display_as_count_down")
    public final boolean displayAsCountDown;

    @SerializedName("tip_url")
    public final String tipUrl;

    @SerializedName("track_params")
    public final String trackParamsJStr;

    public final BottomTipMeta copy(String str, boolean z, String str2, String str3) {
        return new BottomTipMeta(str, z, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomTipMeta)) {
            return false;
        }
        BottomTipMeta bottomTipMeta = (BottomTipMeta) obj;
        return Intrinsics.areEqual(this.tipUrl, bottomTipMeta.tipUrl) && this.displayAsCountDown == bottomTipMeta.displayAsCountDown && Intrinsics.areEqual(this.countDownTemplate, bottomTipMeta.countDownTemplate) && Intrinsics.areEqual(this.trackParamsJStr, bottomTipMeta.trackParamsJStr);
    }

    public int hashCode() {
        String str = this.tipUrl;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.displayAsCountDown ? 1231 : 1237)) * 31;
        String str2 = this.countDownTemplate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.trackParamsJStr;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomTipMeta(tipUrl=");
        sb.append(this.tipUrl);
        sb.append(", displayAsCountDown=");
        sb.append(this.displayAsCountDown);
        sb.append(", countDownTemplate=");
        sb.append(this.countDownTemplate);
        sb.append(", trackParamsJStr=");
        sb.append(this.trackParamsJStr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCountDownTemplate() {
        return this.countDownTemplate;
    }

    public final boolean getDisplayAsCountDown() {
        return this.displayAsCountDown;
    }

    public final String getTipUrl() {
        return this.tipUrl;
    }

    public final String getTrackParamsJStr() {
        return this.trackParamsJStr;
    }

    public BottomTipMeta() {
        this(null, false, null, null);
    }

    public BottomTipMeta(String str, boolean z, String str2, String str3) {
        this.tipUrl = str;
        this.displayAsCountDown = z;
        this.countDownTemplate = str2;
        this.trackParamsJStr = str3;
    }
}
