package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class AdImageInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdImageInfo> CREATOR = new C445510HSg(AdImageInfo.class);

    @SerializedName("image_type")
    public int imageType;

    @SerializedName("image_url")
    public UrlModel imageUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.imageType);
        parcel.writeParcelable(this.imageUrl, i);
    }

    public AdImageInfo() {
    }

    public int getImageType() {
        return this.imageType;
    }

    public UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public void setImageType(int i) {
        this.imageType = i;
    }

    public void setImageUrl(UrlModel urlModel) {
        this.imageUrl = urlModel;
    }

    public AdImageInfo(Parcel parcel) {
        this.imageType = parcel.readInt();
        this.imageUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
