package com.bytedance.android.xr.xrsdk_api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ShowNoticeRequest {
    public final String action;
    public final String room_id;

    private Object[] getObjects() {
        return new Object[]{this.room_id, this.action};
    }

    public final ShowNoticeRequest copy(String room_id, String action) {
        Intrinsics.checkNotNullParameter(room_id, "room_id");
        Intrinsics.checkNotNullParameter(action, "action");
        return new ShowNoticeRequest(room_id, action);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShowNoticeRequest) {
            return CheckNpe.checkEqual(((ShowNoticeRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShowNoticeRequest:%s,%s", getObjects());
    }

    public final String getAction() {
        return this.action;
    }

    public final String getRoom_id() {
        return this.room_id;
    }

    public ShowNoticeRequest(String room_id, String action) {
        Intrinsics.checkNotNullParameter(room_id, "room_id");
        Intrinsics.checkNotNullParameter(action, "action");
        this.room_id = room_id;
        this.action = action;
    }
}
