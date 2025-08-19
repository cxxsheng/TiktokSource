package com.ss.android.ugc.aweme.classpreload.experiment;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes44.dex */
public final class PreloadClassConfig implements Parcelable {
    public static final Parcelable.Creator<PreloadClassConfig> CREATOR = new C445510HSg(PreloadClassConfig.class);

    @SerializedName("group_name")
    public String a;

    @SerializedName("enable")
    public boolean b;

    @SerializedName("preload_stage")
    public String c;

    @SerializedName("preload_priority")
    public int d;

    @SerializedName("preload_init_delay")
    public int e;
    public Runnable f;

    public final void LJFF() {
        this.b = true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeString(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
    }

    public final boolean LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.a;
    }

    public final int LIZJ() {
        return this.e;
    }

    public final int LIZLLL() {
        return this.d;
    }

    public final String LJ() {
        return this.c;
    }

    public final void LJIIIZ() {
        this.c = "ON_COLD_BOOT_FINISH";
    }

    public PreloadClassConfig() {
        this.a = "";
        this.c = "";
    }

    public final void LJI(String str) {
        this.a = str;
    }

    public final void LJII(int i) {
        this.e = i;
    }

    public final void LJIIIIZZ(int i) {
        this.d = i;
    }

    public PreloadClassConfig(Parcel parcel) {
        boolean z;
        this.a = "";
        this.c = "";
        this.a = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        this.c = parcel.readString();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
    }
}
