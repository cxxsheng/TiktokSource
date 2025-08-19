package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes52.dex */
public final class ADEventMPExtra implements Serializable, Parcelable {
    public static final Parcelable.Creator<ADEventMPExtra> CREATOR = new C445510HSg(ADEventMPExtra.class);

    @SerializedName("ad_id")
    public String adId;

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("cid")
    public String cId;

    @SerializedName("location")
    public String location;

    @SerializedName("_param_for_special")
    public String paramForSpecial;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.paramForSpecial);
        parcel.writeString(this.adId);
        parcel.writeString(this.authorId);
        parcel.writeString(this.cId);
        parcel.writeString(this.location);
    }

    public final String getAdId() {
        return this.adId;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getCId() {
        return this.cId;
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getParamForSpecial() {
        return this.paramForSpecial;
    }

    public ADEventMPExtra() {
        this.paramForSpecial = "";
        this.adId = "";
        this.authorId = "";
        this.cId = "";
        this.location = "";
    }

    public final void setAdId(String str) {
        this.adId = str;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setCId(String str) {
        this.cId = str;
    }

    public final void setLocation(String str) {
        this.location = str;
    }

    public final void setParamForSpecial(String str) {
        this.paramForSpecial = str;
    }

    public ADEventMPExtra(Parcel parcel) {
        this.paramForSpecial = "";
        this.adId = "";
        this.authorId = "";
        this.cId = "";
        this.location = "";
        this.paramForSpecial = parcel.readString();
        this.adId = parcel.readString();
        this.authorId = parcel.readString();
        this.cId = parcel.readString();
        this.location = parcel.readString();
    }
}
