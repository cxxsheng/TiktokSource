package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class SendMsgWsRetryIntervalConfig {

    @SerializedName("send_msg_ws_retry_interval")
    public int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SendMsgWsRetryIntervalConfig) {
            return CheckNpe.checkEqual(((SendMsgWsRetryIntervalConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SendMsgWsRetryIntervalConfig:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public SendMsgWsRetryIntervalConfig() {
        this(1000);
    }

    public SendMsgWsRetryIntervalConfig(int i) {
        this.LIZ = i;
    }
}
