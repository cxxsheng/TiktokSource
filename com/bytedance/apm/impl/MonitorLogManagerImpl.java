package com.bytedance.apm.impl;

import X.C1285830jSM;
import com.bytedance.services.apm.api.IMonitorLogManager;
import com.bytedance.services.apm.api.IMonitorLogQueryCallback;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class MonitorLogManagerImpl implements IMonitorLogManager {
    @Override // com.bytedance.services.apm.api.IMonitorLogManager
    public void deleteLegacyLogByIds(String str, String str2) {
    }

    @Override // com.bytedance.services.apm.api.IMonitorLogManager
    public void getLegacyLog(long j, long j2, String str, IMonitorLogQueryCallback iMonitorLogQueryCallback) {
    }

    @Override // com.bytedance.services.apm.api.IMonitorLogManager
    public List<JSONObject> getRecentUiActionRecords() {
        if (C1285830jSM.LIZIZ == null) {
            synchronized (C1285830jSM.class) {
                if (C1285830jSM.LIZIZ == null) {
                    C1285830jSM.LIZIZ = new C1285830jSM();
                }
            }
        }
        return C1285830jSM.LIZIZ.LIZ.toList();
    }
}
