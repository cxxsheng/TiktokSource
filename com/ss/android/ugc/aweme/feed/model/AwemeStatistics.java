package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import X.C709902j8;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class AwemeStatistics implements Serializable, Cloneable, Parcelable {

    @SerializedName("admire_count")
    public Long admireCount;

    @SerializedName("aid")
    public String aid;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("collect_count")
    public long collectCount;

    @SerializedName("comment_count")
    public long commentCount;

    @SerializedName("digg_count")
    public long diggCount;

    @SerializedName("download_count")
    public long downloadCount;

    @SerializedName("exposure_count")
    public long exposureCount;

    @SerializedName("flame_amount_simple_str")
    public String flameAmountSimpleStr;

    @SerializedName("flame_income_count")
    public long flameIncomeCount;

    @SerializedName("flame_income_count_str")
    public String flameIncomeCountStr;

    @SerializedName("flame_send_count")
    public long flameSendCount;

    @SerializedName("forward_count")
    public long forwardCount;

    @SerializedName("friend_digg_count")
    public Long friendDiggCount;

    @SerializedName("has_over_write_mutual_count")
    public boolean hasOverWriteMutualCount;

    @SerializedName("lose_comment_count")
    public int loseCommentCount;

    @SerializedName("lose_count")
    public int loseCount;

    @SerializedName("mutual_friend_comment_count")
    public long mutualFriendCommentCount;

    @SerializedName("mutual_friend_digg_count")
    public long mutualFriendDiggCount;
    public Long originAwemeCommentCount;

    @SerializedName("play_count")
    public long playCount;

    @SerializedName("recommend_count")
    public long recommendCount;

    @SerializedName("share_count")
    public long shareCount;

    @SerializedName("digest")
    public String videoDetailAnalyzeData;

    @SerializedName("whatsapp_share_count")
    public Long whatsappShareCount;
    public static final Parcelable.Creator<AwemeStatistics> CREATOR = new C445510HSg(AwemeStatistics.class);
    public static final ProtoAdapter<AwemeStatistics> ADAPTER = new ProtobufAwemeStatisticsStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.aid);
        parcel.writeLong(this.commentCount);
        parcel.writeLong(this.diggCount);
        parcel.writeString(this.videoDetailAnalyzeData);
        parcel.writeLong(this.exposureCount);
        parcel.writeLong(this.downloadCount);
        parcel.writeLong(this.playCount);
        parcel.writeLong(this.shareCount);
        parcel.writeLong(this.collectCount);
        parcel.writeLong(this.forwardCount);
        parcel.writeInt(this.loseCount);
        parcel.writeInt(this.loseCommentCount);
        if (this.originAwemeCommentCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.originAwemeCommentCount.longValue());
        }
        parcel.writeByte(this.hasOverWriteMutualCount ? (byte) 1 : (byte) 0);
        parcel.writeString(this.awemeId);
        if (this.whatsappShareCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.whatsappShareCount.longValue());
        }
        if (this.admireCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.admireCount.longValue());
        }
        if (this.friendDiggCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.friendDiggCount.longValue());
        }
        parcel.writeLong(this.flameSendCount);
        parcel.writeString(this.flameAmountSimpleStr);
        parcel.writeString(this.flameIncomeCountStr);
        parcel.writeLong(this.flameIncomeCount);
        parcel.writeLong(this.mutualFriendDiggCount);
        parcel.writeLong(this.mutualFriendCommentCount);
        parcel.writeLong(this.recommendCount);
    }

    public String getAid() {
        return this.aid;
    }

    public long getCollectCount() {
        return this.collectCount;
    }

    public long getCommentCount() {
        return this.commentCount;
    }

    public long getDiggCount() {
        return this.diggCount;
    }

    public long getDownloadCount() {
        return this.downloadCount;
    }

    public long getExposureCount() {
        return this.exposureCount;
    }

    public String getFlameAmountSimpleStr() {
        return this.flameAmountSimpleStr;
    }

    public long getForwardCount() {
        return this.forwardCount;
    }

    public int getLoseCommentCount() {
        return this.loseCommentCount;
    }

    public int getLoseCount() {
        return this.loseCount;
    }

    public long getPlayCount() {
        return this.playCount;
    }

    public long getShareCount() {
        return this.shareCount;
    }

    public String getVideoDetailAnalyzeData() {
        return this.videoDetailAnalyzeData;
    }

    public AwemeStatistics() {
        this.collectCount = -1L;
    }

    public Long getOriginAwemeCommentCount() {
        if (this.originAwemeCommentCount == null) {
            this.originAwemeCommentCount = Long.valueOf(this.commentCount);
        }
        return this.originAwemeCommentCount;
    }

    public void tryOverWriteMutualCount() {
        if (this.hasOverWriteMutualCount) {
            return;
        }
        this.hasOverWriteMutualCount = true;
        this.diggCount = this.mutualFriendDiggCount;
        this.commentCount = this.mutualFriendCommentCount;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AwemeStatistics m839clone() {
        AwemeStatistics awemeStatistics = new AwemeStatistics();
        awemeStatistics.aid = this.aid;
        awemeStatistics.commentCount = this.commentCount;
        awemeStatistics.diggCount = this.diggCount;
        awemeStatistics.admireCount = this.admireCount;
        awemeStatistics.playCount = this.playCount;
        awemeStatistics.shareCount = this.shareCount;
        awemeStatistics.collectCount = this.collectCount;
        awemeStatistics.forwardCount = this.forwardCount;
        awemeStatistics.downloadCount = this.downloadCount;
        awemeStatistics.videoDetailAnalyzeData = this.videoDetailAnalyzeData;
        awemeStatistics.friendDiggCount = this.friendDiggCount;
        awemeStatistics.flameAmountSimpleStr = this.flameAmountSimpleStr;
        awemeStatistics.flameIncomeCountStr = this.flameIncomeCountStr;
        awemeStatistics.flameIncomeCount = this.flameIncomeCount;
        awemeStatistics.originAwemeCommentCount = this.originAwemeCommentCount;
        awemeStatistics.mutualFriendCommentCount = this.mutualFriendCommentCount;
        awemeStatistics.mutualFriendDiggCount = this.mutualFriendDiggCount;
        awemeStatistics.hasOverWriteMutualCount = this.hasOverWriteMutualCount;
        awemeStatistics.recommendCount = this.recommendCount;
        return awemeStatistics;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.aid, Long.valueOf(this.commentCount), Long.valueOf(this.diggCount), this.friendDiggCount, this.admireCount, Long.valueOf(this.playCount), Long.valueOf(this.shareCount), Long.valueOf(this.collectCount), Long.valueOf(this.forwardCount), Long.valueOf(this.downloadCount), this.videoDetailAnalyzeData, this.flameAmountSimpleStr, Long.valueOf(this.flameIncomeCount), this.flameIncomeCountStr, Long.valueOf(this.mutualFriendDiggCount), Long.valueOf(this.mutualFriendCommentCount), Boolean.valueOf(this.hasOverWriteMutualCount), Long.valueOf(this.recommendCount)});
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeStatistics{aid='");
        sb.append(this.aid);
        sb.append('\'');
        sb.append(", commentCount=");
        sb.append(this.commentCount);
        sb.append(", diggCount=");
        sb.append(this.diggCount);
        sb.append(", friendDiggCount=");
        sb.append(this.friendDiggCount);
        sb.append(", admireCount=");
        sb.append(this.admireCount);
        sb.append(", playCount=");
        sb.append(this.playCount);
        sb.append(", shareCount=");
        sb.append(this.shareCount);
        sb.append(", collectCount");
        sb.append(this.collectCount);
        sb.append(", forwardCount=");
        sb.append(this.forwardCount);
        sb.append(", downloadCount=");
        sb.append(this.downloadCount);
        sb.append(", flameAmountSimpleStr=");
        sb.append(this.flameAmountSimpleStr);
        sb.append(", flameIncomeCount=");
        sb.append(this.flameIncomeCount);
        sb.append(", flameIncomeCountStr=");
        sb.append(this.flameIncomeCountStr);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAid(String str) {
        this.aid = str;
    }

    public void setCollectCount(long j) {
        this.collectCount = j;
    }

    public void setCommentCount(long j) {
        this.commentCount = j;
    }

    public void setDiggCount(long j) {
        this.diggCount = j;
    }

    public void setDownloadCount(long j) {
        this.downloadCount = j;
    }

    public void setExposureCount(long j) {
        this.exposureCount = j;
    }

    public void setFlameAmountSimpleStr(String str) {
        this.flameAmountSimpleStr = str;
    }

    public void setForwardCount(long j) {
        this.forwardCount = j;
    }

    public void setLoseCommentCount(int i) {
        this.loseCommentCount = i;
    }

    public void setLoseCount(int i) {
        this.loseCount = i;
    }

    public void setPlayCount(long j) {
        this.playCount = j;
    }

    public void setShareCount(long j) {
        this.shareCount = j;
    }

    public void setVideoDetailAnalyzeData(String str) {
        this.videoDetailAnalyzeData = str;
    }

    public AwemeStatistics(Parcel parcel) {
        boolean z;
        this.collectCount = -1L;
        this.aid = parcel.readString();
        this.commentCount = parcel.readLong();
        this.diggCount = parcel.readLong();
        this.videoDetailAnalyzeData = parcel.readString();
        this.exposureCount = parcel.readLong();
        this.downloadCount = parcel.readLong();
        this.playCount = parcel.readLong();
        this.shareCount = parcel.readLong();
        this.collectCount = parcel.readLong();
        this.forwardCount = parcel.readLong();
        this.loseCount = parcel.readInt();
        this.loseCommentCount = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.originAwemeCommentCount = null;
        } else {
            this.originAwemeCommentCount = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasOverWriteMutualCount = z;
        this.awemeId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.whatsappShareCount = null;
        } else {
            this.whatsappShareCount = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.admireCount = null;
        } else {
            this.admireCount = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.friendDiggCount = null;
        } else {
            this.friendDiggCount = Long.valueOf(parcel.readLong());
        }
        this.flameSendCount = parcel.readLong();
        this.flameAmountSimpleStr = parcel.readString();
        this.flameIncomeCountStr = parcel.readString();
        this.flameIncomeCount = parcel.readLong();
        this.mutualFriendDiggCount = parcel.readLong();
        this.mutualFriendCommentCount = parcel.readLong();
        this.recommendCount = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeStatistics)) {
            return false;
        }
        AwemeStatistics awemeStatistics = (AwemeStatistics) obj;
        if (this.commentCount == awemeStatistics.commentCount && this.diggCount == awemeStatistics.diggCount && this.friendDiggCount == awemeStatistics.friendDiggCount && this.admireCount == awemeStatistics.admireCount && this.playCount == awemeStatistics.playCount && this.collectCount == awemeStatistics.collectCount && this.shareCount == awemeStatistics.shareCount && this.forwardCount == awemeStatistics.forwardCount && this.downloadCount == awemeStatistics.downloadCount && TextUtils.equals(this.videoDetailAnalyzeData, awemeStatistics.videoDetailAnalyzeData) && C709902j8.LIZ(this.aid, awemeStatistics.aid) && TextUtils.equals(this.flameAmountSimpleStr, awemeStatistics.flameAmountSimpleStr) && this.flameIncomeCount == awemeStatistics.flameIncomeCount && TextUtils.equals(this.flameIncomeCountStr, awemeStatistics.flameIncomeCountStr) && this.mutualFriendDiggCount == awemeStatistics.mutualFriendDiggCount && this.mutualFriendCommentCount == awemeStatistics.mutualFriendCommentCount && this.hasOverWriteMutualCount == awemeStatistics.hasOverWriteMutualCount && this.recommendCount == awemeStatistics.recommendCount) {
            return true;
        }
        return false;
    }
}
