package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class KtvMusicAudio implements Serializable, Parcelable {
    public static final Parcelable.Creator<KtvMusicAudio> CREATOR = new C445510HSg(KtvMusicAudio.class);

    @SerializedName("play_url_duration")
    public int duration;

    @SerializedName("volume_loudness")
    public double loudness;

    @SerializedName("volume_peak")
    public double peak;

    @SerializedName("play_url_start")
    public int playStart;

    @SerializedName("play_url")
    public UrlModel playUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.loudness);
        parcel.writeDouble(this.peak);
        parcel.writeInt(this.playStart);
        parcel.writeParcelable(this.playUrl, i);
        parcel.writeInt(this.duration);
    }

    public KtvMusicAudio() {
    }

    public final int getDuration() {
        return this.duration;
    }

    public final double getLoudness() {
        return this.loudness;
    }

    public final double getPeak() {
        return this.peak;
    }

    public final int getPlayStart() {
        return this.playStart;
    }

    public final UrlModel getPlayUrl() {
        return this.playUrl;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setLoudness(double d) {
        this.loudness = d;
    }

    public final void setPeak(double d) {
        this.peak = d;
    }

    public final void setPlayStart(int i) {
        this.playStart = i;
    }

    public final void setPlayUrl(UrlModel urlModel) {
        this.playUrl = urlModel;
    }

    public KtvMusicAudio(Parcel parcel) {
        this.loudness = parcel.readDouble();
        this.peak = parcel.readDouble();
        this.playStart = parcel.readInt();
        this.playUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.duration = parcel.readInt();
    }
}
