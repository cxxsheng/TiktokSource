package com.ss.android.ugc.aweme.feed.danmaku.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DanmakuStruct {

    @SerializedName("item_id")
    public String aid;

    @SerializedName("danmaku_id")
    public String danmaKuId;

    @SerializedName("danmaku_logos")
    public final List<DanmakuLogoStruct> danmakuLogos;

    @SerializedName("danmaku_type_bits")
    public long danmakuTypeBits;

    @SerializedName("digg_count")
    public long diggCount;

    @SerializedName("digg_type")
    public int diggType;

    @SerializedName("dislike_type")
    public int dislikeType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public DanmakuExtraStruct extra;

    @SerializedName("has_emoji")
    public boolean hasEmoji;

    @SerializedName("is_ad")
    public final boolean isAd;

    @SerializedName("offset_time")
    public long offsetTime;

    @SerializedName("score")
    public double score;

    @SerializedName("show_digg")
    public boolean showDigg;

    @SerializedName("status")
    public int status;

    @SerializedName("text")
    public String text;

    @SerializedName("user_id")
    public String userId;

    public final DanmakuStruct copy(String str, String str2, String str3, long j, String str4, int i, int i2, int i3, long j2, boolean z, double d, long j3, DanmakuExtraStruct danmakuExtraStruct, boolean z2, List<DanmakuLogoStruct> list, boolean z3) {
        return new DanmakuStruct(str, str2, str3, j, str4, i, i2, i3, j2, z, d, j3, danmakuExtraStruct, z2, list, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DanmakuStruct)) {
            return false;
        }
        DanmakuStruct danmakuStruct = (DanmakuStruct) obj;
        return Intrinsics.areEqual(this.danmaKuId, danmakuStruct.danmaKuId) && Intrinsics.areEqual(this.aid, danmakuStruct.aid) && Intrinsics.areEqual(this.userId, danmakuStruct.userId) && this.offsetTime == danmakuStruct.offsetTime && Intrinsics.areEqual(this.text, danmakuStruct.text) && this.status == danmakuStruct.status && this.diggType == danmakuStruct.diggType && this.dislikeType == danmakuStruct.dislikeType && this.diggCount == danmakuStruct.diggCount && this.showDigg == danmakuStruct.showDigg && Double.compare(this.score, danmakuStruct.score) == 0 && this.danmakuTypeBits == danmakuStruct.danmakuTypeBits && Intrinsics.areEqual(this.extra, danmakuStruct.extra) && this.hasEmoji == danmakuStruct.hasEmoji && Intrinsics.areEqual(this.danmakuLogos, danmakuStruct.danmakuLogos) && this.isAd == danmakuStruct.isAd;
    }

    public int hashCode() {
        String str = this.danmaKuId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.userId;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        long j = this.offsetTime;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str4 = this.text;
        int iHashCode4 = (((((((i + (str4 == null ? 0 : str4.hashCode())) * 31) + this.status) * 31) + this.diggType) * 31) + this.dislikeType) * 31;
        long j2 = this.diggCount;
        int i2 = (((iHashCode4 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.showDigg ? 1231 : 1237)) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.score);
        int i3 = (i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long j3 = this.danmakuTypeBits;
        int i4 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        DanmakuExtraStruct danmakuExtraStruct = this.extra;
        int iHashCode5 = (((i4 + (danmakuExtraStruct == null ? 0 : danmakuExtraStruct.hashCode())) * 31) + (this.hasEmoji ? 1231 : 1237)) * 31;
        List<DanmakuLogoStruct> list = this.danmakuLogos;
        return ((iHashCode5 + (list != null ? list.hashCode() : 0)) * 31) + (this.isAd ? 1231 : 1237);
    }

    public String toString() {
        return "DanmakuStruct(danmaKuId=" + this.danmaKuId + ", aid=" + this.aid + ", userId=" + this.userId + ", offsetTime=" + this.offsetTime + ", text=" + this.text + ", status=" + this.status + ", diggType=" + this.diggType + ", dislikeType=" + this.dislikeType + ", diggCount=" + this.diggCount + ", showDigg=" + this.showDigg + ", score=" + this.score + ", danmakuTypeBits=" + this.danmakuTypeBits + ", extra=" + this.extra + ", hasEmoji=" + this.hasEmoji + ", danmakuLogos=" + this.danmakuLogos + ", isAd=" + this.isAd + ')';
    }

    public final String getAid() {
        return this.aid;
    }

    public final String getDanmaKuId() {
        return this.danmaKuId;
    }

    public final List<DanmakuLogoStruct> getDanmakuLogos() {
        return this.danmakuLogos;
    }

    public final long getDanmakuTypeBits() {
        return this.danmakuTypeBits;
    }

    public final long getDiggCount() {
        return this.diggCount;
    }

    public final int getDiggType() {
        return this.diggType;
    }

    public final int getDislikeType() {
        return this.dislikeType;
    }

    public final DanmakuExtraStruct getExtra() {
        return this.extra;
    }

    public final boolean getHasEmoji() {
        return this.hasEmoji;
    }

    public final long getOffsetTime() {
        return this.offsetTime;
    }

    public final double getScore() {
        return this.score;
    }

    public final boolean getShowDigg() {
        return this.showDigg;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getText() {
        return this.text;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final boolean isAd() {
        return this.isAd;
    }

    public final DanmakuLogoStruct getDanmakuPreLogo() {
        List<DanmakuLogoStruct> list = this.danmakuLogos;
        if (list != null) {
            return (DanmakuLogoStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    public DanmakuStruct() {
        this(null, null, null, 0L, null, 0, 0, 0, 0L, false, 0.0d, 0L, null, true, CollectionsKt__CollectionsKt.emptyList(), false);
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setDanmaKuId(String str) {
        this.danmaKuId = str;
    }

    public final void setDanmakuTypeBits(long j) {
        this.danmakuTypeBits = j;
    }

    public final void setDiggCount(long j) {
        this.diggCount = j;
    }

    public final void setDiggType(int i) {
        this.diggType = i;
    }

    public final void setDislikeType(int i) {
        this.dislikeType = i;
    }

    public final void setExtra(DanmakuExtraStruct danmakuExtraStruct) {
        this.extra = danmakuExtraStruct;
    }

    public final void setHasEmoji(boolean z) {
        this.hasEmoji = z;
    }

    public final void setOffsetTime(long j) {
        this.offsetTime = j;
    }

    public final void setScore(double d) {
        this.score = d;
    }

    public final void setShowDigg(boolean z) {
        this.showDigg = z;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public DanmakuStruct(String str, String str2, String str3, long j, String str4, int i, int i2, int i3, long j2, boolean z, double d, long j3, DanmakuExtraStruct danmakuExtraStruct, boolean z2, List<DanmakuLogoStruct> list, boolean z3) {
        this.danmaKuId = str;
        this.aid = str2;
        this.userId = str3;
        this.offsetTime = j;
        this.text = str4;
        this.status = i;
        this.diggType = i2;
        this.dislikeType = i3;
        this.diggCount = j2;
        this.showDigg = z;
        this.score = d;
        this.danmakuTypeBits = j3;
        this.extra = danmakuExtraStruct;
        this.hasEmoji = z2;
        this.danmakuLogos = list;
        this.isAd = z3;
    }
}
