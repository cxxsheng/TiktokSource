package com.bytedance.ttnet;

import X.AbstractC2177941A5l;
import X.AbstractC2177981A5p;
import X.AbstractC443550HKs;
import X.C0HHI;
import X.C1280630jJy;
import X.C1280820jKH;
import X.C1292940jdp;
import X.C13B7;
import X.C1894690zIO;
import X.C1894700zIP;
import X.C1894720zIR;
import X.C1A4V;
import X.C1A5E;
import X.C1A5J;
import X.C1A5M;
import X.C1A5N;
import X.C1A5S;
import X.C20214613wT;
import X.C2177581A4b;
import X.C437100GyH;
import X.C442610HHc;
import X.C443340HJx;
import X.C666102c4;
import X.C909570ZfU;
import X.C997103oM;
import X.InterfaceC1280540jJp;
import X.InterfaceC1288970jXQ;
import X.InterfaceC20214913wW;
import X.InterfaceC2177861A5d;
import X.InterfaceC2377921Hw3;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.common.utility.reflect.ReflectException;
import com.bytedance.frameworks.baselib.network.TTNetInitMetrics;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider;
import com.bytedance.frameworks.baselib.network.http.cronet.TTNetThreadConfig;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.TTDispatchResult;
import com.bytedance.frameworks.baselib.network.http.impl.SSCookieHandler;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client;
import com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.AppActivityResumeSuspendRecorder;
import com.bytedance.retrofit2.AppLaunchTimeStampProvider;
import com.bytedance.retrofit2.RetrofitLogger;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsHttpCall;
import com.bytedance.retrofit2.intercept.RealInterceptorChain;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.clientkey.ClientKeyManager;
import com.bytedance.ttnet.config.AppConfig;
import com.bytedance.ttnet.config.TTHttpCallThrottleControl;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.bytedance.ttnet.priority.TTHttpCallPriorityControl;
import com.bytedance.ttnet.tnc.TNCManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.net.CookieHandler;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UnknownFormatConversionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class TTNetInit {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String DOMAIN_NETLOG_KEY = "netlog";
    public static volatile ENV env;
    public static volatile String sClientIPString;
    public static long sCookieManagerInitStartTime;
    public static ICronetAppProvider sCronetProvider;
    public static Map<String, String> sGetDomainRegionMap;
    public static ITTNetDepend sITTNetDepend;
    public static volatile boolean sNotifiedColdStartFinsish;
    public static volatile List<String> sPublicIPv4List;
    public static volatile List<String> sPublicIPv6List;
    public static JSONObject sSlaSamplingSettingObject;
    public static InterfaceC2177861A5d sSystemApiSandbox;
    public static C1A5J sTTNetThreadConfigInfoManager;
    public static final String TAG = "TTNetInit";
    public static volatile int sDelayTime = 10;
    public static volatile CountDownLatch sLatchInitCompleted = new CountDownLatch(1);
    public static volatile boolean sApiHttpInterceptEnabled = false;
    public static volatile boolean sCookieLogReportEnabled = false;
    public static volatile boolean sListenAppStateIndependently = false;
    public static volatile boolean sStateDelayNewStrategyEnabled = false;
    public static volatile boolean sMainThreadInitCookieEnabled = true;
    public static volatile long sMaxHttpDiskCacheSize = 67108864;
    public static volatile int sAppSecurityLevel = 0;
    public static C0HHI sLifeCycleMonitor = new C0HHI();

    /* loaded from: classes13.dex */
    public enum ENV {
        DEBUG,
        RELEASE
    }

    /* renamed from: com_bytedance_ttnet_TTNetInit_-392281548_java_net_InetAddress_getAddress, reason: not valid java name */
    public static byte[] m637x52121750(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(100029, inetAddress)) {
            return inetAddress.getAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100029, inetAddress, objArr)) {
            return inetAddress.getAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[B");
        extraInfo.setHashTokenValue(-392281548);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, "byte[]", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (byte[]) resultPreInvoke.getReturnValue();
        }
        byte[] address = inetAddress.getAddress();
        heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, address, extraInfo, true);
        return address;
    }

    public static void doCommand(Context context, String str) {
    }

    public static InterfaceC2177861A5d getSystemApiSandbox() {
        return null;
    }

    public static void setALogFuncAddr(long j) {
    }

    public static void setEnableURLDispatcher(boolean z) {
    }

    public static void setFirstRequestWaitTime(long j) {
    }

    public static void setHttpDnsForTesting(boolean z, boolean z2, boolean z3) {
    }

    public static void setSystemApiSandbox(InterfaceC2177861A5d interfaceC2177861A5d) {
    }

    public static void tryInitCookieManager(Context context, boolean z, boolean z2) throws JSONException {
        com_bytedance_ttnet_TTNetInit_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_tryInitCookieManager(context, z, z2);
    }

    public static boolean urlDispatchEnabled() {
        return true;
    }

    public static void OnAppActivitySuspend() {
        AppActivityResumeSuspendRecorder.OnAppActivitySuspend();
    }

    public static void OnAppActiviyResume() {
        AppActivityResumeSuspendRecorder.OnAppActiviyResume();
    }

    public static boolean apiHttpInterceptEnabled() {
        return sApiHttpInterceptEnabled;
    }

    public static boolean cookieLogReportEnabled() {
        return sCookieLogReportEnabled;
    }

    public static int getAppSecurityLevel() {
        return sAppSecurityLevel;
    }

    public static String getClientIpString() {
        return sClientIPString;
    }

    public static ICronetAppProvider getCronetProvider() {
        return sCronetProvider;
    }

    public static ENV getEnv() {
        return env;
    }

    public static boolean getListenAppStateIndependently() {
        return sListenAppStateIndependently;
    }

    public static long getMaxHttpDiskCacheSize() {
        return sMaxHttpDiskCacheSize;
    }

    public static List<String> getPublicIPv4List() {
        return sPublicIPv4List;
    }

    public static List<String> getPublicIPv6List() {
        return sPublicIPv6List;
    }

    public static JSONObject getSlaSamplingSetting() {
        return sSlaSamplingSettingObject;
    }

    public static boolean getStateDelayNewStrategyEnabled() {
        return sStateDelayNewStrategyEnabled;
    }

    public static long getALogFuncAddr() {
        return TTALog.getALogFuncAddr();
    }

    public static void useCustomizedCookieStoreName() {
        C1280630jJy.LIZLLL = "ttnetCookieStore";
    }

    public static ITTNetDepend getTTNetDepend() {
        ITTNetDepend iTTNetDepend = sITTNetDepend;
        if (iTTNetDepend != null) {
            return iTTNetDepend;
        }
        throw new IllegalArgumentException("sITTNetDepend is null");
    }

    public static InterfaceC2377921Hw3 getThreadConfigCallbackImpl() {
        C1A5J c1a5j = sTTNetThreadConfigInfoManager;
        if (c1a5j == null) {
            return null;
        }
        return c1a5j.LIZ;
    }

    public static List<TTNetThreadConfig> getThreadConfigInfoList() {
        C1A5J c1a5j = sTTNetThreadConfigInfoManager;
        if (c1a5j == null) {
            return null;
        }
        return c1a5j.LIZIZ;
    }

    public static Map<String, C13B7> getGroupRttEstimates() {
        C1A5E.LIZIZ(getTTNetDepend().getContext()).getClass();
        C1A5E.LIZ();
        return C1A5E.LIZJ.getGroupRttEstimates();
    }

    public static void getInitCompletedLatch() throws InterruptedException {
        try {
            sLatchInitCompleted.await(5L, TimeUnit.SECONDS);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.TTNetInit", "getInitCompletedLatch", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static C13B7 getNetworkQuality() {
        C1A5E.LIZIZ(getTTNetDepend().getContext()).getClass();
        C1A5E.LIZ();
        return C1A5E.LIZJ.getNetworkQuality();
    }

    public static void notifyColdStartFinish() {
        if (sITTNetDepend != null && !sNotifiedColdStartFinsish) {
            sNotifiedColdStartFinsish = true;
            sITTNetDepend.onColdStartFinish();
        }
    }

    public static void setCookieInitCompleted() {
        try {
            if (getCronetHttpClient(TTNetInitMetrics.CronetInitMode.COOKIE_INIT_COMPLETE_API) != null) {
                C1A5E.LIZ();
                C1A5E.LIZJ.setCookieInitCompleted();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.TTNetInit", "setCookieInitCompleted", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    static {
        TTALog.init();
        env = ENV.RELEASE;
        sNotifiedColdStartFinsish = false;
        sClientIPString = "";
        sCookieManagerInitStartTime = 0L;
    }

    public static void countDownInitCompletedLatch() {
        try {
            if (sLatchInitCompleted.getCount() > 0) {
                sLatchInitCompleted.countDown();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.TTNetInit", "countDownInitCompletedLatch", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void forceInitCronetKernel() {
        if (TTNetInitMetrics.LJ().LIZ == TTNetInitMetrics.CronetInitMode.NONE) {
            TTNetInitMetrics.LJ().LIZ = TTNetInitMetrics.CronetInitMode.FORCE_INIT;
        }
        C1A5E.LIZIZ(getTTNetDepend().getContext()).LIZLLL(false, AppConfig.getInstance(getTTNetDepend().getContext()).LIZIZ(), true, sCronetProvider);
    }

    public static int getEffectiveConnectionType() {
        try {
            C1A5E.LIZIZ(getTTNetDepend().getContext()).getClass();
            C1A5E.LIZ();
            return C1A5E.LIZJ.getEffectiveConnectionType();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.TTNetInit", "getEffectiveConnectionType", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return 0;
        }
    }

    public static void preInitCronetKernel() throws JSONException {
        int i = -1;
        try {
            if (getCronetHttpClient(TTNetInitMetrics.CronetInitMode.PRE_INIT) == null) {
                i = SsOkHttp3Client.LIZIZ;
                feedBackCronetInitFailedLog(i, "");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.TTNetInit", "preInitCronetKernel", "java/lang/Throwable", ProfileManager.VERSION);
            if (th instanceof IllegalArgumentException) {
                i = 3;
            }
            String strLIZIZ = C1280820jKH.LIZIZ(th);
            if (strLIZIZ.length() > 1024) {
                strLIZIZ = strLIZIZ.substring(0, 1024);
            }
            feedBackCronetInitFailedLog(i, strLIZIZ);
            TNCManager.getInstance().LJII();
            throw th;
        }
    }

    public static void enableApiHttpIntercept(boolean z) {
        sApiHttpInterceptEnabled = z;
    }

    public static void enableCookieLogReport(boolean z) {
        sCookieLogReportEnabled = z;
    }

    public static void enableProceedWithoutHook(boolean z) {
        RealInterceptorChain.setProceedWithoutHookEnabled(z);
    }

    public static void enableSsCallUseOkioReadForNoneStream(boolean z) {
        AbstractC2177981A5p.f = z;
    }

    public static void enableSsCallUseZeroCopyReadForNoneStream(boolean z) {
        AbstractC2177941A5l.j = z;
    }

    public static void setAppSecurityLevel(int i) {
        sAppSecurityLevel = i;
    }

    public static void setBypassOfflineCheck(boolean z) {
        C1A5E.LJ = z;
    }

    public static void setDelayTime(int i) {
        sDelayTime = i;
    }

    public static void setEnv(ENV env2) {
        env = env2;
    }

    public static void setListenAppStateIndependently(boolean z) {
        sListenAppStateIndependently = z;
    }

    public static void setMainThreadInitCookieEnabled(boolean z) {
        sMainThreadInitCookieEnabled = z;
    }

    public static void setMonitorProcessHookV2(InterfaceC1288970jXQ<HttpRequestInfo> interfaceC1288970jXQ) {
        NetworkParams.setMonitorProcessHookV2(interfaceC1288970jXQ);
    }

    public static void setStateDelayNewStrategyEnabled(boolean z) {
        sStateDelayNewStrategyEnabled = z;
    }

    public static void setTTNetThreadConfigInfoManager(C1A5J c1a5j) {
        sTTNetThreadConfigInfoManager = c1a5j;
    }

    public static void trySetDefaultUserAgent(String str) {
        NetworkParams.setDefaultUserAgent(str);
    }

    public static void onClientIPChanged(String str) {
        if (str != null) {
            sClientIPString = str;
        }
    }

    public static void preconnectUrl(String str) throws Exception {
        preconnectUrl(str, null);
    }

    public static void setProcessFlag(int i) {
        ProcessUtils.LIZ.set(i);
    }

    public static void trigerGetDomain(Context context) {
        triggerGetDomain(context, false);
    }

    public static TTDispatchResult ttUrlDispatch(String str) {
        return ttUrlDispatchInternal(str, -1, true);
    }

    public static void setGetDomainRegionMap(Map<String, String> map) {
        if (map != null) {
            sGetDomainRegionMap = map;
            return;
        }
        throw new IllegalArgumentException("getDomainRegionMap is null");
    }

    public static void setMaxHttpDiskCacheSize(long j) {
        if (j > 0) {
            sMaxHttpDiskCacheSize = j;
        }
    }

    public static void clearClientOpaqueData(Context context) {
        C1A5E.LIZIZ(context).getClass();
        if (C1A5E.LIZJ != null && ProcessUtils.LIZJ(C1A5E.LIZIZ)) {
            C1A5E.LIZJ.clearClientOpaqueData();
        }
    }

    public static C909570ZfU getPacketLossRateMetrics(int i) {
        C1A5E.LIZIZ(getTTNetDepend().getContext()).getClass();
        C1A5E.LIZ();
        return C1A5E.LIZJ.getPacketLossRateMetrics(i);
    }

    public static void setHostResolverRulesForTesting(String str) {
        if (getCronetHttpClient(TTNetInitMetrics.CronetInitMode.DEPRECATED_API) != null) {
            C1A5E.LIZ();
            C1A5E.LIZJ.setHostResolverRules(str);
        }
    }

    public static C1A5E getCronetHttpClient(TTNetInitMetrics.CronetInitMode cronetInitMode) {
        if (TTNetInitMetrics.LJ().LIZ == TTNetInitMetrics.CronetInitMode.NONE) {
            TTNetInitMetrics.LJ().LIZ = cronetInitMode;
        }
        if (!HttpClient.isCronetClientEnable()) {
            return null;
        }
        C1A5E c1a5eLIZIZ = C1A5E.LIZIZ(getTTNetDepend().getContext());
        c1a5eLIZIZ.LIZLLL(true, AppConfig.getInstance(getTTNetDepend().getContext()).LIZIZ(), false, sCronetProvider);
        sSlaSamplingSettingObject = null;
        return c1a5eLIZIZ;
    }

    public static String getGetDomainConfigByRegion(String str) {
        Map<String, String> map = sGetDomainRegionMap;
        if (map != null && !map.isEmpty() && sCronetProvider != null && !TextUtils.isEmpty(str)) {
            return sGetDomainRegionMap.get(str.toLowerCase());
        }
        return null;
    }

    public static void getMappingRequestState(String str) {
        try {
            C1A5E.LIZIZ(getTTNetDepend().getContext()).getClass();
            C1A5E.LIZ();
            C1A5E.LIZJ.getMappingRequestState(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.TTNetInit", "getMappingRequestState", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void clearTNCFileBeforeStart(Context context) {
        if (context != null) {
            try {
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "server.json");
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "tt_net_config.config");
                if (file2.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ttn.TTNetInit", "clearTNCFileBeforeStart", "java/lang/Throwable", ProfileManager.VERSION);
            }
            clearSharedPreferencesFile(context, "ss_app_config");
            clearSharedPreferencesFile(context, "ttnet_tnc_config");
            clearSharedPreferencesFile(context, "ttnet_store_region");
            return;
        }
        throw new IllegalArgumentException("context is null");
    }

    public static List<InetAddress> dnsLookup(String str) throws UnknownHostException {
        List<String> list;
        if (TTNetInitMetrics.LJFF()) {
            C437100GyH c437100GyHTTDnsResolve = TTDnsResolve(str, 0);
            if (c437100GyHTTDnsResolve.LIZ == 0 && (list = c437100GyHTTDnsResolve.LIZIZ) != null && !list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = c437100GyHTTDnsResolve.LIZIZ.iterator();
                while (it.hasNext()) {
                    byte[] bArrM637x52121750 = m637x52121750(InetAddress.getByName(it.next()));
                    if (bArrM637x52121750 != null) {
                        arrayList.add(InetAddress.getByAddress(str, bArrM637x52121750));
                    }
                }
                if (!arrayList.isEmpty()) {
                    return arrayList;
                }
                throw new UnknownHostException(str);
            }
            throw new UnknownHostException(str);
        }
        throw new IllegalStateException("Cronet engine has not been initialized and completed.");
    }

    /* JADX WARN: Type inference failed for: r15v1, types: [X.1A5T] */
    public static void setCookieHandler(final Context context) throws JSONException {
        CookieManager cookieManager;
        try {
            CookieHandler cookieHandler = CookieHandler.getDefault();
            if (cookieHandler != null && (cookieHandler instanceof SSCookieHandler)) {
                NetworkParams.setCookieMgrInited(true);
                setCookieInitCompleted();
                return;
            }
            if (sCookieManagerInitStartTime <= 0) {
                NetworkParams.setCookieMgrInited(true);
                setCookieInitCompleted();
                return;
            }
            if (TTNetInitMetrics.LJ().LJIIIIZZ == 0) {
                TTNetInitMetrics.LJ().LJIIIIZZ = System.nanoTime();
            }
            try {
                cookieManager = CookieManager.getInstance();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ttn.TTNetInit", "setCookieHandler", "java/lang/Throwable", ProfileManager.VERSION);
                sDelayTime = 0;
                CookieInitFailedReport(context, th.getMessage());
                cookieManager = null;
            }
            CookieHandler.setDefault(new SSCookieHandler(context, sDelayTime, cookieManager, getTTNetDepend().getCookieFlushPathList(), new InterfaceC1280540jJp() { // from class: X.1A5T
                @Override // X.InterfaceC1280540jJp
                public final boolean LIZ() {
                    return TTNetInit.cookieLogReportEnabled();
                }

                @Override // X.InterfaceC1280540jJp
                public void onEvent(String str, String str2, JSONObject jSONObject) {
                    if (TTNetInit.cookieLogReportEnabled()) {
                        TTNetInit.getTTNetDepend().mobOnEvent(context, str, str2, jSONObject);
                    }
                }
            }));
            NetworkParams.setCookieMgrInited(true);
            setCookieInitCompleted();
            TTNetInitMetrics.LJ().LJIIIZ = System.nanoTime();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ttn.TTNetInit", "setCookieHandler", "java/lang/Throwable", ProfileManager.VERSION);
            CookieInitFailedReport(context, th2.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public static void setCronetDepend(ICronetAppProvider iCronetAppProvider) {
        if (iCronetAppProvider != null) {
            sCronetProvider = iCronetAppProvider;
            String carrierRegion = iCronetAppProvider.getCarrierRegion();
            String sysRegion = iCronetAppProvider.getSysRegion();
            String region = iCronetAppProvider.getRegion();
            if (TextUtils.isEmpty(carrierRegion)) {
                if (!TextUtils.isEmpty(sysRegion)) {
                    carrierRegion = sysRegion;
                } else {
                    carrierRegion = region;
                }
            }
            StoreRegionManager storeRegionManagerInst = StoreRegionManager.inst();
            String storeIdcRuleJSON = iCronetAppProvider.getStoreIdcRuleJSON();
            String appInitialRegionInfo = iCronetAppProvider.getAppInitialRegionInfo();
            Context context = getTTNetDepend().getContext();
            C1A4V c1a4v = new C1A4V(iCronetAppProvider);
            storeRegionManagerInst.getClass();
            Logger.debug();
            if (!TextUtils.isEmpty(storeIdcRuleJSON) && context != null) {
                try {
                    JSONObject jSONObject = new JSONObject(storeIdcRuleJSON);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("update_store_idc_path_list");
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                        if (!TextUtils.isEmpty(string)) {
                            ((ArrayList) storeRegionManagerInst.LJIIIIZZ).add(string);
                        }
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("add_store_idc_host_list");
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        String string2 = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i2);
                        if (!TextUtils.isEmpty(string2)) {
                            ((ArrayList) storeRegionManagerInst.LJIIIZ).add(string2);
                        }
                    }
                    storeRegionManagerInst.LJIIJ = context;
                    storeRegionManagerInst.LJIIL = c1a4v;
                    if (!TextUtils.isEmpty(carrierRegion)) {
                        storeRegionManagerInst.LJ = carrierRegion.toLowerCase();
                    }
                    if (!((ArrayList) storeRegionManagerInst.LJIIIZ).isEmpty() && !((ArrayList) storeRegionManagerInst.LJIIIIZZ).isEmpty()) {
                        storeRegionManagerInst.LJIIJJI = true;
                        storeRegionManagerInst.LJI = appInitialRegionInfo;
                        storeRegionManagerInst.LJI();
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.storeregion.StoreRegionManager", "initStoreRegionRuleConfig", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (!TextUtils.isEmpty(carrierRegion)) {
                TNCManager.LJJII = getGetDomainConfigByRegion(carrierRegion);
            }
            if (TextUtils.isEmpty(TNCManager.LJJII)) {
                TNCManager.LJJII = iCronetAppProvider.getGetDomainDefaultJSON();
            }
            Logger.debug();
            C1A5N.LIZIZ().LIZ = iCronetAppProvider;
            C1A5E.LJIIIZ = iCronetAppProvider;
            SsOkHttp3Client.LJIIIIZZ = C1A5N.LIZIZ();
            return;
        }
        throw new IllegalArgumentException("cronetDepend is null");
    }

    public static void setProxy(String str) {
        if (TTNetInitMetrics.LJFF()) {
            C1A5E.LIZIZ(getTTNetDepend().getContext()).getClass();
            C1A5E.LIZ();
            C1A5E.LIZJ.setProxy(str);
            return;
        }
        SsOkHttp3Client.inst(getTTNetDepend().getContext());
        if (str == null) {
            SsOkHttp3Client.LIZLLL = null;
            return;
        }
        String[] strArrSplit = str.split(";");
        if (strArrSplit.length > 0) {
            String[] strArrSplit2 = strArrSplit[0].trim().split("=");
            if (strArrSplit2.length == 2) {
                String lowerCase = strArrSplit2[0].trim().toLowerCase();
                String[] strArrSplit3 = strArrSplit2[1].trim().split(Constants.COLON_SEPARATOR);
                if (strArrSplit3.length == 2) {
                    InetSocketAddress inetSocketAddress = new InetSocketAddress(strArrSplit3[0], Integer.parseInt(strArrSplit3[1]));
                    if (!lowerCase.equals("http") && !lowerCase.equals("https")) {
                        if (!lowerCase.equals("socks") && !lowerCase.equals("socks4") && !lowerCase.equals("socks5")) {
                            return;
                        }
                        SsOkHttp3Client.LIZLLL = new Proxy(Proxy.Type.SOCKS, inetSocketAddress);
                        return;
                    }
                    SsOkHttp3Client.LIZLLL = new Proxy(Proxy.Type.HTTP, inetSocketAddress);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid proxy rule:");
                sb.append(str);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Invalid proxy rule:");
            sb2.append(str);
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Invalid proxy rule:");
        sb3.append(str);
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }

    public static void setTTNetDepend(ITTNetDepend iTTNetDepend) {
        sITTNetDepend = iTTNetDepend;
        Map<String, String> tTNetServiceDomainMap = getTTNetDepend().getTTNetServiceDomainMap();
        if (TextUtils.isEmpty(tTNetServiceDomainMap.get("httpdns")) || (TextUtils.isEmpty(tTNetServiceDomainMap.get("boe")) && TextUtils.isEmpty(tTNetServiceDomainMap.get("boe_https")))) {
            sITTNetDepend = null;
            throw new IllegalArgumentException("You must set HttpDns, NetLog and BOE service domain, please refer to TTNet access documents.");
        }
        ITTNetDepend iTTNetDepend2 = sITTNetDepend;
        if (iTTNetDepend2 instanceof AbstractC443550HKs) {
            iTTNetDepend2.getClass();
            setAppSecurityLevel(sAppSecurityLevel | 1);
        }
        ITTNetDepend iTTNetDepend3 = sITTNetDepend;
        if (iTTNetDepend3 instanceof AppLaunchTimeStampProvider) {
            RetrofitMetrics.sAppStartTimeProvider = (AppLaunchTimeStampProvider) iTTNetDepend3;
        }
        HttpRequestInfo.injectCreate();
        String str = tTNetServiceDomainMap.get("boe");
        C442610HHc.LIZ = str;
        if (!TextUtils.isEmpty(str)) {
            C442610HHc.LIZLLL = true;
        }
        String str2 = tTNetServiceDomainMap.get("boe_https");
        C442610HHc.LIZIZ = str2;
        if (!TextUtils.isEmpty(str2)) {
            C442610HHc.LIZLLL = false;
        }
        C1A5N.LIZIZ().LIZIZ = iTTNetDepend;
    }

    public static C437100GyH TTDnsResolve(String str, int i) {
        return TTDnsResolve(str, i, null);
    }

    public static void monitorLogSend(String str, JSONObject jSONObject) {
        ITTNetDepend iTTNetDepend = sITTNetDepend;
        if (iTTNetDepend != null) {
            iTTNetDepend.monitorLogSend(str, jSONObject);
        }
    }

    public static void onPublicIPsChanged(List<String> list, List<String> list2) {
        sPublicIPv4List = list;
        sPublicIPv6List = list2;
    }

    public static TTDispatchResult ttUrlDispatchV2(String str, int i) {
        return ttUrlDispatchV2(str, i, true);
    }

    public static void clearSharedPreferencesFile(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            KevaSpAopHook.getSharedPreferences(context, str, 0).edit().clear().apply();
        }
    }

    public static void removeClientOpaqueData(Context context, String str) {
        C1A5E.LIZIZ(context).getClass();
        if (C1A5E.LIZJ != null && ProcessUtils.LIZJ(C1A5E.LIZIZ)) {
            C1A5E.LIZJ.removeClientOpaqueData(str);
        }
    }

    public static void runInBackGround(Context context, boolean z) {
        C1A5E.LIZIZ(context).getClass();
        if (C1A5E.LIZJ != null && ProcessUtils.LIZJ(C1A5E.LIZIZ)) {
            C1A5E.LIZJ.runInBackGround(z);
        }
    }

    public static void triggerGetDomain(Context context, boolean z) {
        C1A5E.LIZIZ(context).getClass();
        if (C1A5E.LIZJ != null && ProcessUtils.LIZJ(C1A5E.LIZIZ)) {
            C1A5E.LIZJ.triggerGetDomain(z);
        }
    }

    public static void CookieInitFailedReport(Context context, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", "failed");
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.TTNetInit", "CookieInitFailedReport", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        getTTNetDepend().mobOnEvent(context, "TTNET-COOKIE", "init", jSONObject);
    }

    public static void preconnectUrl(String str, Map<String, String> map) throws Exception {
        if (TTNetInitMetrics.LJFF()) {
            try {
                new URL(str).toURI();
                C1A5E.LIZIZ(getTTNetDepend().getContext()).getClass();
                C1A5E.LIZ();
                C1A5E.LIZJ.preconnectUrl(str, map);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ttn.TTNetInit", "pre17ur", "java/lang/Exception", ProfileManager.VERSION);
                throw e;
            }
        }
        throw new IllegalStateException("Cronet engine has not been initialized and completed.");
    }

    public static void setSlaSamplingSetting(Context context, JSONObject jSONObject) {
        try {
            C1A5E.LIZIZ(context).getClass();
            C1A5E.LIZ();
            C1A5E.LIZJ.setSlaSamplingSetting(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.TTNetInit", "setSlaSamplingSetting", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            sSlaSamplingSettingObject = jSONObject;
        }
    }

    public static TTDispatchResult convertReflectException(String str, Exception exc) {
        String message;
        Throwable cause = exc.getCause();
        if (!(cause instanceof InvocationTargetException)) {
            return new TTDispatchResult(str);
        }
        Throwable cause2 = cause.getCause();
        if (cause2 != null) {
            message = cause2.getMessage();
        } else {
            message = "";
        }
        if ((cause2 instanceof SocketTimeoutException) && "ttnet".equals(message)) {
            return new TTDispatchResult(str);
        }
        if ((cause2 instanceof UnsupportedOperationException) && "CronetEngine has not been initialized.".equals(message)) {
            return new TTDispatchResult(str);
        }
        if ((cause2 instanceof IllegalStateException) && "Engine is shut down.".equals(message)) {
            return new TTDispatchResult(str);
        }
        return new TTDispatchResult(str);
    }

    public static void feedBackCronetInitFailedLog(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("fallback", i);
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, str);
            jSONObject.put("model", Build.MODEL);
            String string = "";
            String[] strArr = Build.SUPPORTED_ABIS;
            if (strArr != null && strArr.length > 0) {
                string = Arrays.asList(strArr).toString();
            }
            jSONObject.put("abis", string);
            getTTNetDepend().monitorLogSend("cronet_failed", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.TTNetInit", "feedBackCronetInitFailedLog", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void com_bytedance_ttnet_TTNetInit_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_tryInitCookieManager(Context context, boolean z, boolean z2) throws JSONException {
        C997103oM.LIZ.LIZLLL("feed_network_init_cookie_duration", false);
        com_bytedance_ttnet_TTNetInit__tryInitCookieManager$___twin___(context, z, z2);
    }

    public static boolean tryStartTTNetDetect(String[] strArr, int i, int i2) {
        if (strArr != null && strArr.length > 0 && i > 0 && i <= 180 && i2 >= 0) {
            try {
                C1A5E.LIZIZ(getTTNetDepend().getContext()).getClass();
                C1A5E.LIZ();
                C1A5E.LIZJ.tryStartNetDetect(strArr, i, i2);
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ttn.TTNetInit", "tryStartTTNetDetect", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            }
        }
        return false;
    }

    public static C437100GyH TTDnsResolve(String str, int i, Map<String, String> map) throws InterruptedException {
        C1A5S c1a5s;
        if (TTNetInitMetrics.LJFF()) {
            synchronized (C1A5S.class) {
                if (C1A5S.LIZIZ == null) {
                    C1A5S.LIZIZ = new C1A5S();
                }
                c1a5s = C1A5S.LIZIZ;
            }
            c1a5s.getClass();
            C1A5M c1a5m = new C1A5M(str, i, map);
            ((ConcurrentHashMap) c1a5s.LIZ).put(c1a5m.LIZ, c1a5m);
            C1A5E c1a5eLIZIZ = C1A5E.LIZIZ(getTTNetDepend().getContext());
            String str2 = c1a5m.LIZ;
            c1a5eLIZIZ.getClass();
            C1A5E.LIZ();
            C1A5E.LIZJ.ttDnsResolve(str, i, str2, map);
            c1a5m.LIZJ.await();
            ((ConcurrentHashMap) c1a5s.LIZ).remove(c1a5m.LIZ);
            return c1a5m.LIZLLL;
        }
        throw new IllegalStateException("Cronet engine has not been initialized and completed.");
    }

    public static TTDispatchResult ttUrlDispatchInternal(String str, int i, boolean z) throws Exception {
        if (!AppConfig.getInstance(getTTNetDepend().getContext()).LJ()) {
            C1894700zIP c1894700zIPLIZ = C1894690zIO.LJI().LIZ(new C1894720zIR(str, null, null));
            if (c1894700zIPLIZ != null) {
                return new TTDispatchResult(c1894700zIPLIZ.LIZ, String.valueOf(C1894690zIO.LJI().LIZJ.get()), C1894690zIO.LJI().LJIIJ, "");
            }
            throw new IllegalArgumentException("okhttp dispatch failed.");
        }
        if (TTNetInitMetrics.LJFF()) {
            try {
                new URL(str).toURI();
                C1A5E.LIZ();
                return C1A5E.LIZJ.ttUrlDispatch(str, i, z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ttn.TTNetInit", "ttUrlDispatchInternal", "java/lang/Exception", ProfileManager.VERSION);
                throw e;
            }
        }
        throw new IllegalStateException("cronet not init.");
    }

    public static TTDispatchResult ttUrlDispatchV2(String str, int i, boolean z) throws URISyntaxException {
        try {
            new URL(str).toURI();
            try {
                return ttUrlDispatchInternal(str, i, z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ttn.TTNetInit", "ttUrlDispatchV2", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (e instanceof ReflectException) {
                    return convertReflectException(str, e);
                }
                if ((e instanceof IllegalArgumentException) && "okhttp dispatch failed.".equals(message)) {
                    return new TTDispatchResult(str);
                }
                if ((e instanceof IllegalStateException) && "cronet not init.".equals(message)) {
                    return new TTDispatchResult(str);
                }
                if ((e instanceof UnknownFormatConversionException) && "Conversion = 'ttUrlDispatch returns wrong format'".equals(message)) {
                    return new TTDispatchResult(str);
                }
                if (!(e instanceof URISyntaxException) && !(e instanceof MalformedURLException)) {
                    return new TTDispatchResult(str);
                }
                return new TTDispatchResult(str);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ttn.TTNetInit", "ttUrlDispatchV2", "java/lang/Exception", ProfileManager.VERSION);
            return new TTDispatchResult(str);
        }
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0073: INVOKE (r4v10 ?? I:X.1A5b), (r14v0 ?? I:android.content.Context), (r15v0 ?? I:boolean), (r8 I:boolean) DIRECT call: X.1A5b.<init>(android.content.Context, boolean, boolean):void A[MD:(android.content.Context, boolean, boolean):void (m)] (LINE:50856051), block:B:17:0x0063 */
    /* JADX WARN: Type inference failed for: r8v0, types: [boolean] */
    public static void com_bytedance_ttnet_TTNetInit__tryInitCookieManager$___twin___(final Context context, final boolean z, boolean z2) throws JSONException {
        final ?? r8;
        String strReplaceFirst;
        Map<String, List<String>> map;
        Logger.debug();
        try {
            sCookieManagerInitStartTime = System.currentTimeMillis();
            if (z) {
                if (TTNetInitMetrics.LJ().LJIIIIZZ == 0) {
                    TTNetInitMetrics.LJ().LJIIIIZZ = System.nanoTime();
                }
                CookieSyncManager.createInstance(context);
                CookieManager.getInstance().setAcceptCookie(true);
                setCookieHandler(context);
                Logger.debug();
            } else {
                NetworkParams.setCookieMgrInited(true);
                setCookieInitCompleted();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.TTNetInit", "com_bytedance_ttnet_TTNetInit__tryInitCookieManager$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            if (ProcessUtils.LIZJ(context) && ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                if (sMainThreadInitCookieEnabled) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "TTNetInit_com_bytedance_ttnet_TTNetInit__tryInitCookieManager$___twin___");
                    transmitHandler.post(new Runnable() { // from class: X.1A5b
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            TTNetInit.tryInitCookieManager(context, z, r8);
                        }
                    });
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error", th.getMessage());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ttn.TTNetInit", "com_bytedance_ttnet_TTNetInit__tryInitCookieManager$___twin___", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                ITTNetDepend iTTNetDepend = sITTNetDepend;
                if (iTTNetDepend != null) {
                    iTTNetDepend.monitorLogSend("async_init_cookie_manager_fail", jSONObject);
                }
                CookieInitFailedReport(context, th.getMessage());
            }
        }
        ClientKeyManager clientKeyManagerLJI = ClientKeyManager.LJI();
        clientKeyManagerLJI.getClass();
        ClientKeyManager.LJIIJ = z2;
        try {
            ClientKeyManager.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ttnet_client_key_config", 1);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ttn.clientkey.ClientKeyManager", "InitClientKeyAndSessionInfo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
        Keva keva = ClientKeyManager.LJIIIIZZ;
        if (keva != null) {
            String string = keva.getString("client_key_config", "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    clientKeyManagerLJI.LIZIZ(new JSONObject(string));
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.ttn.clientkey.ClientKeyManager", "InitClientKeyAndSessionInfo", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            if (ClientKeyManager.LJIIIZ) {
                String string2 = ClientKeyManager.LJIIIIZZ.getString("session_id", "");
                long j = ClientKeyManager.LJIIIIZZ.getLong("session_time", 0L);
                clientKeyManagerLJI.LJ = ClientKeyManager.LJIIIIZZ.getString("session_url", "");
                clientKeyManagerLJI.LIZJ = ClientKeyManager.LJIIIIZZ.getString("client_key", "");
                String string3 = ClientKeyManager.LJIIIIZZ.getString("kms_version", "");
                clientKeyManagerLJI.LJFF = string3;
                ClientKeyManager.LJIIJJI = ClientKeyManager.LJFF(clientKeyManagerLJI.LIZJ, string3);
                if (!string2.isEmpty() && !clientKeyManagerLJI.LJ.isEmpty()) {
                    String[] strArrSplit = string2.split(";");
                    int i = 0;
                    if (strArrSplit != null && strArrSplit.length > 0) {
                        clientKeyManagerLJI.LIZLLL = strArrSplit[0].trim();
                    }
                    if (!TextUtils.isEmpty(clientKeyManagerLJI.LIZLLL)) {
                        if (strArrSplit != null && strArrSplit.length >= 2 && j > 0) {
                            int length = strArrSplit.length;
                            while (true) {
                                if (i >= length) {
                                    break;
                                }
                                String str = strArrSplit[i];
                                if (!TextUtils.isEmpty(str) && str.toLowerCase().trim().startsWith("Max-Age=".toLowerCase())) {
                                    String[] strArrSplit2 = str.split("=");
                                    if (strArrSplit2 == null || strArrSplit2.length != 2) {
                                        break;
                                    }
                                    try {
                                        long j2 = Long.parseLong(strArrSplit2[1]);
                                        if (j2 > 0) {
                                            long jCurrentTimeMillis = j2 - ((System.currentTimeMillis() - j) / 1000);
                                            if (jCurrentTimeMillis <= 0) {
                                                jCurrentTimeMillis = 0;
                                            }
                                            String strTrim = str.trim();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Max-Age=");
                                            sb.append(jCurrentTimeMillis);
                                            strReplaceFirst = string2.replaceFirst(strTrim, StringBuilderCache.release(sb));
                                        }
                                    } catch (Throwable th4) {
                                        CatcherTrace.reportThrowable(th4, "c.b.ttn.clientkey.ClientKeyManager", "ReplaceMaxAgeTime", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                } else {
                                    i++;
                                }
                            }
                            strReplaceFirst = null;
                        } else {
                            strReplaceFirst = null;
                        }
                        if (!TextUtils.isEmpty(strReplaceFirst)) {
                            string2 = strReplaceFirst;
                        }
                        Logger.debug();
                        CookieHandler cookieHandler = CookieHandler.getDefault();
                        if (cookieHandler != null) {
                            try {
                                URI uriLIZIZ = C443340HJx.LIZIZ(clientKeyManagerLJI.LJ);
                                if (uriLIZIZ != null && (map = cookieHandler.get(uriLIZIZ, null)) != null && !map.isEmpty() && map.containsKey("Cookie")) {
                                    String string4 = map.get("Cookie").toString();
                                    Logger.debug();
                                    if (!TextUtils.isEmpty(string4)) {
                                        if (!string4.contains(clientKeyManagerLJI.LIZLLL)) {
                                            clientKeyManagerLJI.LJII(string2, cookieHandler, uriLIZIZ);
                                            clientKeyManagerLJI.LIZJ(string4, string2);
                                            return;
                                        }
                                        return;
                                    }
                                    clientKeyManagerLJI.LJII(string2, cookieHandler, uriLIZIZ);
                                    clientKeyManagerLJI.LIZJ("empty", string2);
                                }
                            } catch (Throwable th5) {
                                CatcherTrace.reportThrowable(th5, "c.b.ttn.clientkey.ClientKeyManager", "UpdateCookieInfo", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                }
            }
        }
    }

    public static void addClientOpaqueData(Context context, String[] strArr, byte[] bArr, byte[] bArr2) {
        C1A5E.LIZIZ(context).getClass();
        if (C1A5E.LIZJ != null && ProcessUtils.LIZJ(C1A5E.LIZIZ)) {
            C1A5E.LIZJ.addClientOpaqueData(strArr, bArr, bArr2, 0L, 0L);
        }
    }

    public static void addClientOpaqueData(Context context, String[] strArr, byte[] bArr, byte[] bArr2, long j, long j2) {
        C1A5E.LIZIZ(context).getClass();
        if (C1A5E.LIZJ != null && ProcessUtils.LIZJ(C1A5E.LIZIZ)) {
            C1A5E.LIZJ.addClientOpaqueData(strArr, bArr, bArr2, j, j2);
        }
    }

    public static void enableTTBizHttpDns(boolean z, String str, String str2, String str3, boolean z2, String str4) {
        if (z && (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3))) {
            return;
        }
        try {
            if (getCronetHttpClient(TTNetInitMetrics.CronetInitMode.BIZ_HTTPDNS_API) != null) {
                C1A5E.LIZ();
                C1A5E.LIZJ.enableTTBizHttpDns(z, str, str2, str3, z2, str4);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.TTNetInit", "enableTTBizHttpDns", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void tryInitTTNet(final Context context, Application application, NetworkParams.ApiProcessHook<HttpRequestInfo> apiProcessHook, NetworkParams.MonitorProcessHook<HttpRequestInfo> monitorProcessHook, NetworkParams.CommandListener commandListener, final boolean z, boolean... zArr) {
        boolean z2;
        boolean z3;
        final boolean z4;
        String strLIZIZ;
        TTNetInitMetrics.LJ().LIZLLL = System.currentTimeMillis();
        TTNetInitMetrics.LJ().LJ = System.nanoTime();
        if (context != null) {
            try {
                Reflect.on(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.crash.Npth").newInstance()).call("registerSdk", new Class[]{Integer.TYPE, String.class}, 2616, "4.2.243.8-douyin");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ttn.con1.SDKConfig", "registerSdk", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            if (ENV.RELEASE != getEnv()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && "true".equals(KevaSpAopHook.getSharedPreferences(context, "ttnet_debug_setting", 0).getString("log_switcher", null))) {
                Logger.setLogLevel(2);
                RetrofitLogger.setLogLevel(Logger.getLogLevel());
            }
            RetrofitLogger.setLogLevel(Logger.getLogLevel());
            NetworkParams.setApiProcessHook(apiProcessHook);
            HttpRequestInfo.injectCreate();
            KevaBuilder.getInstance().setContext(context);
            if (zArr != null && zArr.length > 0) {
                z3 = zArr[0];
            } else {
                z3 = false;
            }
            boolean zLIZJ = ProcessUtils.LIZJ(context);
            if (zLIZJ) {
                new ThreadPlus() { // from class: X.1A4t
                    public CallbackRunnable _d_p;

                    @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                    public final void run() throws JSONException {
                        Logger.debug();
                        if (TTNetInit.sStateDelayNewStrategyEnabled) {
                            SsHttpCall.setThrottleControl(TTHttpCallPriorityControl.LIZ());
                        } else {
                            SsHttpCall.setThrottleControl(TTHttpCallThrottleControl.LIZIZ());
                        }
                        AppConfig.getInstance(context).LJIILL();
                        AppConfig.getInstance(context).LJIILLIIL(TNCManager.TNCUpdateSource.TTSERVER, true);
                        TTNetInit.tryInitCookieManager(context, z, true);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("NetWork-AsyncInit");
                    }
                }.start();
            } else {
                if (z3 || ((strLIZIZ = ProcessUtils.LIZIZ(context)) != null && (strLIZIZ.endsWith(":push") || strLIZIZ.endsWith(":pushservice")))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                new ThreadPlus() { // from class: X.1A4u
                    public CallbackRunnable _d_p;

                    @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                    public final void run() throws JSONException {
                        AppConfig.getInstance(context).LJIILL();
                        AppConfig.getInstance(context).LJIILLIIL(TNCManager.TNCUpdateSource.TTSERVER, true);
                        if (z4) {
                            TTNetInit.tryInitCookieManager(context, z, false);
                        } else {
                            NetworkParams.setCookieMgrInited(true);
                            TTNetInit.setCookieInitCompleted();
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("NetWork-AsyncInit-other");
                    }
                }.start();
            }
            C1292940jdp.LIZ();
            TNCManager tNCManager = TNCManager.getInstance();
            synchronized (tNCManager) {
                if (!tNCManager.LJIIJJI) {
                    tNCManager.LJIIL = context;
                    tNCManager.LJJ = zLIZJ;
                    tNCManager.LJIILIIL = new C2177581A4b(context, zLIZJ);
                    if (zLIZJ) {
                        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(tNCManager.LJIIL, "ttnet_tnc_config", 0);
                        tNCManager.LJIILJJIL = sharedPreferences.getInt("tnc_probe_cmd", 0);
                        tNCManager.LJIILL = sharedPreferences.getLong("tnc_probe_version", 0L);
                    }
                    Logger.debug();
                    tNCManager.LJIIJJI = true;
                }
            }
            C1894690zIO.LJI().LIZ = context;
            AppConfig.getInstance(context);
            TTNetInitMetrics tTNetInitMetricsLJ = TTNetInitMetrics.LJ();
            tTNetInitMetricsLJ.getClass();
            tTNetInitMetricsLJ.LJFF = System.nanoTime();
            TTNetInitMetrics.LJI(context, null);
            tTNetInitMetricsLJ.LJI = System.nanoTime();
            NetworkParams.setMonitorProcessHook(monitorProcessHook);
            countDownInitCompletedLatch();
            if (!zLIZJ) {
                TTNetInitMetrics.LJ().LIZIZ = false;
                TTNetInitMetrics.LJ().LJII = System.nanoTime();
                return;
            }
            NetworkParams.setCommandListener(commandListener);
            if (C20214613wT.LIZ == null) {
                C20214613wT.LIZ = new InterfaceC20214913wW() { // from class: X.13wV
                    @Override // X.InterfaceC20214913wW
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC20214913wW
                    public final void LIZ(int i, String str, JSONObject jSONObject, boolean z5) {
                        int i2;
                        if (z5) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("url", str);
                            jSONObject2.put("value", i);
                            jSONObject2.put("ext_value", i2);
                            jSONObject2.put("extraObject", jSONObject);
                            TTNetInit.getTTNetDepend().mobOnEvent(context, "set_cookie", "set_cookie", jSONObject2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.ttn.TTNetInit$3", "sendSetCookieEvent", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        }
                    }
                };
            }
            ((CopyOnWriteArrayList) sLifeCycleMonitor.a).add(C666102c4.LIZJ());
            if (application != null) {
                application.registerActivityLifecycleCallbacks(sLifeCycleMonitor);
            }
            if (!HttpClient.isCronetClientEnable()) {
                notifyColdStartFinish();
            }
            TTNetInitMetrics.LJ().LJII = System.nanoTime();
            return;
        }
        throw new IllegalArgumentException("tryInitTTNet context is null");
    }

    public static void setZstdFuncAddr(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        if (getCronetHttpClient(TTNetInitMetrics.CronetInitMode.ZSTD_API) != null) {
            Logger.debug();
            C1A5E.LIZ();
            C1A5E.LIZJ.setZstdFuncAddr(j, j2, j3, j4, j5, j6, j7, j8);
        }
    }
}
