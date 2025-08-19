package com.bytedance.android.monitorV2;

import com.bytedance.android.monitorV2.base.IReportData;
import com.bytedance.android.monitorV2.webview.IHybridMonitor;

/* loaded from: classes42.dex */
public class DataMonitor {
    public IHybridMonitor monitor;

    public static void monitor(IReportData iReportData, IHybridMonitor iHybridMonitor) {
    }

    public void monitor(IReportData iReportData) {
    }

    public DataMonitor(IHybridMonitor iHybridMonitor) {
        this.monitor = iHybridMonitor;
    }
}
