package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes31.dex */
public final class SchoolInfo implements Parcelable {
    public static final Parcelable.Creator<SchoolInfo> CREATOR = new C445510HSg(SchoolInfo.class);

    @SerializedName("name")
    public final String a;

    @SerializedName("url")
    public final String b;

    @SerializedName("school_id")
    public final String c;

    @SerializedName("has_updated")
    public boolean d;

    public final void LIZLLL() {
        this.d = false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
    }

    public SchoolInfo() {
    }

    public final String LIZ() {
        return this.c;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public final boolean LIZJ() {
        return this.d;
    }

    public SchoolInfo(Parcel parcel) {
        boolean z;
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
    }
}
