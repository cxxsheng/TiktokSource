package com.bytedance.frameworks.baselib.network.http;

import X.AbstractC1287930jVk;
import X.C0H39;
import X.C0VUO;
import X.C0VUP;
import X.C0VUQ;
import X.C0WBQ;
import X.C0WJB;
import X.C0WK6;
import X.C0WSR;
import X.C120C;
import X.C1281200jKt;
import X.C1288960jXP;
import X.C13Q3;
import X.C1A60;
import X.C1A61;
import X.C20148013lj;
import X.C2178041A5v;
import X.C2178061A5x;
import X.C2178201A6l;
import X.C802060VRp;
import X.C825670WKk;
import X.C997103oM;
import X.InterfaceC1270810j48;
import X.InterfaceC1280520jJn;
import X.InterfaceC1280560jJr;
import X.InterfaceC1288970jXQ;
import X.InterfaceC1288990jXS;
import X.InterfaceC1291950jcE;
import X.InterfaceC2177711A4o;
import X.InterfaceC2178071A5y;
import X.InterfaceC2178081A5z;
import X.InterfaceC803040VVj;
import android.app.Activity;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.aweme.network.Network;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.AppActivityResumeSuspendRecorder;
import com.bytedance.retrofit2.RetrofitLayerMetrics;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.ttnet.HttpClient;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.bytedance.ttnet.http.RequestContext;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class NetworkParams {
    public static InterfaceC2178071A5y sAddOecSecurityFactorProcessCallback;
    public static volatile C1A60 sAddResponseHeadersCallback;
    public static C0H39 sAddSecurityFactorProcessCallback;
    public static InterfaceC1288990jXS sAllErrorReportHook;
    public static ApiRequestInterceptor sApiInterceptor;
    public static ApiProcessHook sApiProcessHook;
    public static InterfaceC1280560jJr sAppCookieStore;
    public static CdnConnectionQualitySamplerHook sCdnConnectionQualitySamplerHook;
    public static CommandListener sCommandListener;
    public static InterfaceC2177711A4o sConnectionQualitySamplerHook;
    public static InterfaceC1280520jJn sCookieShareInterceptor;
    public static InterfaceC1270810j48 sCookieUpdateListener;
    public static MonitorProcessHook sMonitorProcessHook;
    public static InterfaceC1288970jXQ sMonitorProcessHookV2;
    public static OldMonitorProcessHook sOldMonitorProcessHook;
    public static volatile C0VUP sRetryForAccountRequestCallback;
    public static volatile InterfaceC2178081A5z sRetryRequestByRotationHostRetryListCallback;
    public static volatile C0WSR sRetryRequestCallback;
    public static InterfaceC1291950jcE sStreamProcessor;
    public static boolean sUseMonitorV2;
    public static volatile AtomicBoolean sCookieMgrInited = new AtomicBoolean(false);
    public static final Object COOKIE_LOCK = new Object();
    public static CountDownLatch sCookieInitedCountDown = new CountDownLatch(1);
    public static String sUserAgent = null;
    public static final Map<String, C0VUO> sRetryRequestByHeaderCallbackMap = new ConcurrentHashMap();
    public static AtomicBoolean sDisableRotationHostRetryByTnc = new AtomicBoolean(false);
    public static int sDestroyDeltaMillis = 100;
    public static boolean sPrivateProtocolEnabled = true;
    public static boolean sEnableMainThreadCheck = false;
    public static volatile int sUseDnsMapping = -1;

    public interface ApiProcessHook<T extends BaseHttpRequestInfo> {

        /* renamed from: com.bytedance.frameworks.baselib.network.http.NetworkParams$ApiProcessHook$-CC, reason: invalid class name */
        /* loaded from: classes36.dex */
        public final /* synthetic */ class CC<T extends BaseHttpRequestInfo> {
            public static Map $default$addCommonParamsByLevel(ApiProcessHook apiProcessHook, String str, boolean z, int i) {
                return null;
            }
        }

        String addCommonParams(String str, boolean z);

        Map<String, String> addCommonParamsByLevel(String str, boolean z, int i);

        String addRequestVertifyParams(String str, boolean z, Object... objArr);

        Map<String, String> getCommonParamsByLevel(int i);

        void handleApiError(String str, Throwable th, long j, T t2);

        void handleApiOk(String str, long j, T t2);

        void onTryInit();

        void putCommonParams(Map<String, String> map, boolean z);
    }

    public interface ApiRequestInterceptor<T extends BaseRequestContext> {
        String filterUrl(String str, T t2);

        boolean isOkHttp3Open();

        boolean isOkHttpOpen();

        void monitorApiHttp(String str, String str2, boolean z);

        List<InetAddress> resolveInetAddresses(String str);

        String tryDnsMapping(String str, String[] strArr);
    }

    /* loaded from: classes32.dex */
    public interface CdnConnectionQualitySamplerHook {
        boolean cdnShouldSampling(String str);
    }

    public interface CommandListener {
        String LIZ();

        void LIZIZ();
    }

    /* loaded from: classes21.dex */
    public interface MonitorProcessHook<T extends BaseHttpRequestInfo> {

        /* renamed from: com.bytedance.frameworks.baselib.network.http.NetworkParams$MonitorProcessHook$-CC, reason: invalid class name */
        public final /* synthetic */ class CC<T extends BaseHttpRequestInfo> {
            public static boolean $default$handleApiSample(MonitorProcessHook monitorProcessHook, String str, String str2) {
                return false;
            }
        }

        boolean handleApiSample(String str, String str2);

        void monitorApiError(long j, long j2, String str, String str2, T t2, Throwable th);

        void monitorApiOk(long j, long j2, String str, String str2, T t2);
    }

    public interface OldMonitorProcessHook {
        boolean getOldmonitorSwitch();
    }

    public static InterfaceC1280560jJr getAppCookieStore() {
        return null;
    }

    public static int getConnectTimeout() {
        return 15000;
    }

    public static int getIoTimeout() {
        return 15000;
    }

    public static void setAddOecSecurityFactorProcessCallback(InterfaceC2178071A5y interfaceC2178071A5y) {
    }

    public static void setAppCookieStore(InterfaceC1280560jJr interfaceC1280560jJr) {
    }

    public static void setCookieMgrInited(boolean z) {
        com_bytedance_frameworks_baselib_network_http_NetworkParams_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookieMgrInited(z);
    }

    public static void setDynamicTimeOutEnable(boolean z) {
    }

    public static void setNewCookieBlockPositionEnabled(boolean z) {
    }

    public static Map<String, String> tryAddOecSecurityFactor(String str, Map<String, List<String>> map) {
        return null;
    }

    public static ApiRequestInterceptor getApiRequestInterceptor() {
        return sApiInterceptor;
    }

    public static CdnConnectionQualitySamplerHook getCdnConnectionQualitySamplerHook() {
        return sCdnConnectionQualitySamplerHook;
    }

    public static CommandListener getCommandListener() {
        return sCommandListener;
    }

    public static InterfaceC2177711A4o getConnectionQualitySamplerHook() {
        return sConnectionQualitySamplerHook;
    }

    public static InterfaceC1280520jJn getCookieShareInterceptor() {
        return sCookieShareInterceptor;
    }

    public static InterfaceC1270810j48 getCookieUpdateListener() {
        return sCookieUpdateListener;
    }

    public static int getDestroyDeltaMillis() {
        return sDestroyDeltaMillis;
    }

    public static boolean getEnableMainThreadCheck() {
        return sEnableMainThreadCheck;
    }

    public static InterfaceC1291950jcE getStreamProcessor() {
        return sStreamProcessor;
    }

    public static String getUserAgent() {
        return sUserAgent;
    }

    public static boolean isPrivateProtocolEnabled() {
        return sPrivateProtocolEnabled;
    }

    public static boolean getUseDnsMapping() {
        if (sUseDnsMapping != 0) {
            return true;
        }
        return false;
    }

    public static CookieManager tryNecessaryInit() {
        return tryNecessaryInit("");
    }

    public static boolean isAllErrorReport() {
        InterfaceC1288990jXS interfaceC1288990jXS = sAllErrorReportHook;
        if (interfaceC1288990jXS == null) {
            return false;
        }
        interfaceC1288990jXS.getClass();
        return true;
    }

    public static void cookieInitedCountDown() {
        CountDownLatch countDownLatch = sCookieInitedCountDown;
        if (countDownLatch != null && countDownLatch.getCount() > 0) {
            sCookieInitedCountDown.countDown();
        }
    }

    public static CookieManager tryCookieManagerInit() {
        CookieManager cookieManager;
        synchronized (COOKIE_LOCK) {
            if (!sCookieMgrInited.get()) {
                try {
                    CountDownLatch countDownLatch = sCookieInitedCountDown;
                    if (countDownLatch != null) {
                        countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
                        if (sCookieInitedCountDown.getCount() == 1) {
                            sCookieInitedCountDown.countDown();
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.NetworkParams", "tryCookieManagerInit", "java/lang/Exception", ProfileManager.VERSION);
                }
                sCookieMgrInited.getAndSet(true);
            }
        }
        try {
            cookieManager = CookieManager.getInstance();
            try {
                if (!cookieManager.acceptCookie()) {
                    cookieManager.setAcceptCookie(true);
                    return cookieManager;
                }
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.NetworkParams", "tryCookieManagerInit", "java/lang/Throwable", ProfileManager.VERSION);
                return cookieManager;
            }
        } catch (Throwable th2) {
            th = th2;
            cookieManager = null;
        }
        return cookieManager;
    }

    public static void setAddSecurityFactorProcessCallback(C0H39 c0h39) {
        sAddSecurityFactorProcessCallback = c0h39;
    }

    public static void setAllErrorReportHook(InterfaceC1288990jXS interfaceC1288990jXS) {
        sAllErrorReportHook = interfaceC1288990jXS;
    }

    public static void setApiProcessHook(ApiProcessHook apiProcessHook) {
        sApiProcessHook = apiProcessHook;
    }

    public static void setApiRequestInterceptor(ApiRequestInterceptor apiRequestInterceptor) {
        sApiInterceptor = apiRequestInterceptor;
    }

    public static void setCdnConnectionQualitySamplerHook(CdnConnectionQualitySamplerHook cdnConnectionQualitySamplerHook) {
        sCdnConnectionQualitySamplerHook = cdnConnectionQualitySamplerHook;
    }

    public static void setCommandListener(CommandListener commandListener) {
        sCommandListener = commandListener;
    }

    public static void setConnectionQualitySamplerHook(InterfaceC2177711A4o interfaceC2177711A4o) {
        sConnectionQualitySamplerHook = interfaceC2177711A4o;
    }

    public static void setCookieShareInterceptor(InterfaceC1280520jJn interfaceC1280520jJn) {
        sCookieShareInterceptor = interfaceC1280520jJn;
    }

    public static void setCookieUpdateListener(InterfaceC1270810j48 interfaceC1270810j48) {
        sCookieUpdateListener = interfaceC1270810j48;
    }

    public static void setDestroyDeltaMillis(int i) {
        sDestroyDeltaMillis = i;
    }

    public static void setEnableMainThreadCheck(boolean z) {
        sEnableMainThreadCheck = z;
    }

    public static void setOldMonitorProcessHook(OldMonitorProcessHook oldMonitorProcessHook) {
        sOldMonitorProcessHook = oldMonitorProcessHook;
    }

    public static void setPrivateProtocolEnabled(boolean z) {
        sPrivateProtocolEnabled = z;
    }

    public static void setStreamProcessor(InterfaceC1291950jcE interfaceC1291950jcE) {
        sStreamProcessor = interfaceC1291950jcE;
    }

    public static void setUseDnsMapping(int i) {
        sUseDnsMapping = i;
    }

    public static void setUseMonitorV2ForDeprecatedApi(boolean z) {
        sUseMonitorV2 = z;
    }

    public static synchronized void setAddResponseHeadersCallback(C1A60 c1a60) {
    }

    public static void setDisableRotationHostRetryByTnc(boolean z) {
        sDisableRotationHostRetryByTnc.set(z);
    }

    public static void setMonitorProcessHook(MonitorProcessHook monitorProcessHook) {
        sMonitorProcessHook = monitorProcessHook;
        RetrofitMetrics.setRequestLogReporterBridge(C2178061A5x.LIZ);
    }

    public static void setMonitorProcessHookV2(InterfaceC1288970jXQ interfaceC1288970jXQ) {
        sMonitorProcessHookV2 = interfaceC1288970jXQ;
        RetrofitMetrics.setRequestLogReporterBridge(C2178061A5x.LIZ);
    }

    public static synchronized boolean setRetryRequestByRotationHostRetryListCallback(InterfaceC2178081A5z interfaceC2178081A5z) {
        return true;
    }

    public static void com_bytedance_frameworks_baselib_network_http_NetworkParams_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookieMgrInited(boolean z) {
        com_bytedance_frameworks_baselib_network_http_NetworkParams__setCookieMgrInited$___twin___(z);
        if (z) {
            C997103oM.LIZ.LJI("feed_network_init_cookie_duration", false);
        }
    }

    public static String filterUrl(String str) {
        return filterUrl(str, null, null);
    }

    public static boolean interceptCookie(Object obj) {
        if (obj != null && (obj instanceof BaseRequestContext) && ((BaseRequestContext) obj).bypassCookie) {
            return true;
        }
        return false;
    }

    public static synchronized void setRetryRequestCallback(C0WSR c0wsr) {
        sRetryRequestCallback = c0wsr;
    }

    public static CookieManager tryNecessaryInit(String str) {
        tryApiProcessHookInit(null);
        return tryCookieManagerInit();
    }

    public static void com_bytedance_frameworks_baselib_network_http_NetworkParams__setCookieMgrInited$___twin___(boolean z) {
        if (sCookieMgrInited.get() == z) {
            return;
        }
        sCookieMgrInited.getAndSet(z);
        cookieInitedCountDown();
        if (!z) {
            sCookieInitedCountDown = new CountDownLatch(1);
        }
    }

    public static synchronized boolean setRetryForAccountRequestCallback(C0VUP c0vup) {
        if (sRetryForAccountRequestCallback != null) {
            return false;
        }
        sRetryForAccountRequestCallback = c0vup;
        return true;
    }

    public static void tryApiProcessHookInit(RetrofitMetrics retrofitMetrics) {
        ApiProcessHook apiProcessHook = sApiProcessHook;
        if (apiProcessHook != null) {
            if (retrofitMetrics != null) {
                retrofitMetrics.onTryInitStart();
            }
            apiProcessHook.onTryInit();
            if (retrofitMetrics != null) {
                retrofitMetrics.onTryInitEnd();
            }
        }
    }

    public static synchronized boolean removeRetryRequestByHeaderCallback(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : sRetryRequestByHeaderCallbackMap.keySet()) {
            if (str2.equalsIgnoreCase(str)) {
                sRetryRequestByHeaderCallbackMap.remove(str2);
                return true;
            }
        }
        return false;
    }

    public static void setDefaultUserAgent(String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    char[] charArray = str.toCharArray();
                    int length = charArray.length;
                    boolean z = false;
                    for (int i = 0; i < length; i++) {
                        char c = charArray[i];
                        if (c < ' ' || c > '~') {
                            charArray[i] = '?';
                            z = true;
                        }
                    }
                    if (z) {
                        str = new String(charArray);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.NetworkParams", "setDefaultUserAgent", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        sUserAgent = str;
    }

    public static synchronized Map.Entry<String, C0VUO> getRetryRequestByHeaderCallbackEntry(Set<String> set) {
        for (Map.Entry<String, C0VUO> entry : sRetryRequestByHeaderCallbackMap.entrySet()) {
            for (String str : set) {
                if (!StringUtils.isEmpty(str) && str.equalsIgnoreCase(entry.getKey())) {
                    return entry;
                }
            }
        }
        return null;
    }

    public static C0VUQ onCallToResponseCallback(Map<String, List<String>> map) throws InterruptedException {
        C0VUQ c0vuq;
        List<String> list;
        Activity topActivity;
        List<String> list2;
        if (sRetryRequestCallback != null) {
            sRetryRequestCallback.getClass();
            final boolean[] zArr = {false};
            final HashMap map2 = new HashMap();
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            if (map.containsKey("bdturing-verify") && (list = map.get("bdturing-verify")) != null && list.size() >= 1) {
                String str = list.get(0);
                if (map.containsKey("bdturing-extra") && (list2 = map.get("bdturing-extra")) != null && list2.size() >= 1) {
                    map2.put("bdturing-extra", list2.get(0));
                }
                final C0WK6 c0wk6 = new C0WK6(str);
                C825670WKk c825670WKk = C0WBQ.LIZ;
                BdTuringConfig bdTuringConfig = c825670WKk.LIZ;
                if (bdTuringConfig != null) {
                    topActivity = bdTuringConfig.getTopActivity();
                } else {
                    topActivity = null;
                }
                c0wk6.LJIIIIZZ = 0;
                c825670WKk.LJII(topActivity, c0wk6, new C0WJB() { // from class: X.0OgG
                    @Override // X.C0WJB
                    public final void LIZ(int i, JSONObject jSONObject) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("===>onFail result:");
                        sb.append(i);
                        sb.append(":extras=");
                        sb.append(jSONObject);
                        StringBuilderCache.release(sb);
                        countDownLatch.countDown();
                    }

                    @Override // X.C0WJB
                    public final void onSuccess(int i, JSONObject jSONObject) {
                        zArr[0] = true;
                        if (jSONObject != null && !TextUtils.isEmpty(jSONObject.optString("X-Tt-Token"))) {
                            map2.put("X-Tt-Token", jSONObject.optString("X-Tt-Token"));
                        }
                        AbstractC825440WJn abstractC825440WJn = c0wk6;
                        Map map3 = map2;
                        if (abstractC825440WJn != null && !TextUtils.isEmpty(abstractC825440WJn.LJIIIZ)) {
                            try {
                                JSONObject jSONObject2 = new JSONObject(abstractC825440WJn.LJIIIZ);
                                Iterator<String> itKeys = jSONObject2.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    String strOptString = jSONObject2.optString(next, "");
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        map3.put(next, strOptString);
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.bdt.ttn.TTNetUtil", "fillReplayData", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        countDownLatch.countDown();
                    }
                });
                try {
                    countDownLatch.await();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.ttn.TTNetUtil$2", "onCallToRetryRequestByTuringHeader", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                c0vuq = new C0VUQ(zArr[0], map2);
                map.remove("bdturing-verify");
                return c0vuq;
            }
            c0vuq = new C0VUQ(zArr[0], map2);
            map.remove("bdturing-verify");
            return c0vuq;
        }
        return new C0VUQ();
    }

    public static String filterUrl(String str, RetrofitMetrics retrofitMetrics) {
        return filterUrl(str, null, retrofitMetrics);
    }

    public static void putCommonParams(Map<String, String> map, boolean z) {
        ApiProcessHook apiProcessHook = sApiProcessHook;
        if (apiProcessHook != null) {
            apiProcessHook.putCommonParams(map, z);
        }
    }

    public static Map<String, String> tryAddSecurityFactor(String str, Map<String, List<String>> map) {
        C0H39 c0h39 = sAddSecurityFactorProcessCallback;
        if (c0h39 != null) {
            return c0h39.onCallToAddSecurityFactor(str, map);
        }
        return null;
    }

    public static Map<String, String> getCommonParamsByLevel(int i, RetrofitMetrics retrofitMetrics) {
        if (sApiProcessHook != null) {
            if (retrofitMetrics != null) {
                retrofitMetrics.addCommonParamStart();
            }
            Map<String, String> commonParamsByLevel = sApiProcessHook.getCommonParamsByLevel(i);
            if (retrofitMetrics != null) {
                retrofitMetrics.addCommonParamEnd();
            }
            return commonParamsByLevel;
        }
        return null;
    }

    public static synchronized boolean addRetryRequestByHeaderCallback(String str, C0VUO c0vuo) {
        if (StringUtils.isEmpty(str) || c0vuo == null) {
            return false;
        }
        Iterator<String> it = sRetryRequestByHeaderCallbackMap.keySet().iterator();
        while (it.hasNext()) {
            if (it.next().equalsIgnoreCase(str)) {
                return false;
            }
        }
        sRetryRequestByHeaderCallbackMap.put(str, c0vuo);
        return true;
    }

    public static boolean checkIfReportLog(String str, BaseHttpRequestInfo baseHttpRequestInfo) {
        if (baseHttpRequestInfo != null && !baseHttpRequestInfo.bypassApiReport && !StringUtils.isEmpty(baseHttpRequestInfo.metrics.networklib.networkKernelRawRequestLog) && baseHttpRequestInfo.metrics.retrofit.getRequestDurationMs() >= 0) {
            return !StringUtils.isEmpty(str);
        }
        return false;
    }

    public static void handleApiOk(String str, BaseHttpRequestInfo baseHttpRequestInfo) {
        if (baseHttpRequestInfo != null && !baseHttpRequestInfo.bypassApiReport) {
            ApiProcessHook apiProcessHook = sApiProcessHook;
            OldMonitorProcessHook oldMonitorProcessHook = sOldMonitorProcessHook;
            RetrofitLayerMetrics.EventTimestamp eventTimestamp = baseHttpRequestInfo.metrics.retrofit.eventTs;
            long j = eventTimestamp.requestEndTime - eventTimestamp.ssHttpCallApiStartTime;
            if (!StringUtils.isEmpty(str) && j > 0 && apiProcessHook != null && oldMonitorProcessHook != null && oldMonitorProcessHook.getOldmonitorSwitch()) {
                apiProcessHook.handleApiOk(str, j, baseHttpRequestInfo);
            }
        }
    }

    public static void monitorApiOk(String str, BaseHttpRequestInfo baseHttpRequestInfo) {
        if (checkIfReportLog(str, baseHttpRequestInfo) && sMonitorProcessHook != null) {
            baseHttpRequestInfo.metrics.logReport();
            sMonitorProcessHook.monitorApiOk(baseHttpRequestInfo.metrics.retrofit.getRequestDurationMs(), baseHttpRequestInfo.metrics.retrofit.eventTs.ssHttpCallApiStartTime, str, baseHttpRequestInfo.traceCode, baseHttpRequestInfo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void monitorApiOkV2(java.lang.String r26, com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo r27) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.http.NetworkParams.monitorApiOkV2(java.lang.String, com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo):void");
    }

    public static String addCommonParams(String str, boolean z, RetrofitMetrics retrofitMetrics) {
        if (sApiProcessHook != null) {
            if (retrofitMetrics != null) {
                retrofitMetrics.addCommonParamStart();
            }
            str = sApiProcessHook.addCommonParams(str, z);
            if (retrofitMetrics != null) {
                retrofitMetrics.addCommonParamEnd();
            }
        }
        return str;
    }

    public static String filterUrl(String str, BaseRequestContext baseRequestContext, RetrofitMetrics retrofitMetrics) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        if (sApiInterceptor != null) {
            if (retrofitMetrics != null) {
                retrofitMetrics.filterUrlStart();
            }
            str = sApiInterceptor.filterUrl(str, baseRequestContext);
            if (retrofitMetrics != null) {
                retrofitMetrics.filterUrlEnd();
            }
        }
        return str;
    }

    public static void handleApiError(String str, Throwable th, BaseHttpRequestInfo baseHttpRequestInfo) {
        if (!StringUtils.isEmpty(str) && th != null && baseHttpRequestInfo != null && !baseHttpRequestInfo.bypassApiReport) {
            ApiProcessHook apiProcessHook = sApiProcessHook;
            OldMonitorProcessHook oldMonitorProcessHook = sOldMonitorProcessHook;
            if (apiProcessHook != null && oldMonitorProcessHook != null && oldMonitorProcessHook.getOldmonitorSwitch()) {
                apiProcessHook.handleApiError(str, th, baseHttpRequestInfo.requestEnd - baseHttpRequestInfo.requestStart, baseHttpRequestInfo);
            }
        }
    }

    public static void monitorApiError(String str, BaseHttpRequestInfo baseHttpRequestInfo, Throwable th) {
        if (checkIfReportLog(str, baseHttpRequestInfo) && sMonitorProcessHook != null && th != null) {
            baseHttpRequestInfo.metrics.logReport();
            sMonitorProcessHook.monitorApiError(baseHttpRequestInfo.metrics.retrofit.getRequestDurationMs(), baseHttpRequestInfo.metrics.retrofit.eventTs.ssHttpCallApiStartTime, str, baseHttpRequestInfo.traceCode, baseHttpRequestInfo, th);
        }
    }

    public static C0VUQ shouldRetryRequestFromTuringHeader(BaseHttpRequestInfo baseHttpRequestInfo, List<Header> list, Map<String, List<String>> map) throws InterruptedException {
        C0VUQ c0vuq = new C0VUQ();
        if (map != null && map.containsKey("bdturing-verify")) {
            if (list != null) {
                for (Header header : list) {
                    if (header != null && "x-tt-bypass-bdturing".equalsIgnoreCase(header.getName()) && ProfileManager.VERSION.equals(header.getValue())) {
                        return c0vuq;
                    }
                }
            }
            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            treeMap.putAll(map);
            baseHttpRequestInfo.metrics.bdTuringStart();
            C0VUQ c0vuqOnCallToResponseCallback = onCallToResponseCallback(treeMap);
            baseHttpRequestInfo.metrics.bdTuringEnd();
            if (!treeMap.containsKey("bdturing-verify")) {
                baseHttpRequestInfo.executeTuringCallback = true;
                baseHttpRequestInfo.retryByHeaderFilterKey = "bdturing-verify";
            }
            if (c0vuqOnCallToResponseCallback != null && c0vuqOnCallToResponseCallback.LIZ) {
                baseHttpRequestInfo.bdTuringRetry = true;
                HashMap map2 = new HashMap();
                map2.put("x-tt-bdturing-retry", ProfileManager.VERSION);
                Map<String, String> map3 = c0vuqOnCallToResponseCallback.LIZJ;
                if (map3 != null) {
                    map2.putAll(map3);
                }
                c0vuqOnCallToResponseCallback.LIZJ = map2;
            }
            return c0vuqOnCallToResponseCallback;
        }
        return c0vuq;
    }

    public static void monitorApiErrorV2(String str, BaseHttpRequestInfo baseHttpRequestInfo, Throwable th) {
        if (checkIfReportLog(str, baseHttpRequestInfo) && sMonitorProcessHookV2 != null && th != null) {
            baseHttpRequestInfo.metrics.logReport();
            JSONObject jSONObject = new JSONObject();
            try {
                baseHttpRequestInfo.metrics.toJson(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.NetworkParams", "monitorApiErrorV2", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            InterfaceC1288970jXQ interfaceC1288970jXQ = sMonitorProcessHookV2;
            long requestDurationMs = baseHttpRequestInfo.metrics.retrofit.getRequestDurationMs();
            long j = baseHttpRequestInfo.metrics.retrofit.eventTs.ssHttpCallApiStartTime;
            String str2 = baseHttpRequestInfo.traceCode;
            C1288960jXP c1288960jXP = (C1288960jXP) interfaceC1288970jXQ;
            c1288960jXP.getClass();
            HttpRequestInfo httpRequestInfo = (HttpRequestInfo) baseHttpRequestInfo;
            c1288960jXP.LIZ.getClass();
            try {
                String[] strArr = new String[1];
                if (!AbstractC1287930jVk.LJFF("api_error", str, jSONObject, httpRequestInfo)) {
                    if (TextUtils.isEmpty(strArr[0])) {
                        strArr[0] = httpRequestInfo.remoteIp;
                        T t2 = httpRequestInfo.reqContext;
                        if (t2 != 0) {
                            if (((RequestContext) t2).cdn_request_num > 0) {
                                jSONObject.put("index", ((RequestContext) t2).cdn_request_num);
                            }
                            T t3 = httpRequestInfo.reqContext;
                            if (((RequestContext) t3).https_to_http > 0) {
                                jSONObject.put("httpIndex", ((RequestContext) t3).https_to_http);
                            }
                        }
                    }
                    AbstractC1287930jVk.LJI(th, jSONObject);
                    C1A61.LJIILIIL(jSONObject);
                    C13Q3.LJIJJ = httpRequestInfo.totalTime;
                    C1A61.LJIIIZ(httpRequestInfo, jSONObject);
                    jSONObject.put("errorDesc", th.toString());
                    C2178041A5v c2178041A5v = C120C.LIZ;
                    jSONObject.put("networkQuality", c2178041A5v.LIZIZ().toString());
                    jSONObject.put("downloadSpeed", (int) c2178041A5v.LIZJ());
                    jSONObject.put("cronet_plugin_install", Network.LIZ().LJII.LIZ());
                    jSONObject.put("cronet_plugin_version", Network.LIZ().LJIIIIZZ.LIZ());
                    if (!HttpClient.isCronetClientEnable()) {
                        jSONObject.put("netClientType", "TTOkhttp3Client");
                    } else {
                        jSONObject.put("netClientType", "CronetClient");
                    }
                    if (str.contains("/aweme/v2/feed") && str.contains("rid")) {
                        jSONObject.put("is_feed_compound", ProfileManager.VERSION);
                    }
                    if (httpRequestInfo instanceof C20148013lj) {
                        if (!TextUtils.isEmpty(null)) {
                            jSONObject.put("errorCode", (Object) null);
                        }
                        if (!TextUtils.isEmpty(null)) {
                            jSONObject.put("logid", (Object) null);
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    int i = C1281200jKt.LIZJ;
                    if (i == 0) {
                        arrayList.add("11817301");
                    } else if (i == 1) {
                        arrayList.add("11817302");
                    }
                    jSONObject.put("libra_vid", arrayList);
                    int iLIZIZ = C2178201A6l.LIZIZ(th, strArr);
                    int iLIZJ = C2178201A6l.LIZJ(th);
                    jSONObject.put("substatus", iLIZJ);
                    C1A61.LJII(th, iLIZJ, httpRequestInfo.metrics, jSONObject);
                    TerminalMonitor.monitorApiError(requestDurationMs, j, str, strArr[0], str2, iLIZIZ, jSONObject);
                    TerminalMonitor.monitorSLA(requestDurationMs, j, str, strArr[0], str2, iLIZIZ, jSONObject);
                    C1A61.LJIIJJI(requestDurationMs, str, str2, httpRequestInfo, iLIZIZ, jSONObject);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.n.mon.cro5", "monitorApiErrorV2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static Map<String, String> addCommonParamsByLevel(String str, boolean z, int i, RetrofitMetrics retrofitMetrics) {
        if (sApiProcessHook != null) {
            if (retrofitMetrics != null) {
                retrofitMetrics.addCommonParamStart();
            }
            Map<String, String> mapAddCommonParamsByLevel = sApiProcessHook.addCommonParamsByLevel(str, z, i);
            if (retrofitMetrics != null) {
                retrofitMetrics.addCommonParamEnd();
            }
            return mapAddCommonParamsByLevel;
        }
        return null;
    }

    public static String tryAddRequestVertifyParams(String str, boolean z, RetrofitMetrics retrofitMetrics, Object... objArr) {
        if (sApiProcessHook != null) {
            if (retrofitMetrics != null) {
                retrofitMetrics.requestVerifyStart();
            }
            String strAddRequestVertifyParams = sApiProcessHook.addRequestVertifyParams(str, z, objArr);
            if (retrofitMetrics != null) {
                retrofitMetrics.requestVerifyEnd();
            }
            return strAddRequestVertifyParams;
        }
        return null;
    }

    public static void monitorApiHttp(String str, String str2, boolean z, RetrofitMetrics retrofitMetrics) {
        if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2) && sApiInterceptor != null) {
            if (retrofitMetrics != null) {
                if (!z) {
                    retrofitMetrics.monitorApiHttpBeforeFilterStart();
                } else {
                    retrofitMetrics.monitorApiHttpAfterFilterStart();
                }
            }
            sApiInterceptor.monitorApiHttp(str, str2, z);
            if (retrofitMetrics != null) {
                if (!z) {
                    retrofitMetrics.monitorApiHttpBeforeFilterEnd();
                } else {
                    retrofitMetrics.monitorApiHttpAfterFilterEnd();
                }
            }
        }
    }

    public static C0VUQ shouldRetryRequestByHeader(Request request, BaseHttpRequestInfo baseHttpRequestInfo, List<Header> list, Map<String, List<String>> map) {
        C0VUQ c0vuqLIZ;
        C0VUQ c0vuq = new C0VUQ();
        if (map != null && !map.isEmpty() && !sRetryRequestByHeaderCallbackMap.isEmpty()) {
            for (String str : map.keySet()) {
                if (!StringUtils.isEmpty(str) && str.toLowerCase().contains("verify")) {
                    Map.Entry<String, C0VUO> retryRequestByHeaderCallbackEntry = getRetryRequestByHeaderCallbackEntry(map.keySet());
                    if (retryRequestByHeaderCallbackEntry == null) {
                        return c0vuq;
                    }
                    if (list != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("x-tt-bypass-retry-by-");
                        sb.append(retryRequestByHeaderCallbackEntry.getKey());
                        String strRelease = StringBuilderCache.release(sb);
                        for (Header header : list) {
                            if (header != null && strRelease.equalsIgnoreCase(header.getName()) && ProfileManager.VERSION.equals(header.getValue())) {
                                return c0vuq;
                            }
                        }
                    }
                    C0VUO value = retryRequestByHeaderCallbackEntry.getValue();
                    if (value == null) {
                        return c0vuq;
                    }
                    baseHttpRequestInfo.metrics.bdTuringStart();
                    if (value instanceof InterfaceC803040VVj) {
                        request.getUrl();
                        c0vuqLIZ = ((InterfaceC803040VVj) value).LIZIZ();
                    } else {
                        c0vuqLIZ = value.LIZ(map);
                    }
                    baseHttpRequestInfo.metrics.bdTuringEnd();
                    baseHttpRequestInfo.retryByHeaderFilterKey = retryRequestByHeaderCallbackEntry.getKey();
                    if (c0vuqLIZ != null && c0vuqLIZ.LIZ) {
                        baseHttpRequestInfo.bdTuringRetry = true;
                        Map<String, String> map2 = c0vuqLIZ.LIZJ;
                        if (map2 == null) {
                            map2 = new HashMap<>();
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("x-tt-retry-by-");
                        sb2.append(retryRequestByHeaderCallbackEntry.getKey());
                        map2.put(StringBuilderCache.release(sb2), ProfileManager.VERSION);
                        c0vuqLIZ.LIZJ = map2;
                    }
                    return c0vuqLIZ;
                }
            }
            return c0vuq;
        }
        return c0vuq;
    }

    public static void monitorApiSample(long j, long j2, String str, String str2, BaseHttpRequestInfo baseHttpRequestInfo) {
        if (baseHttpRequestInfo == null) {
            return;
        }
        RetrofitLayerMetrics.EventTimestamp eventTimestamp = baseHttpRequestInfo.metrics.retrofit.eventTs;
        eventTimestamp.ssHttpCallApiStartTime = j2;
        baseHttpRequestInfo.requestStart = j2;
        long j3 = j2 + j;
        eventTimestamp.requestEndTime = j3;
        baseHttpRequestInfo.requestEnd = j3;
        if (eventTimestamp.requestEnd == -1) {
            eventTimestamp.requestEnd = System.nanoTime();
        }
        baseHttpRequestInfo.metrics.setRequestEndAppResumeState(AppActivityResumeSuspendRecorder.GetAppActivityResumeState());
        baseHttpRequestInfo.traceCode = str2;
        baseHttpRequestInfo.useDeprecatedApi = true;
        if (baseHttpRequestInfo.reported) {
            return;
        }
        baseHttpRequestInfo.reported = true;
        if (sUseMonitorV2) {
            monitorApiOkV2(str, baseHttpRequestInfo);
        } else {
            monitorApiOk(str, baseHttpRequestInfo);
        }
    }

    public static C0VUQ shouldRetryForAccountRequest(String str, BaseHttpRequestInfo baseHttpRequestInfo, boolean z, List<Header> list, Map<String, List<String>> map) {
        C0VUQ c0vuqLIZ = null;
        if (sRetryForAccountRequestCallback == null) {
            return null;
        }
        if (list != null) {
            for (Header header : list) {
                if (header != null && "x-tt-bypass-retry-for-account".equalsIgnoreCase(header.getName()) && ProfileManager.VERSION.equals(header.getValue())) {
                    return null;
                }
            }
        }
        baseHttpRequestInfo.metrics.accountRetryStart();
        try {
            c0vuqLIZ = ((C802060VRp) sRetryForAccountRequestCallback).LIZ(str, list, map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.NetworkParams", "shouldRetryForAccountRequest", "java/lang/Throwable", ProfileManager.VERSION);
        }
        baseHttpRequestInfo.metrics.accountRetryEnd();
        if (!z && c0vuqLIZ != null && c0vuqLIZ.LIZ) {
            HashMap map2 = new HashMap();
            map2.put("x-tt-retry-for-account", ProfileManager.VERSION);
            Map<String, String> map3 = c0vuqLIZ.LIZJ;
            if (map3 != null) {
                map2.putAll(map3);
            }
            c0vuqLIZ.LIZJ = map2;
            baseHttpRequestInfo.accountRetry = true;
        }
        return c0vuqLIZ;
    }

    public static C0VUQ shouldRetryRequestByRotationHost(Request request, BaseHttpRequestInfo baseHttpRequestInfo, int i, List<Header> list, Map<String, List<String>> map, boolean z) {
        C0VUQ c0vuq = new C0VUQ();
        if (!z && !baseHttpRequestInfo.bdTuringRetry && !baseHttpRequestInfo.accountRetry) {
            sDisableRotationHostRetryByTnc.get();
        }
        return c0vuq;
    }

    public static void monitorApiError(long j, long j2, String str, String str2, BaseHttpRequestInfo baseHttpRequestInfo, Throwable th) {
        if (baseHttpRequestInfo == null) {
            return;
        }
        RetrofitLayerMetrics.EventTimestamp eventTimestamp = baseHttpRequestInfo.metrics.retrofit.eventTs;
        eventTimestamp.ssHttpCallApiStartTime = j2;
        baseHttpRequestInfo.requestStart = j2;
        long j3 = j2 + j;
        eventTimestamp.requestEndTime = j3;
        baseHttpRequestInfo.requestEnd = j3;
        if (eventTimestamp.requestEnd == -1) {
            eventTimestamp.requestEnd = System.nanoTime();
        }
        baseHttpRequestInfo.metrics.setRequestEndAppResumeState(AppActivityResumeSuspendRecorder.GetAppActivityResumeState());
        baseHttpRequestInfo.traceCode = str2;
        baseHttpRequestInfo.useDeprecatedApi = true;
        if (baseHttpRequestInfo.reported) {
            return;
        }
        baseHttpRequestInfo.reported = true;
        if (sUseMonitorV2) {
            monitorApiErrorV2(str, baseHttpRequestInfo, th);
        } else {
            monitorApiError(str, baseHttpRequestInfo, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0VUQ shouldRetryRequestOnceTime(com.bytedance.retrofit2.client.Request r10, int r11, com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo r12, java.util.List<com.bytedance.retrofit2.client.Header> r13, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r14, boolean r15, boolean r16) throws java.lang.InterruptedException {
        /*
            X.0VUQ r2 = new X.0VUQ
            r2.<init>()
            r0 = 0
            r5 = r12
            r5.rotationHostRetry = r0
            android.os.Looper r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            android.os.Looper r0 = android.os.Looper.myLooper()
            if (r1 != r0) goto L14
            return r2
        L14:
            r0 = 200(0xc8, float:2.8E-43)
            r9 = r16
            r8 = r14
            r7 = r13
            r6 = r11
            r4 = r10
            if (r6 != r0) goto L77
            if (r15 == 0) goto L77
            X.0VUQ r3 = shouldRetryRequestFromTuringHeader(r5, r7, r8)
            boolean r0 = r5.executeTuringCallback
            if (r0 != 0) goto L2c
            X.0VUQ r3 = shouldRetryRequestByHeader(r4, r5, r7, r8)
        L2c:
            if (r3 == 0) goto L68
            boolean r0 = r3.LIZ
            if (r0 == 0) goto L68
            r1 = 1
        L33:
            java.lang.String r0 = r4.getUrl()
            X.0VUQ r2 = shouldRetryForAccountRequest(r0, r5, r1, r7, r8)
            if (r1 != 0) goto L4b
            if (r2 == 0) goto L65
            if (r3 == 0) goto L45
            boolean r0 = r3.LIZIZ
            r2.LIZIZ = r0
        L45:
            r3 = r2
        L46:
            boolean r0 = r3.LIZ
            if (r0 == 0) goto L6a
            return r3
        L4b:
            if (r2 == 0) goto L65
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.LIZJ
            if (r0 == 0) goto L65
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Map<java.lang.String, java.lang.String> r0 = r3.LIZJ
            if (r0 == 0) goto L5d
            r1.putAll(r0)
        L5d:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.LIZJ
            r1.putAll(r0)
            r3.LIZJ = r1
            goto L46
        L65:
            if (r3 == 0) goto L6a
            goto L46
        L68:
            r1 = 0
            goto L33
        L6a:
            X.0VUQ r1 = shouldRetryRequestByRotationHost(r4, r5, r6, r7, r8, r9)
            if (r3 == 0) goto L76
            if (r1 == 0) goto L76
            boolean r0 = r3.LIZIZ
            r1.LIZIZ = r0
        L76:
            return r1
        L77:
            X.0VUQ r0 = shouldRetryRequestByRotationHost(r4, r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.http.NetworkParams.shouldRetryRequestOnceTime(com.bytedance.retrofit2.client.Request, int, com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo, java.util.List, java.util.Map, boolean, boolean):X.0VUQ");
    }
}
