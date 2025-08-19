package com.bytedance.android.xr.interaction.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RoomMessage implements Serializable {

    @SerializedName("operations")
    public List<Operation> operations;

    @SerializedName("replys")
    public List<Reply> replys;

    @SerializedName("room_id")
    public long roomId;

    public final RoomMessage copy(long j, List<Operation> list, List<Reply> list2) {
        return new RoomMessage(j, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomMessage)) {
            return false;
        }
        RoomMessage roomMessage = (RoomMessage) obj;
        return this.roomId == roomMessage.roomId && Intrinsics.areEqual(this.operations, roomMessage.operations) && Intrinsics.areEqual(this.replys, roomMessage.replys);
    }

    public int hashCode() {
        long j = this.roomId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<Operation> list = this.operations;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<Reply> list2 = this.replys;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomMessage(roomId=");
        sb.append(this.roomId);
        sb.append(", operations=");
        sb.append(this.operations);
        sb.append(", replys=");
        sb.append(this.replys);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Operation> getOperations() {
        return this.operations;
    }

    public final List<Reply> getReplys() {
        return this.replys;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public RoomMessage() {
        this(0L, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public final void setOperations(List<Operation> list) {
        this.operations = list;
    }

    public final void setReplys(List<Reply> list) {
        this.replys = list;
    }

    public final void setRoomId(long j) {
        this.roomId = j;
    }

    public RoomMessage(long j, List<Operation> list, List<Reply> list2) {
        this.roomId = j;
        this.operations = list;
        this.replys = list2;
    }
}
