package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import X.InterfaceC1720860um1;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SpecialInfo implements InterfaceC1720860um1, Parcelable {
    public static final Parcelable.Creator<SpecialInfo> CREATOR = new C445510HSg(SpecialInfo.class);

    @SerializedName("url")
    public String a;

    @SerializedName("version")
    public String b;

    @SerializedName("type")
    public String c;

    @SerializedName("name")
    public String d;

    @SerializedName("weight")
    public int e;
    public transient boolean f;
    public transient String g = "";
    public transient boolean h;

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
        parcel.writeInt(this.e);
    }

    @Override // X.InterfaceC1720860um1
    public final String LIZ() {
        return this.a;
    }

    public final String LIZIZ() {
        return this.a;
    }

    public final String LIZJ() {
        return this.b;
    }

    public final int LIZLLL() {
        return this.e;
    }

    public final String getName() {
        return this.d;
    }

    public SpecialInfo() {
    }

    public final boolean LJ() {
        return Intrinsics.areEqual(this.c, "2");
    }

    public SpecialInfo(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readInt();
    }
}
