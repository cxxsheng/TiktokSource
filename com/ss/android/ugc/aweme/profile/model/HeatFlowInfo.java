package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes54.dex */
public final class HeatFlowInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<HeatFlowInfo> CREATOR = new C445510HSg(HeatFlowInfo.class);

    @SerializedName("award_access_status")
    public int awardAccessStatus;

    @SerializedName("flow_count_available")
    public long flowCountAvailable;

    @SerializedName("flow_valid_start_timestamp")
    public long flowValidStartTimestamp;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.awardAccessStatus), Long.valueOf(this.flowCountAvailable), Long.valueOf(this.flowValidStartTimestamp)};
    }

    public final HeatFlowInfo copy(int i, long j, long j2) {
        return new HeatFlowInfo(i, j, j2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HeatFlowInfo) {
            return CheckNpe.checkEqual(((HeatFlowInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HeatFlowInfo:%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.awardAccessStatus);
        parcel.writeLong(this.flowCountAvailable);
        parcel.writeLong(this.flowValidStartTimestamp);
    }

    public final int getAwardAccessStatus() {
        return this.awardAccessStatus;
    }

    public final long getFlowCountAvailable() {
        return this.flowCountAvailable;
    }

    public final long getFlowValidStartTimestamp() {
        return this.flowValidStartTimestamp;
    }

    public HeatFlowInfo() {
        this(0, 0L, 0L);
    }

    public final void setAwardAccessStatus(int i) {
        this.awardAccessStatus = i;
    }

    public final void setFlowCountAvailable(long j) {
        this.flowCountAvailable = j;
    }

    public final void setFlowValidStartTimestamp(long j) {
        this.flowValidStartTimestamp = j;
    }

    public HeatFlowInfo(Parcel parcel) {
        this(0, 0L, 0L);
        this.awardAccessStatus = parcel.readInt();
        this.flowCountAvailable = parcel.readLong();
        this.flowValidStartTimestamp = parcel.readLong();
    }

    public HeatFlowInfo(int i, long j, long j2) {
        this.awardAccessStatus = i;
        this.flowCountAvailable = j;
        this.flowValidStartTimestamp = j2;
    }
}
