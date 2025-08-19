package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public class AuthenticationInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AuthenticationInfo> CREATOR = new C445510HSg(AuthenticationInfo.class);

    @SerializedName("custom_verify")
    public String customVerify;

    @SerializedName("enterprise_verify_reason")
    public String enterpriseVerifyReason;

    @SerializedName("level_list")
    public List<Integer> levelList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.customVerify);
        parcel.writeString(this.enterpriseVerifyReason);
        parcel.writeList(this.levelList);
    }

    public AuthenticationInfo() {
    }

    public AuthenticationInfo(Parcel parcel) {
        this.customVerify = parcel.readString();
        this.enterpriseVerifyReason = parcel.readString();
        this.levelList = parcel.readArrayList(AuthenticationInfo.class.getClassLoader());
    }
}
