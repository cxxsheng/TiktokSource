package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class GradientColor implements Serializable, Parcelable {
    public static final Parcelable.Creator<GradientColor> CREATOR = new C445510HSg(GradientColor.class);

    @SerializedName("begin")
    public String begin;

    @SerializedName("end")
    public String end;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.begin);
        parcel.writeString(this.end);
    }

    public GradientColor() {
    }

    public final String getBegin() {
        return this.begin;
    }

    public final String getEnd() {
        return this.end;
    }

    public final void setBegin(String str) {
        this.begin = str;
    }

    public final void setEnd(String str) {
        this.end = str;
    }

    public GradientColor(Parcel parcel) {
        this.begin = parcel.readString();
        this.end = parcel.readString();
    }
}
