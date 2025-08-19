package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class VideoCover implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoCover> CREATOR = new C445510HSg(VideoCover.class);

    @SerializedName("offset")
    public Integer offset;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public Video video;

    @SerializedName("video_id")
    public String videoId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.videoId);
        parcel.writeParcelable(this.video, i);
        if (this.offset == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.offset.intValue());
        }
    }

    public VideoCover() {
    }

    public final Integer getOffset() {
        return this.offset;
    }

    public final Video getVideo() {
        return this.video;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final void setOffset(Integer num) {
        this.offset = num;
    }

    public final void setVideo(Video video) {
        this.video = video;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public VideoCover(Parcel parcel) {
        Integer numValueOf;
        this.videoId = parcel.readString();
        this.video = (Video) parcel.readParcelable(Video.class.getClassLoader());
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.offset = numValueOf;
    }
}
