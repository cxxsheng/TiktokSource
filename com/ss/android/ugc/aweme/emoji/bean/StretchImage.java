package com.ss.android.ugc.aweme.emoji.bean;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class StretchImage implements Serializable, Parcelable {
    public static final Parcelable.Creator<StretchImage> CREATOR = new C445510HSg(StretchImage.class);

    @SerializedName("android_url")
    public String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.url);
    }

    public StretchImage() {
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public StretchImage(Parcel parcel) {
        this.url = parcel.readString();
    }
}
