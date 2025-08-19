package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class UiConfig {

    @SerializedName("activity_live_card_style")
    public final Integer activityLiveCardStyle;

    @SerializedName("background_logo_url_android")
    public final String backgroundLogoUrl;

    @SerializedName("live_back_gradient_colors")
    public final String[] liveBackGradientColors;

    @SerializedName("live_back_gradient_locations")
    public final float[] liveBackGradientLocations;

    @SerializedName("nearby_live_activity_bg_url_android")
    public final String nearbyLiveActivityBgUrl;

    @SerializedName("tag_iv_background_url_android")
    public final String tagIvBackgroundUrl;

    @SerializedName("tag_iv_url_android")
    public final String tagIvUrl;

    public final UiConfig copy(Integer num, String str, String str2, String str3, String[] strArr, float[] fArr, String str4) {
        return new UiConfig(num, str, str2, str3, strArr, fArr, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UiConfig)) {
            return false;
        }
        UiConfig uiConfig = (UiConfig) obj;
        return Intrinsics.areEqual(this.activityLiveCardStyle, uiConfig.activityLiveCardStyle) && Intrinsics.areEqual(this.tagIvUrl, uiConfig.tagIvUrl) && Intrinsics.areEqual(this.backgroundLogoUrl, uiConfig.backgroundLogoUrl) && Intrinsics.areEqual(this.nearbyLiveActivityBgUrl, uiConfig.nearbyLiveActivityBgUrl) && Intrinsics.areEqual(this.liveBackGradientColors, uiConfig.liveBackGradientColors) && Intrinsics.areEqual(this.liveBackGradientLocations, uiConfig.liveBackGradientLocations) && Intrinsics.areEqual(this.tagIvBackgroundUrl, uiConfig.tagIvBackgroundUrl);
    }

    public int hashCode() {
        Integer num = this.activityLiveCardStyle;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.tagIvUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backgroundLogoUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nearbyLiveActivityBgUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String[] strArr = this.liveBackGradientColors;
        int iHashCode5 = (iHashCode4 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        float[] fArr = this.liveBackGradientLocations;
        int iHashCode6 = (iHashCode5 + (fArr == null ? 0 : Arrays.hashCode(fArr))) * 31;
        String str4 = this.tagIvBackgroundUrl;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UiConfig(activityLiveCardStyle=");
        sb.append(this.activityLiveCardStyle);
        sb.append(", tagIvUrl=");
        sb.append(this.tagIvUrl);
        sb.append(", backgroundLogoUrl=");
        sb.append(this.backgroundLogoUrl);
        sb.append(", nearbyLiveActivityBgUrl=");
        sb.append(this.nearbyLiveActivityBgUrl);
        sb.append(", liveBackGradientColors=");
        sb.append(Arrays.toString(this.liveBackGradientColors));
        sb.append(", liveBackGradientLocations=");
        sb.append(Arrays.toString(this.liveBackGradientLocations));
        sb.append(", tagIvBackgroundUrl=");
        sb.append(this.tagIvBackgroundUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getActivityLiveCardStyle() {
        return this.activityLiveCardStyle;
    }

    public final String getBackgroundLogoUrl() {
        return this.backgroundLogoUrl;
    }

    public final String[] getLiveBackGradientColors() {
        return this.liveBackGradientColors;
    }

    public final float[] getLiveBackGradientLocations() {
        return this.liveBackGradientLocations;
    }

    public final String getNearbyLiveActivityBgUrl() {
        return this.nearbyLiveActivityBgUrl;
    }

    public final String getTagIvBackgroundUrl() {
        return this.tagIvBackgroundUrl;
    }

    public final String getTagIvUrl() {
        return this.tagIvUrl;
    }

    public UiConfig() {
        this(0, "", "", "", null, null, "");
    }

    public UiConfig(Integer num, String str, String str2, String str3, String[] strArr, float[] fArr, String str4) {
        this.activityLiveCardStyle = num;
        this.tagIvUrl = str;
        this.backgroundLogoUrl = str2;
        this.nearbyLiveActivityBgUrl = str3;
        this.liveBackGradientColors = strArr;
        this.liveBackGradientLocations = fArr;
        this.tagIvBackgroundUrl = str4;
    }
}
