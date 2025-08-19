package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class UserInfoFollowLabel implements Serializable, Parcelable {
    public static final Parcelable.Creator<UserInfoFollowLabel> CREATOR = new C445510HSg(UserInfoFollowLabel.class);

    @SerializedName("url")
    public final String labelClickUrl;

    @SerializedName("icon")
    public final UrlModel labelIcon;

    @SerializedName("text")
    public final String labelText;

    @SerializedName("type")
    public final int labelType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.labelType);
        parcel.writeString(this.labelText);
        parcel.writeParcelable(this.labelIcon, i);
        parcel.writeString(this.labelClickUrl);
    }

    public final String getLabelClickUrl() {
        return this.labelClickUrl;
    }

    public final UrlModel getLabelIcon() {
        return this.labelIcon;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final int getLabelType() {
        return this.labelType;
    }

    public UserInfoFollowLabel() {
        this.labelType = -1;
    }

    public UserInfoFollowLabel(Parcel parcel) {
        this.labelType = -1;
        this.labelType = parcel.readInt();
        this.labelText = parcel.readString();
        this.labelIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.labelClickUrl = parcel.readString();
    }
}
