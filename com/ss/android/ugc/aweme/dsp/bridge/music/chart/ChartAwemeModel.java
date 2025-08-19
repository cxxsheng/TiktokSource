package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ChartAwemeModel {

    @SerializedName("avatarUrl")
    public String avatarUrl;

    @SerializedName("awemeId")
    public String awemeId;

    @SerializedName("coverUrl")
    public String coverUrl;

    @SerializedName("diggCount")
    public String diggCount;

    @SerializedName("nickName")
    public String nickName;

    @SerializedName("playUrl")
    public String playUrl;

    @SerializedName("templateId")
    public String templateId;

    public final ChartAwemeModel copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new ChartAwemeModel(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartAwemeModel)) {
            return false;
        }
        ChartAwemeModel chartAwemeModel = (ChartAwemeModel) obj;
        return Intrinsics.areEqual(this.awemeId, chartAwemeModel.awemeId) && Intrinsics.areEqual(this.coverUrl, chartAwemeModel.coverUrl) && Intrinsics.areEqual(this.playUrl, chartAwemeModel.playUrl) && Intrinsics.areEqual(this.nickName, chartAwemeModel.nickName) && Intrinsics.areEqual(this.avatarUrl, chartAwemeModel.avatarUrl) && Intrinsics.areEqual(this.templateId, chartAwemeModel.templateId) && Intrinsics.areEqual(this.diggCount, chartAwemeModel.diggCount);
    }

    public int hashCode() {
        String str = this.awemeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.coverUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.playUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nickName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.avatarUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.templateId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.diggCount;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChartAwemeModel(awemeId=");
        sb.append(this.awemeId);
        sb.append(", coverUrl=");
        sb.append(this.coverUrl);
        sb.append(", playUrl=");
        sb.append(this.playUrl);
        sb.append(", nickName=");
        sb.append(this.nickName);
        sb.append(", avatarUrl=");
        sb.append(this.avatarUrl);
        sb.append(", templateId=");
        sb.append(this.templateId);
        sb.append(", diggCount=");
        sb.append(this.diggCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDiggCount() {
        return this.diggCount;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getPlayUrl() {
        return this.playUrl;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setDiggCount(String str) {
        this.diggCount = str;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setPlayUrl(String str) {
        this.playUrl = str;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public ChartAwemeModel(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.awemeId = str;
        this.coverUrl = str2;
        this.playUrl = str3;
        this.nickName = str4;
        this.avatarUrl = str5;
        this.templateId = str6;
        this.diggCount = str7;
    }
}
