package com.lynx.tasm.service;

import com.lynx.tasm.LynxView;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface ILynxMonitorService extends IServiceProvider {
    void formatEventReporter(LynxView lynxView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    @Override // com.lynx.tasm.service.IServiceProvider
    Class<? extends IServiceProvider> getServiceClass();

    void reportCrashGlobalContextTag(String str, String str2);

    void reportImageInfo(LynxImageInfo lynxImageInfo);

    void reportImageStatus(String str, JSONObject jSONObject);

    void reportResourceStatus(LynxView lynxView, String str, JSONObject jSONObject, JSONObject jSONObject2);

    void reportTrailEvent(String str, JSONObject jSONObject);

    /* renamed from: com.lynx.tasm.service.ILynxMonitorService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Class $default$getServiceClass(ILynxMonitorService iLynxMonitorService) {
            return ILynxMonitorService.class;
        }
    }
}
