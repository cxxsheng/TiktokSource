package com.bytedance.android.monitorV2.lynx.config;

import com.bytedance.android.monitorV2.lynx.blank.LynxBlankDetect$OnLynxBlankCallback;
import com.bytedance.android.monitorV2.webview.HybridMonitorDefault;
import com.bytedance.android.monitorV2.webview.IHybridMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxViewMonitorConfig {
    public boolean LIZ;
    public final IHybridMonitor LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public boolean LJFF;
    public String LJI;
    public String bid;
    public LynxBlankDetect$OnLynxBlankCallback blankDetectCallback;
    public boolean enableMonitor;

    public final String LIZ() {
        return this.bid;
    }

    public final LynxBlankDetect$OnLynxBlankCallback LIZIZ() {
        return this.blankDetectCallback;
    }

    public final boolean LIZJ() {
        return this.enableMonitor;
    }

    public final void setBlankDetectCallback(LynxBlankDetect$OnLynxBlankCallback lynxBlankDetect$OnLynxBlankCallback) {
        this.blankDetectCallback = lynxBlankDetect$OnLynxBlankCallback;
    }

    public final void setEnableMonitor(boolean z) {
        this.enableMonitor = z;
    }

    public final void setVirtualAID(String str) {
        this.LIZJ = str;
    }

    public final void setBid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bid = str;
    }

    public final void setPerfReportTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxViewMonitorConfig(String bid) {
        this(bid, new HybridMonitorDefault());
        Intrinsics.checkNotNullParameter(bid, "bid");
    }

    public LynxViewMonitorConfig(String bid, IHybridMonitor monitor) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.bid = bid;
        this.enableMonitor = true;
        this.LIZ = true;
        this.LIZIZ = monitor;
        this.LIZJ = "";
        this.LIZLLL = "perf_destroy";
        this.LJ = "";
    }
}
