package com.ss.android.ugc.aweme.poi.bean;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class AutoScrollConfig implements Parcelable {
    public static final Parcelable.Creator<AutoScrollConfig> CREATOR = new C445510HSg(AutoScrollConfig.class);

    @SerializedName("high_delay_time")
    public final long a;

    @SerializedName("medium_delay_time")
    public final long b;

    @SerializedName("low_delay_time")
    public final long c;

    @SerializedName("default_delay_time")
    public final long d;

    public final Object[] LJ() {
        return new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), Long.valueOf(this.d)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AutoScrollConfig) {
            return CheckNpe.checkEqual(((AutoScrollConfig) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AutoScrollConfig:%s,%s,%s,%s", LJ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeLong(this.b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.d);
    }

    public final long LIZ() {
        return this.d;
    }

    public final long LIZIZ() {
        return this.a;
    }

    public final long LIZJ() {
        return this.c;
    }

    public final long LIZLLL() {
        return this.b;
    }

    public AutoScrollConfig() {
        this(500L, 700L, 900L, 700L);
    }

    public AutoScrollConfig(Parcel parcel) {
        this(500L, 700L, 900L, 700L);
        this.a = parcel.readLong();
        this.b = parcel.readLong();
        this.c = parcel.readLong();
        this.d = parcel.readLong();
    }

    public AutoScrollConfig(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }
}
