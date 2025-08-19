package com.bytedance.sdk.xbridge.cn;

import X.InterfaceC1518940pWL;
import X.InterfaceC1520640pZ5;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XBridgeConfig {
    public boolean LIZ;
    public AbsBridgeLifecycleHandler LIZIZ;
    public InterfaceC1520640pZ5<Object, Object> LIZJ;
    public InterfaceC1518940pWL LIZLLL;
    public boolean enableAuth = true;
    public XBridgeLogger logger = new XBridgeLogger() { // from class: X.0pZ8
        @Override // com.bytedance.sdk.xbridge.cn.utils.XBridgeLogger
        public final void log(CharSequence msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    };
    public XBridgeMonitorReporter monitorReporter;

    public final boolean LIZ() {
        return this.enableAuth;
    }

    public final XBridgeLogger LIZIZ() {
        return this.logger;
    }

    public final XBridgeMonitorReporter LIZJ() {
        return this.monitorReporter;
    }

    public final AbsBridgeLifecycleHandler getBridgeLifecycle() {
        return this.LIZIZ;
    }

    public final void setBridgeLifecycle(AbsBridgeLifecycleHandler absBridgeLifecycleHandler) {
        this.LIZIZ = absBridgeLifecycleHandler;
    }

    public final void setEnableAuth(boolean z) {
        this.enableAuth = z;
    }

    public final void setLogger(XBridgeLogger xBridgeLogger) {
        this.logger = xBridgeLogger;
    }

    public final void setMonitorReporter(XBridgeMonitorReporter xBridgeMonitorReporter) {
        this.monitorReporter = xBridgeMonitorReporter;
    }
}
