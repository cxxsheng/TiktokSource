package com.bytedance.android.xr.group.api.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PullRoomInfoResponse {
    public List<CommonRoomModel> room_list;

    public final List<CommonRoomModel> getRoom_list() {
        return this.room_list;
    }

    public PullRoomInfoResponse() {
        this(new ArrayList());
    }

    public final void setRoom_list(List<CommonRoomModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.room_list = list;
    }

    public PullRoomInfoResponse(List<CommonRoomModel> room_list) {
        Intrinsics.checkNotNullParameter(room_list, "room_list");
        this.room_list = room_list;
    }
}
