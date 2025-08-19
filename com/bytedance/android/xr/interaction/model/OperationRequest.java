package com.bytedance.android.xr.interaction.model;

import X.InterfaceC1823350xRK;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class OperationRequest implements Serializable, InterfaceC1823350xRK {

    @SerializedName("business_id")
    public int businessId;

    @SerializedName("business_method")
    public int businessMethod;

    @SerializedName("data")
    public String data;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("sequence_id")
    public long sequenceId;

    @SerializedName("to_user_ids")
    public List<Long> toUserIds;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.roomId), Long.valueOf(this.sequenceId), Integer.valueOf(this.businessId), Integer.valueOf(this.businessMethod), this.toUserIds, this.data};
    }

    public final OperationRequest copy(long j, long j2, int i, int i2, List<Long> toUserIds, String data) {
        Intrinsics.checkNotNullParameter(toUserIds, "toUserIds");
        Intrinsics.checkNotNullParameter(data, "data");
        return new OperationRequest(j, j2, i, i2, toUserIds, data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OperationRequest) {
            return CheckNpe.checkEqual(((OperationRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OperationRequest:%s,%s,%s,%s,%s,%s", getObjects());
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

    public final long getRoomId() {
        return this.roomId;
    }

    public final long getSequenceId() {
        return this.sequenceId;
    }

    public final List<Long> getToUserIds() {
        return this.toUserIds;
    }

    @Override // X.InterfaceC1823350xRK
    public String getLogId() {
        return String.valueOf(this.roomId);
    }

    public OperationRequest() {
        this(0L, 0L, 0, 0, new ArrayList(), "");
    }

    public final void setBusinessId(int i) {
        this.businessId = i;
    }

    public final void setBusinessMethod(int i) {
        this.businessMethod = i;
    }

    public final void setRoomId(long j) {
        this.roomId = j;
    }

    public final void setSequenceId(long j) {
        this.sequenceId = j;
    }

    public final void setData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.data = str;
    }

    public final void setToUserIds(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.toUserIds = list;
    }

    public OperationRequest(long j, long j2, int i, int i2, List<Long> toUserIds, String data) {
        Intrinsics.checkNotNullParameter(toUserIds, "toUserIds");
        Intrinsics.checkNotNullParameter(data, "data");
        this.roomId = j;
        this.sequenceId = j2;
        this.businessId = i;
        this.businessMethod = i2;
        this.toUserIds = toUserIds;
        this.data = data;
    }
}
