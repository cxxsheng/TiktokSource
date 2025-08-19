package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* loaded from: classes13.dex */
public final class StopRingBody {

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public int reason;

    public final int getReason() {
        return this.reason;
    }

    public StopRingBody() {
        this(StopRingReason.NOT_USED.getValue());
    }

    public final void setReason(int i) {
        this.reason = i;
    }

    public StopRingBody(int i) {
        this.reason = i;
    }
}
