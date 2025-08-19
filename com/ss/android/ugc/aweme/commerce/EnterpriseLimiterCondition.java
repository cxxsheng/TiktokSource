package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class EnterpriseLimiterCondition implements Serializable, Parcelable {
    public static final Parcelable.Creator<EnterpriseLimiterCondition> CREATOR = new C445510HSg(EnterpriseLimiterCondition.class);

    @SerializedName("accumulation")
    public final boolean accumulation;

    @SerializedName("accumulative_count")
    public final int accumulativeCount;

    @SerializedName("accumulative_expire")
    public final long accumulativeExpire;

    @SerializedName("action_type")
    public final int actionType;

    @SerializedName("effect_duration")
    public final long effectDuration;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.actionType), Boolean.valueOf(this.accumulation), Long.valueOf(this.accumulativeExpire), Integer.valueOf(this.accumulativeCount), Long.valueOf(this.effectDuration)};
    }

    public final EnterpriseLimiterCondition copy(int i, boolean z, long j, int i2, long j2) {
        return new EnterpriseLimiterCondition(i, z, j, i2, j2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EnterpriseLimiterCondition) {
            return CheckNpe.checkEqual(((EnterpriseLimiterCondition) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EnterpriseLimiterCondition:%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.actionType);
        parcel.writeByte(this.accumulation ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.accumulativeExpire);
        parcel.writeInt(this.accumulativeCount);
        parcel.writeLong(this.effectDuration);
    }

    public final boolean getAccumulation() {
        return this.accumulation;
    }

    public final int getAccumulativeCount() {
        return this.accumulativeCount;
    }

    public final long getAccumulativeExpire() {
        return this.accumulativeExpire;
    }

    public final int getActionType() {
        return this.actionType;
    }

    public final long getEffectDuration() {
        return this.effectDuration;
    }

    public EnterpriseLimiterCondition() {
        this(0, false, 0L, 0, 0L);
    }

    public EnterpriseLimiterCondition(Parcel parcel) {
        boolean z;
        this(0, false, 0L, 0, 0L);
        this.actionType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.accumulation = z;
        this.accumulativeExpire = parcel.readLong();
        this.accumulativeCount = parcel.readInt();
        this.effectDuration = parcel.readLong();
    }

    public EnterpriseLimiterCondition(int i, boolean z, long j, int i2, long j2) {
        this.actionType = i;
        this.accumulation = z;
        this.accumulativeExpire = j;
        this.accumulativeCount = i2;
        this.effectDuration = j2;
    }
}
