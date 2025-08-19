package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ImTaskMonitorConfig {

    @SerializedName("monitor_main_thread")
    public boolean monitorMainThread;

    @SerializedName("open")
    public boolean open;

    @SerializedName("report_stacktrace")
    public boolean reportStacktrace;

    @SerializedName("sample_rate")
    public double sampleRate;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.open), Boolean.valueOf(this.monitorMainThread), Double.valueOf(this.sampleRate), Boolean.valueOf(this.reportStacktrace)};
    }

    public final ImTaskMonitorConfig copy(boolean z, boolean z2, double d, boolean z3) {
        return new ImTaskMonitorConfig(z, z2, d, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImTaskMonitorConfig) {
            return CheckNpe.checkEqual(((ImTaskMonitorConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImTaskMonitorConfig:%s,%s,%s,%s", getObjects());
    }

    public final boolean getMonitorMainThread() {
        return this.monitorMainThread;
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final boolean getReportStacktrace() {
        return this.reportStacktrace;
    }

    public final double getSampleRate() {
        return this.sampleRate;
    }

    public ImTaskMonitorConfig() {
        this(false, false, 0.0d, true);
    }

    public final void setMonitorMainThread(boolean z) {
        this.monitorMainThread = z;
    }

    public final void setOpen(boolean z) {
        this.open = z;
    }

    public final void setReportStacktrace(boolean z) {
        this.reportStacktrace = z;
    }

    public final void setSampleRate(double d) {
        this.sampleRate = d;
    }

    public ImTaskMonitorConfig(boolean z, boolean z2, double d, boolean z3) {
        this.open = z;
        this.monitorMainThread = z2;
        this.sampleRate = d;
        this.reportStacktrace = z3;
    }
}
