package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class SmartPhone implements Serializable, Parcelable {

    @SerializedName("encrypt_key")
    public String encryptKey;

    @SerializedName("phone_id")
    public String phoneId;

    @SerializedName("phone_number")
    public String phoneNumber;
    public static final Parcelable.Creator<SmartPhone> CREATOR = new C445510HSg(SmartPhone.class);
    public static final ProtoAdapter<SmartPhone> ADAPTER = new ProtobufSmartPhoneSettingsStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.phoneNumber);
        parcel.writeString(this.phoneId);
        parcel.writeString(this.encryptKey);
    }

    public SmartPhone() {
    }

    public String getEncryptKey() {
        return this.encryptKey;
    }

    public String getPhoneId() {
        return this.phoneId;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public void setEncryptKey(String str) {
        this.encryptKey = str;
    }

    public void setPhoneId(String str) {
        this.phoneId = str;
    }

    public void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public SmartPhone(Parcel parcel) {
        this.phoneNumber = parcel.readString();
        this.phoneId = parcel.readString();
        this.encryptKey = parcel.readString();
    }
}
