package com.bytedance.aweme.smart_client_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class SmartClientAwemeInfo {

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("gid")
    public String awemeId;

    @SerializedName("channel_id")
    public String channelId;

    @SerializedName("impr_id")
    public String imprId;

    @SerializedName("is_ad")
    public boolean isAd;

    @SerializedName("next")
    public boolean isNext;

    @SerializedName("is_pitaya_refresh")
    public int isPitayaRefresh;

    @SerializedName("video_cache_size")
    public int videoCacheSize;

    public final SmartClientAwemeInfo copy(String str, String str2, String str3, boolean z, boolean z2, String str4, int i, int i2) {
        return new SmartClientAwemeInfo(str, str2, str3, z, z2, str4, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmartClientAwemeInfo)) {
            return false;
        }
        SmartClientAwemeInfo smartClientAwemeInfo = (SmartClientAwemeInfo) obj;
        return Intrinsics.areEqual(this.awemeId, smartClientAwemeInfo.awemeId) && Intrinsics.areEqual(this.authorId, smartClientAwemeInfo.authorId) && Intrinsics.areEqual(this.channelId, smartClientAwemeInfo.channelId) && this.isAd == smartClientAwemeInfo.isAd && this.isNext == smartClientAwemeInfo.isNext && Intrinsics.areEqual(this.imprId, smartClientAwemeInfo.imprId) && this.videoCacheSize == smartClientAwemeInfo.videoCacheSize && this.isPitayaRefresh == smartClientAwemeInfo.isPitayaRefresh;
    }

    public int hashCode() {
        String str = this.awemeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.authorId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.channelId;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.isAd ? 1231 : 1237)) * 31) + (this.isNext ? 1231 : 1237)) * 31;
        String str4 = this.imprId;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.videoCacheSize) * 31) + this.isPitayaRefresh;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartClientAwemeInfo(awemeId=");
        sb.append(this.awemeId);
        sb.append(", authorId=");
        sb.append(this.authorId);
        sb.append(", channelId=");
        sb.append(this.channelId);
        sb.append(", isAd=");
        sb.append(this.isAd);
        sb.append(", isNext=");
        sb.append(this.isNext);
        sb.append(", imprId=");
        sb.append(this.imprId);
        sb.append(", videoCacheSize=");
        sb.append(this.videoCacheSize);
        sb.append(", isPitayaRefresh=");
        sb.append(this.isPitayaRefresh);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getImprId() {
        return this.imprId;
    }

    public final int getVideoCacheSize() {
        return this.videoCacheSize;
    }

    public final boolean isAd() {
        return this.isAd;
    }

    public final boolean isNext() {
        return this.isNext;
    }

    public final int isPitayaRefresh() {
        return this.isPitayaRefresh;
    }

    public final void setAd(boolean z) {
        this.isAd = z;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setImprId(String str) {
        this.imprId = str;
    }

    public final void setNext(boolean z) {
        this.isNext = z;
    }

    public final void setPitayaRefresh(int i) {
        this.isPitayaRefresh = i;
    }

    public final void setVideoCacheSize(int i) {
        this.videoCacheSize = i;
    }

    public SmartClientAwemeInfo(String str, String str2, String str3, boolean z, boolean z2, String str4, int i, int i2) {
        this.awemeId = str;
        this.authorId = str2;
        this.channelId = str3;
        this.isAd = z;
        this.isNext = z2;
        this.imprId = str4;
        this.videoCacheSize = i;
        this.isPitayaRefresh = i2;
    }
}
