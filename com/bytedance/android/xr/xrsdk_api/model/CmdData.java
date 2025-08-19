package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CmdData {

    @SerializedName("stop_ring_body")
    public StopRingBody stop_ring_body;

    @SerializedName("toast_body")
    public ToastBody toast_body;

    public final CmdData copy(ToastBody toastBody, StopRingBody stopRingBody) {
        return new CmdData(toastBody, stopRingBody);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmdData)) {
            return false;
        }
        CmdData cmdData = (CmdData) obj;
        return Intrinsics.areEqual(this.toast_body, cmdData.toast_body) && Intrinsics.areEqual(this.stop_ring_body, cmdData.stop_ring_body);
    }

    public int hashCode() {
        ToastBody toastBody = this.toast_body;
        int iHashCode = (toastBody == null ? 0 : toastBody.hashCode()) * 31;
        StopRingBody stopRingBody = this.stop_ring_body;
        return iHashCode + (stopRingBody != null ? stopRingBody.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CmdData(toast_body=");
        sb.append(this.toast_body);
        sb.append(", stop_ring_body=");
        sb.append(this.stop_ring_body);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final StopRingBody getStop_ring_body() {
        return this.stop_ring_body;
    }

    public final ToastBody getToast_body() {
        return this.toast_body;
    }

    public CmdData() {
        this(null, null);
    }

    public final void setStop_ring_body(StopRingBody stopRingBody) {
        this.stop_ring_body = stopRingBody;
    }

    public final void setToast_body(ToastBody toastBody) {
        this.toast_body = toastBody;
    }

    public CmdData(ToastBody toastBody, StopRingBody stopRingBody) {
        this.toast_body = toastBody;
        this.stop_ring_body = stopRingBody;
    }
}
