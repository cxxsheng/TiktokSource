package com.bytedance.android.xr.xrsdk_api.model;

import X.C1825110xUA;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class Data {

    @SerializedName("cancel_invite")
    public RoomCancelInviteParam cancelInviteParam;

    @SerializedName("create")
    public RoomCreateParam createParam;

    @SerializedName("destroy_room")
    public C1825110xUA destroyRoomParam;

    @SerializedName("invite")
    public RoomInviteParam inviteParam;

    @SerializedName("join_room")
    public JoinRoomParam joinRoomParam;

    @SerializedName("leave_room")
    public LeaveRoomParam leaveRoomParam;

    private Object[] getObjects() {
        return new Object[]{this.createParam, this.inviteParam, this.cancelInviteParam, this.leaveRoomParam, this.joinRoomParam, this.destroyRoomParam};
    }

    public final Data copy(RoomCreateParam createParam, RoomInviteParam inviteParam, RoomCancelInviteParam cancelInviteParam, LeaveRoomParam leaveRoomParam, JoinRoomParam joinRoomParam, C1825110xUA destroyRoomParam) {
        Intrinsics.checkNotNullParameter(createParam, "createParam");
        Intrinsics.checkNotNullParameter(inviteParam, "inviteParam");
        Intrinsics.checkNotNullParameter(cancelInviteParam, "cancelInviteParam");
        Intrinsics.checkNotNullParameter(leaveRoomParam, "leaveRoomParam");
        Intrinsics.checkNotNullParameter(joinRoomParam, "joinRoomParam");
        Intrinsics.checkNotNullParameter(destroyRoomParam, "destroyRoomParam");
        return new Data(createParam, inviteParam, cancelInviteParam, leaveRoomParam, joinRoomParam, destroyRoomParam);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Data) {
            return CheckNpe.checkEqual(((Data) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Data:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final RoomCancelInviteParam getCancelInviteParam() {
        return this.cancelInviteParam;
    }

    public final RoomCreateParam getCreateParam() {
        return this.createParam;
    }

    public final C1825110xUA getDestroyRoomParam() {
        return this.destroyRoomParam;
    }

    public final RoomInviteParam getInviteParam() {
        return this.inviteParam;
    }

    public final JoinRoomParam getJoinRoomParam() {
        return this.joinRoomParam;
    }

    public final LeaveRoomParam getLeaveRoomParam() {
        return this.leaveRoomParam;
    }

    public Data() {
        this(new RoomCreateParam(), new RoomInviteParam(CollectionsKt__CollectionsKt.emptyList()), new RoomCancelInviteParam(CollectionsKt__CollectionsKt.emptyList()), new LeaveRoomParam(0), new JoinRoomParam(), new C1825110xUA(""));
    }

    public final void setCancelInviteParam(RoomCancelInviteParam roomCancelInviteParam) {
        Intrinsics.checkNotNullParameter(roomCancelInviteParam, "<set-?>");
        this.cancelInviteParam = roomCancelInviteParam;
    }

    public final void setCreateParam(RoomCreateParam roomCreateParam) {
        Intrinsics.checkNotNullParameter(roomCreateParam, "<set-?>");
        this.createParam = roomCreateParam;
    }

    public final void setDestroyRoomParam(C1825110xUA c1825110xUA) {
        Intrinsics.checkNotNullParameter(c1825110xUA, "<set-?>");
        this.destroyRoomParam = c1825110xUA;
    }

    public final void setInviteParam(RoomInviteParam roomInviteParam) {
        Intrinsics.checkNotNullParameter(roomInviteParam, "<set-?>");
        this.inviteParam = roomInviteParam;
    }

    public final void setJoinRoomParam(JoinRoomParam joinRoomParam) {
        Intrinsics.checkNotNullParameter(joinRoomParam, "<set-?>");
        this.joinRoomParam = joinRoomParam;
    }

    public final void setLeaveRoomParam(LeaveRoomParam leaveRoomParam) {
        Intrinsics.checkNotNullParameter(leaveRoomParam, "<set-?>");
        this.leaveRoomParam = leaveRoomParam;
    }

    public Data(RoomCreateParam createParam, RoomInviteParam inviteParam, RoomCancelInviteParam cancelInviteParam, LeaveRoomParam leaveRoomParam, JoinRoomParam joinRoomParam, C1825110xUA destroyRoomParam) {
        Intrinsics.checkNotNullParameter(createParam, "createParam");
        Intrinsics.checkNotNullParameter(inviteParam, "inviteParam");
        Intrinsics.checkNotNullParameter(cancelInviteParam, "cancelInviteParam");
        Intrinsics.checkNotNullParameter(leaveRoomParam, "leaveRoomParam");
        Intrinsics.checkNotNullParameter(joinRoomParam, "joinRoomParam");
        Intrinsics.checkNotNullParameter(destroyRoomParam, "destroyRoomParam");
        this.createParam = createParam;
        this.inviteParam = inviteParam;
        this.cancelInviteParam = cancelInviteParam;
        this.leaveRoomParam = leaveRoomParam;
        this.joinRoomParam = joinRoomParam;
        this.destroyRoomParam = destroyRoomParam;
    }
}
