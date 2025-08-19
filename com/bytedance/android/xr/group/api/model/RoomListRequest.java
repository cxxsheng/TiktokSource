package com.bytedance.android.xr.group.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RoomListRequest {
    public List<Long> room_list;

    private Object[] getObjects() {
        return new Object[]{this.room_list};
    }

    public final RoomListRequest copy(List<Long> room_list) {
        Intrinsics.checkNotNullParameter(room_list, "room_list");
        return new RoomListRequest(room_list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RoomListRequest) {
            return CheckNpe.checkEqual(((RoomListRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RoomListRequest:%s", getObjects());
    }

    public final List<Long> getRoom_list() {
        return this.room_list;
    }

    public final void setRoom_list(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.room_list = list;
    }

    public RoomListRequest(List<Long> room_list) {
        Intrinsics.checkNotNullParameter(room_list, "room_list");
        this.room_list = room_list;
    }
}
