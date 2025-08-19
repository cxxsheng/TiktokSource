package com.ss.android.ugc.aweme.lancet;

import X.C0HZA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.agconnect.AGConnectInstance;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultInitLancetFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.IInitLancetFlavorService;
import java.util.concurrent.atomic.AtomicBoolean;
import me.ele.lancet.base.Origin;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AwarenessInitLancet {
    public static final AtomicBoolean mStarted = new AtomicBoolean(false);

    public static AGConnectInstance getInstance() {
        initHuaweiConfig();
        return (AGConnectInstance) Origin.call();
    }

    public static void initHuaweiConfig() {
        IInitLancetFlavorService iInitLancetFlavorServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInitLancetFlavorService.class, false);
        if (serviceFromMap != null) {
            iInitLancetFlavorServiceLIZJ = (IInitLancetFlavorService) serviceFromMap;
        } else {
            iInitLancetFlavorServiceLIZJ = DefaultInitLancetFlavorService.LIZJ();
        }
        iInitLancetFlavorServiceLIZJ.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getHuaweiConfigFromFile() throws java.lang.Throwable {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "ghuaconffi"
            java.lang.String r4 = "c.s.a.u.aw.la.awa1"
            r8 = 0
            java.lang.String r2 = "performance_opt_agconnect_services.json"
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L5f
            int r1 = r0.getAppId()     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L5f
            r0 = 2329(0x919, float:3.264E-42)
            if (r1 != r0) goto L19
            java.lang.String r2 = "performance_opt_agconnect_services_dylite.json"
        L19:
            android.app.Application r0 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L5f
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L5f
            android.content.res.AssetManager r0 = r0.getAssets()     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L5f
            java.io.InputStream r3 = r0.open(r2)     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L5f
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r1.<init>()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
        L38:
            java.lang.String r0 = r2.readLine()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            if (r0 == 0) goto L42
            r1.append(r0)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            goto L38
        L42:
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            if (r3 == 0) goto L50
            r3.close()     // Catch: java.lang.Exception -> L4c
            return r1
        L4c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L50:
            return r1
        L51:
            r1 = move-exception
            r8 = r3
            goto L60
        L54:
            r0 = move-exception
            goto L58
        L56:
            r0 = move-exception
            r3 = r8
        L58:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L5c
            goto L6b
        L5c:
            r1 = move-exception
            r8 = r3
            goto L60
        L5f:
            r1 = move-exception
        L60:
            if (r8 == 0) goto L6a
            r8.close()     // Catch: java.lang.Exception -> L66
            throw r1
        L66:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L6a:
            throw r1
        L6b:
            if (r3 == 0) goto L75
            r3.close()     // Catch: java.lang.Exception -> L71
            return r8
        L71:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L75:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lancet.AwarenessInitLancet.getHuaweiConfigFromFile():java.lang.String");
    }

    public JSONObject b() throws JSONException {
        JSONObject jSONObject;
        IInitLancetFlavorService iInitLancetFlavorServiceLIZJ;
        C0HZA.LIZIZ("AwarenessInitHelper", "on com.huawei.hms.kit.awareness.b.HHA#b invoke");
        try {
            jSONObject = (JSONObject) Origin.call();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.awa1", "b", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJ("AwarenessInitHelper", "error when call HHA#b:" + th.getLocalizedMessage());
            jSONObject = null;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInitLancetFlavorService.class, false);
        if (serviceFromMap != null) {
            iInitLancetFlavorServiceLIZJ = (IInitLancetFlavorService) serviceFromMap;
        } else {
            iInitLancetFlavorServiceLIZJ = DefaultInitLancetFlavorService.LIZJ();
        }
        iInitLancetFlavorServiceLIZJ.LIZIZ();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
            try {
                C0HZA.LIZIZ("AwarenessInitHelper", "backup build HHA#b result");
                jSONObject.put("urls", "datacollector-drcn.dt.hicloud.com,datacollector-drcn.dt.dbankcloud.cn");
                jSONObject.put("appId", "10652857");
                jSONObject.put("packageName", "com.ss.android.ugc.aweme");
                jSONObject.put("sdkVersion", "3.4.0.302");
                jSONObject.put("apiKey", "CV5JDMeaOTqEYIg+S+VRGrfUQGETZ2/I7CNsMX4vfNZ+9xHNKX1xUNvemSdKiiV/IzDXJGFozt0MUbWAgPrA2k6Owapf");
                jSONObject.put("region", "CN");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.awa1", "b", "org/json/JSONException", ProfileManager.VERSION);
                C0HZA.LJ("AwarenessInitHelper", "error when build HHA#b result:" + e.getLocalizedMessage());
            }
            C0HZA.LIZIZ("AwarenessInitHelper", "backup awareness config:" + jSONObject);
        }
        return jSONObject;
    }
}
