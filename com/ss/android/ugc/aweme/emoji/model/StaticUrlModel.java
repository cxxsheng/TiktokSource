package com.ss.android.ugc.aweme.emoji.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class StaticUrlModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<StaticUrlModel> CREATOR = new C445510HSg(StaticUrlModel.class);

    @SerializedName("id")
    public long id;

    @SerializedName("static_type")
    public String imageType;

    @SerializedName("static_url")
    public String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.url);
        parcel.writeString(this.imageType);
    }

    public StaticUrlModel() {
    }

    public final long getId() {
        return this.id;
    }

    public final String getImageType() {
        return this.imageType;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setImageType(String str) {
        this.imageType = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public StaticUrlModel(Parcel parcel) {
        this.id = parcel.readLong();
        this.url = parcel.readString();
        this.imageType = parcel.readString();
    }
}
