package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class UserCenterAdjustment implements Serializable, Parcelable {
    public static final Parcelable.Creator<UserCenterAdjustment> CREATOR = new C445510HSg(UserCenterAdjustment.class);

    @SerializedName("reason_code")
    public String reasonCode;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.reasonCode);
    }

    public UserCenterAdjustment() {
    }

    public final String getReasonCode() {
        return this.reasonCode;
    }

    public final void setReasonCode(String str) {
        this.reasonCode = str;
    }

    public UserCenterAdjustment(Parcel parcel) {
        this.reasonCode = parcel.readString();
    }
}
