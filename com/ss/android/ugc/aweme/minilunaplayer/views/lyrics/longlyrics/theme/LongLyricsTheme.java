package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme;

import X.C1098904Bk;
import X.C1900440zRf;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.IndicatorAlignPositionWithLyric;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LongLyricsTheme implements Parcelable {

    /* renamed from: J, reason: collision with root package name */
    public static final LongLyricsTheme f11286J;
    public final boolean A;
    public final float B;
    public final float C;
    public final float D;
    public final float E;
    public final float F;
    public final int G;
    public final boolean H;
    public final int I;
    public final int a;
    public final int b;
    public final int c;
    public final float d;
    public final float e;
    public final float f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final Integer k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f11287m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f11288t;
    public final float u;
    public final float v;
    public final int w;
    public final boolean x;
    public final IndicatorAlignPositionWithLyric y;
    public final int z;
    public static final Parcelable.Creator<LongLyricsTheme> CREATOR = new Parcelable.Creator<LongLyricsTheme>() { // from class: X.1AuM
        @Override // android.os.Parcelable.Creator
        public final LongLyricsTheme[] newArray(int i) {
            return new LongLyricsTheme[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LongLyricsTheme createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            int i8 = parcel.readInt();
            int i9 = parcel.readInt();
            int i10 = parcel.readInt();
            int i11 = parcel.readInt();
            int i12 = parcel.readInt();
            int i13 = parcel.readInt();
            int i14 = parcel.readInt();
            int i15 = parcel.readInt();
            int i16 = parcel.readInt();
            float f4 = parcel.readFloat();
            float f5 = parcel.readFloat();
            int i17 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            IndicatorAlignPositionWithLyric indicatorAlignPositionWithLyricValueOf = IndicatorAlignPositionWithLyric.valueOf(parcel.readString());
            int i18 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            float f6 = parcel.readFloat();
            float f7 = parcel.readFloat();
            float f8 = parcel.readFloat();
            float f9 = parcel.readFloat();
            float f10 = parcel.readFloat();
            int i19 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            return new LongLyricsTheme(i, i2, i3, f, f2, f3, i4, i5, i6, i7, numValueOf, i8, i9, i10, i11, i12, i13, i14, i15, i16, f4, f5, i17, z, indicatorAlignPositionWithLyricValueOf, i18, z2, f6, f7, f8, f9, f10, i19, z3, parcel.readInt());
        }
    };
    public static final int K = C1900440zRf.LIZ(R.color.__res_0x7f061584, null);
    public static final int L = C1900440zRf.LIZ(R.color.__res_0x7f061587, null);
    public static final int M = C1900440zRf.LIZ(R.color.BGInput, null);
    public static final int N = C1900440zRf.LIZ(R.color.__res_0x7f0608b6, null);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongLyricsTheme)) {
            return false;
        }
        LongLyricsTheme longLyricsTheme = (LongLyricsTheme) obj;
        return this.a == longLyricsTheme.a && this.b == longLyricsTheme.b && this.c == longLyricsTheme.c && Float.compare(this.d, longLyricsTheme.d) == 0 && Float.compare(this.e, longLyricsTheme.e) == 0 && Float.compare(this.f, longLyricsTheme.f) == 0 && this.g == longLyricsTheme.g && this.h == longLyricsTheme.h && this.i == longLyricsTheme.i && this.j == longLyricsTheme.j && Intrinsics.areEqual(this.k, longLyricsTheme.k) && this.l == longLyricsTheme.l && this.f11287m == longLyricsTheme.f11287m && this.n == longLyricsTheme.n && this.o == longLyricsTheme.o && this.p == longLyricsTheme.p && this.q == longLyricsTheme.q && this.r == longLyricsTheme.r && this.s == longLyricsTheme.s && this.f11288t == longLyricsTheme.f11288t && Float.compare(this.u, longLyricsTheme.u) == 0 && Float.compare(this.v, longLyricsTheme.v) == 0 && this.w == longLyricsTheme.w && this.x == longLyricsTheme.x && this.y == longLyricsTheme.y && this.z == longLyricsTheme.z && this.A == longLyricsTheme.A && Float.compare(this.B, longLyricsTheme.B) == 0 && Float.compare(this.C, longLyricsTheme.C) == 0 && Float.compare(this.D, longLyricsTheme.D) == 0 && Float.compare(this.E, longLyricsTheme.E) == 0 && Float.compare(this.F, longLyricsTheme.F) == 0 && this.G == longLyricsTheme.G && this.H == longLyricsTheme.H && this.I == longLyricsTheme.I;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((((((((((((this.a * 31) + this.b) * 31) + this.c) * 31) + Float.floatToIntBits(this.d)) * 31) + Float.floatToIntBits(this.e)) * 31) + Float.floatToIntBits(this.f)) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31;
        Integer num = this.k;
        return ((((((((((((((((((((((((((((((((((((((((((((((((iFloatToIntBits + (num == null ? 0 : num.hashCode())) * 31) + this.l) * 31) + this.f11287m) * 31) + this.n) * 31) + this.o) * 31) + this.p) * 31) + this.q) * 31) + this.r) * 31) + this.s) * 31) + this.f11288t) * 31) + Float.floatToIntBits(this.u)) * 31) + Float.floatToIntBits(this.v)) * 31) + this.w) * 31) + (this.x ? 1231 : 1237)) * 31) + this.y.hashCode()) * 31) + this.z) * 31) + (this.A ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.B)) * 31) + Float.floatToIntBits(this.C)) * 31) + Float.floatToIntBits(this.D)) * 31) + Float.floatToIntBits(this.E)) * 31) + Float.floatToIntBits(this.F)) * 31) + this.G) * 31) + (this.H ? 1231 : 1237)) * 31) + this.I;
    }

    public final String toString() {
        return "LongLyricsTheme(longLyricsTrackInfoMarginTopPx=" + this.a + ", longLyricsPageMarginBottomPx=" + this.b + ", longLyricsContentMarginBottomPx=" + this.c + ", playingLyricTextSizePx=" + this.d + ", notPlayingLyricTextSizePx=" + this.e + ", transTextSizePx=" + this.f + ", playingLyricTextColor=" + this.g + ", playingTransTextColor=" + this.h + ", notPlayingLyricTextColor=" + this.i + ", notPlayingTransTextColor=" + this.j + ", selectedLyricTextColor=" + this.k + ", selectedLyricBackgroundColor=" + this.l + ", lyricViewPaddingTopPx=" + this.f11287m + ", lyricViewPaddingBottomPx=" + this.n + ", lyricViewPaddingStartPx=" + this.o + ", lyricViewPaddingEndPx=" + this.p + ", lyricViewMarginStartPx=" + this.q + ", lyricViewMarginTopPx=" + this.r + ", lyricViewMarginEndPx=" + this.s + ", lyricViewMarginBottomPx=" + this.f11288t + ", topRatioToLyricsHeight=" + this.u + ", indicatorRatioToLyricsHeight=" + this.v + ", indicatorHeightPx=" + this.w + ", showIndicator=" + this.x + ", indicatorAlignPosition=" + this.y + ", pressLyricViewColor=" + this.z + ", showLyricViewPressState=" + this.A + ", fadingEdgeWidthPx=" + this.B + ", fadingTopEdgeWidthPct=" + this.C + ", fadingBottomEdgeWidthPct=" + this.D + ", fadingLeftEdgeWidthPct=" + this.E + ", fadingRightEdgeWidthPct=" + this.F + ", fadingPosition=" + this.G + ", hideBottomBarWhenEnter=" + this.H + ", lyricsRecoverTimeS=" + this.I + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
        dest.writeInt(this.c);
        dest.writeFloat(this.d);
        dest.writeFloat(this.e);
        dest.writeFloat(this.f);
        dest.writeInt(this.g);
        dest.writeInt(this.h);
        dest.writeInt(this.i);
        dest.writeInt(this.j);
        Integer num = this.k;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeInt(this.l);
        dest.writeInt(this.f11287m);
        dest.writeInt(this.n);
        dest.writeInt(this.o);
        dest.writeInt(this.p);
        dest.writeInt(this.q);
        dest.writeInt(this.r);
        dest.writeInt(this.s);
        dest.writeInt(this.f11288t);
        dest.writeFloat(this.u);
        dest.writeFloat(this.v);
        dest.writeInt(this.w);
        dest.writeInt(this.x ? 1 : 0);
        dest.writeString(this.y.name());
        dest.writeInt(this.z);
        dest.writeInt(this.A ? 1 : 0);
        dest.writeFloat(this.B);
        dest.writeFloat(this.C);
        dest.writeFloat(this.D);
        dest.writeFloat(this.E);
        dest.writeFloat(this.F);
        dest.writeInt(this.G);
        dest.writeInt(this.H ? 1 : 0);
        dest.writeInt(this.I);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i = 0;
        float f = 0.0f;
        f11286J = new LongLyricsTheme(i, i, i, i, i, i, i, null, i, i, i, f, 0 == true ? 1 : 0, f, f, -4, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LongLyricsTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, Integer num, int i8, int i9, int i10, float f, IndicatorAlignPositionWithLyric indicatorAlignPositionWithLyric, float f2, float f3, int i11, int i12) {
        float fLIZLLL;
        float fLIZLLL2;
        float fLIZLLL3;
        int iLIZLLL;
        int iLIZLLL2;
        int iLIZLLL3;
        int iLIZLLL4;
        int iLIZLLL5;
        int iLIZLLL6;
        float f4;
        int iLIZLLL7;
        int i13;
        boolean z;
        float fLIZIZ;
        int i14;
        float f5 = f3;
        float f6 = f;
        int iLIZLLL8 = i9;
        int i15 = i8;
        Integer num2 = num;
        int i16 = i7;
        int i17 = i5;
        IndicatorAlignPositionWithLyric indicatorAlignPositionWithLyric2 = indicatorAlignPositionWithLyric;
        float f7 = f2;
        int i18 = i4;
        int iLIZLLL9 = i10;
        int i19 = i6;
        int i20 = (i11 & 4) != 0 ? 0 : i3;
        if ((i11 & 8) != 0) {
            fLIZLLL = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070900);
        } else {
            fLIZLLL = 0.0f;
        }
        if ((i11 & 16) != 0) {
            fLIZLLL2 = C1900440zRf.LIZLLL(R.dimen.__res_0x7f0708fe);
        } else {
            fLIZLLL2 = 0.0f;
        }
        if ((i11 & 32) != 0) {
            fLIZLLL3 = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070901);
        } else {
            fLIZLLL3 = 0.0f;
        }
        i18 = (i11 & 64) != 0 ? K : i18;
        i17 = (i11 & 128) != 0 ? K : i17;
        i19 = (i11 & 256) != 0 ? L : i19;
        i16 = (i11 & 512) != 0 ? L : i16;
        num2 = (i11 & 1024) != 0 ? null : num2;
        i15 = (i11 & 2048) != 0 ? N : i15;
        if ((i11 & 4096) != 0) {
            iLIZLLL = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070908);
        } else {
            iLIZLLL = 0;
        }
        if ((i11 & 8192) != 0) {
            iLIZLLL2 = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070908);
        } else {
            iLIZLLL2 = 0;
        }
        if ((i11 & 16384) != 0) {
            iLIZLLL3 = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070907);
        } else {
            iLIZLLL3 = 0;
        }
        if ((32768 & i11) != 0) {
            iLIZLLL4 = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070906);
        } else {
            iLIZLLL4 = 0;
        }
        if ((65536 & i11) != 0) {
            iLIZLLL5 = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070904);
        } else {
            iLIZLLL5 = 0;
        }
        iLIZLLL8 = (131072 & i11) != 0 ? C1900440zRf.LIZLLL(R.dimen.__res_0x7f070905) : iLIZLLL8;
        if ((262144 & i11) != 0) {
            iLIZLLL6 = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070903);
        } else {
            iLIZLLL6 = 0;
        }
        iLIZLLL9 = (524288 & i11) != 0 ? C1900440zRf.LIZLLL(R.dimen.__res_0x7f070905) : iLIZLLL9;
        if ((1048576 & i11) != 0) {
            f4 = 0.1f;
        } else {
            f4 = 0.0f;
        }
        f6 = (2097152 & i11) != 0 ? 0.15f : f6;
        if ((4194304 & i11) != 0) {
            iLIZLLL7 = C1900440zRf.LIZLLL(R.dimen.__res_0x7f0708ff);
        } else {
            iLIZLLL7 = 0;
        }
        indicatorAlignPositionWithLyric2 = (16777216 & i11) != 0 ? IndicatorAlignPositionWithLyric.TOP : indicatorAlignPositionWithLyric2;
        if ((33554432 & i11) != 0) {
            i13 = M;
        } else {
            i13 = 0;
        }
        if ((67108864 & i11) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((134217728 & i11) != 0) {
            fLIZIZ = C1098904Bk.LIZIZ(54);
        } else {
            fLIZIZ = 0.0f;
        }
        f7 = (268435456 & i11) != 0 ? 0.0f : f7;
        f5 = (i11 & 536870912) != 0 ? 0.0f : f5;
        if ((i12 & 1) != 0) {
            i14 = 3;
        } else {
            i14 = 0;
        }
        this(i, i2, i20, fLIZLLL, fLIZLLL2, fLIZLLL3, i18, i17, i19, i16, num2, i15, iLIZLLL, iLIZLLL2, iLIZLLL3, iLIZLLL4, iLIZLLL5, iLIZLLL8, iLIZLLL6, iLIZLLL9, f4, f6, iLIZLLL7, false, indicatorAlignPositionWithLyric2, i13, z, fLIZIZ, f7, f5, 0.0f, 0.0f, i14, false, (i12 & 4) != 0 ? 5 : 0);
    }

    public LongLyricsTheme(int i, int i2, int i3, float f, float f2, float f3, int i4, int i5, int i6, int i7, Integer num, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f4, float f5, int i17, boolean z, IndicatorAlignPositionWithLyric indicatorAlignPosition, int i18, boolean z2, float f6, float f7, float f8, float f9, float f10, int i19, boolean z3, int i20) {
        Intrinsics.checkNotNullParameter(indicatorAlignPosition, "indicatorAlignPosition");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        this.e = f2;
        this.f = f3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
        this.j = i7;
        this.k = num;
        this.l = i8;
        this.f11287m = i9;
        this.n = i10;
        this.o = i11;
        this.p = i12;
        this.q = i13;
        this.r = i14;
        this.s = i15;
        this.f11288t = i16;
        this.u = f4;
        this.v = f5;
        this.w = i17;
        this.x = z;
        this.y = indicatorAlignPosition;
        this.z = i18;
        this.A = z2;
        this.B = f6;
        this.C = f7;
        this.D = f8;
        this.E = f9;
        this.F = f10;
        this.G = i19;
        this.H = z3;
        this.I = i20;
    }
}
