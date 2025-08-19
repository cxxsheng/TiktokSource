package com.ss.android.ugc.aweme.familiar.feed.api.pinch.model;

import X.InterfaceC1659000tAF;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PinchDetailFeedParam implements Parcelable {
    public static final Parcelable.Creator<PinchDetailFeedParam> CREATOR = new Parcelable.Creator<PinchDetailFeedParam>() { // from class: X.0eYo
        @Override // android.os.Parcelable.Creator
        public final PinchDetailFeedParam[] newArray(int i) {
            return new PinchDetailFeedParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PinchDetailFeedParam createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            long j = parcel.readLong();
            long j2 = parcel.readLong();
            float f3 = parcel.readFloat();
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            return new PinchDetailFeedParam(string, i, string2, string3, string4, f, f2, i2, i3, i4, i5, z, z2, z3, z4, i6, i7, z5, j, j2, f3, z6);
        }
    };
    public Bitmap A;
    public IPlayerManager B;
    public InterfaceC1659000tAF C;
    public String a;
    public int b;
    public String c;
    public String d;
    public String e;
    public float f;
    public float g;
    public int h;
    public int i;
    public int j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f9730m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public final boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f9731t;
    public float u;
    public final boolean v;
    public Aweme w;
    public Aweme x;
    public Aweme y;
    public Aweme z;

    public PinchDetailFeedParam() {
        this(0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeInt(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeFloat(this.f);
        dest.writeFloat(this.g);
        dest.writeInt(this.h);
        dest.writeInt(this.i);
        dest.writeInt(this.j);
        dest.writeInt(this.k);
        dest.writeInt(this.l ? 1 : 0);
        dest.writeInt(this.f9730m ? 1 : 0);
        dest.writeInt(this.n ? 1 : 0);
        dest.writeInt(this.o ? 1 : 0);
        dest.writeInt(this.p);
        dest.writeInt(this.q);
        dest.writeInt(this.r ? 1 : 0);
        dest.writeLong(this.s);
        dest.writeLong(this.f9731t);
        dest.writeFloat(this.u);
        dest.writeInt(this.v ? 1 : 0);
    }

    public /* synthetic */ PinchDetailFeedParam(int i) {
        this("", 0, "", "", "", 0.0f, 0.0f, 0, 0, 0, 0, false, false, false, true, 0, 0, true, 0L, 1L, 1.0f, false);
    }

    public PinchDetailFeedParam(String str, int i, String str2, String str3, String str4, float f, float f2, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, int i6, int i7, boolean z5, long j, long j2, float f3, boolean z6) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.g = f2;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = i5;
        this.l = z;
        this.f9730m = z2;
        this.n = z3;
        this.o = z4;
        this.p = i6;
        this.q = i7;
        this.r = z5;
        this.s = j;
        this.f9731t = j2;
        this.u = f3;
        this.v = z6;
    }
}
