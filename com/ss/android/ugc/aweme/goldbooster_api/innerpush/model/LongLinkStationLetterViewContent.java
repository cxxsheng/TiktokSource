package com.ss.android.ugc.aweme.goldbooster_api.innerpush.model;

import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LongLinkStationLetterViewContent extends BannerInfo {
    public String activityName;
    public String bodyExtra;
    public String btnText;
    public String contentText;
    public Map<String, LongLinkStationLetterTextConfig> contentTextConfig;
    public Long duration;
    public String iconUri;
    public LogEventInfo logEventInfo;
    public InnerPushMessage message;
    public String position;
    public String schema;
    public Integer style;
    public int syncType;
    public String title;
    public Map<String, LongLinkStationLetterTextConfig> titleConfig;
    public String toast;
    public boolean userPsortParams;

    public final LongLinkStationLetterViewContent copy(Integer num, String str, String str2, String str3, Long l, String str4, String str5, Map<String, LongLinkStationLetterTextConfig> map, String str6, Map<String, LongLinkStationLetterTextConfig> map2, String str7, String str8, String str9, LogEventInfo logEventInfo, InnerPushMessage innerPushMessage, int i, boolean z) {
        return new LongLinkStationLetterViewContent(num, str, str2, str3, l, str4, str5, map, str6, map2, str7, str8, str9, logEventInfo, innerPushMessage, i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongLinkStationLetterViewContent)) {
            return false;
        }
        LongLinkStationLetterViewContent longLinkStationLetterViewContent = (LongLinkStationLetterViewContent) obj;
        return Intrinsics.areEqual(this.style, longLinkStationLetterViewContent.style) && Intrinsics.areEqual(this.toast, longLinkStationLetterViewContent.toast) && Intrinsics.areEqual(this.iconUri, longLinkStationLetterViewContent.iconUri) && Intrinsics.areEqual(this.btnText, longLinkStationLetterViewContent.btnText) && Intrinsics.areEqual(this.duration, longLinkStationLetterViewContent.duration) && Intrinsics.areEqual(this.schema, longLinkStationLetterViewContent.schema) && Intrinsics.areEqual(this.title, longLinkStationLetterViewContent.title) && Intrinsics.areEqual(this.titleConfig, longLinkStationLetterViewContent.titleConfig) && Intrinsics.areEqual(this.contentText, longLinkStationLetterViewContent.contentText) && Intrinsics.areEqual(this.contentTextConfig, longLinkStationLetterViewContent.contentTextConfig) && Intrinsics.areEqual(this.position, longLinkStationLetterViewContent.position) && Intrinsics.areEqual(this.activityName, longLinkStationLetterViewContent.activityName) && Intrinsics.areEqual(this.bodyExtra, longLinkStationLetterViewContent.bodyExtra) && Intrinsics.areEqual(this.logEventInfo, longLinkStationLetterViewContent.logEventInfo) && Intrinsics.areEqual(this.message, longLinkStationLetterViewContent.message) && this.syncType == longLinkStationLetterViewContent.syncType && this.userPsortParams == longLinkStationLetterViewContent.userPsortParams;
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
        int iHashCode14 = (iHashCode13 + (logEventInfo == null ? 0 : logEventInfo.hashCode())) * 31;
        InnerPushMessage innerPushMessage = this.message;
        return ((((iHashCode14 + (innerPushMessage != null ? innerPushMessage.hashCode() : 0)) * 31) + this.syncType) * 31) + (this.userPsortParams ? 1231 : 1237);
    }

    public String toString() {
        return "LongLinkStationLetterViewContent(style=" + this.style + ", toast=" + this.toast + ", iconUri=" + this.iconUri + ", btnText=" + this.btnText + ", duration=" + this.duration + ", schema=" + this.schema + ", title=" + this.title + ", titleConfig=" + this.titleConfig + ", contentText=" + this.contentText + ", contentTextConfig=" + this.contentTextConfig + ", position=" + this.position + ", activityName=" + this.activityName + ", bodyExtra=" + this.bodyExtra + ", logEventInfo=" + this.logEventInfo + ", message=" + this.message + ", syncType=" + this.syncType + ", userPsortParams=" + this.userPsortParams + ')';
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

    public LongLinkStationLetterViewContent() {
        this(0, null, null, null, 5000L, null, null, null, null, null, null, null, null, null, null, 0, false);
    }

    public final void setActivityName(String str) {
        this.activityName = str;
    }

    public final void setBodyExtra(String str) {
        this.bodyExtra = str;
    }

    public final void setBtnText(String str) {
        this.btnText = str;
    }

    public final void setContentText(String str) {
        this.contentText = str;
    }

    public final void setContentTextConfig(Map<String, LongLinkStationLetterTextConfig> map) {
        this.contentTextConfig = map;
    }

    public final void setDuration(Long l) {
        this.duration = l;
    }

    public final void setIconUri(String str) {
        this.iconUri = str;
    }

    public final void setLogEventInfo(LogEventInfo logEventInfo) {
        this.logEventInfo = logEventInfo;
    }

    public final void setMessage(InnerPushMessage innerPushMessage) {
        this.message = innerPushMessage;
    }

    public final void setPosition(String str) {
        this.position = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setStyle(Integer num) {
        this.style = num;
    }

    public final void setSyncType(int i) {
        this.syncType = i;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTitleConfig(Map<String, LongLinkStationLetterTextConfig> map) {
        this.titleConfig = map;
    }

    public final void setToast(String str) {
        this.toast = str;
    }

    public final void setUserPsortParams(boolean z) {
        this.userPsortParams = z;
    }

    public LongLinkStationLetterViewContent(Integer num, String str, String str2, String str3, Long l, String str4, String str5, Map<String, LongLinkStationLetterTextConfig> map, String str6, Map<String, LongLinkStationLetterTextConfig> map2, String str7, String str8, String str9, LogEventInfo logEventInfo, InnerPushMessage innerPushMessage, int i, boolean z) {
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
        this.message = innerPushMessage;
        this.syncType = i;
        this.userPsortParams = z;
    }
}
