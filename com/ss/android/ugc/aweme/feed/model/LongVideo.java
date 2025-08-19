package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class LongVideo implements Serializable, Parcelable {

    @SerializedName("long_video_type")
    public int longVideoType;

    @SerializedName("trailer_start_time")
    public double trailerStartTime;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public Video video;

    @SerializedName("video_control")
    public VideoControl videoControl;
    public static final Parcelable.Creator<LongVideo> CREATOR = new C445510HSg(LongVideo.class);
    public static final ProtoAdapter<LongVideo> ADAPTER = new ProtobufLongVideoStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.longVideoType);
        parcel.writeDouble(this.trailerStartTime);
        parcel.writeParcelable(this.video, i);
        parcel.writeParcelable(this.videoControl, i);
    }

    public LongVideo() {
    }

    public int getLongVideoType() {
        return this.longVideoType;
    }

    public double getTrailerStartTime() {
        return this.trailerStartTime;
    }

    public Video getVideo() {
        return this.video;
    }

    public VideoControl getVideoControl() {
        return this.videoControl;
    }

    public void setLongVideoType(int i) {
        this.longVideoType = i;
    }

    public void setTrailerStartTime(double d) {
        this.trailerStartTime = d;
    }

    public void setVideo(Video video) {
        this.video = video;
    }

    public void setVideoControl(VideoControl videoControl) {
        this.videoControl = videoControl;
    }

    public LongVideo(Parcel parcel) {
        this.longVideoType = parcel.readInt();
        this.trailerStartTime = parcel.readDouble();
        this.video = (Video) parcel.readParcelable(Video.class.getClassLoader());
        this.videoControl = (VideoControl) parcel.readParcelable(VideoControl.class.getClassLoader());
    }
}
