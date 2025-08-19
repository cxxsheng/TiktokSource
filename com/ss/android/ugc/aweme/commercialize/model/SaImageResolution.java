package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class SaImageResolution implements Serializable, Parcelable {
    public static final Parcelable.Creator<SaImageResolution> CREATOR = new C445510HSg(SaImageResolution.class);

    @SerializedName("innerflow")
    public String innerflow;

    @SerializedName("outflow")
    public String outflow;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.innerflow);
        parcel.writeString(this.outflow);
    }

    public SaImageResolution() {
    }

    public final String getInnerflow() {
        return this.innerflow;
    }

    public final String getOutflow() {
        return this.outflow;
    }

    public final void setInnerflow(String str) {
        this.innerflow = str;
    }

    public final void setOutflow(String str) {
        this.outflow = str;
    }

    public SaImageResolution(Parcel parcel) {
        this.innerflow = parcel.readString();
        this.outflow = parcel.readString();
    }
}
