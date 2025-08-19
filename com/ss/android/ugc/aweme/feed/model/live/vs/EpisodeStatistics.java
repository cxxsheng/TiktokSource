package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class EpisodeStatistics implements Serializable, Parcelable {
    public static final Parcelable.Creator<EpisodeStatistics> CREATOR = new C445510HSg(EpisodeStatistics.class);

    @SerializedName("comment_count")
    public long commentCount;

    @SerializedName("digg_count")
    public long diggCount;

    @SerializedName("download_count")
    public long downloadCount;

    @SerializedName("forward_count")
    public long forwardCount;

    @SerializedName("id")
    public String id;

    @SerializedName("lose_comment_count")
    public int loseCommentCount;

    @SerializedName("lose_count")
    public int loseCount;

    @SerializedName("play_count")
    public long playCount;

    @SerializedName("share_count")
    public long shareSount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeLong(this.commentCount);
        parcel.writeLong(this.diggCount);
        parcel.writeLong(this.downloadCount);
        parcel.writeLong(this.playCount);
        parcel.writeLong(this.shareSount);
        parcel.writeLong(this.forwardCount);
        parcel.writeInt(this.loseCount);
        parcel.writeInt(this.loseCommentCount);
    }

    public EpisodeStatistics() {
    }

    public EpisodeStatistics(Parcel parcel) {
        this.id = parcel.readString();
        this.commentCount = parcel.readLong();
        this.diggCount = parcel.readLong();
        this.downloadCount = parcel.readLong();
        this.playCount = parcel.readLong();
        this.shareSount = parcel.readLong();
        this.forwardCount = parcel.readLong();
        this.loseCount = parcel.readInt();
        this.loseCommentCount = parcel.readInt();
    }
}
