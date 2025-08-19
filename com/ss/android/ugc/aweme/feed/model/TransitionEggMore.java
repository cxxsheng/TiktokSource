package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class TransitionEggMore implements Serializable, Parcelable {
    public static final Parcelable.Creator<TransitionEggMore> CREATOR = new C445510HSg(TransitionEggMore.class);

    @SerializedName("image_name")
    public String imageName;

    @SerializedName("image_url")
    public UrlModel imageUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.imageUrl, i);
        parcel.writeString(this.imageName);
    }

    public TransitionEggMore() {
    }

    public final String getImageName() {
        return this.imageName;
    }

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final void setImageName(String str) {
        this.imageName = str;
    }

    public final void setImageUrl(UrlModel urlModel) {
        this.imageUrl = urlModel;
    }

    public TransitionEggMore(Parcel parcel) {
        this.imageUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.imageName = parcel.readString();
    }
}
