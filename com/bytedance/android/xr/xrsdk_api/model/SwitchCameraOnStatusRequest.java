package com.bytedance.android.xr.xrsdk_api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SwitchCameraOnStatusRequest {
    public final long call_id;
    public final int camera_off;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.call_id), Integer.valueOf(this.camera_off)};
    }

    public final SwitchCameraOnStatusRequest copy(long j, int i) {
        return new SwitchCameraOnStatusRequest(j, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SwitchCameraOnStatusRequest) {
            return CheckNpe.checkEqual(((SwitchCameraOnStatusRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SwitchCameraOnStatusRequest:%s,%s", getObjects());
    }

    public final long getCall_id() {
        return this.call_id;
    }

    public final int getCamera_off() {
        return this.camera_off;
    }

    public SwitchCameraOnStatusRequest(long j, int i) {
        this.call_id = j;
        this.camera_off = i;
    }
}
