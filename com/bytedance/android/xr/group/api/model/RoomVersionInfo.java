package com.bytedance.android.xr.group.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class RoomVersionInfo {
    public long room_id;
    public long version;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.room_id), Long.valueOf(this.version)};
    }

    public final RoomVersionInfo copy(long j, long j2) {
        return new RoomVersionInfo(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RoomVersionInfo) {
            return CheckNpe.checkEqual(((RoomVersionInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RoomVersionInfo:%s,%s", getObjects());
    }

    public final long getRoom_id() {
        return this.room_id;
    }

    public final long getVersion() {
        return this.version;
    }

    public RoomVersionInfo() {
        this(0L, 0L);
    }

    public final void setRoom_id(long j) {
        this.room_id = j;
    }

    public final void setVersion(long j) {
        this.version = j;
    }

    public RoomVersionInfo(long j, long j2) {
        this.room_id = j;
        this.version = j2;
    }
}
