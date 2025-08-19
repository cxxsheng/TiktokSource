package com.bytedance.android.xr.group.api.model;

import com.bytedance.android.xr.xrsdk_api.model.Call;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CommonRoomModel {

    @SerializedName("call_room")
    public Call call_room;

    @SerializedName("room_id")
    public long room_id;

    @SerializedName("type")
    public int type;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.room_id), Integer.valueOf(this.type), this.call_room};
    }

    public final CommonRoomModel copy(long j, int i, Call call_room) {
        Intrinsics.checkNotNullParameter(call_room, "call_room");
        return new CommonRoomModel(j, i, call_room);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonRoomModel) {
            return CheckNpe.checkEqual(((CommonRoomModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonRoomModel:%s,%s,%s", getObjects());
    }

    public final Call getCall_room() {
        return this.call_room;
    }

    public final long getRoom_id() {
        return this.room_id;
    }

    public final int getType() {
        return this.type;
    }

    public CommonRoomModel() {
        this(0L, 0, new Call(0L, 0, 0, "", 0L, 0, null, 0, 0, 0L, 0L, null, 0, new ArrayList(), "", null, null, null));
    }

    public final void setRoom_id(long j) {
        this.room_id = j;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setCall_room(Call call) {
        Intrinsics.checkNotNullParameter(call, "<set-?>");
        this.call_room = call;
    }

    public CommonRoomModel(long j, int i, Call call_room) {
        Intrinsics.checkNotNullParameter(call_room, "call_room");
        this.room_id = j;
        this.type = i;
        this.call_room = call_room;
    }
}
