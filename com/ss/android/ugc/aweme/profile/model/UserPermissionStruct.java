package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class UserPermissionStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<UserPermissionStruct> CREATOR = new C445510HSg(UserPermissionStruct.class);

    @SerializedName("key")
    public String key;

    @SerializedName("toast_message")
    public String toastMessage;

    @SerializedName("toast_url")
    public String toastUrl;

    @SerializedName("value")
    public String value;

    @SerializedName("verify_num")
    public int verifyNum;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        parcel.writeString(this.value);
        parcel.writeString(this.toastMessage);
        parcel.writeString(this.toastUrl);
        parcel.writeInt(this.verifyNum);
    }

    public UserPermissionStruct() {
    }

    public String getKey() {
        return this.key;
    }

    public String getToastMessage() {
        return this.toastMessage;
    }

    public String getToastUrl() {
        return this.toastUrl;
    }

    public String getValue() {
        return this.value;
    }

    public int getVerifyNum() {
        return this.verifyNum;
    }

    public UserPermissionStruct(Parcel parcel) {
        this.key = parcel.readString();
        this.value = parcel.readString();
        this.toastMessage = parcel.readString();
        this.toastUrl = parcel.readString();
        this.verifyNum = parcel.readInt();
    }
}
