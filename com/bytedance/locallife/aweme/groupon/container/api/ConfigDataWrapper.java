package com.bytedance.locallife.aweme.groupon.container.api;

import X.C999190c02;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.fence.GuideTypeModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ConfigDataWrapper {
    public static final C999190c02 Companion = new Object() { // from class: X.0c02
    };

    @SerializedName("nearby_capsule_text")
    public String nearbyCapsuleText;

    @SerializedName("offline_diamond_notice")
    public GuideTypeModel nearbyDiamondOfflineGuide;

    @SerializedName("first_guide_model")
    public GuideTypeModel nearbyFirstGuide;

    @SerializedName("second_guide_model")
    public GuideTypeModel nearbySecondGuide;

    @SerializedName("skip_query_diamond")
    public boolean needSkipDiamond;

    @SerializedName("poi_half_screen_filter_config")
    public String poiHalfScreenFilterConfig;

    @SerializedName("trans_param")
    public String transParam;

    public final ConfigDataWrapper copy(GuideTypeModel guideTypeModel, GuideTypeModel guideTypeModel2, boolean z, String str, String str2, String str3, GuideTypeModel guideTypeModel3) {
        return new ConfigDataWrapper(guideTypeModel, guideTypeModel2, z, str, str2, str3, guideTypeModel3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigDataWrapper)) {
            return false;
        }
        ConfigDataWrapper configDataWrapper = (ConfigDataWrapper) obj;
        return Intrinsics.areEqual(this.nearbyFirstGuide, configDataWrapper.nearbyFirstGuide) && Intrinsics.areEqual(this.nearbySecondGuide, configDataWrapper.nearbySecondGuide) && this.needSkipDiamond == configDataWrapper.needSkipDiamond && Intrinsics.areEqual(this.nearbyCapsuleText, configDataWrapper.nearbyCapsuleText) && Intrinsics.areEqual(this.transParam, configDataWrapper.transParam) && Intrinsics.areEqual(this.poiHalfScreenFilterConfig, configDataWrapper.poiHalfScreenFilterConfig) && Intrinsics.areEqual(this.nearbyDiamondOfflineGuide, configDataWrapper.nearbyDiamondOfflineGuide);
    }

    public int hashCode() {
        GuideTypeModel guideTypeModel = this.nearbyFirstGuide;
        int iHashCode = (guideTypeModel == null ? 0 : guideTypeModel.hashCode()) * 31;
        GuideTypeModel guideTypeModel2 = this.nearbySecondGuide;
        int iHashCode2 = (((iHashCode + (guideTypeModel2 == null ? 0 : guideTypeModel2.hashCode())) * 31) + (this.needSkipDiamond ? 1231 : 1237)) * 31;
        String str = this.nearbyCapsuleText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.transParam;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.poiHalfScreenFilterConfig;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        GuideTypeModel guideTypeModel3 = this.nearbyDiamondOfflineGuide;
        return iHashCode5 + (guideTypeModel3 != null ? guideTypeModel3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigDataWrapper(nearbyFirstGuide=");
        sb.append(this.nearbyFirstGuide);
        sb.append(", nearbySecondGuide=");
        sb.append(this.nearbySecondGuide);
        sb.append(", needSkipDiamond=");
        sb.append(this.needSkipDiamond);
        sb.append(", nearbyCapsuleText=");
        sb.append(this.nearbyCapsuleText);
        sb.append(", transParam=");
        sb.append(this.transParam);
        sb.append(", poiHalfScreenFilterConfig=");
        sb.append(this.poiHalfScreenFilterConfig);
        sb.append(", nearbyDiamondOfflineGuide=");
        sb.append(this.nearbyDiamondOfflineGuide);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getNearbyCapsuleText() {
        return this.nearbyCapsuleText;
    }

    public final GuideTypeModel getNearbyDiamondOfflineGuide() {
        return this.nearbyDiamondOfflineGuide;
    }

    public final GuideTypeModel getNearbyFirstGuide() {
        return this.nearbyFirstGuide;
    }

    public final GuideTypeModel getNearbySecondGuide() {
        return this.nearbySecondGuide;
    }

    public final boolean getNeedSkipDiamond() {
        return this.needSkipDiamond;
    }

    public final String getPoiHalfScreenFilterConfig() {
        return this.poiHalfScreenFilterConfig;
    }

    public final String getTransParam() {
        return this.transParam;
    }

    public ConfigDataWrapper() {
        this(null, null, false, null, "", null, null);
    }

    public final void setNearbyCapsuleText(String str) {
        this.nearbyCapsuleText = str;
    }

    public final void setNearbyDiamondOfflineGuide(GuideTypeModel guideTypeModel) {
        this.nearbyDiamondOfflineGuide = guideTypeModel;
    }

    public final void setNearbyFirstGuide(GuideTypeModel guideTypeModel) {
        this.nearbyFirstGuide = guideTypeModel;
    }

    public final void setNearbySecondGuide(GuideTypeModel guideTypeModel) {
        this.nearbySecondGuide = guideTypeModel;
    }

    public final void setNeedSkipDiamond(boolean z) {
        this.needSkipDiamond = z;
    }

    public final void setPoiHalfScreenFilterConfig(String str) {
        this.poiHalfScreenFilterConfig = str;
    }

    public final void setTransParam(String str) {
        this.transParam = str;
    }

    public ConfigDataWrapper(GuideTypeModel guideTypeModel, GuideTypeModel guideTypeModel2, boolean z, String str, String str2, String str3, GuideTypeModel guideTypeModel3) {
        this.nearbyFirstGuide = guideTypeModel;
        this.nearbySecondGuide = guideTypeModel2;
        this.needSkipDiamond = z;
        this.nearbyCapsuleText = str;
        this.transParam = str2;
        this.poiHalfScreenFilterConfig = str3;
        this.nearbyDiamondOfflineGuide = guideTypeModel3;
    }
}
