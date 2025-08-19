package com.ss.android.ugc.aweme.im.service.service;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public final class EntryLightInteractionConf implements Parcelable {
    public static final Parcelable.Creator<EntryLightInteractionConf> CREATOR = new C445510HSg(EntryLightInteractionConf.class);
    public String a;

    @SerializedName("name")
    public final String b;

    @SerializedName("icon_url")
    public String c;

    @SerializedName("btn")
    public String d;

    @SerializedName("btn_icon_url")
    public final String e;

    @SerializedName("type")
    public final String f;

    @SerializedName("bg_color")
    public final String g;

    @SerializedName("push_icon_url")
    public final String h;

    @SerializedName("priority")
    public final Float i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        if (this.i == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.i.floatValue());
        }
    }

    public final String LIZ() {
        return this.g;
    }

    public final String LIZIZ() {
        return this.h;
    }

    public final String LIZJ() {
        return this.c;
    }

    public final Float LIZLLL() {
        return this.i;
    }

    public final String LJ() {
        return this.e;
    }

    public final String LJFF() {
        return this.d;
    }

    public final String LJI() {
        return this.f;
    }

    public final String getName() {
        return this.b;
    }

    public EntryLightInteractionConf() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = Float.valueOf(0.0f);
    }

    public EntryLightInteractionConf(Parcel parcel) {
        Float fValueOf;
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = Float.valueOf(0.0f);
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        if (parcel.readByte() == 0) {
            fValueOf = null;
        } else {
            fValueOf = Float.valueOf(parcel.readFloat());
        }
        this.i = fValueOf;
    }
}
