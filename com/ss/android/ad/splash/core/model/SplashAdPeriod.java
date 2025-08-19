package com.ss.android.ad.splash.core.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ad.splash.core.model.SplashAdPeriod;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SplashAdPeriod implements Parcelable {
    public static final Parcelable.Creator<SplashAdPeriod> CREATOR;
    public final long a;
    public final long b;

    static {
        new Object() { // from class: X.18Sk
        };
        CREATOR = new Parcelable.Creator<SplashAdPeriod>() { // from class: X.18Sj
            @Override // android.os.Parcelable.Creator
            public final SplashAdPeriod[] newArray(int i) {
                return new SplashAdPeriod[i];
            }

            @Override // android.os.Parcelable.Creator
            public final SplashAdPeriod createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SplashAdPeriod(parcel.readLong(), parcel.readLong());
            }
        };
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeLong(this.a);
        out.writeLong(this.b);
    }

    public SplashAdPeriod(long j, long j2) {
        this.a = j;
        this.b = j2;
    }
}
