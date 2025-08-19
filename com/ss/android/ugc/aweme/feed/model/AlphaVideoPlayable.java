package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class AlphaVideoPlayable implements Serializable, Parcelable {
    public static final Parcelable.Creator<AlphaVideoPlayable> CREATOR = new C445510HSg(AlphaVideoPlayable.class);

    @SerializedName("video_name")
    public String videoName;

    @SerializedName("video_url")
    public UrlModel videoResource;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.videoResource, i);
        parcel.writeString(this.videoName);
    }

    public AlphaVideoPlayable() {
    }

    public final String getVideoName() {
        return this.videoName;
    }

    public final UrlModel getVideoResource() {
        return this.videoResource;
    }

    public final void setVideoName(String str) {
        this.videoName = str;
    }

    public final void setVideoResource(UrlModel urlModel) {
        this.videoResource = urlModel;
    }

    public AlphaVideoPlayable(Parcel parcel) {
        this.videoResource = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.videoName = parcel.readString();
    }
}
