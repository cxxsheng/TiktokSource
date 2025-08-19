package com.ss.android.ugc.aweme.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class ViewPagerOnPageChange2PlayerEventConfig implements Parcelable {
    public static final Parcelable.Creator<ViewPagerOnPageChange2PlayerEventConfig> CREATOR = new C445510HSg(ViewPagerOnPageChange2PlayerEventConfig.class);

    @SerializedName("delay_enable")
    public final int a;

    @SerializedName("delay_factor")
    public final float b;

    @SerializedName("delay_factor2")
    public final float c;

    @SerializedName("play_status_hook")
    public final int d;

    @SerializedName("short_event_threshold")
    public final long e;

    @SerializedName("clear_event_hook")
    public final int f;

    @SerializedName("stop_daemon_delay")
    public final int g;

    @SerializedName("play_time_fix")
    public final int h;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c), Integer.valueOf(this.d), Long.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g), Integer.valueOf(this.h)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ViewPagerOnPageChange2PlayerEventConfig) {
            return CheckNpe.checkEqual(((ViewPagerOnPageChange2PlayerEventConfig) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewPagerOnPageChange2PlayerEventConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeFloat(this.b);
        parcel.writeFloat(this.c);
        parcel.writeInt(this.d);
        parcel.writeLong(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
    }

    public final int LIZ() {
        return this.f;
    }

    public final int LIZIZ() {
        return this.a;
    }

    public final float LIZJ() {
        return this.b;
    }

    public final float LIZLLL() {
        return this.c;
    }

    public final int LJFF() {
        return this.d;
    }

    public final int LJI() {
        return this.h;
    }

    public final long LJII() {
        return this.e;
    }

    public final int LJIIIIZZ() {
        return this.g;
    }

    public ViewPagerOnPageChange2PlayerEventConfig() {
        this(1, -1.0f, 0.2f, 0, 17L, 1, 1300, 1);
    }

    public ViewPagerOnPageChange2PlayerEventConfig(Parcel parcel) {
        this(1, -1.0f, 0.2f, 0, 17L, 1, 1300, 1);
        this.a = parcel.readInt();
        this.b = parcel.readFloat();
        this.c = parcel.readFloat();
        this.d = parcel.readInt();
        this.e = parcel.readLong();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
    }

    public ViewPagerOnPageChange2PlayerEventConfig(int i, float f, float f2, int i2, long j, int i3, int i4, int i5) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = i2;
        this.e = j;
        this.f = i3;
        this.g = i4;
        this.h = i5;
    }
}
