package com.bytedance.ug.sdk.luckydog.api.ab;

import O.O;
import X.C150Y;
import X.C150Z;
import X.InterfaceC204913150a;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogMonitor;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ABServiceManager {
    public static final Map<Class<? extends IABService>, ArrayList<String>> LIZ;
    public static final Map<Class<? extends IABService>, String> LIZIZ;
    public static final Object LIZJ;
    public static final Map<Class<? extends IABService>, Set<InterfaceC204913150a>> LIZLLL;
    public static final AtomicBoolean LJ;
    public static final Map<Class<? extends IABService>, IABService> mServiceSchemeMap = new ConcurrentHashMap();

    static {
        HashMap map = new HashMap();
        LIZ = map;
        LIZIZ = new HashMap();
        LIZJ = new Object();
        LIZLLL = new HashMap();
        LJ = new AtomicBoolean(false);
        ArrayList arrayList = (ArrayList) map.get(ILuckyDogSettingsService.class);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(ILuckyDogSettingsService.class, arrayList);
        }
        arrayList.add("com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.impl.LuckyDogCommonSettingServiceImpl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("connect(), service =");
        sb.append("ILuckyDogSettingsService");
        sb.append(", implClass =");
        sb.append("com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.impl.LuckyDogCommonSettingServiceImpl");
        LuckyDogLogger.d("ABServiceManager", StringBuilderCache.release(sb));
    }

    public static void LIZJ() {
        if (!LJ.getAndSet(true)) {
            LuckyDogLogger.i("ABServiceManager", "registerService() is called");
            try {
                for (Class cls : ((HashMap) LIZ).keySet()) {
                    if (cls != null) {
                        ABService aBService = (ABService) cls.getAnnotation(ABService.class);
                        if (aBService == null) {
                            new StringBuilder();
                            LuckyDogLogger.e("ABServiceManager", O.C(cls.getSimpleName(), " has not @ABService Annotation"));
                        } else {
                            String serviceId = ABServiceType.getServiceId(aBService.serviceType());
                            if (TextUtils.isEmpty(serviceId)) {
                                new StringBuilder();
                                LuckyDogLogger.e("ABServiceManager", O.C(cls.getSimpleName(), " @ABService serviceId is empty"));
                            } else {
                                if (aBService.effectTime() == ABServiceEffectTime.RealTime) {
                                    ((HashMap) LIZIZ).put(cls, serviceId);
                                }
                                LIZIZ(cls, serviceId);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ab.ABServiceManager", "regser", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e(th.toString());
            }
        }
    }

    public static IABService get(Class<? extends IABService> cls) throws JSONException {
        if (cls == null) {
            return null;
        }
        if (!LJ.get()) {
            LuckyDogLogger.i("ABServiceManager", "get(), service is not registered");
            LIZJ();
        }
        IABService iABService = mServiceSchemeMap.get(cls);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get(), service =");
        sb.append(cls.getSimpleName());
        sb.append(", impl =");
        sb.append(iABService);
        LuckyDogLogger.i("ABServiceManager", StringBuilderCache.release(sb));
        if (iABService == null) {
            String simpleName = cls.getSimpleName();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("service", simpleName);
                LuckyDogMonitor.onMonitorEvent("luckydog_ab_service_get_fail", jSONObject);
                return iABService;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.ab.ABServiceManager", "onGetFailedMonitor", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return iABService;
    }

    public static boolean isDowngradeScheme(Class<? extends IABService> cls) {
        IABService iABService = mServiceSchemeMap.get(cls);
        if (iABService != null) {
            ABScheme aBScheme = (ABScheme) iABService.getClass().getAnnotation(ABScheme.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isDowngradeScheme(), schemeAnnotation = ");
            sb.append(aBScheme);
            LuckyDogLogger.i("ABServiceManager", StringBuilderCache.release(sb));
            if (aBScheme == null || aBScheme.schemeType() != ABSchemeType.DOG) {
                return true;
            }
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isDowngradeScheme(), impl = null, service = ");
        sb2.append(cls);
        LuckyDogLogger.i("ABServiceManager", StringBuilderCache.release(sb2));
        return true;
    }

    public static String LIZ(String str) {
        JSONObject jSONObject;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSchemeId() called; serviceId = ");
        sb.append(str);
        LuckyDogLogger.i("ABServiceManager", StringBuilderCache.release(sb));
        C150Z.LIZ.getClass();
        LuckyDogLogger.i("ABServiceConfigManager", "getLatestConfig(), mLocalConfigStr = " + C150Y.LIZ);
        String strOptString = null;
        try {
            jSONObject = new JSONObject(C150Y.LIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.ab.ABServiceConfigManager", "glatcon", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jSONObject = null;
        }
        if (jSONObject != null && str != null) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("module_dimension");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int i = 0;
                while (true) {
                    if (i < jSONArrayOptJSONArray.length()) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null && str.equals(jSONObjectOptJSONObject.optString("module_name"))) {
                            strOptString = jSONObjectOptJSONObject.optString("ab_value");
                            break;
                        }
                        i++;
                    } else {
                        break;
                    }
                }
            }
            if (strOptString == null) {
                strOptString = jSONObject.optString("global_dimension");
            }
        }
        if (StringUtils.isEmpty(strOptString)) {
            return "default";
        }
        return strOptString;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        if (r4 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0071, code lost:
    
        LIZLLL(r9, (com.bytedance.ug.sdk.luckydog.api.ab.IABService) r4.getConstructor(new java.lang.Class[0]).newInstance(new java.lang.Object[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0083, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.Class<? extends com.bytedance.ug.sdk.luckydog.api.ab.IABService> r9, java.lang.String r10) {
        /*
            java.lang.String r7 = LIZ(r10)
            java.lang.String r1 = "injectService(), serviceId = "
            java.lang.String r0 = "schemeId = "
            java.lang.String r0 = O.O.C(r1, r10, r0, r7)
            java.lang.String r5 = "ABServiceManager"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r5, r0)
            java.util.Map<java.lang.Class<? extends com.bytedance.ug.sdk.luckydog.api.ab.IABService>, java.util.ArrayList<java.lang.String>> r0 = com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager.LIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r1 = r0.get(r9)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.String r6 = "injectService(), "
            if (r1 == 0) goto La1
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto La1
            java.util.Iterator r8 = r1.iterator()     // Catch: java.lang.Throwable -> L84
            r4 = 0
        L2a:
            boolean r0 = r8.hasNext()     // Catch: java.lang.Throwable -> L84
            if (r0 == 0) goto L6f
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Throwable -> L84
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L84
            java.lang.Class r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r1)     // Catch: java.lang.Throwable -> L84
            java.lang.Class<com.bytedance.ug.sdk.luckydog.api.ab.ABScheme> r0 = com.bytedance.ug.sdk.luckydog.api.ab.ABScheme.class
            java.lang.annotation.Annotation r2 = r3.getAnnotation(r0)     // Catch: java.lang.Throwable -> L84
            com.bytedance.ug.sdk.luckydog.api.ab.ABScheme r2 = (com.bytedance.ug.sdk.luckydog.api.ab.ABScheme) r2     // Catch: java.lang.Throwable -> L84
            if (r2 != 0) goto L53
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L84
            r0.<init>()     // Catch: java.lang.Throwable -> L84
            java.lang.String r0 = " has not @ABScheme Annotation"
            java.lang.String r0 = O.O.C(r6, r1, r0)     // Catch: java.lang.Throwable -> L84
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e(r5, r0)     // Catch: java.lang.Throwable -> L84
            goto L2a
        L53:
            com.bytedance.ug.sdk.luckydog.api.ab.ABSchemeType r1 = r2.schemeType()     // Catch: java.lang.Throwable -> L84
            com.bytedance.ug.sdk.luckydog.api.ab.ABSchemeType r0 = com.bytedance.ug.sdk.luckydog.api.ab.ABSchemeType.getSchemeType(r7)     // Catch: java.lang.Throwable -> L84
            if (r1 == r0) goto L6d
            boolean r0 = r2.isDefault()     // Catch: java.lang.Throwable -> L84
            if (r0 == 0) goto L2a
            java.lang.String r0 = "default"
            boolean r0 = r0.equals(r7)     // Catch: java.lang.Throwable -> L84
            if (r0 != 0) goto L6d
            r4 = r3
            goto L2a
        L6d:
            r4 = r3
            goto L71
        L6f:
            if (r4 == 0) goto L93
        L71:
            r2 = 0
            java.lang.Class[] r0 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L84
            java.lang.reflect.Constructor r1 = r4.getConstructor(r0)     // Catch: java.lang.Throwable -> L84
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L84
            java.lang.Object r0 = r1.newInstance(r0)     // Catch: java.lang.Throwable -> L84
            com.bytedance.ug.sdk.luckydog.api.ab.IABService r0 = (com.bytedance.ug.sdk.luckydog.api.ab.IABService) r0     // Catch: java.lang.Throwable -> L84
            LIZLLL(r9, r0)     // Catch: java.lang.Throwable -> L84
            return
        L84:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ug.sd.luc.api.ab.ABServiceManager"
            java.lang.String r0 = "injectService"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L93:
            java.lang.String r1 = r9.getSimpleName()
            java.lang.String r0 = " inject failed!!!"
            java.lang.String r0 = O.O.C(r6, r1, r0)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e(r5, r0)
            return
        La1:
            java.lang.String r1 = r9.getSimpleName()
            java.lang.String r0 = "has no implementation class"
            java.lang.String r0 = O.O.C(r6, r1, r0)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager.LIZIZ(java.lang.Class, java.lang.String):void");
    }

    public static void LIZLLL(Class<? extends IABService> cls, IABService iABService) {
        if (cls == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set(), service =");
        sb.append(cls.getSimpleName());
        sb.append(", implClass =");
        sb.append(iABService);
        LuckyDogLogger.i("ABServiceManager", StringBuilderCache.release(sb));
        Map<Class<? extends IABService>, IABService> map = mServiceSchemeMap;
        IABService iABService2 = map.get(cls);
        if (iABService == null) {
            map.remove(cls);
        } else {
            map.put(cls, iABService);
        }
        if (iABService2 != iABService) {
            synchronized (LIZJ) {
                Set<InterfaceC204913150a> set = (Set) ((HashMap) LIZLLL).get(cls);
                if (set != null && !set.isEmpty()) {
                    for (InterfaceC204913150a interfaceC204913150a : set) {
                        interfaceC204913150a.LIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("notifyServiceChanged(), service =");
                        sb2.append(cls.getSimpleName());
                        sb2.append(", implClass =");
                        sb2.append(iABService);
                        sb2.append(", listener =");
                        sb2.append(interfaceC204913150a);
                        LuckyDogLogger.i("ABServiceManager", StringBuilderCache.release(sb2));
                    }
                }
            }
        }
    }
}
