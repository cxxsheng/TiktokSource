package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class AckVoipRequest {

    @SerializedName("call_id")
    public final long callID;

    @SerializedName("sequence_id")
    public final long sequenceID;

    private final long component1() {
        return this.callID;
    }

    private final long component2() {
        return this.sequenceID;
    }

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.callID), Long.valueOf(this.sequenceID)};
    }

    public final AckVoipRequest copy(long j, long j2) {
        return new AckVoipRequest(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AckVoipRequest) {
            return CheckNpe.checkEqual(((AckVoipRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AckVoipRequest:%s,%s", getObjects());
    }

    public AckVoipRequest() {
        this(0L, 0L);
    }

    public AckVoipRequest(long j, long j2) {
        this.callID = j;
        this.sequenceID = j2;
    }
}
