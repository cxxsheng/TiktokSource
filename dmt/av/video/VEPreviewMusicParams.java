package dmt.av.video;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import dmt.av.video.VEPreviewMusicParams;

/* loaded from: classes10.dex */
public class VEPreviewMusicParams implements Parcelable {
    public static final Parcelable.Creator<VEPreviewMusicParams> CREATOR = new Parcelable.Creator<VEPreviewMusicParams>() { // from class: X.0Rtd
        @Override // android.os.Parcelable.Creator
        public final VEPreviewMusicParams[] newArray(int i) {
            return new VEPreviewMusicParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEPreviewMusicParams createFromParcel(Parcel parcel) {
            return new VEPreviewMusicParams(parcel);
        }
    };
    public String a;
    public int b;
    public int c;
    public int d;
    public float e;
    public String f;
    public final String g;
    public final Float h;
    public final Boolean i;
    public float j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final int f14254m;
    public final int n;
    public boolean o;
    public int p;
    public final double q;
    public final double r;
    public final double s;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public VEPreviewMusicParams() {
        this.h = Float.valueOf(1.0f);
        this.i = Boolean.TRUE;
        this.k = 1;
        this.l = false;
        this.q = 0.0d;
        this.r = 0.0d;
        this.s = 0.0d;
        this.e = 1.0f;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEPreviewMusicParams{mPath='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", mInPoint=");
        sb.append(this.b);
        sb.append(", mDuration=");
        sb.append(this.c);
        sb.append(", mVolume=");
        sb.append(this.e);
        sb.append(", previewStartTime=");
        sb.append(this.j);
        sb.append(", bgmdelay=");
        sb.append(this.p);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEPreviewMusicParams(Parcel parcel) {
        boolean z;
        boolean z2;
        this.h = Float.valueOf(1.0f);
        this.i = Boolean.TRUE;
        this.k = 1;
        this.l = false;
        this.q = 0.0d;
        this.r = 0.0d;
        this.s = 0.0d;
        this.a = parcel.readString();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.e = parcel.readFloat();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = Float.valueOf(parcel.readFloat());
        if (parcel.readInt() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.i = Boolean.valueOf(z);
        this.k = parcel.readInt();
        this.j = parcel.readFloat();
        if (parcel.readByte() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.f14254m = parcel.readInt();
        this.n = parcel.readInt();
        this.o = parcel.readByte() == 1;
        this.p = parcel.readInt();
        this.q = parcel.readDouble();
        this.r = parcel.readDouble();
        this.s = parcel.readDouble();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeFloat(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeFloat(this.h.floatValue());
        parcel.writeInt(this.i.booleanValue() ? 1 : 0);
        parcel.writeInt(this.k);
        parcel.writeFloat(this.j);
        parcel.writeInt(this.l ? 1 : 0);
        parcel.writeInt(this.f14254m);
        parcel.writeInt(this.n);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.p);
        parcel.writeDouble(this.q);
        parcel.writeDouble(this.r);
        parcel.writeDouble(this.s);
    }
}
