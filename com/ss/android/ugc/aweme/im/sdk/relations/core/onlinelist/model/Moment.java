package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Moment implements Parcelable {
    public static final Parcelable.Creator<Moment> CREATOR = new C445510HSg(Moment.class);

    @SerializedName("item_id")
    public final long a;

    @SerializedName("create_time")
    public final long b;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.a), Long.valueOf(this.b)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Moment) {
            return CheckNpe.checkEqual(((Moment) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Moment:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeLong(this.b);
    }

    public Moment() {
        this(0L, 0L);
    }

    public Moment(Parcel parcel) {
        this(0L, 0L);
        this.a = parcel.readLong();
        this.b = parcel.readLong();
    }

    public Moment(long j, long j2) {
        this.a = j;
        this.b = j2;
    }
}
