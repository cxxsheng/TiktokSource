package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class AwemeStatisticsBackup implements Serializable {

    @SerializedName("aweme_id")
    public String aid = "";

    @SerializedName("digg_count")
    public Long diggCount = 0L;

    @SerializedName("download_count")
    public Long downloadCount = 0L;

    @SerializedName("play_count")
    public Long playCount = 0L;

    @SerializedName("share_count")
    public Long shareCount = 0L;

    @SerializedName("forward_count")
    public Long forwardCount = 0L;

    @SerializedName("comment_count")
    public Long commentCount = 0L;

    @SerializedName("recommend_count")
    public Long recommendCount = 0L;

    public final String getAid() {
        return this.aid;
    }

    public final Long getCommentCount() {
        return this.commentCount;
    }

    public final Long getDiggCount() {
        return this.diggCount;
    }

    public final Long getDownloadCount() {
        return this.downloadCount;
    }

    public final Long getForwardCount() {
        return this.forwardCount;
    }

    public final Long getPlayCount() {
        return this.playCount;
    }

    public final Long getRecommendCount() {
        return this.recommendCount;
    }

    public final Long getShareCount() {
        return this.shareCount;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeStatistics{aid='");
        sb.append(this.aid);
        sb.append("', comemntCount=");
        sb.append(this.commentCount);
        sb.append(", diggCount=");
        sb.append(this.diggCount);
        sb.append(", playCount=");
        sb.append(this.playCount);
        sb.append(", shareCount=");
        sb.append(this.shareCount);
        sb.append(", forwardCount=");
        sb.append(this.forwardCount);
        sb.append(", recommendCount=");
        sb.append(this.recommendCount);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setCommentCount(Long l) {
        this.commentCount = l;
    }

    public final void setDiggCount(Long l) {
        this.diggCount = l;
    }

    public final void setDownloadCount$common_feed_release(Long l) {
        this.downloadCount = l;
    }

    public final void setForwardCount(Long l) {
        this.forwardCount = l;
    }

    public final void setPlayCount(Long l) {
        this.playCount = l;
    }

    public final void setRecommendCount(Long l) {
        this.recommendCount = l;
    }

    public final void setShareCount(Long l) {
        this.shareCount = l;
    }
}
