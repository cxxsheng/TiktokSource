package com.bytedance.usergrowth.data.deviceinfo;

import X.C455090HmC;
import X.C455610Hn2;
import X.InterfaceC455200HmN;
import X.InterfaceExecutorC455650Hn6;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class HostCommonServices {
    public static void LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C455090HmC.LIZIZ("HostCommonServices", str);
    }

    public static void LIZIZ(Runnable runnable) {
        Executor executor;
        if (runnable != null && (executor = (Executor) C455610Hn2.LIZ(InterfaceExecutorC455650Hn6.class)) != null) {
            executor.execute(runnable);
        }
    }

    public static Map<String, String> LIZ(Map<String, String> map) {
        Map map2;
        try {
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.usergrowth.data.deviceinfo.HostCommonServices.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }

                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public boolean markAsNewUser() {
                    return super.markAsNewUser();
                }
            };
            if (((HashMap) map).size() <= 0) {
                map2 = new HashMap();
            } else {
                map2 = map;
            }
            Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter);
            map2.put(pairBuildBDNetworkTag.first, pairBuildBDNetworkTag.second);
            return map2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.HostCommonServices", "addNetworkTagToHeader", "java/lang/Exception", ProfileManager.VERSION);
            return map;
        }
    }

    public static void LIZLLL(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            C455090HmC.onEvent(str, jSONObject);
        }
    }

    public static String LIZJ(String str, Map map, byte[] bArr) {
        InterfaceC455200HmN interfaceC455200HmN = (InterfaceC455200HmN) C455610Hn2.LIZ(InterfaceC455200HmN.class);
        if (interfaceC455200HmN != null) {
            try {
                return interfaceC455200HmN.post(str, LIZ(map), bArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.use88.dat.dev32.HostCommonServices", "executePostRequest", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }
        return null;
    }
}
