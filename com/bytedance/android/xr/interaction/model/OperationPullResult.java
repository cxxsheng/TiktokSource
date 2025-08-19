package com.bytedance.android.xr.interaction.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OperationPullResult implements Serializable {

    @SerializedName("room_messages")
    public List<RoomMessage> roomMessages;

    private Object[] getObjects() {
        return new Object[]{this.roomMessages};
    }

    public final OperationPullResult copy(List<RoomMessage> roomMessages) {
        Intrinsics.checkNotNullParameter(roomMessages, "roomMessages");
        return new OperationPullResult(roomMessages);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OperationPullResult) {
            return CheckNpe.checkEqual(((OperationPullResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OperationPullResult:%s", getObjects());
    }

    public final List<RoomMessage> getRoomMessages() {
        return this.roomMessages;
    }

    public OperationPullResult() {
        this(new ArrayList());
    }

    public final void setRoomMessages(List<RoomMessage> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.roomMessages = list;
    }

    public OperationPullResult(List<RoomMessage> roomMessages) {
        Intrinsics.checkNotNullParameter(roomMessages, "roomMessages");
        this.roomMessages = roomMessages;
    }
}
