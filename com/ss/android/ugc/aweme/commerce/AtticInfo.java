package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes52.dex */
public class AtticInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AtticInfo> CREATOR = new C445510HSg(AtticInfo.class);

    @SerializedName("micro_app_link")
    public String microAppLink;

    @SerializedName("pic_uri")
    public String picUri;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.picUri);
        parcel.writeString(this.microAppLink);
    }

    public AtticInfo() {
    }

    public String getMicroAppLink() {
        return this.microAppLink;
    }

    public String getPicUri() {
        return this.picUri;
    }

    public void setMicroAppLink(String str) {
        this.microAppLink = str;
    }

    public void setPicUri(String str) {
        this.picUri = str;
    }

    public AtticInfo(Parcel parcel) {
        this.picUri = parcel.readString();
        this.microAppLink = parcel.readString();
    }
}
