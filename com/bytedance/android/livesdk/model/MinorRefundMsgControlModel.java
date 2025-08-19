package com.bytedance.android.livesdk.model;

import java.util.HashMap;

/* loaded from: classes34.dex */
public final class MinorRefundMsgControlModel {
    public long LIZ;
    public final HashMap<String, String> LIZIZ = new HashMap<>();

    public final long getLatestShowTime() {
        return this.LIZ;
    }

    public final HashMap<String, String> getTimeMap() {
        return this.LIZIZ;
    }

    public final void setLatestShowTime(long j) {
        this.LIZ = j;
    }
}
