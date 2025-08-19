package com.ss.android.vesdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEEqualizerParams;

/* loaded from: classes30.dex */
public class VEEqualizerParams implements Parcelable {
    public static final Parcelable.Creator<VEEqualizerParams> CREATOR = new Parcelable.Creator<VEEqualizerParams>() { // from class: X.0vfv
        @Override // android.os.Parcelable.Creator
        public final VEEqualizerParams[] newArray(int i) {
            return new VEEqualizerParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEEqualizerParams createFromParcel(Parcel parcel) {
            return new VEEqualizerParams(parcel);
        }
    };
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f14109m;
    public final float n;
    public final float o;
    public final float p;
    public final float q;
    public final float r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public final float f14110t;
    public final float u;
    public final float v;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public VEEqualizerParams() {
        this.a = "";
        this.b = 12.0f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 1.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 1.0f;
        this.i = 1.0f;
        this.j = 1.0f;
        this.k = 1.0f;
        this.l = 1.0f;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEEqualizerParams{name='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", preamp=");
        sb.append(this.b);
        sb.append(", amp31=");
        sb.append(this.f14109m);
        sb.append(", amp63=");
        sb.append(this.n);
        sb.append(", amp125=");
        sb.append(this.o);
        sb.append(", amp250=");
        sb.append(this.p);
        sb.append(", amp500=");
        sb.append(this.q);
        sb.append(", amp1000=");
        sb.append(this.r);
        sb.append(", amp2000=");
        sb.append(this.s);
        sb.append(", amp4000=");
        sb.append(this.f14110t);
        sb.append(", amp8000=");
        sb.append(this.u);
        sb.append(", amp16000=");
        sb.append(this.v);
        sb.append(", freqWidth31=");
        sb.append(this.c);
        sb.append(", freqWidth63=");
        sb.append(this.d);
        sb.append(", freqWidth125=");
        sb.append(this.e);
        sb.append(", freqWidth250=");
        sb.append(this.f);
        sb.append(", freqWidth500=");
        sb.append(this.g);
        sb.append(", freqWidth1000=");
        sb.append(this.h);
        sb.append(", freqWidth2000=");
        sb.append(this.i);
        sb.append(", freqWidth4000=");
        sb.append(this.j);
        sb.append(", freqWidth8000=");
        sb.append(this.k);
        sb.append(", freqWidth16000=");
        sb.append(this.l);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEEqualizerParams(Parcel parcel) {
        this.a = "";
        this.b = 12.0f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 1.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 1.0f;
        this.i = 1.0f;
        this.j = 1.0f;
        this.k = 1.0f;
        this.l = 1.0f;
        this.a = parcel.readString();
        this.b = parcel.readFloat();
        this.c = parcel.readFloat();
        this.d = parcel.readFloat();
        this.e = parcel.readFloat();
        this.f = parcel.readFloat();
        this.g = parcel.readFloat();
        this.h = parcel.readFloat();
        this.i = parcel.readFloat();
        this.j = parcel.readFloat();
        this.k = parcel.readFloat();
        this.l = parcel.readFloat();
        this.f14109m = parcel.readFloat();
        this.n = parcel.readFloat();
        this.o = parcel.readFloat();
        this.p = parcel.readFloat();
        this.q = parcel.readFloat();
        this.r = parcel.readFloat();
        this.s = parcel.readFloat();
        this.f14110t = parcel.readFloat();
        this.u = parcel.readFloat();
        this.v = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeFloat(this.b);
        parcel.writeFloat(this.c);
        parcel.writeFloat(this.d);
        parcel.writeFloat(this.e);
        parcel.writeFloat(this.f);
        parcel.writeFloat(this.g);
        parcel.writeFloat(this.h);
        parcel.writeFloat(this.i);
        parcel.writeFloat(this.j);
        parcel.writeFloat(this.k);
        parcel.writeFloat(this.l);
        parcel.writeFloat(this.f14109m);
        parcel.writeFloat(this.n);
        parcel.writeFloat(this.o);
        parcel.writeFloat(this.p);
        parcel.writeFloat(this.q);
        parcel.writeFloat(this.r);
        parcel.writeFloat(this.s);
        parcel.writeFloat(this.f14110t);
        parcel.writeFloat(this.u);
        parcel.writeFloat(this.v);
    }
}
