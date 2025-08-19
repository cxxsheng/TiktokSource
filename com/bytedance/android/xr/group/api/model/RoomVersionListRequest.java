package com.bytedance.android.xr.group.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class RoomVersionListRequest {
    public int type;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type)};
    }

    public final RoomVersionListRequest copy(int i) {
        return new RoomVersionListRequest(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RoomVersionListRequest) {
            return CheckNpe.checkEqual(((RoomVersionListRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RoomVersionListRequest:%s", getObjects());
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public RoomVersionListRequest(int i) {
        this.type = i;
    }
}
