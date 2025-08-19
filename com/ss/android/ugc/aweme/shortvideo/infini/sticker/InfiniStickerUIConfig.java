package com.ss.android.ugc.aweme.shortvideo.infini.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniStickerUIConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniStickerUIConfig implements Parcelable {
    public static final Parcelable.Creator<InfiniStickerUIConfig> CREATOR = new Parcelable.Creator<InfiniStickerUIConfig>() { // from class: X.0SgN
        @Override // android.os.Parcelable.Creator
        public final InfiniStickerUIConfig[] newArray(int i) {
            return new InfiniStickerUIConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniStickerUIConfig createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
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
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (parcel.readInt() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (parcel.readInt() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            return new InfiniStickerUIConfig(f, f2, f3, i, i2, i3, z, z2, z3, z4, z5, z6, z7, z8, parcel.readString());
        }
    };

    @SerializedName("maxScale")
    public float a;

    @SerializedName("minScale")
    public float b;

    @SerializedName("alpha")
    public float c;

    @SerializedName("padding")
    public int d;

    @SerializedName("layer")
    public int e;

    @SerializedName("subLayer")
    public int f;

    @SerializedName("enabled")
    public boolean g;

    @SerializedName("clickable")
    public boolean h;

    @SerializedName("editable")
    public boolean i;

    @SerializedName("deletable")
    public boolean j;

    @SerializedName("isVisible")
    public boolean k;

    @SerializedName("enableRotate")
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("enableMoveHorizontal")
    public boolean f12486m;

    @SerializedName("enableMoveVertical")
    public boolean n;

    @SerializedName("bottomHintText")
    public String o;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniStickerUIConfig)) {
            return false;
        }
        InfiniStickerUIConfig infiniStickerUIConfig = (InfiniStickerUIConfig) obj;
        return Float.compare(this.a, infiniStickerUIConfig.a) == 0 && Float.compare(this.b, infiniStickerUIConfig.b) == 0 && Float.compare(this.c, infiniStickerUIConfig.c) == 0 && this.d == infiniStickerUIConfig.d && this.e == infiniStickerUIConfig.e && this.f == infiniStickerUIConfig.f && this.g == infiniStickerUIConfig.g && this.h == infiniStickerUIConfig.h && this.i == infiniStickerUIConfig.i && this.j == infiniStickerUIConfig.j && this.k == infiniStickerUIConfig.k && this.l == infiniStickerUIConfig.l && this.f12486m == infiniStickerUIConfig.f12486m && this.n == infiniStickerUIConfig.n && Intrinsics.areEqual(this.o, infiniStickerUIConfig.o);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((((((((((((((((((((Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b)) * 31) + Float.floatToIntBits(this.c)) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + (this.g ? 1231 : 1237)) * 31) + (this.h ? 1231 : 1237)) * 31) + (this.i ? 1231 : 1237)) * 31) + (this.j ? 1231 : 1237)) * 31) + (this.k ? 1231 : 1237)) * 31) + (this.l ? 1231 : 1237)) * 31) + (this.f12486m ? 1231 : 1237)) * 31) + (this.n ? 1231 : 1237)) * 31;
        String str = this.o;
        return iFloatToIntBits + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "InfiniStickerUIConfig(maxScale=" + this.a + ", minScale=" + this.b + ", alpha=" + this.c + ", padding=" + this.d + ", layer=" + this.e + ", subLayer=" + this.f + ", enabled=" + this.g + ", clickable=" + this.h + ", editable=" + this.i + ", deletable=" + this.j + ", isVisible=" + this.k + ", enableRotate=" + this.l + ", enableMoveHorizontal=" + this.f12486m + ", enableMoveVertical=" + this.n + ", bottomHintText=" + this.o + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.a);
        dest.writeFloat(this.b);
        dest.writeFloat(this.c);
        dest.writeInt(this.d);
        dest.writeInt(this.e);
        dest.writeInt(this.f);
        dest.writeInt(this.g ? 1 : 0);
        dest.writeInt(this.h ? 1 : 0);
        dest.writeInt(this.i ? 1 : 0);
        dest.writeInt(this.j ? 1 : 0);
        dest.writeInt(this.k ? 1 : 0);
        dest.writeInt(this.l ? 1 : 0);
        dest.writeInt(this.f12486m ? 1 : 0);
        dest.writeInt(this.n ? 1 : 0);
        dest.writeString(this.o);
    }

    public final String LIZ() {
        return this.o;
    }

    public final boolean LIZIZ() {
        return this.l;
    }

    public final boolean LIZJ() {
        return this.g;
    }

    public final int LIZLLL() {
        return this.e;
    }

    public final int LJ() {
        return this.f;
    }

    public InfiniStickerUIConfig() {
        this(0.0f, 0.0f, 1.0f, 0, 0, 0, true, true, true, true, true, true, true, true, null);
    }

    public InfiniStickerUIConfig(float f, float f2, float f3, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = z4;
        this.k = z5;
        this.l = z6;
        this.f12486m = z7;
        this.n = z8;
        this.o = str;
    }
}
