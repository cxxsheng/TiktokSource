package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public class EnterprisePermission implements Serializable, Parcelable {
    public static final Parcelable.Creator<EnterprisePermission> CREATOR = new C445510HSg(EnterprisePermission.class);

    @SerializedName("Key")
    public String key;

    @SerializedName("Status")
    public int permissionStatus;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        parcel.writeInt(this.permissionStatus);
    }

    public EnterprisePermission() {
    }

    public String getKey() {
        return this.key;
    }

    public int getPermissionStatus() {
        return this.permissionStatus;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setPermissionStatus(int i) {
        this.permissionStatus = i;
    }

    public EnterprisePermission(Parcel parcel) {
        this.key = parcel.readString();
        this.permissionStatus = parcel.readInt();
    }
}
