package com.lynx.tasm;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.service.ILynxMonitorService;
import com.lynx.tasm.service.LynxServiceCenter;

/* loaded from: classes26.dex */
public class LynxInfoReportHelper {
    public volatile ILynxMonitorService mMonitorService;

    public void reportLynxCrashContext(String str, String str2) {
        if (str2 != null && str != null) {
            try {
                if (this.mMonitorService == null) {
                    synchronized (this) {
                        if (this.mMonitorService == null) {
                            this.mMonitorService = (ILynxMonitorService) LynxServiceCenter.inst().getService(ILynxMonitorService.class);
                        }
                    }
                }
                if (this.mMonitorService == null) {
                    LLog.e("LynxInfoReportHelper", "LynxMonitorService is null");
                } else {
                    this.mMonitorService.reportCrashGlobalContextTag(str, str2);
                }
            } catch (ClassCastException | NullPointerException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Report Lynx Crash Context tag failed for LynxServiceCenter ");
                sb.append(e.getMessage());
                LLog.w("LynxInfoReportHelper", StringBuilderCache.release(sb));
            }
        }
    }
}
