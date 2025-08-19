package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public final class BaseInteractionMessageConf implements Parcelable {
    public static final Parcelable.Creator<BaseInteractionMessageConf> CREATOR = new C445510HSg(BaseInteractionMessageConf.class);

    @SerializedName("name")
    public final String a;

    @SerializedName("msg_type")
    public final int b;

    @SerializedName("rep_msg_type")
    public int c;

    @SerializedName("send_text")
    public final String d;

    @SerializedName("rep_text")
    public final String e;

    @SerializedName("rep_toast")
    public final String f;

    @SerializedName("rep_btn")
    public final String g;

    @SerializedName("action_bar_desc")
    public final String h;

    @SerializedName("action_bar_icon")
    public final String i;

    @SerializedName("desc")
    public final String j;

    @SerializedName("rep_desc")
    public final String k;

    @SerializedName("send_hint_desc")
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("rep_send_hint_desc")
    public final String f10847m;

    @SerializedName("emoji")
    public final String n;

    @SerializedName("day_start_time")
    public final int o;

    @SerializedName("day_end_time")
    public final int p;

    @SerializedName("rep_mode")
    public final int q;

    @SerializedName("rep_schema")
    public final String r;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeString(this.f10847m);
        parcel.writeString(this.n);
        parcel.writeInt(this.o);
        parcel.writeInt(this.p);
        parcel.writeInt(this.q);
        parcel.writeString(this.r);
    }

    public final String LIZ() {
        return this.h;
    }

    public final String LIZIZ() {
        return this.i;
    }

    public final String LIZJ() {
        return this.j;
    }

    public final String LIZLLL() {
        return this.n;
    }

    public final int LJ() {
        return this.p;
    }

    public final int LJFF() {
        return this.b;
    }

    public final String LJI() {
        return this.g;
    }

    public final String LJII() {
        return this.k;
    }

    public final int LJIIIIZZ() {
        return this.q;
    }

    public final int LJIIIZ() {
        return this.c;
    }

    public final String LJIIJ() {
        return this.r;
    }

    public final String LJIIJJI() {
        return this.f10847m;
    }

    public final String LJIIL() {
        return this.e;
    }

    public final String LJIILIIL() {
        return this.f;
    }

    public final String LJIILJJIL() {
        return this.l;
    }

    public final String LJIILL() {
        return this.d;
    }

    public final int LJIILLIIL() {
        return this.o;
    }

    public final String getName() {
        return this.a;
    }

    public BaseInteractionMessageConf() {
        this.a = "";
        this.c = -1;
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.f10847m = "";
        this.n = "";
        this.r = "";
    }

    public final void LJIIZILJ(int i) {
        this.c = i;
    }

    public BaseInteractionMessageConf(Parcel parcel) {
        this.a = "";
        this.c = -1;
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.f10847m = "";
        this.n = "";
        this.r = "";
        this.a = parcel.readString();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
        this.l = parcel.readString();
        this.f10847m = parcel.readString();
        this.n = parcel.readString();
        this.o = parcel.readInt();
        this.p = parcel.readInt();
        this.q = parcel.readInt();
        this.r = parcel.readString();
    }
}
