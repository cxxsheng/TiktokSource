package com.ss.android.ugc.aweme.listen.v2;

import O.O;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeHideSkyLightExperiment;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class EntranceParam implements Parcelable {
    public static final Parcelable.Creator<EntranceParam> CREATOR = new Parcelable.Creator<EntranceParam>() { // from class: X.03US
        @Override // android.os.Parcelable.Creator
        public final EntranceParam[] newArray(int i) {
            return new EntranceParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EntranceParam createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i = parcel.readInt();
            float f = parcel.readFloat();
            long j = parcel.readLong();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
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
            String string8 = parcel.readString();
            int i2 = parcel.readInt();
            long j2 = parcel.readLong();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            return new EntranceParam(string, string2, string3, i, f, j, string4, string5, string6, string7, z, z2, string8, i2, j2, string9, string10, z3, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public final String a;
    public final String b;
    public String c;
    public final int d;
    public float e;
    public long f;
    public final String g;
    public final String h;
    public final String i;
    public String j;
    public final boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10979m;
    public final int n;
    public final long o;
    public final String p;
    public final String q;
    public final boolean r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final String f10980t;
    public final String u;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntranceParam)) {
            return false;
        }
        EntranceParam entranceParam = (EntranceParam) obj;
        return Intrinsics.areEqual(this.a, entranceParam.a) && Intrinsics.areEqual(this.b, entranceParam.b) && Intrinsics.areEqual(this.c, entranceParam.c) && this.d == entranceParam.d && Float.compare(this.e, entranceParam.e) == 0 && this.f == entranceParam.f && Intrinsics.areEqual(this.g, entranceParam.g) && Intrinsics.areEqual(this.h, entranceParam.h) && Intrinsics.areEqual(this.i, entranceParam.i) && Intrinsics.areEqual(this.j, entranceParam.j) && this.k == entranceParam.k && this.l == entranceParam.l && Intrinsics.areEqual(this.f10979m, entranceParam.f10979m) && this.n == entranceParam.n && this.o == entranceParam.o && Intrinsics.areEqual(this.p, entranceParam.p) && Intrinsics.areEqual(this.q, entranceParam.q) && this.r == entranceParam.r && Intrinsics.areEqual(this.s, entranceParam.s) && Intrinsics.areEqual(this.f10980t, entranceParam.f10980t) && Intrinsics.areEqual(this.u, entranceParam.u);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.d) * 31) + Float.floatToIntBits(this.e)) * 31;
        long j = this.f;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.g;
        int iHashCode4 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode7 = (((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.k ? 1231 : 1237)) * 31) + (this.l ? 1231 : 1237)) * 31;
        String str7 = this.f10979m;
        int iHashCode8 = (((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.n) * 31;
        long j2 = this.o;
        int i2 = (iHashCode8 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str8 = this.p;
        int iHashCode9 = (i2 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.q;
        int iHashCode10 = (((iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31) + (this.r ? 1231 : 1237)) * 31;
        String str10 = this.s;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f10980t;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.u;
        return iHashCode12 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        return O.C("EntranceParam(enterFrom=", this.a, ", enterMethod=", this.b, ", selectedAid=", this.c, ", selectIndex=", Integer.valueOf(this.d), ", speed=", Float.valueOf(this.e), ", currentPlayingPosition=", Long.valueOf(this.f), ", entranceAid=", this.g, ", entranceAuthorId=", this.h, ", aidList=", this.i, ", title=", this.j, ", showSkylight=", Boolean.valueOf(this.k), ", transferData=", Boolean.valueOf(this.l), ", scene=", this.f10979m, ", listenMode=", Integer.valueOf(this.n), ", ts=", Long.valueOf(this.o), ", enterTabName=", this.p, ", traceInfo=", this.q, ", showPlayModeTips=", Boolean.valueOf(this.r), ", previousEnterFrom=", this.s, ", previousEnterMethod=", this.f10980t, ", fromMixId=", this.u, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeInt(this.d);
        dest.writeFloat(this.e);
        dest.writeLong(this.f);
        dest.writeString(this.g);
        dest.writeString(this.h);
        dest.writeString(this.i);
        dest.writeString(this.j);
        dest.writeInt(this.k ? 1 : 0);
        dest.writeInt(this.l ? 1 : 0);
        dest.writeString(this.f10979m);
        dest.writeInt(this.n);
        dest.writeLong(this.o);
        dest.writeString(this.p);
        dest.writeString(this.q);
        dest.writeInt(this.r ? 1 : 0);
        dest.writeString(this.s);
        dest.writeString(this.f10980t);
        dest.writeString(this.u);
    }

    public EntranceParam(String enterFrom, String str, String str2, int i, float f, long j, String str3, String str4, String str5, String str6, boolean z, boolean z2, String str7, int i2, long j2, String str8, String str9, boolean z3, String str10, String str11, String str12) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = enterFrom;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = f;
        this.f = j;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = str6;
        this.k = z;
        this.l = z2;
        this.f10979m = str7;
        this.n = i2;
        this.o = j2;
        this.p = str8;
        this.q = str9;
        this.r = z3;
        this.s = str10;
        this.f10980t = str11;
        this.u = str12;
    }

    public EntranceParam(String str, String str2, String str3, int i, float f, long j, String str4, String str5, String str6, String str7, boolean z, String str8, int i2, long j2, String str9, String str10, boolean z2, String str11, String str12, String str13, int i3) {
        this(str, str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 1.0f : f, (i3 & 32) != 0 ? 0L : j, (i3 & 64) != 0 ? null : str4, (i3 & 128) != 0 ? null : str5, (i3 & 256) != 0 ? null : str6, (i3 & 512) != 0 ? null : str7, (i3 & 1024) != 0 ? ((Boolean) ListenAwemeHideSkyLightExperiment.LIZ.getValue()).booleanValue() : z, false, (i3 & 4096) != 0 ? null : str8, (i3 & 8192) != 0 ? 0 : i2, (i3 & 16384) != 0 ? System.currentTimeMillis() : j2, (32768 & i3) != 0 ? null : str9, (65536 & i3) != 0 ? null : str10, (131072 & i3) != 0 ? false : z2, (262144 & i3) != 0 ? null : str11, (524288 & i3) != 0 ? null : str12, (i3 & 1048576) == 0 ? str13 : null);
    }
}
