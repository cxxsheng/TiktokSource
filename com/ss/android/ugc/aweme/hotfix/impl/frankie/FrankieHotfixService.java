package com.ss.android.ugc.aweme.hotfix.impl.frankie;

import X.C1G6V;
import X.C2330991G6c;
import X.C2331001G6d;
import X.C2331051G6i;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frankie.Frankie;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.hotfix.service.IHotfixService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class FrankieHotfixService implements IHotfixService {
    public static IHotfixService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHotfixService.class, false);
        if (serviceFromMap != null) {
            return (IHotfixService) serviceFromMap;
        }
        if (MonsterSingleTon.com_ss_android_ugc_aweme_hotfix_impl_frankie_FrankieHotfixService == null) {
            synchronized (IHotfixService.class) {
                if (MonsterSingleTon.com_ss_android_ugc_aweme_hotfix_impl_frankie_FrankieHotfixService == null) {
                    MonsterSingleTon.com_ss_android_ugc_aweme_hotfix_impl_frankie_FrankieHotfixService = new FrankieHotfixService();
                }
            }
        }
        return (FrankieHotfixService) MonsterSingleTon.com_ss_android_ugc_aweme_hotfix_impl_frankie_FrankieHotfixService;
    }

    @Override // com.ss.android.ugc.aweme.hotfix.service.IHotfixService
    public final String LIZIZ() {
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            C1G6V c1g6vLIZJ = C1G6V.LIZJ();
            c1g6vLIZJ.LIZ();
            C2330991G6c c2330991G6c = c1g6vLIZJ.LIZLLL;
            c2330991G6c.LIZJ();
            ConcurrentHashMap<C2331051G6i, C2331001G6d> concurrentHashMap = c2330991G6c.LJII;
            for (C2331051G6i c2331051G6i : concurrentHashMap.keySet()) {
                HashMap map = new HashMap();
                map.put("patchId", c2331051G6i.LJIIJ);
                map.put("patchMd5", c2331051G6i.LJIIIIZZ);
                map.put("patchVersion", c2331051G6i.LJIIIZ);
                map.put("hostAppVersion", c2331051G6i.LJIIJJI);
                map.put("isAsyncLoad", String.valueOf(c2331051G6i.LJIIL));
                C2331001G6d c2331001G6d = concurrentHashMap.get(c2331051G6i);
                if (c2331001G6d != null) {
                    if (c2331001G6d.LIZIZ) {
                        str = "loaded";
                    } else {
                        str = "not_loaded";
                    }
                    map.put("patchStatus", str);
                }
                arrayList.add(map);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot3.im.fra4.fra14", "gpat2stai", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return new JSONArray((Collection) arrayList).toString();
    }

    @Override // com.ss.android.ugc.aweme.hotfix.service.IHotfixService
    public final void LIZJ(int i) {
        PatchProxy.setEnable(i);
    }

    @Override // com.ss.android.ugc.aweme.hotfix.service.IHotfixService
    public final void LIZ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("trigger_from", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot3.im.fra4.fra14", "lorem1pat2", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Frankie.getInstance().loadRemotePatch(jSONObject);
    }
}
