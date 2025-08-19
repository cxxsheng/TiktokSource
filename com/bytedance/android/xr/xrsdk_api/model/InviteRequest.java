package com.bytedance.android.xr.xrsdk_api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class InviteRequest {
    public final long room_id;
    public final int type;
    public final List<Long> uid_list;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type), Long.valueOf(this.room_id), this.uid_list};
    }

    public final InviteRequest copy(int i, long j, List<Long> uid_list) {
        Intrinsics.checkNotNullParameter(uid_list, "uid_list");
        return new InviteRequest(i, j, uid_list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InviteRequest) {
            return CheckNpe.checkEqual(((InviteRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InviteRequest:%s,%s,%s", getObjects());
    }

    public final long getRoom_id() {
        return this.room_id;
    }

    public final int getType() {
        return this.type;
    }

    public final List<Long> getUid_list() {
        return this.uid_list;
    }

    public InviteRequest(int i, long j, List<Long> uid_list) {
        Intrinsics.checkNotNullParameter(uid_list, "uid_list");
        this.type = i;
        this.room_id = j;
        this.uid_list = uid_list;
    }
}
