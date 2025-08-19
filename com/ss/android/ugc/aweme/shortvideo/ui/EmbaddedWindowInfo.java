package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C2370491Hk4;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class EmbaddedWindowInfo implements Parcelable {
    public static final C2370491Hk4 CREATOR = new C2370491Hk4();

    @SerializedName("w")
    public int a;

    @SerializedName("h")
    public int b;

    @SerializedName("x")
    public int c;

    @SerializedName("y")
    public int d;

    @SerializedName("s")
    public int e;

    @SerializedName("e")
    public int f;

    public final void LIZJ() {
        this.e = 0;
    }

    public final void LJ() {
        this.c = 0;
    }

    public final void LJFF() {
        this.d = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public EmbaddedWindowInfo() {
    }

    public final void LIZ() {
        this.f = UserPublishActiveness.INVALID_VALUE;
    }

    public final void LIZIZ(int i) {
        this.b = i;
    }

    public final void LIZLLL(int i) {
        this.a = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmbaddedWindowInfo(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
    }

    public EmbaddedWindowInfo(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
