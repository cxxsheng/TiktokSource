package com.bytedance.ug.sdk.deeplink.utils;

import X.C455620Hn3;
import X.C455730HnE;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.interfaces.INetwork;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class NetworkUtils {
    public static Map LIZ(Map map) {
        Map map2;
        try {
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.ug.sdk.deeplink.utils.NetworkUtils.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }

                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public boolean markAsNewUser() {
                    return super.markAsNewUser();
                }
            };
            if (map != null) {
                map2 = map;
            } else {
                map2 = new HashMap();
            }
            Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter);
            map2.put(pairBuildBDNetworkTag.first, pairBuildBDNetworkTag.second);
            return map2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.net4", "addNetworkTagToHeader", "java/lang/Exception", ProfileManager.VERSION);
            return map;
        }
    }

    public static String LIZIZ(String str, Map map) {
        INetwork iNetwork = (INetwork) C455620Hn3.LIZ(INetwork.class);
        if (iNetwork != null) {
            try {
                return iNetwork.get(str, LIZ(map), true, 2000L);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.ut.net4", "executeGetRequest", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }
        return null;
    }

    public static String LIZJ(String str, Map map, byte[] bArr, long j, JSONObject jSONObject) throws JSONException {
        INetwork iNetwork = (INetwork) C455620Hn3.LIZ(INetwork.class);
        if (iNetwork != null) {
            try {
                return iNetwork.post(str, LIZ(map), bArr, j, false, "application/json; charset=utf-8", true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.ut.net4", "executePostRequest", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                C455730HnE.LIZIZ(jSONObject, "code", th.getMessage());
                return null;
            }
        }
        return null;
    }
}
