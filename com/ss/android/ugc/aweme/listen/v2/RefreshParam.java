package com.ss.android.ugc.aweme.listen.v2;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.listen.v2.RefreshParam;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RefreshParam implements Parcelable {
    public static final Parcelable.Creator<RefreshParam> CREATOR = new Parcelable.Creator<RefreshParam>() { // from class: X.0eXm
        @Override // android.os.Parcelable.Creator
        public final RefreshParam[] newArray(int i) {
            return new RefreshParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RefreshParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RefreshParam(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readFloat(), parcel.readLong(), parcel.readLong(), parcel.readInt());
        }
    };
    public final int a;
    public final String b;
    public String c;
    public float d;
    public long e;
    public final long f;
    public final int g;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a), this.b, this.c, Float.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), Integer.valueOf(this.g)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RefreshParam) {
            return CheckNpe.checkEqual(((RefreshParam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RefreshParam:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeFloat(this.d);
        dest.writeLong(this.e);
        dest.writeLong(this.f);
        dest.writeInt(this.g);
    }

    public RefreshParam() {
        this(0, "", "", 0.0f, 0L, 0L, 0);
    }

    public RefreshParam(int i, String queueName, String playMode, float f, long j, long j2, int i2) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        this.a = i;
        this.b = queueName;
        this.c = playMode;
        this.d = f;
        this.e = j;
        this.f = j2;
        this.g = i2;
    }
}
