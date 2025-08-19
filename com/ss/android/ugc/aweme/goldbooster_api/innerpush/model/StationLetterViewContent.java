package com.ss.android.ugc.aweme.goldbooster_api.innerpush.model;

import X.C964440b5z;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class StationLetterViewContent extends BannerInfo {
    public String activityName;
    public String btnText;
    public String contentText;
    public Map<String, C964440b5z> contentTextConfig;
    public Long duration;
    public String iconUri;
    public String position;
    public String schema;
    public String title;
    public Map<String, C964440b5z> titleConfig;

    public final StationLetterViewContent copy(String str, String str2, Long l, String str3, String str4, Map<String, C964440b5z> map, String str5, Map<String, C964440b5z> map2, String str6, String str7) {
        return new StationLetterViewContent(str, str2, l, str3, str4, map, str5, map2, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StationLetterViewContent)) {
            return false;
        }
        StationLetterViewContent stationLetterViewContent = (StationLetterViewContent) obj;
        return Intrinsics.areEqual(this.iconUri, stationLetterViewContent.iconUri) && Intrinsics.areEqual(this.btnText, stationLetterViewContent.btnText) && Intrinsics.areEqual(this.duration, stationLetterViewContent.duration) && Intrinsics.areEqual(this.schema, stationLetterViewContent.schema) && Intrinsics.areEqual(this.title, stationLetterViewContent.title) && Intrinsics.areEqual(this.titleConfig, stationLetterViewContent.titleConfig) && Intrinsics.areEqual(this.contentText, stationLetterViewContent.contentText) && Intrinsics.areEqual(this.contentTextConfig, stationLetterViewContent.contentTextConfig) && Intrinsics.areEqual(this.position, stationLetterViewContent.position) && Intrinsics.areEqual(this.activityName, stationLetterViewContent.activityName);
    }

    public int hashCode() {
        String str = this.iconUri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.btnText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.duration;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.schema;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, C964440b5z> map = this.titleConfig;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        String str5 = this.contentText;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map<String, C964440b5z> map2 = this.contentTextConfig;
        int iHashCode8 = (iHashCode7 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str6 = this.position;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.activityName;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StationLetterViewContent(iconUri=");
        sb.append(this.iconUri);
        sb.append(", btnText=");
        sb.append(this.btnText);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", titleConfig=");
        sb.append(this.titleConfig);
        sb.append(", contentText=");
        sb.append(this.contentText);
        sb.append(", contentTextConfig=");
        sb.append(this.contentTextConfig);
        sb.append(", position=");
        sb.append(this.position);
        sb.append(", activityName=");
        sb.append(this.activityName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActivityName() {
        return this.activityName;
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final Map<String, C964440b5z> getContentTextConfig() {
        return this.contentTextConfig;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final String getIconUri() {
        return this.iconUri;
    }

    public final String getPosition() {
        return this.position;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Map<String, C964440b5z> getTitleConfig() {
        return this.titleConfig;
    }

    public StationLetterViewContent() {
        this(null, null, 5000L, null, null, null, null, null, null, null);
    }

    public final void setActivityName(String str) {
        this.activityName = str;
    }

    public final void setBtnText(String str) {
        this.btnText = str;
    }

    public final void setContentText(String str) {
        this.contentText = str;
    }

    public final void setContentTextConfig(Map<String, C964440b5z> map) {
        this.contentTextConfig = map;
    }

    public final void setDuration(Long l) {
        this.duration = l;
    }

    public final void setIconUri(String str) {
        this.iconUri = str;
    }

    public final void setPosition(String str) {
        this.position = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTitleConfig(Map<String, C964440b5z> map) {
        this.titleConfig = map;
    }

    public StationLetterViewContent(String str, String str2, Long l, String str3, String str4, Map<String, C964440b5z> map, String str5, Map<String, C964440b5z> map2, String str6, String str7) {
        this.iconUri = str;
        this.btnText = str2;
        this.duration = l;
        this.schema = str3;
        this.title = str4;
        this.titleConfig = map;
        this.contentText = str5;
        this.contentTextConfig = map2;
        this.position = str6;
        this.activityName = str7;
    }
}
