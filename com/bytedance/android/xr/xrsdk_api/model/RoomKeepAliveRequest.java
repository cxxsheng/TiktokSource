package com.bytedance.android.xr.xrsdk_api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class RoomKeepAliveRequest {
    public final long room_id;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.room_id)};
    }

    public final RoomKeepAliveRequest copy(long j) {
        return new RoomKeepAliveRequest(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RoomKeepAliveRequest) {
            return CheckNpe.checkEqual(((RoomKeepAliveRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RoomKeepAliveRequest:%s", getObjects());
    }

    public final long getRoom_id() {
        return this.room_id;
    }

    public RoomKeepAliveRequest(long j) {
        this.room_id = j;
    }
}
