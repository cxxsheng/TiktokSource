package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class SpeakingImage implements Serializable, Parcelable {
    public static final Parcelable.Creator<SpeakingImage> CREATOR = new C445510HSg(SpeakingImage.class);

    @SerializedName("speaking_high_image")
    public LiveImageModel high;

    @SerializedName("speaking_low_image")
    public LiveImageModel low;

    @SerializedName("speaking_default_image")
    public LiveImageModel medium;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.low, i);
        parcel.writeParcelable(this.medium, i);
        parcel.writeParcelable(this.high, i);
    }

    public SpeakingImage() {
    }

    public boolean isInvalide() {
        if (this.low != null && this.medium != null && this.high != null) {
            return true;
        }
        return false;
    }

    public SpeakingImage(Parcel parcel) {
        this.low = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.medium = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.high = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
    }
}
