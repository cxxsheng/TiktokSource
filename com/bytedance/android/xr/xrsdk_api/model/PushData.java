package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PushData {

    @SerializedName("cancel_invite")
    public CancelInviteParam cancel_invite;

    @SerializedName("invite")
    public InviteParam invite;

    @SerializedName("join_call")
    public JoinCallParam join_call;

    @SerializedName("leave_call")
    public LeaveCallParam leave_call;

    private Object[] getObjects() {
        return new Object[]{this.invite, this.cancel_invite, this.leave_call, this.join_call};
    }

    public final PushData copy(InviteParam invite, CancelInviteParam cancel_invite, LeaveCallParam leave_call, JoinCallParam join_call) {
        Intrinsics.checkNotNullParameter(invite, "invite");
        Intrinsics.checkNotNullParameter(cancel_invite, "cancel_invite");
        Intrinsics.checkNotNullParameter(leave_call, "leave_call");
        Intrinsics.checkNotNullParameter(join_call, "join_call");
        return new PushData(invite, cancel_invite, leave_call, join_call);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PushData) {
            return CheckNpe.checkEqual(((PushData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PushData:%s,%s,%s,%s", getObjects());
    }

    public final CancelInviteParam getCancel_invite() {
        return this.cancel_invite;
    }

    public final InviteParam getInvite() {
        return this.invite;
    }

    public final JoinCallParam getJoin_call() {
        return this.join_call;
    }

    public final LeaveCallParam getLeave_call() {
        return this.leave_call;
    }

    public PushData() {
        this(new InviteParam(CollectionsKt__CollectionsKt.emptyList()), new CancelInviteParam(CollectionsKt__CollectionsKt.emptyList()), new LeaveCallParam(0), new JoinCallParam());
    }

    public final void setCancel_invite(CancelInviteParam cancelInviteParam) {
        Intrinsics.checkNotNullParameter(cancelInviteParam, "<set-?>");
        this.cancel_invite = cancelInviteParam;
    }

    public final void setInvite(InviteParam inviteParam) {
        Intrinsics.checkNotNullParameter(inviteParam, "<set-?>");
        this.invite = inviteParam;
    }

    public final void setJoin_call(JoinCallParam joinCallParam) {
        Intrinsics.checkNotNullParameter(joinCallParam, "<set-?>");
        this.join_call = joinCallParam;
    }

    public final void setLeave_call(LeaveCallParam leaveCallParam) {
        Intrinsics.checkNotNullParameter(leaveCallParam, "<set-?>");
        this.leave_call = leaveCallParam;
    }

    public PushData(InviteParam invite, CancelInviteParam cancel_invite, LeaveCallParam leave_call, JoinCallParam join_call) {
        Intrinsics.checkNotNullParameter(invite, "invite");
        Intrinsics.checkNotNullParameter(cancel_invite, "cancel_invite");
        Intrinsics.checkNotNullParameter(leave_call, "leave_call");
        Intrinsics.checkNotNullParameter(join_call, "join_call");
        this.invite = invite;
        this.cancel_invite = cancel_invite;
        this.leave_call = leave_call;
        this.join_call = join_call;
    }
}
