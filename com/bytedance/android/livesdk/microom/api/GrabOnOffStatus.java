package com.bytedance.android.livesdk.microom.api;

/* loaded from: classes34.dex */
public enum GrabOnOffStatus {
    OPEN_ON_OFF(1),
    CLOSE_ON_OFF(2);

    public final long status;

    public final long getStatus() {
        return this.status;
    }

    GrabOnOffStatus(long j) {
        this.status = j;
    }
}
