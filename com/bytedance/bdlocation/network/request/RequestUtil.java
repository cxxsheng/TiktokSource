package com.bytedance.bdlocation.network.request;

import android.util.Pair;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public class RequestUtil {
    public static List<Header> overseaHeaderList(List<Header> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(new Header("Content-Type", "application/json"));
        return list;
    }

    public static List<Header> headerList(List<Header> list, final int i) {
        Pair env;
        if (list == null) {
            list = new ArrayList<>();
        }
        if (BDLocationConfig.isDebug() && !BDLocationConfig.isOnline() && (env = BDLocationConfig.getEnv()) != null) {
            list.add(new Header((String) env.first, ProfileManager.VERSION));
            list.add(new Header("x-tt-env", (String) env.second));
        }
        try {
            Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.bdlocation.network.request.RequestUtil.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public int triggerType() {
                    return i;
                }

                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public boolean markAsNewUser() {
                    return super.markAsNewUser();
                }
            });
            if (pairBuildBDNetworkTag != null) {
                list.add(new Header((String) pairBuildBDNetworkTag.first, (String) pairBuildBDNetworkTag.second));
                return list;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.n.req1.RequestUtil", "headerList", "java/lang/Exception", ProfileManager.VERSION);
            return list;
        } catch (NoClassDefFoundError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdl.n.req1.RequestUtil", "headerList", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Map<String, String> headerMap(Map<String, String> map, final int i) {
        Pair env;
        Map<String, String> map2 = map;
        if (map == null) {
            map2 = new HashMap();
        }
        if (BDLocationConfig.isDebug() && !BDLocationConfig.isOnline() && (env = BDLocationConfig.getEnv()) != null) {
            map2.put(env.first, ProfileManager.VERSION);
            map2.put("x-tt-env", env.second);
        }
        try {
            Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.bdlocation.network.request.RequestUtil.2
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public int triggerType() {
                    return i;
                }

                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public boolean markAsNewUser() {
                    return super.markAsNewUser();
                }
            });
            if (pairBuildBDNetworkTag != null) {
                map2.put(pairBuildBDNetworkTag.first, pairBuildBDNetworkTag.second);
                return map2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.n.req1.RequestUtil", "headerMap", "java/lang/Exception", ProfileManager.VERSION);
            return map2;
        } catch (NoClassDefFoundError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdl.n.req1.RequestUtil", "headerMap", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
        }
        return map2;
    }
}
