package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes16.dex */
public final class PlayerSpmLoggerConfig {

    @SerializedName("async_log")
    public final boolean asyncLog;

    @SerializedName("enable_event_log")
    public final boolean enableEventLog;

    @SerializedName("log_observer_mem_leak_fix")
    public final boolean logObserverMemLeakFix;

    @SerializedName("log_ttlive_player")
    public final boolean logTTLivePlayer;

    @SerializedName("print_execute_cost")
    public final boolean printExecuteCost;

    @SerializedName("simple_log")
    public final boolean simpleLog;

    @SerializedName("unused_log_opt")
    public final boolean unusedLogOpt;

    @SerializedName("unused_log_opt_v2")
    public final boolean unusedLogOptV2;

    @SerializedName("use_spm_log")
    public final boolean useSpmLog;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.simpleLog), Boolean.valueOf(this.enableEventLog), Boolean.valueOf(this.useSpmLog), Boolean.valueOf(this.printExecuteCost)};
    }

    public final PlayerSpmLoggerConfig copy(boolean z, boolean z2, boolean z3, boolean z4) {
        return new PlayerSpmLoggerConfig(z, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayerSpmLoggerConfig) {
            return CheckNpe.checkEqual(((PlayerSpmLoggerConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PlayerSpmLoggerConfig:%s,%s,%s,%s", getObjects());
    }

    public final boolean getAsyncLog() {
        return this.asyncLog;
    }

    public final boolean getEnableEventLog() {
        return this.enableEventLog;
    }

    public final boolean getLogObserverMemLeakFix() {
        return this.logObserverMemLeakFix;
    }

    public final boolean getLogTTLivePlayer() {
        return this.logTTLivePlayer;
    }

    public final boolean getPrintExecuteCost() {
        return this.printExecuteCost;
    }

    public final boolean getSimpleLog() {
        return this.simpleLog;
    }

    public final boolean getUnusedLogOpt() {
        return this.unusedLogOpt;
    }

    public final boolean getUnusedLogOptV2() {
        return this.unusedLogOptV2;
    }

    public final boolean getUseSpmLog() {
        return this.useSpmLog;
    }

    public PlayerSpmLoggerConfig() {
        this(false, true, true, false);
    }

    public PlayerSpmLoggerConfig(boolean z, boolean z2, boolean z3, boolean z4) {
        this.simpleLog = z;
        this.enableEventLog = z2;
        this.useSpmLog = z3;
        this.printExecuteCost = z4;
        this.asyncLog = true;
        this.logObserverMemLeakFix = true;
    }
}
