package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AutoPlayConfig implements Parcelable {
    public static final Parcelable.Creator<AutoPlayConfig> CREATOR = new C445510HSg(AutoPlayConfig.class);

    @SerializedName("main_switch")
    public boolean a;

    @SerializedName("config_style")
    public int b;

    @SerializedName("live_idle_second")
    public int c;

    @SerializedName("ad_idle_second")
    public int d;

    @SerializedName("card_idle_second")
    public int e;

    @SerializedName("lvideo_idle_second")
    public int f;

    @SerializedName("inherent_need")
    public boolean g;

    @SerializedName("new_guide")
    public int h;

    @SerializedName("guide_interval")
    public int i;

    @SerializedName("pip")
    public int j;

    @SerializedName("check_stable_status")
    public int k;

    @SerializedName("stable_threshold")
    public int l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("android_stable_detect_sensitivity")
    public float f9929m;

    @SerializedName("android_stable_detect_interval")
    public long n;

    @SerializedName("long_press_panel_order")
    public int o;

    @SerializedName("enable_guide_text")
    public String p;

    public final Object[] LJIIJ() {
        return new Object[]{Boolean.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f), Boolean.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(this.i), Integer.valueOf(this.j), Integer.valueOf(this.k), Integer.valueOf(this.l), Float.valueOf(this.f9929m), Long.valueOf(this.n), Integer.valueOf(this.o), this.p};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AutoPlayConfig) {
            return CheckNpe.checkEqual(((AutoPlayConfig) obj).LJIIJ(), LJIIJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AutoPlayConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIJ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeFloat(this.f9929m);
        parcel.writeLong(this.n);
        parcel.writeInt(this.o);
        parcel.writeString(this.p);
    }

    public final int LIZ() {
        return this.d;
    }

    public final int LIZIZ() {
        return this.e;
    }

    public final String LIZJ() {
        return this.p;
    }

    public final int LIZLLL() {
        return this.i;
    }

    public final boolean LJ() {
        return this.g;
    }

    public final int LJFF() {
        return this.c;
    }

    public final int LJI() {
        return this.o;
    }

    public final int LJII() {
        return this.f;
    }

    public final boolean LJIIIIZZ() {
        return this.a;
    }

    public final int LJIIIZ() {
        return this.h;
    }

    public final int LJIIJJI() {
        return this.j;
    }

    public final int LJIIL() {
        return this.b;
    }

    public AutoPlayConfig() {
        this(false, AutoPlayScheme.STYLE_1.getStyle(), 10, 5, 5, 10, false, 0, 24, 0, 0, 10, 0.1f, 1000L, 0, "长按视频可开启自动连播功能，支持看完自动滑到下一视频");
    }

    public AutoPlayConfig(Parcel parcel) {
        this(false, AutoPlayScheme.STYLE_1.getStyle(), 10, 5, 5, 10, false, 0, 24, 0, 0, 10, 0.1f, 1000L, 0, "长按视频可开启自动连播功能，支持看完自动滑到下一视频");
        this.a = parcel.readByte() != 0;
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readByte() != 0;
        this.h = parcel.readInt();
        this.i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = parcel.readInt();
        this.l = parcel.readInt();
        this.f9929m = parcel.readFloat();
        this.n = parcel.readLong();
        this.o = parcel.readInt();
        this.p = parcel.readString();
    }

    public AutoPlayConfig(boolean z, int i, int i2, int i3, int i4, int i5, boolean z2, int i6, int i7, int i8, int i9, int i10, float f, long j, int i11, String enableGuideText) {
        Intrinsics.checkNotNullParameter(enableGuideText, "enableGuideText");
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = z2;
        this.h = i6;
        this.i = i7;
        this.j = i8;
        this.k = i9;
        this.l = i10;
        this.f9929m = f;
        this.n = j;
        this.o = i11;
        this.p = enableGuideText;
    }
}
