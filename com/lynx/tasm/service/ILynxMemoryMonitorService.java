package com.lynx.tasm.service;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public interface ILynxMemoryMonitorService extends IServiceProvider {
    void dumpMemoryAllocationReport(boolean z, JSONObject jSONObject);

    @Override // com.lynx.tasm.service.IServiceProvider
    Class<? extends IServiceProvider> getServiceClass();

    void reportMemoryUsage(LynxMemoryInfo lynxMemoryInfo);

    void startTrackMemoryAllocation(Context context);

    /* renamed from: com.lynx.tasm.service.ILynxMemoryMonitorService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Class $default$getServiceClass(ILynxMemoryMonitorService iLynxMemoryMonitorService) {
            return ILynxMemoryMonitorService.class;
        }
    }
}
