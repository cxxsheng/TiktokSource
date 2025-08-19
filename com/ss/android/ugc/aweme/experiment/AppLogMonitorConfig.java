package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes41.dex */
public final class AppLogMonitorConfig {

    @SerializedName("coldStartSentrySamplingRate")
    public int coldStartSentrySamplingRate;

    @SerializedName("monitorEnabled")
    public boolean monitorEnabled;

    @SerializedName("sentryEnabled")
    public boolean sentryEnabled;

    @SerializedName("errorEnabled")
    public boolean errorEnabled = true;

    @SerializedName("latencyReportEnabled")
    public boolean latencyReportEnabled = true;

    @SerializedName("reportIntervalMs")
    public long reportIntervalMs = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

    @SerializedName("requestMaxSizeKb")
    public int requestMaxSizeKb = 1024;

    @SerializedName("onceMaxRequestCount")
    public int onceMaxRequestCount = 10;

    @SerializedName("dataAliveDays")
    public int dataAliveDays = 7;

    @SerializedName("coldStartReportDelayMs")
    public long coldStartReportDelayMs = 30000;

    @SerializedName("sampling100Events")
    public String[] allSamplingEvents = new String[0];

    public final String[] getAllSamplingEvents() {
        return this.allSamplingEvents;
    }

    public final long getColdStartReportDelayMs() {
        return this.coldStartReportDelayMs;
    }

    public final int getColdStartSentrySamplingRate() {
        return this.coldStartSentrySamplingRate;
    }

    public final int getDataAliveDays() {
        return this.dataAliveDays;
    }

    public final boolean getErrorEnabled() {
        return this.errorEnabled;
    }

    public final boolean getLatencyReportEnabled() {
        return this.latencyReportEnabled;
    }

    public final boolean getMonitorEnabled() {
        return this.monitorEnabled;
    }

    public final int getOnceMaxRequestCount() {
        return this.onceMaxRequestCount;
    }

    public final long getReportIntervalMs() {
        return this.reportIntervalMs;
    }

    public final int getRequestMaxSizeKb() {
        return this.requestMaxSizeKb;
    }

    public final boolean getSentryEnabled() {
        return this.sentryEnabled;
    }

    public final void setAllSamplingEvents(String[] strArr) {
        this.allSamplingEvents = strArr;
    }

    public final void setColdStartReportDelayMs(long j) {
        this.coldStartReportDelayMs = j;
    }

    public final void setColdStartSentrySamplingRate(int i) {
        this.coldStartSentrySamplingRate = i;
    }

    public final void setDataAliveDays(int i) {
        this.dataAliveDays = i;
    }

    public final void setErrorEnabled(boolean z) {
        this.errorEnabled = z;
    }

    public final void setLatencyReportEnabled(boolean z) {
        this.latencyReportEnabled = z;
    }

    public final void setMonitorEnabled(boolean z) {
        this.monitorEnabled = z;
    }

    public final void setOnceMaxRequestCount(int i) {
        this.onceMaxRequestCount = i;
    }

    public final void setReportIntervalMs(long j) {
        this.reportIntervalMs = j;
    }

    public final void setRequestMaxSizeKb(int i) {
        this.requestMaxSizeKb = i;
    }

    public final void setSentryEnabled(boolean z) {
        this.sentryEnabled = z;
    }
}
