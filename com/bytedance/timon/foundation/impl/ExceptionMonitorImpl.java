package com.bytedance.timon.foundation.impl;

import com.bytedance.crash.Ensure;
import com.bytedance.crash.Npth;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.runtime.ConfigManager;
import com.bytedance.crash.runtime.assembly.ActivityDataManager;
import com.bytedance.crash.upload.EventUploadQueue;
import com.bytedance.timon.foundation.interfaces.IExceptionMonitor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class ExceptionMonitorImpl implements IExceptionMonitor {
    @Override // com.bytedance.timon.foundation.interfaces.IExceptionMonitor
    public final void LIZ() {
        ConfigManager configManager = Npth.getConfigManager();
        Intrinsics.checkExpressionValueIsNotNull(configManager, "Npth.getConfigManager()");
        configManager.setDebugMode(true);
    }

    @Override // com.bytedance.timon.foundation.interfaces.IExceptionMonitor
    public final void monitorThrowable(Throwable th, String str, Map<String, String> map) {
        Ensure.ensureNotReachHere(th, str, map);
    }

    @Override // com.bytedance.timon.foundation.interfaces.IExceptionMonitor
    public final void LIZIZ(String str, String str2, String str3, String str4, Map<String, String> map) {
        Ensure.ensureNativeStack(str, str2, str3, str4, map);
    }

    @Override // com.bytedance.timon.foundation.interfaces.IExceptionMonitor
    public final void LIZJ(String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) throws JSONException {
        EventBody eventBodyWrapEnsure = EventBody.wrapEnsure(new StackTraceElement(ExceptionMonitorImpl.class.getName(), "", "", 0), str, str2, str5, z, str4, str3);
        Intrinsics.checkExpressionValueIsNotNull(eventBodyWrapEnsure, "EventBody.wrapEnsure(\n  …        logType\n        )");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            eventBodyWrapEnsure.addCustom(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
            eventBodyWrapEnsure.addFilter(entry2.getKey(), entry2.getValue());
        }
        eventBodyWrapEnsure.setActivityTrace(ActivityDataManager.getInstance());
        EventUploadQueue.enqueue(eventBodyWrapEnsure);
    }
}
