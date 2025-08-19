package com.bytedance.android.monitor.lynx.config;

import X.C2214831Bfa;
import X.InterfaceC2338271GYc;
import com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes48.dex */
public final class LynxMonitorConfig {
    public String bizTag;
    public InterfaceC2338271GYc blankDetectCallback;
    public boolean enableAB;
    public ITTLiveWebViewMonitor monitor;
    public boolean enableMonitor = true;
    public boolean enablePerfReport = true;
    public boolean enableBlankReport = true;
    public String blankDetectType = "detect_when_detach";
    public boolean enableJsbReport = true;
    public boolean enableFetchReport = true;
    public String virtualAID = "";

    public final String getBizTag() {
        return this.bizTag;
    }

    public final InterfaceC2338271GYc getBlankDetectCallback() {
        return this.blankDetectCallback;
    }

    public final String getBlankDetectType() {
        return this.blankDetectType;
    }

    public final boolean getEnableAB() {
        return this.enableAB;
    }

    public final boolean getEnableBlankReport() {
        return this.enableBlankReport;
    }

    public final boolean getEnableFetchReport() {
        return this.enableFetchReport;
    }

    public final boolean getEnableJsbReport() {
        return this.enableJsbReport;
    }

    public final boolean getEnableMonitor() {
        return this.enableMonitor;
    }

    public final boolean getEnablePerfReport() {
        return this.enablePerfReport;
    }

    public final ITTLiveWebViewMonitor getMonitor() {
        return this.monitor;
    }

    public final String getVirtualAID() {
        return this.virtualAID;
    }

    public final ExecutorService getExecutor() {
        return C2214831Bfa.LIZ();
    }

    public final void setBizTag(String str) {
        this.bizTag = str;
    }

    public final void setBlankDetectCallback(InterfaceC2338271GYc interfaceC2338271GYc) {
        this.blankDetectCallback = interfaceC2338271GYc;
    }

    public final void setBlankDetectType(String str) {
        this.blankDetectType = str;
    }

    public final void setEnableAB(boolean z) {
        this.enableAB = z;
    }

    public final void setEnableBlankReport(boolean z) {
        this.enableBlankReport = z;
    }

    public final void setEnableFetchReport(boolean z) {
        this.enableFetchReport = z;
    }

    public final void setEnableJsbReport(boolean z) {
        this.enableJsbReport = z;
    }

    public final void setEnableMonitor(boolean z) {
        this.enableMonitor = z;
    }

    public final void setEnablePerfReport(boolean z) {
        this.enablePerfReport = z;
    }

    public final void setMonitor(ITTLiveWebViewMonitor iTTLiveWebViewMonitor) {
        this.monitor = iTTLiveWebViewMonitor;
    }

    public final void setVirtualAID(String str) {
        this.virtualAID = str;
    }

    public final void setExecutor(ExecutorService executorService) {
        if (executorService != null) {
            C2214831Bfa.LIZ = executorService;
        }
    }

    public LynxMonitorConfig(String str, ITTLiveWebViewMonitor iTTLiveWebViewMonitor) {
        this.bizTag = str;
        this.monitor = iTTLiveWebViewMonitor;
    }
}
