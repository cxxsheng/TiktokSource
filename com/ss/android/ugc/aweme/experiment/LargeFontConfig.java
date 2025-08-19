package com.ss.android.ugc.aweme.experiment;

import X.C01KW;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LargeFontConfig {

    @SerializedName("android_control_params")
    public final C01KW controlParams;

    @SerializedName("enable")
    public final Integer enable;

    @SerializedName("homepage_zoom_type")
    public final Integer homepageZoomType;

    public final LargeFontConfig copy(Integer num, Integer num2, C01KW c01kw) {
        return new LargeFontConfig(num, num2, c01kw);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LargeFontConfig)) {
            return false;
        }
        LargeFontConfig largeFontConfig = (LargeFontConfig) obj;
        return Intrinsics.areEqual(this.enable, largeFontConfig.enable) && Intrinsics.areEqual(this.homepageZoomType, largeFontConfig.homepageZoomType) && Intrinsics.areEqual(this.controlParams, largeFontConfig.controlParams);
    }

    public int hashCode() {
        Integer num = this.enable;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.homepageZoomType;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        C01KW c01kw = this.controlParams;
        return iHashCode2 + (c01kw != null ? c01kw.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LargeFontConfig(enable=");
        sb.append(this.enable);
        sb.append(", homepageZoomType=");
        sb.append(this.homepageZoomType);
        sb.append(", controlParams=");
        sb.append(this.controlParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C01KW getControlParams() {
        return this.controlParams;
    }

    public final Integer getEnable() {
        return this.enable;
    }

    public final Integer getHomepageZoomType() {
        return this.homepageZoomType;
    }

    public LargeFontConfig() {
        this(0, 1, new C01KW(0));
    }

    public LargeFontConfig(Integer num, Integer num2, C01KW c01kw) {
        this.enable = num;
        this.homepageZoomType = num2;
        this.controlParams = c01kw;
    }
}
