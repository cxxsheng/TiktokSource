package com.bytedance.android.xr.group.api.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RoomListResponse {
    public List<RoomVersionInfo> room_list = new ArrayList();

    public final List<RoomVersionInfo> getRoom_list() {
        return this.room_list;
    }

    public final void setRoom_list(List<RoomVersionInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.room_list = list;
    }
}
