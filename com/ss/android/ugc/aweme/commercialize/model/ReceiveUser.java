package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ReceiveUser implements Serializable, Parcelable {
    public static final Parcelable.Creator<ReceiveUser> CREATOR = new C445510HSg(ReceiveUser.class);

    @SerializedName("ReceiveTime")
    public final int receiveTime;

    @SerializedName("UseStatus")
    public final String useStatus;

    @SerializedName("UserID")
    public final long userId;

    public ReceiveUser(Parcel parcel) {
        this.userId = parcel.readLong();
        this.receiveTime = parcel.readInt();
        this.useStatus = parcel.readString();
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.userId), Integer.valueOf(this.receiveTime), this.useStatus};
    }

    public final ReceiveUser copy(long j, int i, String useStatus) {
        Intrinsics.checkNotNullParameter(useStatus, "useStatus");
        return new ReceiveUser(j, i, useStatus);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ReceiveUser) {
            return CheckNpe.checkEqual(((ReceiveUser) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ReceiveUser:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.userId);
        parcel.writeInt(this.receiveTime);
        parcel.writeString(this.useStatus);
    }

    public final int getReceiveTime() {
        return this.receiveTime;
    }

    public final String getUseStatus() {
        return this.useStatus;
    }

    public final long getUserId() {
        return this.userId;
    }

    public ReceiveUser(long j, int i, String useStatus) {
        Intrinsics.checkNotNullParameter(useStatus, "useStatus");
        this.userId = j;
        this.receiveTime = i;
        this.useStatus = useStatus;
    }
}
