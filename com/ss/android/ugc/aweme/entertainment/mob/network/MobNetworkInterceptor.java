package com.ss.android.ugc.aweme.entertainment.mob.network;

import X.C1697090u9g;
import X.C404380Fmb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class MobNetworkInterceptor implements Interceptor {
    public static Map LIZ(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Map<String, String> mapLIZ;
        Map mapLIZ2;
        Map<String, String> mapLIZ3;
        IEntertainApiMobService iEntertainApiMobService;
        IEntertainApiMobService iEntertainApiMobService2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        SsResponse<?> ssResponseProceed = chain.proceed(chain.request());
        if (ssResponseProceed instanceof IMobExtra) {
            try {
                JSONObject jSONObject = new JSONObject(((IMobExtra) ssResponseProceed).getMobExtra());
                Map<String, Object> mapLIZIZ = C404380Fmb.LIZIZ(JSONObjectProtectorUtils.getJSONObject(jSONObject, "global_log_extra"));
                Map mapLIZ4 = null;
                if (mapLIZIZ != null) {
                    mapLIZ = LIZ(mapLIZIZ);
                } else {
                    mapLIZ = null;
                }
                ServiceManager serviceManager = ServiceManager.get();
                if (serviceManager != null && (iEntertainApiMobService2 = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
                    iEntertainApiMobService2.LJJI(mapLIZ);
                }
                Map<String, Object> mapLIZIZ2 = C404380Fmb.LIZIZ(JSONObjectProtectorUtils.getJSONObject(jSONObject, "page_log_extra"));
                if (mapLIZIZ2 != null) {
                    mapLIZ2 = LIZ(mapLIZIZ2);
                } else {
                    mapLIZ2 = null;
                }
                C1697090u9g.LIZIZ(mapLIZ2);
                Map<String, Object> mapLIZIZ3 = C404380Fmb.LIZIZ(JSONObjectProtectorUtils.getJSONObject(jSONObject, "aweme_log_extra"));
                if (mapLIZIZ3 != null) {
                    mapLIZ3 = LIZ(mapLIZIZ3);
                } else {
                    mapLIZ3 = null;
                }
                ServiceManager serviceManager2 = ServiceManager.get();
                if (serviceManager2 != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager2.getService(IEntertainApiMobService.class)) != null) {
                    iEntertainApiMobService.LJJIIJ(mapLIZ3);
                }
                Map<String, Object> mapLIZIZ4 = C404380Fmb.LIZIZ(JSONObjectProtectorUtils.getJSONObject(jSONObject, "extra_log_extra"));
                if (mapLIZIZ4 != null) {
                    mapLIZ4 = LIZ(mapLIZIZ4);
                }
                C1697090u9g.LIZIZ(mapLIZ4);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ent3.mob.n.mob27", "int", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Intrinsics.checkNotNull(ssResponseProceed);
        return ssResponseProceed;
    }
}
