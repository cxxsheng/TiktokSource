package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class EpisodeVideo implements Serializable, Parcelable {
    public static final Parcelable.Creator<EpisodeVideo> CREATOR = new C445510HSg(EpisodeVideo.class);

    @SerializedName("cast_info")
    public EpisodeVideoModelContainer castInfo;

    @SerializedName("duration")
    public long duration;

    @SerializedName("play_info")
    public EpisodeVideoModelContainer playInfo;

    @SerializedName("start_position")
    public StartLocation startPosition;

    @SerializedName("vid")
    public String vid;

    @SerializedName("watermarked_encrypt")
    public EpisodeVideoModelContainer watermarkedEncrypt;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.playInfo, i);
        parcel.writeParcelable(this.startPosition, i);
        parcel.writeLong(this.duration);
        parcel.writeParcelable(this.castInfo, i);
        parcel.writeParcelable(this.watermarkedEncrypt, i);
        parcel.writeString(this.vid);
    }

    public EpisodeVideo() {
    }

    public EpisodeVideo(Parcel parcel) {
        this.playInfo = (EpisodeVideoModelContainer) parcel.readParcelable(EpisodeVideoModelContainer.class.getClassLoader());
        this.startPosition = (StartLocation) parcel.readParcelable(StartLocation.class.getClassLoader());
        this.duration = parcel.readLong();
        this.castInfo = (EpisodeVideoModelContainer) parcel.readParcelable(EpisodeVideoModelContainer.class.getClassLoader());
        this.watermarkedEncrypt = (EpisodeVideoModelContainer) parcel.readParcelable(EpisodeVideoModelContainer.class.getClassLoader());
        this.vid = parcel.readString();
    }
}
