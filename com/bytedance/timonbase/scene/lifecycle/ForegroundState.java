package com.bytedance.timonbase.scene.lifecycle;

import X.C0IVC;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.timonbase.scene.lifecycle.ForegroundState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class ForegroundState implements Parcelable {
    public static final C0IVC CREATOR = new Parcelable.Creator<ForegroundState>() { // from class: X.0IVC
        @Override // android.os.Parcelable.Creator
        public final ForegroundState[] newArray(int i) {
            return new ForegroundState[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ForegroundState createFromParcel(Parcel parcel) {
            int i = parcel.readInt();
            boolean z = false;
            if (parcel.readByte() != ((byte) 0)) {
                z = true;
            }
            return new ForegroundState(i, z, parcel.readLong());
        }
    };
    public final int a;
    public final boolean b;
    public final long c;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Long.valueOf(this.c)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ForegroundState) {
            return CheckNpe.checkEqual(((ForegroundState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ForegroundState:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.c);
    }

    public ForegroundState(int i, boolean z, long j) {
        this.a = i;
        this.b = z;
        this.c = j;
    }
}
