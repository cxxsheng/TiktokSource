package com.bytedance.lynx.webview.glue.sdk113;

import X.C19837912co;
import X.C19838112cq;
import X.C19838812cx;
import X.C19839312d2;
import X.C19839612d5;
import X.C19839712d6;
import X.C21702119po;
import X.C21702319pq;
import X.C21702819pv;
import X.C21704019q7;
import X.C21704119q8;
import X.C21705719qO;
import X.C21707619qh;
import X.C21708319qo;
import X.C21708819qt;
import X.InterfaceC19838312cs;
import X.InterfaceC21699519pO;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebViewFactoryProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.cloudservice.TTSccCloudService;
import com.bytedance.lynx.webview.glue.sdk112.IGlueToSdk112;
import com.bytedance.lynx.webview.internal.AppInfo;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.HotReloadManager;
import com.bytedance.lynx.webview.internal.LibraryLoader;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public abstract class IGlueToSdk113 extends IGlueToSdk112 {
    public static int getCodeCacheSize() {
        return TTWebContext.LJJIJIIJI;
    }

    public static int getHttpCacheSize() {
        return TTWebContext.LJJIJ;
    }

    public static int getSccVersion() {
        return 24;
    }

    public static Bundle getSdkStartupTime() {
        return C21702319pq.LIZIZ;
    }

    public static boolean acceptSysCookie() {
        return HotReloadManager.LIZLLL.acceptCookie();
    }

    public static boolean doesSccEnable() {
        return C21705719qO.LIZIZ.get();
    }

    public static void flushSysCookie() {
        HotReloadManager.LIZLLL.flush();
    }

    public static String getBoeBlockHostList() {
        String str = TTWebContext.LJJIJIIJIL;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static String getBoeBlockPathList() {
        String str = TTWebContext.LJJIJIL;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static void removeExpiredSysCookie() {
        HotReloadManager.LIZLLL.removeExpiredCookie();
    }

    public static boolean sysHasCookies() {
        return HotReloadManager.LIZLLL.hasCookies();
    }

    public static void cm_flush() {
        TTWebContext.getInstance().LIZIZ.LJIIIIZZ.getSystemProvider().getCookieManager().flush();
    }

    public static boolean getHostAdblockEnable() {
        TTWebContext.getInstance().LJI.getClass();
        return TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getBoolean("host_adblock_enable", true);
    }

    public static ClassLoader getSysProviderClassLoader() {
        WebViewFactoryProvider systemProvider = TTWebContext.getInstance().LIZIZ.LJIIIIZZ.getSystemProvider();
        if (systemProvider != null) {
            return systemProvider.getClass().getClassLoader();
        }
        return null;
    }

    public static boolean resetToSystemWebView() throws JSONException {
        LibraryLoader libraryLoader = TTWebContext.getInstance().LIZIZ;
        libraryLoader.LJJ();
        C21702119po.LIZLLL(EventType.LOAD_RESET_FALLBACK);
        C21702819pv c21702819pv = LibraryLoader.LJIILL;
        c21702819pv.LJIILIIL();
        c21702819pv.LJIIJJI();
        libraryLoader.LJIIJJI = null;
        C21704019q7.LIZIZ("[Load] resetToSystemWebView invoked from core error.");
        EventStatistics.LJ(EventType.LOAD_FALLBACK_TO_SYSTEM, null);
        TTWebContext.LJIIIZ().LIZIZ = -106;
        return true;
    }

    public static void onSccEvent(JSONObject jSONObject) {
        C21705719qO.onEvent(jSONObject);
    }

    public static String getSysCookie(String str) {
        return HotReloadManager.LIZLLL.getCookie(str);
    }

    public static void removeAllSysCookies(ValueCallback<Boolean> valueCallback) {
        HotReloadManager.LIZLLL.removeAllCookies(valueCallback);
    }

    public static void removeSessionSysCookies(ValueCallback<Boolean> valueCallback) {
        HotReloadManager.LIZLLL.removeSessionCookies(valueCallback);
    }

    public static void setAcceptSysCookie(boolean z) {
        HotReloadManager.LIZLLL.setAcceptCookie(z);
    }

    public static void onAdblockEvent(String str) {
        TTWebContext.getInstance().LJI.onAdblockEvent(str);
    }

    public static String cm_getCookie(String str) {
        return TTWebContext.getInstance().LIZIZ.LJIIIIZZ.getSystemProvider().getCookieManager().getCookie(str);
    }

    public static void setAcceptFileSchemeSysCookies(boolean z) {
        try {
            CookieManager cookieManager = HotReloadManager.LIZLLL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cookieManager.getClass().getMethod("setAcceptFileSchemeCookiesImpl", Boolean.TYPE), cookieManager, new Object[]{Boolean.valueOf(z)});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.glue.sdk113.IGlueToSdk113", "setAcceptFileSchemeSysCookies", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean matchHighRiskBlocklist(String str) throws JSONException {
        String strSubstring;
        int i;
        boolean z;
        C19839612d5 c19839612d5 = C19839712d6.LIZ;
        if (!c19839612d5.LIZ || c19839612d5.LIZIZ == null) {
            return false;
        }
        int iIndexOf = str.indexOf("://");
        if (iIndexOf > 0) {
            strSubstring = str.substring(iIndexOf + 3);
            int iIndexOf2 = strSubstring.indexOf("?");
            if (iIndexOf2 > 0) {
                strSubstring = strSubstring.substring(0, iIndexOf2);
            }
            int iIndexOf3 = strSubstring.indexOf("#");
            if (iIndexOf3 > 0) {
                strSubstring = strSubstring.substring(0, iIndexOf3);
            }
        } else {
            strSubstring = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C21708819qt c21708819qt = c19839612d5.LIZIZ;
        c21708819qt.getClass();
        long j = 4294967295L;
        long jLIZ = C21707619qh.LIZ(-1756908916, strSubstring) & 4294967295L;
        long jLIZ2 = C21707619qh.LIZ((int) jLIZ, strSubstring) & 4294967295L;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = c21708819qt.LIZIZ;
            if (i2 >= i) {
                break;
            }
            long j2 = (((int) ((i2 * jLIZ2) + jLIZ)) & j) % c21708819qt.LIZ;
            if ((((byte) (1 << ((int) (j2 % 8)))) & c21708819qt.LIZJ[(int) (j2 >> 3)]) != 0) {
                i3++;
            }
            i2++;
            j = 4294967295L;
        }
        if (i3 == i) {
            z = true;
        } else {
            z = false;
        }
        EventStatistics.LJ(EventType.SCC_HIGH_RISK_BLOCKLIST_MATCH_COST, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        if (z) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("iframe_url", str);
                jSONObject.put("bloom_key", strSubstring);
                jSONObject.put("scc_high_risk_bloom_version", c19839612d5.LIZLLL);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.cloudservice.SBHighRiskBlocklist", "matchBlocklist", "org/json/JSONException", ProfileManager.VERSION);
            }
            if (c19839612d5.LJ == 0) {
                EventStatistics.LJFF(EventType.SCC_HIGH_RISK_BLOCKLIST_MATCH.getEventCode(), jSONObject);
                return true;
            }
            if (c19839612d5.LJ == 1) {
                EventStatistics.LJFF(EventType.SCC_HIGH_RISK_BLOCKLIST_MONITOR.getEventCode(), jSONObject);
            }
        }
        return false;
    }

    public static void cm_setCookie(String str, String str2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookie(TTWebContext.getInstance().LIZIZ.LJIIIIZZ.getSystemProvider().getCookieManager(), str, str2);
    }

    public static void onSpecificEventReport(String str, JSONObject jSONObject) {
        TTWebContext tTWebContext = TTWebContext.getInstance();
        synchronized (tTWebContext) {
            if (((HashMap) tTWebContext.LJIIL).containsKey(str)) {
                Iterator it = ((List) ((HashMap) tTWebContext.LJIIL).get(str)).iterator();
                while (it.hasNext()) {
                    ((TTWebSdk.SpecificEventListener) it.next()).onEvent(jSONObject);
                }
            }
        }
    }

    public static void onSafeBrowsingFeedback(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str)) {
            C19838112cq c19838112cq = new C19838112cq(str);
            c19838112cq.LIZJ = jSONObject.optString("method", "POST");
            c19838112cq.LJ = jSONObject.optInt("timeout", 5000);
            c19838112cq.LIZ = new HashMap();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            if (jSONObjectOptJSONObject == null) {
                c19838112cq.LIZ.put("Content-Type", "application/json");
            } else {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    c19838112cq.LIZ.put(next, jSONObjectOptJSONObject.optString(next, ""));
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("body");
            if (jSONObjectOptJSONObject2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
            }
            c19838112cq.LIZLLL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            C19838812cx.LIZ().LIZIZ(c19838112cq, null, true);
        }
    }

    public static void startUriLookup(long j, String str) throws JSONException, NumberFormatException {
        InterfaceC21699519pO interfaceC21699519pOLJ = TTWebContext.LJ();
        if (interfaceC21699519pOLJ == null) {
            TTSccCloudService.LIZIZ(false, -1, "error", j, -1L, "");
            return;
        }
        AppInfo appInfoLIZ = ((C21708319qo) interfaceC21699519pOLJ).LIZ();
        C19838112cq c19838112cq = new C19838112cq("https://scc.bytedance.com/scc_sdk/url_scan_v2");
        c19838112cq.LIZJ = "POST";
        HashMap map = new HashMap();
        c19838112cq.LIZ = map;
        map.put("Content-Type", "application/json");
        c19838112cq.LJ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        JSONObject jSONObject = new JSONObject();
        try {
            long j2 = TTWebContext.LJJIL;
            if (j2 < 0) {
                j2 = Long.parseLong(appInfoLIZ.getAppId());
                if (j2 == 13) {
                    j2 = 58;
                } else if (j2 == 35) {
                    j2 = 59;
                }
            }
            jSONObject.put("aid", j2);
            jSONObject.put("device_platform", "android");
            jSONObject.put("did", appInfoLIZ.getDeviceId());
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put("url", str);
            TTSccCloudService.LIZ("sdk", jSONObject);
            jSONObject.put("sign", "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.cloudservice.TTSccCloudService$CSRequestParams", "body", "java/lang/Exception", ProfileManager.VERSION);
            C21704119q8.LIZIZ("cloudservice", "generate params error");
        }
        c19838112cq.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        C19837912co c19837912co = new C19837912co();
        c19837912co.LIZ = new C19839312d2(j);
        C19838812cx.LIZ().LIZIZ(c19838112cq, c19837912co, true);
    }

    public static void setSysCookie(String str, String str2, ValueCallback<Boolean> valueCallback) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookie(HotReloadManager.LIZLLL, str, str2, valueCallback);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.19oq] */
    public static void requestRealtimeAdblockRules(final String str, String str2, String str3) throws JSONException, NumberFormatException {
        int i;
        String deviceId;
        String appId;
        final TTWebContext tTWebContext = TTWebContext.getInstance();
        tTWebContext.getClass();
        final ?? r5 = new ValueCallback<String>() { // from class: X.19oq
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(String str4) {
                String str5 = str4;
                C21701719pk c21701719pk = tTWebContext.LIZIZ.LJIIJJI;
                if (c21701719pk != null) {
                    c21701719pk.onRequestAdblockRuleDone(str, str5, "");
                }
            }
        };
        try {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C19838112cq c19838112cq = new C19838112cq("https://scc.bytedance.com/scc_sdk/adblock_rules/get");
            c19838112cq.LIZJ = "POST";
            HashMap map = new HashMap();
            c19838112cq.LIZ = map;
            map.put("Content-Type", "application/json");
            c19838112cq.LJ = 5000;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("domain", str);
            if (TTWebContext.LJ() != null && (appId = ((C21708319qo) TTWebContext.LJ()).LIZ().getAppId()) != null) {
                i = Integer.parseInt(appId);
                if (i == 13) {
                    i = 58;
                } else if (i == 35) {
                    i = 59;
                }
            } else {
                i = -1;
            }
            jSONObject.put("aid", i);
            if (TTWebContext.LJ() != null) {
                deviceId = ((C21708319qo) TTWebContext.LJ()).LIZ().getDeviceId();
            } else {
                deviceId = null;
            }
            jSONObject.put("did", deviceId);
            jSONObject.put("device_platform", "android");
            c19838112cq.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            C19837912co c19837912co = new C19837912co();
            c19837912co.LIZ = new InterfaceC19838312cs() { // from class: X.12d4
                @Override // X.InterfaceC19838312cs
                public final void LIZIZ(C19838012cp c19838012cp) throws JSONException {
                    r5.onReceiveValue("request_fail");
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    C19839412d3.LIZ(EventType.SCC_CLOUD_SERVICE_ADBLOCK, c19838012cp, jCurrentTimeMillis2 - jCurrentTimeMillis, jCurrentTimeMillis2 - TTWebContext.getInstance().LJIIIZ);
                }

                @Override // X.InterfaceC19838312cs
                public final void LIZ(C19838012cp c19838012cp) throws JSONException {
                    r5.onReceiveValue(new String(c19838012cp.LIZIZ));
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    C19839412d3.LIZ(EventType.SCC_CLOUD_SERVICE_ADBLOCK, c19838012cp, jCurrentTimeMillis2 - jCurrentTimeMillis, jCurrentTimeMillis2 - TTWebContext.getInstance().LJIIIZ);
                }
            };
            C19838812cx.LIZ().LIZ(c19838112cq, c19837912co);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.cloudservice.TTSccAdblockRealTimeService", "startRequest", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void sendSccRequest(String str, long j, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("body");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.optString("url", "");
                str.contains("scan");
            }
            C19838112cq c19838112cq = new C19838112cq(str);
            c19838112cq.LIZJ = jSONObject.optString("method", "POST");
            c19838112cq.LJ = jSONObject.optInt("timeout", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            c19838112cq.LIZ = new HashMap();
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("header");
            if (jSONObjectOptJSONObject2 == null) {
                c19838112cq.LIZ.put("Content-Type", "application/json");
            } else {
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    c19838112cq.LIZ.put(next, jSONObjectOptJSONObject2.optString(next, ""));
                }
            }
            TTSccCloudService.LIZ("native", jSONObjectOptJSONObject);
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            }
            c19838112cq.LIZLLL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            C19837912co c19837912co = new C19837912co();
            c19837912co.LIZ = new C19839312d2(j);
            C19838812cx.LIZ().LIZIZ(c19838112cq, c19837912co, true);
        }
    }
}
