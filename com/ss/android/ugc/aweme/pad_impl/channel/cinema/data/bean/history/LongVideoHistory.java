package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.bean.history;

import O.O;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LongVideoHistory {

    @SerializedName("album_id")
    public final String albumId;

    @SerializedName("album_item_id")
    public final String albumItemId;

    @SerializedName("cover_url")
    public final String coverUrl;

    @SerializedName("episode_id")
    public final String episodeId;

    @SerializedName("expired_time")
    public final int expiredTime;

    @SerializedName("msec")
    public final long mesc;

    @SerializedName("play_time")
    public final long playTime;

    @SerializedName("progress")
    public final int progress;

    @SerializedName("purchase_status")
    public final int purchaseStatus;

    @SerializedName("scheme_url")
    public final String schema;

    @SerializedName("seq")
    public final int sec;

    @SerializedName("show_pack_resp_json")
    public final String showPackJson;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("title_after")
    public final String titleAfter;

    @SerializedName("title_before")
    public final String titleBefore;

    public final LongVideoHistory copy(String str, String str2, String str3, String str4, int i, long j, String str5, long j2, int i2, String str6, int i3, int i4, String str7, String str8, String str9) {
        return new LongVideoHistory(str, str2, str3, str4, i, j, str5, j2, i2, str6, i3, i4, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongVideoHistory)) {
            return false;
        }
        LongVideoHistory longVideoHistory = (LongVideoHistory) obj;
        return Intrinsics.areEqual(this.albumId, longVideoHistory.albumId) && Intrinsics.areEqual(this.albumItemId, longVideoHistory.albumItemId) && Intrinsics.areEqual(this.coverUrl, longVideoHistory.coverUrl) && Intrinsics.areEqual(this.title, longVideoHistory.title) && this.progress == longVideoHistory.progress && this.mesc == longVideoHistory.mesc && Intrinsics.areEqual(this.schema, longVideoHistory.schema) && this.playTime == longVideoHistory.playTime && this.expiredTime == longVideoHistory.expiredTime && Intrinsics.areEqual(this.episodeId, longVideoHistory.episodeId) && this.sec == longVideoHistory.sec && this.purchaseStatus == longVideoHistory.purchaseStatus && Intrinsics.areEqual(this.titleBefore, longVideoHistory.titleBefore) && Intrinsics.areEqual(this.titleAfter, longVideoHistory.titleAfter) && Intrinsics.areEqual(this.showPackJson, longVideoHistory.showPackJson);
    }

    public int hashCode() {
        String str = this.albumId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.albumItemId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.coverUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.progress) * 31;
        long j = this.mesc;
        int i = (iHashCode4 + ((int) (j ^ (j >>> 32)))) * 31;
        String str5 = this.schema;
        int iHashCode5 = str5 == null ? 0 : str5.hashCode();
        long j2 = this.playTime;
        int i2 = (((((i + iHashCode5) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.expiredTime) * 31;
        String str6 = this.episodeId;
        int iHashCode6 = (((((i2 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.sec) * 31) + this.purchaseStatus) * 31;
        String str7 = this.titleBefore;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.titleAfter;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.showPackJson;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return O.C("LongVideoHistory(albumId=", this.albumId, ", albumItemId=", this.albumItemId, ", coverUrl=", this.coverUrl, ", title=", this.title, ", progress=", Integer.valueOf(this.progress), ", mesc=", Long.valueOf(this.mesc), ", schema=", this.schema, ", playTime=", Long.valueOf(this.playTime), ", expiredTime=", Integer.valueOf(this.expiredTime), ", episodeId=", this.episodeId, ", sec=", Integer.valueOf(this.sec), ", purchaseStatus=", Integer.valueOf(this.purchaseStatus), ", titleBefore=", this.titleBefore, ", titleAfter=", this.titleAfter, ", showPackJson=", this.showPackJson, ')');
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getAlbumItemId() {
        return this.albumItemId;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getEpisodeId() {
        return this.episodeId;
    }

    public final int getExpiredTime() {
        return this.expiredTime;
    }

    public final long getMesc() {
        return this.mesc;
    }

    public final long getPlayTime() {
        return this.playTime;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final int getPurchaseStatus() {
        return this.purchaseStatus;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getSec() {
        return this.sec;
    }

    public final String getShowPackJson() {
        return this.showPackJson;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleAfter() {
        return this.titleAfter;
    }

    public final String getTitleBefore() {
        return this.titleBefore;
    }

    public LongVideoHistory() {
        this(null, null, null, null, 0, 0L, null, 0L, 0, null, 1, 0, null, null, null);
    }

    public LongVideoHistory(String str, String str2, String str3, String str4, int i, long j, String str5, long j2, int i2, String str6, int i3, int i4, String str7, String str8, String str9) {
        this.albumId = str;
        this.albumItemId = str2;
        this.coverUrl = str3;
        this.title = str4;
        this.progress = i;
        this.mesc = j;
        this.schema = str5;
        this.playTime = j2;
        this.expiredTime = i2;
        this.episodeId = str6;
        this.sec = i3;
        this.purchaseStatus = i4;
        this.titleBefore = str7;
        this.titleAfter = str8;
        this.showPackJson = str9;
    }
}
