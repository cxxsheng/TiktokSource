package com.ss.android.ugc.aweme.sticker.repository.params;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class TemplateRequestModel implements Serializable {

    @SerializedName("access_key")
    public final String accessKey;

    @SerializedName("aid")
    public final Integer aid;

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public final String appVersion;

    @SerializedName("category")
    public Long category;

    @SerializedName("category_id")
    public String categoryId;

    @SerializedName("category_ids")
    public String categoryIds;

    @SerializedName("category_info_type")
    public Integer categoryInfoType;

    @SerializedName("channel")
    public final String channel;

    @SerializedName("count")
    public final int count;

    @SerializedName("cover")
    public String cover;

    @SerializedName("creation_id")
    public final String creation_id;

    @SerializedName("cursor")
    public final int cursor;

    @SerializedName("cut_same_sdk_version")
    public final String cutSameSdkVersion;

    @SerializedName("device_id")
    public final String deviceId;

    @SerializedName("device_platform")
    public final String devicePlatform;

    @SerializedName("device_type")
    public final String deviceType;

    @SerializedName("feature_list")
    public final String featureList;

    @SerializedName("fetch_default_effect")
    public final boolean fetchDefaultEffect;

    @SerializedName("need_filter_koutu_template")
    public final boolean needFilterKoutuTemplate;

    @SerializedName("need_filter_multi_template")
    public final boolean needFilterMultiTemplate;

    @SerializedName("need_personal_recommend")
    public final String needPersonalRecommend;

    @SerializedName("need_personal_recommend_priority")
    public final String needPersonalRecommendPriority;

    @SerializedName("os_version")
    public final String osVersion;

    @SerializedName("panel")
    public String panel;

    @SerializedName("panel_key")
    public final String panelKey;

    @SerializedName("region")
    public final String region;

    @SerializedName("region_key")
    public final String regionKey;

    @SerializedName("sdk_version")
    public final String sdkVersion;

    @SerializedName("slide_panel")
    public final boolean slide_panel;

    @SerializedName("source")
    public final String source;
    public final long startFetchTime;

    public final TemplateRequestModel copy(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Integer num, String str16, String str17, boolean z, boolean z2, boolean z3, Long l, String str18, String str19, String str20, Integer num2, String str21, long j, boolean z4) {
        return new TemplateRequestModel(str, str2, str3, str4, str5, i, i2, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, num, str16, str17, z, z2, z3, l, str18, str19, str20, num2, str21, j, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplateRequestModel)) {
            return false;
        }
        TemplateRequestModel templateRequestModel = (TemplateRequestModel) obj;
        return Intrinsics.areEqual(this.cutSameSdkVersion, templateRequestModel.cutSameSdkVersion) && Intrinsics.areEqual(this.source, templateRequestModel.source) && Intrinsics.areEqual(this.panelKey, templateRequestModel.panelKey) && Intrinsics.areEqual(this.accessKey, templateRequestModel.accessKey) && Intrinsics.areEqual(this.sdkVersion, templateRequestModel.sdkVersion) && this.cursor == templateRequestModel.cursor && this.count == templateRequestModel.count && Intrinsics.areEqual(this.featureList, templateRequestModel.featureList) && Intrinsics.areEqual(this.categoryIds, templateRequestModel.categoryIds) && Intrinsics.areEqual(this.categoryId, templateRequestModel.categoryId) && Intrinsics.areEqual(this.appVersion, templateRequestModel.appVersion) && Intrinsics.areEqual(this.regionKey, templateRequestModel.regionKey) && Intrinsics.areEqual(this.osVersion, templateRequestModel.osVersion) && Intrinsics.areEqual(this.channel, templateRequestModel.channel) && Intrinsics.areEqual(this.deviceType, templateRequestModel.deviceType) && Intrinsics.areEqual(this.devicePlatform, templateRequestModel.devicePlatform) && Intrinsics.areEqual(this.deviceId, templateRequestModel.deviceId) && Intrinsics.areEqual(this.aid, templateRequestModel.aid) && Intrinsics.areEqual(this.creation_id, templateRequestModel.creation_id) && Intrinsics.areEqual(this.needPersonalRecommend, templateRequestModel.needPersonalRecommend) && this.fetchDefaultEffect == templateRequestModel.fetchDefaultEffect && this.needFilterKoutuTemplate == templateRequestModel.needFilterKoutuTemplate && this.needFilterMultiTemplate == templateRequestModel.needFilterMultiTemplate && Intrinsics.areEqual(this.category, templateRequestModel.category) && Intrinsics.areEqual(this.region, templateRequestModel.region) && Intrinsics.areEqual(this.panel, templateRequestModel.panel) && Intrinsics.areEqual(this.cover, templateRequestModel.cover) && Intrinsics.areEqual(this.categoryInfoType, templateRequestModel.categoryInfoType) && Intrinsics.areEqual(this.needPersonalRecommendPriority, templateRequestModel.needPersonalRecommendPriority) && this.startFetchTime == templateRequestModel.startFetchTime && this.slide_panel == templateRequestModel.slide_panel;
    }

    public int hashCode() {
        String str = this.cutSameSdkVersion;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.source;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.panelKey;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessKey;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sdkVersion;
        int iHashCode5 = (((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.cursor) * 31) + this.count) * 31;
        String str6 = this.featureList;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.categoryIds;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.categoryId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.appVersion;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.regionKey;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.osVersion;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.channel;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.deviceType;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.devicePlatform;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.deviceId;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Integer num = this.aid;
        int iHashCode16 = (iHashCode15 + (num == null ? 0 : num.hashCode())) * 31;
        String str16 = this.creation_id;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.needPersonalRecommend;
        int iHashCode18 = (((((((iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31) + (this.fetchDefaultEffect ? 1231 : 1237)) * 31) + (this.needFilterKoutuTemplate ? 1231 : 1237)) * 31) + (this.needFilterMultiTemplate ? 1231 : 1237)) * 31;
        Long l = this.category;
        int iHashCode19 = (iHashCode18 + (l == null ? 0 : l.hashCode())) * 31;
        String str18 = this.region;
        int iHashCode20 = (iHashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.panel;
        int iHashCode21 = (iHashCode20 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.cover;
        int iHashCode22 = (iHashCode21 + (str20 == null ? 0 : str20.hashCode())) * 31;
        Integer num2 = this.categoryInfoType;
        int iHashCode23 = (iHashCode22 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str21 = this.needPersonalRecommendPriority;
        int iHashCode24 = (iHashCode23 + (str21 != null ? str21.hashCode() : 0)) * 31;
        long j = this.startFetchTime;
        return ((iHashCode24 + ((int) (j ^ (j >>> 32)))) * 31) + (this.slide_panel ? 1231 : 1237);
    }

    public String toString() {
        return "TemplateRequestModel(cutSameSdkVersion=" + this.cutSameSdkVersion + ", source=" + this.source + ", panelKey=" + this.panelKey + ", accessKey=" + this.accessKey + ", sdkVersion=" + this.sdkVersion + ", cursor=" + this.cursor + ", count=" + this.count + ", featureList=" + this.featureList + ", categoryIds=" + this.categoryIds + ", categoryId=" + this.categoryId + ", appVersion=" + this.appVersion + ", regionKey=" + this.regionKey + ", osVersion=" + this.osVersion + ", channel=" + this.channel + ", deviceType=" + this.deviceType + ", devicePlatform=" + this.devicePlatform + ", deviceId=" + this.deviceId + ", aid=" + this.aid + ", creation_id=" + this.creation_id + ", needPersonalRecommend=" + this.needPersonalRecommend + ", fetchDefaultEffect=" + this.fetchDefaultEffect + ", needFilterKoutuTemplate=" + this.needFilterKoutuTemplate + ", needFilterMultiTemplate=" + this.needFilterMultiTemplate + ", category=" + this.category + ", region=" + this.region + ", panel=" + this.panel + ", cover=" + this.cover + ", categoryInfoType=" + this.categoryInfoType + ", needPersonalRecommendPriority=" + this.needPersonalRecommendPriority + ", startFetchTime=" + this.startFetchTime + ", slide_panel=" + this.slide_panel + ')';
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final Integer getAid() {
        return this.aid;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final Long getCategory() {
        return this.category;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getCategoryIds() {
        return this.categoryIds;
    }

    public final Integer getCategoryInfoType() {
        return this.categoryInfoType;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getCreation_id() {
        return this.creation_id;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final String getCutSameSdkVersion() {
        return this.cutSameSdkVersion;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDevicePlatform() {
        return this.devicePlatform;
    }

    public final String getDeviceType() {
        return this.deviceType;
    }

    public final String getFeatureList() {
        return this.featureList;
    }

    public final boolean getFetchDefaultEffect() {
        return this.fetchDefaultEffect;
    }

    public final boolean getNeedFilterKoutuTemplate() {
        return this.needFilterKoutuTemplate;
    }

    public final boolean getNeedFilterMultiTemplate() {
        return this.needFilterMultiTemplate;
    }

    public final String getNeedPersonalRecommend() {
        return this.needPersonalRecommend;
    }

    public final String getNeedPersonalRecommendPriority() {
        return this.needPersonalRecommendPriority;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final String getPanel() {
        return this.panel;
    }

    public final String getPanelKey() {
        return this.panelKey;
    }

    public final String getRegion() {
        return this.region;
    }

    public final String getRegionKey() {
        return this.regionKey;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final boolean getSlide_panel() {
        return this.slide_panel;
    }

    public final String getSource() {
        return this.source;
    }

    public final long getStartFetchTime() {
        return this.startFetchTime;
    }

    public final void setCategory(Long l) {
        this.category = l;
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setCategoryIds(String str) {
        this.categoryIds = str;
    }

    public final void setCategoryInfoType(Integer num) {
        this.categoryInfoType = num;
    }

    public final void setCover(String str) {
        this.cover = str;
    }

    public final void setPanel(String str) {
        this.panel = str;
    }

    public TemplateRequestModel(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Integer num, String str16, String str17, boolean z, boolean z2, boolean z3, Long l, String str18, String str19, String str20, Integer num2, String str21, long j, boolean z4) {
        this.cutSameSdkVersion = str;
        this.source = str2;
        this.panelKey = str3;
        this.accessKey = str4;
        this.sdkVersion = str5;
        this.cursor = i;
        this.count = i2;
        this.featureList = str6;
        this.categoryIds = str7;
        this.categoryId = str8;
        this.appVersion = str9;
        this.regionKey = str10;
        this.osVersion = str11;
        this.channel = str12;
        this.deviceType = str13;
        this.devicePlatform = str14;
        this.deviceId = str15;
        this.aid = num;
        this.creation_id = str16;
        this.needPersonalRecommend = str17;
        this.fetchDefaultEffect = z;
        this.needFilterKoutuTemplate = z2;
        this.needFilterMultiTemplate = z3;
        this.category = l;
        this.region = str18;
        this.panel = str19;
        this.cover = str20;
        this.categoryInfoType = num2;
        this.needPersonalRecommendPriority = str21;
        this.startFetchTime = j;
        this.slide_panel = z4;
    }
}
