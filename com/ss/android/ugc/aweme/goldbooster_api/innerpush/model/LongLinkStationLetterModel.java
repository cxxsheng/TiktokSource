package com.ss.android.ugc.aweme.goldbooster_api.innerpush.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LongLinkStationLetterModel {

    @SerializedName("activity_name")
    public final String activityName;

    @SerializedName("body_extra")
    public final String bodyExtra;

    @SerializedName("btn_text")
    public final String btnText;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String contentText;

    @SerializedName("content_config")
    public final Map<String, LongLinkStationLetterTextConfig> contentTextConfig;

    @SerializedName("duration")
    public final Long duration;

    @SerializedName("icon")
    public final String iconUri;

    @SerializedName("log_event_info")
    public final LogEventInfo logEventInfo;
    public transient InnerPushMessage message;

    @SerializedName("position")
    public final String position;
    public transient String psortImageUrl;
    public transient String psortOpenUrl;
    public transient String psortText;
    public transient String psortTitle;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("style")
    public final Integer style;
    public transient int syncType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("title_config")
    public final Map<String, LongLinkStationLetterTextConfig> titleConfig;

    @SerializedName("toast")
    public final String toast;
    public transient boolean userPsortParams;

    public final LongLinkStationLetterModel copy(Integer num, String str, String str2, String str3, Long l, String str4, String str5, Map<String, LongLinkStationLetterTextConfig> map, String str6, Map<String, LongLinkStationLetterTextConfig> map2, String str7, String str8, String str9, LogEventInfo logEventInfo, boolean z, String str10, String str11, String str12, String str13, int i, InnerPushMessage innerPushMessage) {
        return new LongLinkStationLetterModel(num, str, str2, str3, l, str4, str5, map, str6, map2, str7, str8, str9, logEventInfo, z, str10, str11, str12, str13, i, innerPushMessage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongLinkStationLetterModel)) {
            return false;
        }
        LongLinkStationLetterModel longLinkStationLetterModel = (LongLinkStationLetterModel) obj;
        return Intrinsics.areEqual(this.style, longLinkStationLetterModel.style) && Intrinsics.areEqual(this.toast, longLinkStationLetterModel.toast) && Intrinsics.areEqual(this.iconUri, longLinkStationLetterModel.iconUri) && Intrinsics.areEqual(this.btnText, longLinkStationLetterModel.btnText) && Intrinsics.areEqual(this.duration, longLinkStationLetterModel.duration) && Intrinsics.areEqual(this.schema, longLinkStationLetterModel.schema) && Intrinsics.areEqual(this.title, longLinkStationLetterModel.title) && Intrinsics.areEqual(this.titleConfig, longLinkStationLetterModel.titleConfig) && Intrinsics.areEqual(this.contentText, longLinkStationLetterModel.contentText) && Intrinsics.areEqual(this.contentTextConfig, longLinkStationLetterModel.contentTextConfig) && Intrinsics.areEqual(this.position, longLinkStationLetterModel.position) && Intrinsics.areEqual(this.activityName, longLinkStationLetterModel.activityName) && Intrinsics.areEqual(this.bodyExtra, longLinkStationLetterModel.bodyExtra) && Intrinsics.areEqual(this.logEventInfo, longLinkStationLetterModel.logEventInfo) && this.userPsortParams == longLinkStationLetterModel.userPsortParams && Intrinsics.areEqual(this.psortTitle, longLinkStationLetterModel.psortTitle) && Intrinsics.areEqual(this.psortText, longLinkStationLetterModel.psortText) && Intrinsics.areEqual(this.psortOpenUrl, longLinkStationLetterModel.psortOpenUrl) && Intrinsics.areEqual(this.psortImageUrl, longLinkStationLetterModel.psortImageUrl) && this.syncType == longLinkStationLetterModel.syncType && Intrinsics.areEqual(this.message, longLinkStationLetterModel.message);
    }

    public int hashCode() {
        Integer num = this.style;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.toast;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.iconUri;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.btnText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.duration;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.schema;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map<String, LongLinkStationLetterTextConfig> map = this.titleConfig;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        String str6 = this.contentText;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Map<String, LongLinkStationLetterTextConfig> map2 = this.contentTextConfig;
        int iHashCode10 = (iHashCode9 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str7 = this.position;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.activityName;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.bodyExtra;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        LogEventInfo logEventInfo = this.logEventInfo;
        int iHashCode14 = (((iHashCode13 + (logEventInfo == null ? 0 : logEventInfo.hashCode())) * 31) + (this.userPsortParams ? 1231 : 1237)) * 31;
        String str10 = this.psortTitle;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.psortText;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.psortOpenUrl;
        int iHashCode17 = (iHashCode16 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.psortImageUrl;
        int iHashCode18 = (((iHashCode17 + (str13 == null ? 0 : str13.hashCode())) * 31) + this.syncType) * 31;
        InnerPushMessage innerPushMessage = this.message;
        return iHashCode18 + (innerPushMessage != null ? innerPushMessage.hashCode() : 0);
    }

    public String toString() {
        return "LongLinkStationLetterModel(style=" + this.style + ", toast=" + this.toast + ", iconUri=" + this.iconUri + ", btnText=" + this.btnText + ", duration=" + this.duration + ", schema=" + this.schema + ", title=" + this.title + ", titleConfig=" + this.titleConfig + ", contentText=" + this.contentText + ", contentTextConfig=" + this.contentTextConfig + ", position=" + this.position + ", activityName=" + this.activityName + ", bodyExtra=" + this.bodyExtra + ", logEventInfo=" + this.logEventInfo + ", userPsortParams=" + this.userPsortParams + ", psortTitle=" + this.psortTitle + ", psortText=" + this.psortText + ", psortOpenUrl=" + this.psortOpenUrl + ", psortImageUrl=" + this.psortImageUrl + ", syncType=" + this.syncType + ", message=" + this.message + ')';
    }

    public final String getActivityName() {
        return this.activityName;
    }

    public final String getBodyExtra() {
        return this.bodyExtra;
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final Map<String, LongLinkStationLetterTextConfig> getContentTextConfig() {
        return this.contentTextConfig;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final String getIconUri() {
        return this.iconUri;
    }

    public final LogEventInfo getLogEventInfo() {
        return this.logEventInfo;
    }

    public final InnerPushMessage getMessage() {
        return this.message;
    }

    public final String getPosition() {
        return this.position;
    }

    public final String getPsortImageUrl() {
        return this.psortImageUrl;
    }

    public final String getPsortOpenUrl() {
        return this.psortOpenUrl;
    }

    public final String getPsortText() {
        return this.psortText;
    }

    public final String getPsortTitle() {
        return this.psortTitle;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Integer getStyle() {
        return this.style;
    }

    public final int getSyncType() {
        return this.syncType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Map<String, LongLinkStationLetterTextConfig> getTitleConfig() {
        return this.titleConfig;
    }

    public final String getToast() {
        return this.toast;
    }

    public final boolean getUserPsortParams() {
        return this.userPsortParams;
    }

    public LongLinkStationLetterModel() {
        this(0, null, null, null, 5000L, null, null, null, null, null, null, null, null, null, false, "", "", "", "", 0, null);
    }

    public final void setMessage(InnerPushMessage innerPushMessage) {
        this.message = innerPushMessage;
    }

    public final void setPsortImageUrl(String str) {
        this.psortImageUrl = str;
    }

    public final void setPsortOpenUrl(String str) {
        this.psortOpenUrl = str;
    }

    public final void setPsortText(String str) {
        this.psortText = str;
    }

    public final void setPsortTitle(String str) {
        this.psortTitle = str;
    }

    public final void setSyncType(int i) {
        this.syncType = i;
    }

    public final void setUserPsortParams(boolean z) {
        this.userPsortParams = z;
    }

    public LongLinkStationLetterModel(Integer num, String str, String str2, String str3, Long l, String str4, String str5, Map<String, LongLinkStationLetterTextConfig> map, String str6, Map<String, LongLinkStationLetterTextConfig> map2, String str7, String str8, String str9, LogEventInfo logEventInfo, boolean z, String str10, String str11, String str12, String str13, int i, InnerPushMessage innerPushMessage) {
        this.style = num;
        this.toast = str;
        this.iconUri = str2;
        this.btnText = str3;
        this.duration = l;
        this.schema = str4;
        this.title = str5;
        this.titleConfig = map;
        this.contentText = str6;
        this.contentTextConfig = map2;
        this.position = str7;
        this.activityName = str8;
        this.bodyExtra = str9;
        this.logEventInfo = logEventInfo;
        this.userPsortParams = z;
        this.psortTitle = str10;
        this.psortText = str11;
        this.psortOpenUrl = str12;
        this.psortImageUrl = str13;
        this.syncType = i;
        this.message = innerPushMessage;
    }
}
