package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes30.dex */
public final class MovieModule implements Serializable, Parcelable {
    public static final Parcelable.Creator<MovieModule> CREATOR = new C445510HSg(MovieModule.class);

    @SerializedName("info_line1")
    public String infoLine1;

    @SerializedName("info_line2")
    public String infoLine2;

    @SerializedName("info_line3")
    public String infoLine3;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.infoLine1);
        parcel.writeString(this.infoLine2);
        parcel.writeString(this.infoLine3);
    }

    public MovieModule() {
    }

    public final String getInfoLine1() {
        return this.infoLine1;
    }

    public final String getInfoLine2() {
        return this.infoLine2;
    }

    public final String getInfoLine3() {
        return this.infoLine3;
    }

    public final void setInfoLine1(String str) {
        this.infoLine1 = str;
    }

    public final void setInfoLine2(String str) {
        this.infoLine2 = str;
    }

    public final void setInfoLine3(String str) {
        this.infoLine3 = str;
    }

    public MovieModule(Parcel parcel) {
        this.infoLine1 = parcel.readString();
        this.infoLine2 = parcel.readString();
        this.infoLine3 = parcel.readString();
    }
}
