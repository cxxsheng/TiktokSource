package com.bytedance.android.xr.interaction.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class Operation implements Serializable {

    @SerializedName("business_id")
    public int businessId;

    @SerializedName("business_method")
    public int businessMethod;

    @SerializedName("data")
    public String data;

    @SerializedName("from_sequence_id")
    public long fromSequenceId;

    @SerializedName("from_user_id")
    public long fromUserId;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("server_version")
    public long serverVersion;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.roomId), Long.valueOf(this.serverVersion), Long.valueOf(this.fromUserId), Long.valueOf(this.fromSequenceId), Integer.valueOf(this.businessId), Integer.valueOf(this.businessMethod), this.data};
    }

    public final Operation copy(long j, long j2, long j3, long j4, int i, int i2, String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new Operation(j, j2, j3, j4, i, i2, data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Operation) {
            return CheckNpe.checkEqual(((Operation) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Operation:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getBusinessId() {
        return this.businessId;
    }

    public final int getBusinessMethod() {
        return this.businessMethod;
    }

    public final String getData() {
        return this.data;
    }

    public final long getFromSequenceId() {
        return this.fromSequenceId;
    }

    public final long getFromUserId() {
        return this.fromUserId;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final long getServerVersion() {
        return this.serverVersion;
    }

    public Operation() {
        this(0L, 0L, 0L, 0L, 0, 0, "");
    }

    public final void setBusinessId(int i) {
        this.businessId = i;
    }

    public final void setBusinessMethod(int i) {
        this.businessMethod = i;
    }

    public final void setFromSequenceId(long j) {
        this.fromSequenceId = j;
    }

    public final void setFromUserId(long j) {
        this.fromUserId = j;
    }

    public final void setRoomId(long j) {
        this.roomId = j;
    }

    public final void setServerVersion(long j) {
        this.serverVersion = j;
    }

    public final void setData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.data = str;
    }

    public Operation(long j, long j2, long j3, long j4, int i, int i2, String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.roomId = j;
        this.serverVersion = j2;
        this.fromUserId = j3;
        this.fromSequenceId = j4;
        this.businessId = i;
        this.businessMethod = i2;
        this.data = data;
    }
}
