package com.bytedance.services.apm.api;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.service.manager.ServiceCreator;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ApmAgentService {
    public static IApmAgent sInstance;
    public static volatile boolean sIsStrictMode;

    public static boolean isIsStrictMode() {
        return sIsStrictMode;
    }

    public static boolean isImplInjected() {
        if (sInstance != null) {
            return true;
        }
        return false;
    }

    public static void injectService() {
        try {
            final IApmAgent iApmAgent = (IApmAgent) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.apm.impl.ApmAgentServiceImpl").newInstance();
            ServiceManager.registerService(IApmAgent.class, (ServiceCreator) new ServiceCreator<IApmAgent>() { // from class: com.bytedance.services.apm.api.ApmAgentService.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.news.common.service.manager.ServiceCreator
                public IApmAgent create() {
                    return iApmAgent;
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ser.apm.api.ApmAgentService", "injectService", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void setApmAgentService(IApmAgent iApmAgent) {
        sInstance = iApmAgent;
    }

    public static void setIsStrictMode(boolean z) {
        sIsStrictMode = z;
    }

    public static void monitorLogSafely(String str, JSONObject jSONObject) {
        IApmAgent iApmAgent = sInstance;
        if (iApmAgent == null) {
            if (sIsStrictMode) {
                throw new RuntimeException("implement IApmAgent and set sInstance first");
            }
        } else {
            iApmAgent.monitorLog(str, jSONObject);
        }
    }

    public static void monitorDurationSafely(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        IApmAgent iApmAgent = sInstance;
        if (iApmAgent == null) {
            if (sIsStrictMode) {
                throw new RuntimeException("implement IApmAgent and set sInstance first");
            }
        } else {
            iApmAgent.monitorDuration(str, jSONObject, jSONObject2);
        }
    }

    public static void monitorStatusRateSafely(String str, int i, JSONObject jSONObject) {
        IApmAgent iApmAgent = sInstance;
        if (iApmAgent == null) {
            if (sIsStrictMode) {
                throw new RuntimeException("implement IApmAgent and set sInstance first");
            }
        } else {
            iApmAgent.monitorStatusRate(str, i, jSONObject);
        }
    }

    public static void monitorEventSafely(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        IApmAgent iApmAgent = sInstance;
        if (iApmAgent == null) {
            if (sIsStrictMode) {
                throw new RuntimeException("implement IApmAgent and set sInstance first");
            }
        } else {
            iApmAgent.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    public static void monitorStatusAndDurationSafely(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        IApmAgent iApmAgent = sInstance;
        if (iApmAgent == null) {
            if (sIsStrictMode) {
                throw new RuntimeException("implement IApmAgent and set sInstance first");
            }
        } else {
            iApmAgent.monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
        }
    }
}
