package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class PitayaMlConfig implements Parcelable {
    public static final Parcelable.Creator<PitayaMlConfig> CREATOR = new C445510HSg(PitayaMlConfig.class);

    @SerializedName("business_name")
    public String businessName;

    @SerializedName("enabled_fetcher")
    public boolean enabledFetcher;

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
        parcel.writeByte(this.enabledFetcher ? (byte) 1 : (byte) 0);
    }

    public final String getBusinessName() {
        return this.businessName;
    }

    public final boolean getEnabledFetcher() {
        return this.enabledFetcher;
    }

    public final String getOutType() {
        return this.outType;
    }

    public PitayaMlConfig() {
        this.enabledFetcher = true;
    }

    public String toString() {
        return super.toString();
    }

    public final void setBusinessName(String str) {
        this.businessName = str;
    }

    public final void setEnabledFetcher(boolean z) {
        this.enabledFetcher = z;
    }

    public final void setOutType(String str) {
        this.outType = str;
    }

    public PitayaMlConfig(Parcel parcel) {
        this.enabledFetcher = true;
        this.businessName = parcel.readString();
        this.outType = parcel.readString();
        this.enabledFetcher = parcel.readByte() != 0;
    }
}
