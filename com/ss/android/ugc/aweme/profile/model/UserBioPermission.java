package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class UserBioPermission implements Serializable, Parcelable {
    public static final Parcelable.Creator<UserBioPermission> CREATOR = new C445510HSg(UserBioPermission.class);

    @SerializedName("enable_download_app_link")
    public boolean enableDownloadAppLink;

    @SerializedName("enable_email")
    public boolean enableEmail;

    @SerializedName("enable_location")
    public boolean enableLocation;

    @SerializedName("enable_phone")
    public boolean enablePhone;

    @SerializedName("enable_url")
    public boolean enableUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.enableUrl ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableEmail ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enablePhone ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableLocation ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableDownloadAppLink ? (byte) 1 : (byte) 0);
    }

    public UserBioPermission() {
    }

    public final boolean getEnableDownloadAppLink() {
        return this.enableDownloadAppLink;
    }

    public final boolean getEnableEmail() {
        return this.enableEmail;
    }

    public final boolean getEnableLocation() {
        return this.enableLocation;
    }

    public final boolean getEnablePhone() {
        return this.enablePhone;
    }

    public final boolean getEnableUrl() {
        return this.enableUrl;
    }

    public final void setEnableDownloadAppLink(boolean z) {
        this.enableDownloadAppLink = z;
    }

    public final void setEnableEmail(boolean z) {
        this.enableEmail = z;
    }

    public final void setEnableLocation(boolean z) {
        this.enableLocation = z;
    }

    public final void setEnablePhone(boolean z) {
        this.enablePhone = z;
    }

    public final void setEnableUrl(boolean z) {
        this.enableUrl = z;
    }

    public UserBioPermission(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enableUrl = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.enableEmail = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.enablePhone = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.enableLocation = z4;
        this.enableDownloadAppLink = parcel.readByte() != 0;
    }
}
