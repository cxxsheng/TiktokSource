package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class IMSdkFixMsgNotShownConfig {

    @SerializedName("enable_fix_range_start")
    public final boolean enableFixContinueRangeStart;

    @SerializedName("enable_fix_load_msg_thread")
    public final boolean enableFixLoadMsgThread;

    @SerializedName("enable_fix_sdk_service_lock")
    public final boolean enableFixSdkServiceLock;

    @SerializedName("load_msg_thread_max_count")
    public final int loadMsgThreadCount;

    @SerializedName("load_msg_timeout_sec")
    public final int loadMsgTimeoutSeconds;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enableFixLoadMsgThread), Integer.valueOf(this.loadMsgThreadCount), Integer.valueOf(this.loadMsgTimeoutSeconds), Boolean.valueOf(this.enableFixSdkServiceLock), Boolean.valueOf(this.enableFixContinueRangeStart)};
    }

    public final IMSdkFixMsgNotShownConfig copy(boolean z, int i, int i2, boolean z2, boolean z3) {
        return new IMSdkFixMsgNotShownConfig(z, i, i2, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IMSdkFixMsgNotShownConfig) {
            return CheckNpe.checkEqual(((IMSdkFixMsgNotShownConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("IMSdkFixMsgNotShownConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnableFixContinueRangeStart() {
        return this.enableFixContinueRangeStart;
    }

    public final boolean getEnableFixLoadMsgThread() {
        return this.enableFixLoadMsgThread;
    }

    public final boolean getEnableFixSdkServiceLock() {
        return this.enableFixSdkServiceLock;
    }

    public final int getLoadMsgThreadCount() {
        return this.loadMsgThreadCount;
    }

    public final int getLoadMsgTimeoutSeconds() {
        return this.loadMsgTimeoutSeconds;
    }

    public IMSdkFixMsgNotShownConfig() {
        this(false, 3, 5, false, false);
    }

    public IMSdkFixMsgNotShownConfig(boolean z, int i, int i2, boolean z2, boolean z3) {
        this.enableFixLoadMsgThread = z;
        this.loadMsgThreadCount = i;
        this.loadMsgTimeoutSeconds = i2;
        this.enableFixSdkServiceLock = z2;
        this.enableFixContinueRangeStart = z3;
    }
}
