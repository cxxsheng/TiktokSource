package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes14.dex */
public class ProfileUrlModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileUrlModel> CREATOR = new C445510HSg(ProfileUrlModel.class);

    @SerializedName("dark_cover_color")
    public String darkCoverColor;

    @SerializedName("light_cover_color")
    public String lightCoverColor;

    @SerializedName("cover_url")
    public UrlModel urlStruct;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.urlStruct, i);
        parcel.writeString(this.lightCoverColor);
        parcel.writeString(this.darkCoverColor);
    }

    public ProfileUrlModel() {
    }

    public String getDarkCoverColor() {
        return this.darkCoverColor;
    }

    public String getLightCoverColor() {
        return this.lightCoverColor;
    }

    public UrlModel getUrlStruct() {
        return this.urlStruct;
    }

    public void setDarkCoverColor(String str) {
        this.darkCoverColor = str;
    }

    public void setLightCoverColor(String str) {
        this.lightCoverColor = str;
    }

    public void setUrlStruct(UrlModel urlModel) {
        this.urlStruct = urlModel;
    }

    public ProfileUrlModel(Parcel parcel) {
        this.urlStruct = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.lightCoverColor = parcel.readString();
        this.darkCoverColor = parcel.readString();
    }
}
