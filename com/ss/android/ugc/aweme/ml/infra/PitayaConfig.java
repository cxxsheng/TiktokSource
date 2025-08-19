package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class PitayaConfig implements Parcelable {
    public static final Parcelable.Creator<PitayaConfig> CREATOR = new C445510HSg(PitayaConfig.class);

    @SerializedName("business_name")
    public String businessName;

    @SerializedName("out_type")
    public String outType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.businessName);
        parcel.writeString(this.outType);
    }

    public PitayaConfig() {
    }

    public final String getBusinessName() {
        return this.businessName;
    }

    public final String getOutType() {
        return this.outType;
    }

    public String toString() {
        return super.toString();
    }

    public final void setBusinessName(String str) {
        this.businessName = str;
    }

    public final void setOutType(String str) {
        this.outType = str;
    }

    public PitayaConfig(Parcel parcel) {
        this.businessName = parcel.readString();
        this.outType = parcel.readString();
    }
}
