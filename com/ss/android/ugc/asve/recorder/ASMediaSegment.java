package com.ss.android.ugc.asve.recorder;

import X.C403660FlR;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.asve.recorder.ASMediaSegment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ASMediaSegment implements Parcelable {
    public static final C403660FlR CREATOR = new Parcelable.Creator<ASMediaSegment>() { // from class: X.0FlR
        @Override // android.os.Parcelable.Creator
        public final ASMediaSegment[] newArray(int i) {
            return new ASMediaSegment[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ASMediaSegment createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ASMediaSegment(parcel.readDouble(), parcel.readLong());
        }
    };
    public final long a;
    public final double b;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.a), Double.valueOf(this.b)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ASMediaSegment) {
            return CheckNpe.checkEqual(((ASMediaSegment) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ASMediaSegment:%s,%s", LIZ());
    }

    public ASMediaSegment(double d, long j) {
        this.a = j;
        this.b = d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeLong(this.a);
        parcel.writeDouble(this.b);
    }
}
