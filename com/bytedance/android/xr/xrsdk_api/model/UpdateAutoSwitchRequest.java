package com.bytedance.android.xr.xrsdk_api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UpdateAutoSwitchRequest {
    public final String session_id;

    /* renamed from: switch, reason: not valid java name */
    public final int f9switch;

    private Object[] getObjects() {
        return new Object[]{this.session_id, Integer.valueOf(this.f9switch)};
    }

    public final UpdateAutoSwitchRequest copy(String session_id, int i) {
        Intrinsics.checkNotNullParameter(session_id, "session_id");
        return new UpdateAutoSwitchRequest(session_id, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UpdateAutoSwitchRequest) {
            return CheckNpe.checkEqual(((UpdateAutoSwitchRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UpdateAutoSwitchRequest:%s,%s", getObjects());
    }

    public final String getSession_id() {
        return this.session_id;
    }

    public final int getSwitch() {
        return this.f9switch;
    }

    public UpdateAutoSwitchRequest(String session_id, int i) {
        Intrinsics.checkNotNullParameter(session_id, "session_id");
        this.session_id = session_id;
        this.f9switch = i;
    }
}
