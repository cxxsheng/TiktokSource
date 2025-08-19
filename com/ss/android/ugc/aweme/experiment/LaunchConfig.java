package com.ss.android.ugc.aweme.experiment;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes6.dex */
public final class LaunchConfig implements Parcelable {
    public static final Parcelable.Creator<LaunchConfig> CREATOR = new C445510HSg(LaunchConfig.class);

    @SerializedName("enable")
    public boolean a;

    @SerializedName("scene_array")
    public String[] b;

    @SerializedName("viewpager_lazy")
    public boolean c;

    @SerializedName("bind_delay")
    public long d;

    @SerializedName("aweme_list_opt")
    public boolean e;

    @SerializedName("other_opt")
    public boolean f;

    @SerializedName("vid_preload_opt")
    public boolean g;

    @SerializedName("report")
    public boolean h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.d);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.h ? (byte) 1 : (byte) 0);
    }

    public final boolean LIZ() {
        return this.e;
    }

    public final long LIZIZ() {
        return this.d;
    }

    public final boolean LIZJ() {
        return this.f;
    }

    public final String[] LIZLLL() {
        return this.b;
    }

    public final boolean LJ() {
        return this.c;
    }

    public final boolean LJFF() {
        return this.a;
    }

    public LaunchConfig() {
        this.d = 500L;
        this.h = true;
    }

    public LaunchConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        this.d = 500L;
        this.h = true;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = parcel.createStringArray();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = parcel.readLong();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.e = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.f = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.g = z5;
        this.h = parcel.readByte() != 0;
    }
}
