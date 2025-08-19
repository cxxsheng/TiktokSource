package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.PromotedMusicTagStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ChartMusicModel {

    @SerializedName("author")
    public String author;

    @SerializedName("authorId")
    public String authorId;

    @SerializedName("coverUrl")
    public String coverUrl;

    @SerializedName("isCollected")
    public Boolean isCollected;

    @SerializedName("playUrl")
    public String playUrl;

    @SerializedName("promoteTagInfo")
    public PromotedMusicTagStruct promoteTagInfo;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("useCount")
    public Integer useCount;

    public final ChartMusicModel copy(String str, String str2, String str3, Integer num, String str4, Boolean bool, String str5, PromotedMusicTagStruct promotedMusicTagStruct) {
        return new ChartMusicModel(str, str2, str3, num, str4, bool, str5, promotedMusicTagStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartMusicModel)) {
            return false;
        }
        ChartMusicModel chartMusicModel = (ChartMusicModel) obj;
        return Intrinsics.areEqual(this.author, chartMusicModel.author) && Intrinsics.areEqual(this.title, chartMusicModel.title) && Intrinsics.areEqual(this.coverUrl, chartMusicModel.coverUrl) && Intrinsics.areEqual(this.useCount, chartMusicModel.useCount) && Intrinsics.areEqual(this.playUrl, chartMusicModel.playUrl) && Intrinsics.areEqual(this.isCollected, chartMusicModel.isCollected) && Intrinsics.areEqual(this.authorId, chartMusicModel.authorId) && Intrinsics.areEqual(this.promoteTagInfo, chartMusicModel.promoteTagInfo);
    }

    public int hashCode() {
        String str = this.author;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.coverUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.useCount;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.playUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isCollected;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.authorId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        PromotedMusicTagStruct promotedMusicTagStruct = this.promoteTagInfo;
        return iHashCode7 + (promotedMusicTagStruct != null ? promotedMusicTagStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChartMusicModel(author=");
        sb.append(this.author);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", coverUrl=");
        sb.append(this.coverUrl);
        sb.append(", useCount=");
        sb.append(this.useCount);
        sb.append(", playUrl=");
        sb.append(this.playUrl);
        sb.append(", isCollected=");
        sb.append(this.isCollected);
        sb.append(", authorId=");
        sb.append(this.authorId);
        sb.append(", promoteTagInfo=");
        sb.append(this.promoteTagInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getPlayUrl() {
        return this.playUrl;
    }

    public final PromotedMusicTagStruct getPromoteTagInfo() {
        return this.promoteTagInfo;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getUseCount() {
        return this.useCount;
    }

    public final Boolean isCollected() {
        return this.isCollected;
    }

    public final void setAuthor(String str) {
        this.author = str;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setCollected(Boolean bool) {
        this.isCollected = bool;
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setPlayUrl(String str) {
        this.playUrl = str;
    }

    public final void setPromoteTagInfo(PromotedMusicTagStruct promotedMusicTagStruct) {
        this.promoteTagInfo = promotedMusicTagStruct;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUseCount(Integer num) {
        this.useCount = num;
    }

    public ChartMusicModel(String str, String str2, String str3, Integer num, String str4, Boolean bool, String str5, PromotedMusicTagStruct promotedMusicTagStruct) {
        this.author = str;
        this.title = str2;
        this.coverUrl = str3;
        this.useCount = num;
        this.playUrl = str4;
        this.isCollected = bool;
        this.authorId = str5;
        this.promoteTagInfo = promotedMusicTagStruct;
    }
}
