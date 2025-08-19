package com.bytedance.lynx.webview;

import X.C0WFU;
import X.C21697819p7;
import X.C21698119pA;
import X.C21698519pE;
import X.C21699719pQ;
import X.C21701619pj;
import X.C21701719pk;
import X.C21701819pl;
import X.C21702319pq;
import X.C21704019q7;
import X.C21704119q8;
import X.C21704819qF;
import X.C21705319qK;
import X.C21705519qM;
import X.C21705719qO;
import X.C21707419qf;
import X.C439990H7a;
import X.C452970Him;
import X.InterfaceC1281260jKz;
import X.InterfaceC1281270jL0;
import X.InterfaceC20521015Bl;
import X.InterfaceC20521115Bm;
import X.InterfaceC21695819on;
import X.InterfaceC21695919oo;
import X.InterfaceC21699519pO;
import X.InterfaceC21707819qj;
import X.InterfaceC21708419qp;
import X.InterfaceC21708519qq;
import X.InterfaceC21708619qr;
import X.InterfaceC21708719qs;
import X.RunnableC21696619ov;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.adblock.TTAdblockClient;
import com.bytedance.lynx.webview.glue.ISdkToGlue;
import com.bytedance.lynx.webview.glue.PrerenderManager;
import com.bytedance.lynx.webview.glue.TTWebProviderWrapper;
import com.bytedance.lynx.webview.glue.sdk113.ISdkToGlueSdk113;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.HotReloadManager;
import com.bytedance.lynx.webview.internal.LibraryLoader;
import com.bytedance.lynx.webview.internal.SdkSharedPrefs;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTAdblockContext;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.lynx.webview.internal.TTWebSDKDebug;
import com.bytedance.lynx.webview.internal.WebViewClientWrapper;
import com.bytedance.lynx.webview.proxy.WebViewProviderProxy;
import com.bytedance.lynx.webview.util.DeleteReason;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class TTWebSdk {
    public static AtomicBoolean isWebsdkInit = new AtomicBoolean(false);

    /* loaded from: classes14.dex */
    public enum DownloadType {
        OTHER,
        KERNEL
    }

    public interface ISettingListener {
    }

    public interface LoadListener {
        void onDecompress();

        void onDex2Oat();

        void onDownloadProgress(long j, long j2);

        void onFail(int i, String str);

        void onSuccess();
    }

    public enum LoadPolicy {
        online_only,
        builtin_only,
        builtin_and_online
    }

    /* loaded from: classes21.dex */
    public enum ScheduleTaskType {
        Download,
        DexCompile,
        PreInit
    }

    /* loaded from: classes26.dex */
    public interface SpecificEventListener {
        void onEvent(JSONObject jSONObject);
    }

    /* loaded from: classes21.dex */
    public enum TaskType {
        Normal,
        IO,
        Background,
        Single,
        HandlerThread
    }

    public static void disableHookDirectly() {
        TTWebContext.LJJIJLIJ = false;
    }

    public static void disableInitCrash() {
        LibraryLoader.LJIL = false;
    }

    public static void enableFetchLynxSettings(boolean z) {
    }

    public static boolean isSoSupportHotReload() {
        return false;
    }

    public static boolean isSupportReader() {
        return false;
    }

    public static void setNQEListener(InterfaceC21708519qq interfaceC21708519qq) {
    }

    public enum SafeBrowsingStyle {
        SAFE_BROWSING_NONE(0),
        SAFE_BROWSING_DEFAULT(1),
        SAFE_BROWSING_DOUYIN_LIGHT(2),
        SAFE_BROWSING_DOUYIN_DARK(3),
        SAFE_BROWSING_SECLINK(4),
        SAFE_BROWSING_DCAR(5);

        public final int value;

        public int getValue() {
            return this.value;
        }

        public static SafeBrowsingStyle getStyle(int i) {
            SafeBrowsingStyle safeBrowsingStyle = SAFE_BROWSING_DEFAULT;
            if (i == safeBrowsingStyle.value) {
                return safeBrowsingStyle;
            }
            SafeBrowsingStyle safeBrowsingStyle2 = SAFE_BROWSING_DOUYIN_LIGHT;
            if (i == safeBrowsingStyle2.value) {
                return safeBrowsingStyle2;
            }
            SafeBrowsingStyle safeBrowsingStyle3 = SAFE_BROWSING_DOUYIN_DARK;
            if (i == safeBrowsingStyle3.value) {
                return safeBrowsingStyle3;
            }
            SafeBrowsingStyle safeBrowsingStyle4 = SAFE_BROWSING_SECLINK;
            if (i == safeBrowsingStyle4.value) {
                return safeBrowsingStyle4;
            }
            SafeBrowsingStyle safeBrowsingStyle5 = SAFE_BROWSING_DCAR;
            if (i == safeBrowsingStyle5.value) {
                return safeBrowsingStyle5;
            }
            return SAFE_BROWSING_NONE;
        }

        SafeBrowsingStyle(int i) {
            this.value = i;
        }
    }

    public static boolean isActiveDownload() {
        return TTWebContext.LJJ;
    }

    public static int generateV8PortId() {
        return View.generateViewId();
    }

    public static boolean isWebSdkInit() {
        return isWebsdkInit.get();
    }

    public static void executeHotReload() {
        if (isWebSdkInit()) {
            HotReloadManager.LIZ(TTWebContext.getInstance().LIZ);
        }
    }

    public static boolean isTTWebView() {
        return TTWebContext.LJIILL();
    }

    public static void resetQuickAppHandler() {
        synchronized (TTWebContext.class) {
            TTWebContext.LJJII = new C21707419qf();
        }
    }

    public static boolean allowDownloadOnTheStage() {
        if (Setting.LIZLLL().LJ(-1, "sdk_set_delay_download_on_the_stage") >= 0) {
            return true;
        }
        return false;
    }

    public static void clearCustomedHeaders() {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (TTWebContext.LJI()) {
                tTWebContext.LIZIZ.LJIIJJI.setCustomedHeaders(null);
            }
        }
    }

    public static void downloadIfNeeded() {
        Setting settingLIZLLL = Setting.LIZLLL();
        if (settingLIZLLL.LIZ != null && !settingLIZLLL.LJII("sdk_upto_so_md5").equals(Setting.LJIILL.LIZJ())) {
            settingLIZLLL.LJIILIIL(0L);
        }
    }

    public static String getLastDeleteReason() {
        return TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getString("last_delete_reason", "");
    }

    public static String getLoadSoVersionCode() {
        if (isWebsdkInit.get()) {
            TTWebContext.getInstance().getClass();
            return TTWebContext.LJIIJJI(false);
        }
        return "0620010001";
    }

    public static String getLocalSoVersionCode() {
        if (isWebsdkInit.get()) {
            return TTWebContext.getInstance().LJIIL(false);
        }
        return "0620010001";
    }

    public static SafeBrowsingStyle getSccSafeBrowsingStyle() {
        C21701719pk c21701719pk;
        if (isWebsdkInit.get() && (c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI) != null) {
            return SafeBrowsingStyle.getStyle(c21701719pk.getSccSafeBrowsingStyle());
        }
        return SafeBrowsingStyle.SAFE_BROWSING_NONE;
    }

    public static int getTTNetNativeInitErrorCode() {
        C21701719pk c21701719pk;
        if (isWebsdkInit.get() && (c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI) != null) {
            return c21701719pk.getTTNetNativeInitErrorCode();
        }
        return -100;
    }

    public static boolean isSccEnable() {
        if (!C21705719qO.LIZIZ.get()) {
            return false;
        }
        return Setting.LIZLLL().LIZJ("scc_cs_enable", false);
    }

    public static boolean isSettingSupportHotReload() {
        if (!isWebsdkInit.get()) {
            return false;
        }
        return Setting.LIZLLL().LIZJ("sdk_enable_hot_reload_ttwebview", false);
    }

    public static boolean launchRenderProcess() {
        C21701719pk c21701719pk;
        if (isWebsdkInit.get() && (c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI) != null) {
            C21704019q7.LIZLLL("[Interface] call TTWebSdk launchRenderProcess");
            return c21701719pk.launchRenderProcess();
        }
        return false;
    }

    public static void cancelAllPreload() {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("cancelAllPreload: native library hasn't been loaded yet, early return.");
            } else {
                tTWebContext.LIZIZ.LJIIJJI.cancelAllPreload();
            }
        }
    }

    public static void clearAllPreloadCache() {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("clearAllPreloadCache: native library hasn't been loaded yet, early return.");
            } else {
                tTWebContext.LIZIZ.LJIIJJI.clearAllPreloadCache();
            }
        }
    }

    public static void clearPrerenderQueue() {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("clearPrerenderQueue: native library hasn't been loaded yet, early return.");
            } else {
                tTWebContext.LIZIZ.LJIIJJI.clearPrerenderQueue();
            }
        }
    }

    public static PrerenderManager createPrerenderManager() {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("createPrerenderManager: native library hasn't been loaded yet, early return.");
                return null;
            }
            tTWebContext.LIZIZ.getClass();
            return new PrerenderManager() { // from class: X.19ow
                public static final Map<String, Method> LIZIZ = AbstractC21696819ox.LIZ(PrerenderManager.class, "com.bytedance.webview.chromium.PrerenderManagerImpl");
                public final Object LIZ;

                {
                    try {
                        this.LIZ = TTWebContext.getInstance().LIZIZ.LIZJ("com.bytedance.webview.chromium.PrerenderManagerImpl", false).newInstance();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.PrerenderManagerWrapper", "<i", "java/lang/Exception", ProfileManager.VERSION);
                        C21704119q8.LIZIZ("TT_WEBVIEW", "get PrerenderManager failure");
                    }
                }

                @Override // com.bytedance.lynx.webview.glue.PrerenderManager
                public final void clearQueuedPrefetchToMemory() {
                    Method method = (Method) ((HashMap) LIZIZ).get("clearQueuedPrefetchToMemory");
                    Object obj = this.LIZ;
                    if (obj != null && method != null) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.PrerenderManagerWrapper", "clearQueuedPrefetchToMemory", "java/lang/Exception", ProfileManager.VERSION);
                            C21704119q8.LIZIZ("TT_WEBVIEW", "PrerenderManager.clearQueuedPrefetchToMemory error");
                        }
                    }
                }

                @Override // com.bytedance.lynx.webview.glue.PrerenderManager
                public final void destroy() {
                    Method method = (Method) ((HashMap) LIZIZ).get("destroy");
                    Object obj = this.LIZ;
                    if (obj != null && method != null) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.PrerenderManagerWrapper", "des", "java/lang/Exception", ProfileManager.VERSION);
                            C21704119q8.LIZIZ("TT_WEBVIEW", "PrerenderManager.destroy error");
                        }
                    }
                }

                @Override // com.bytedance.lynx.webview.glue.PrerenderManager
                public final void setClient(PrerenderManager.Client client) {
                    setClient((Object) client);
                }

                @Override // com.bytedance.lynx.webview.glue.PrerenderManager
                public final void removePrefetchToMemory(String str) {
                    Method method = (Method) ((HashMap) LIZIZ).get("removePrefetchToMemory");
                    Object obj = this.LIZ;
                    if (obj != null && method != null) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str});
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.PrerenderManagerWrapper", "removePrefetchToMemory", "java/lang/Exception", ProfileManager.VERSION);
                            C21704119q8.LIZIZ("TT_WEBVIEW", "PrerenderManager.removePrefetchToMemory error");
                        }
                    }
                }

                @Override // com.bytedance.lynx.webview.glue.PrerenderManager
                public final void setClient(Object obj) {
                    Method method = (Method) ((HashMap) LIZIZ).get("setClient");
                    Object obj2 = this.LIZ;
                    if (obj2 != null && method != null) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.PrerenderManagerWrapper", "setClient", "java/lang/Exception", ProfileManager.VERSION);
                            C21704119q8.LIZIZ("TT_WEBVIEW", "PrerenderManager.setClient error");
                        }
                    }
                }

                @Override // com.bytedance.lynx.webview.glue.PrerenderManager
                public final void prefetchToMemory(String str, int i) {
                    Method method = (Method) ((HashMap) LIZIZ).get("prefetchToMemory");
                    Object obj = this.LIZ;
                    if (obj != null && method != null) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, Integer.valueOf(i)});
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.PrerenderManagerWrapper", "prefetchToMemory", "java/lang/Exception", ProfileManager.VERSION);
                            C21704119q8.LIZIZ("TT_WEBVIEW", "PrerenderManager.prefetchToMemory error");
                        }
                    }
                }
            };
        }
        return null;
    }

    public static String getDefaultUserAgentWithoutLoadWebView() {
        if (isWebSdkInit()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            TTWebProviderWrapper tTWebProviderWrapperLJIIIZ = tTWebContext.LIZIZ.LJIIIZ();
            if (tTWebProviderWrapperLJIIIZ != null) {
                tTWebProviderWrapperLJIIIZ.ensureFactoryProviderCreated();
            }
            C21701719pk c21701719pk = tTWebContext.LIZIZ.LJIIJJI;
            if (c21701719pk != null && !LibraryLoader.LJIILL.LJIIIIZZ()) {
                return c21701719pk.getDefaultUserAgentWithoutLoadWebView();
            }
            return "";
        }
        return "";
    }

    public static String getFailInfo() throws JSONException {
        String message;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", TTWebContext.LJIIIZ().LIZIZ);
            int i = TTWebContext.LJIIIZ().LIZIZ;
            if (i == 0) {
                message = "success";
            } else {
                message = FailMessage.getMessage(i);
            }
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, message);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.TTWebSdk", "getFailInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static String getTTCookieDirectory() {
        C21701719pk c21701719pk;
        String tTCookiePath;
        if (isWebsdkInit.get() && (c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI) != null && (tTCookiePath = c21701719pk.getTTCookiePath()) != null && !tTCookiePath.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tTCookiePath);
            sb.append("/Cookies");
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static String getUserAgentString() {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("getUserAgentString: native library hasn't been loaded yet, early return.");
                return "";
            }
            return tTWebContext.LIZIZ.LJIIJJI.getUserAgentString();
        }
        return "";
    }

    public static void invokeTTWebViewDebugActivity() {
        Intent intent = new Intent(TTWebContext.getInstance().LIZ, (Class<?>) TTWebSDKDebug.class);
        intent.setFlags(268435456);
        intent.putExtra("forDebug", true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(TTWebContext.getInstance().LIZ, intent);
    }

    public static void launchBrowserAndRenderProcessOnUI() {
        if (isWebsdkInit.get() && TTWebContext.getInstance().LIZIZ != null) {
            TTWebContext.getInstance().LIZIZ.LJFF(TTWebContext.getInstance().LIZ, true);
        }
    }

    public static void pausePreload() {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("pausePreload: native library hasn't been loaded yet, early return.");
            } else {
                tTWebContext.LIZIZ.LJIIJJI.pausePreload();
            }
        }
    }

    public static void resumePreload() {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("resumePreload: native library hasn't been loaded yet, early return.");
            } else {
                tTWebContext.LIZIZ.LJIIJJI.resumePreload();
            }
        }
    }

    public static boolean tryLoadSysAdblockEngine() throws JSONException {
        int i = Build.VERSION.SDK_INT;
        if (i < 24) {
            return false;
        }
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("vivo") && i <= 26) {
            return false;
        }
        TTAdblockClient tTAdblockClient = C21697819p7.LIZ;
        if (!tTAdblockClient.LJ(null)) {
            return false;
        }
        C21704119q8.LIZLLL("ensureCreateLoadEngine create adblock engine");
        tTAdblockClient.LJ = C21698519pE.LIZ;
        tTAdblockClient.LJIIIZ();
        return true;
    }

    public static boolean warmupRenderProcess() {
        if (!isWebSdkInit()) {
            C21704119q8.LIZLLL("TTWebSdk::warmupRenderProcess, web sdk has not init");
            return false;
        }
        TTWebContext tTWebContext = TTWebContext.getInstance();
        if (!tTWebContext.LJII.get()) {
            C21704119q8.LIZLLL("TTWebContext::warmupRenderProcess failed, TTWebView has not initialized native");
            return false;
        }
        return tTWebContext.LIZIZ.LJIIJJI.warmupRenderProcess();
    }

    public static long[] getV8PipeInterfaces() {
        int length;
        long[] v8PipeInterfaces = null;
        if (!isWebSdkInit()) {
            C21704119q8.LIZLLL("TTWebSdk::getV8PipeInterfaces, web sdk has not init");
            return null;
        }
        TTWebContext tTWebContext = TTWebContext.getInstance();
        if (!tTWebContext.LJII.get()) {
            C21704119q8.LIZLLL("TTWebContext::getV8PipeInterfaces failed, TTWebView has not initialized native");
        } else {
            v8PipeInterfaces = tTWebContext.LIZIZ.LJIIJJI.getV8PipeInterfaces();
        }
        String[] strArr = new String[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTWebSdk::getV8PipeInterfaces, interfaces.size= ");
        if (v8PipeInterfaces == null) {
            length = 0;
        } else {
            length = v8PipeInterfaces.length;
        }
        sb.append(length);
        strArr[0] = StringBuilderCache.release(sb);
        C21704119q8.LIZLLL(strArr);
        return v8PipeInterfaces;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isAdblockEnable() {
        /*
            java.util.concurrent.atomic.AtomicBoolean r0 = com.bytedance.lynx.webview.TTWebSdk.isWebsdkInit
            boolean r0 = r0.get()
            r4 = 0
            if (r0 == 0) goto L47
            com.bytedance.lynx.webview.internal.TTWebContext r0 = com.bytedance.lynx.webview.internal.TTWebContext.getInstance()
            com.bytedance.lynx.webview.internal.TTAdblockContext r0 = r0.LJI
            r0.getClass()
            com.bytedance.lynx.webview.internal.TTAdblockContext.LIZIZ()
            boolean r0 = com.bytedance.lynx.webview.internal.TTAdblockContext.LIZLLL()
            if (r0 == 0) goto L40
            com.bytedance.lynx.webview.glue.ISdkToGlue r0 = X.C21704819qF.LIZ()
            if (r0 == 0) goto L47
            X.19pk r0 = (X.C21701719pk) r0
            boolean r3 = r0.isAdblockEnable()
        L27:
            r0 = 1
            java.lang.String[] r2 = new java.lang.String[r0]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "call TTWebSdk isAdblockEnable  enable = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r4] = r0
            X.C21704119q8.LIZLLL(r2)
            return r3
        L40:
            com.bytedance.lynx.webview.adblock.TTAdblockClient r0 = X.C21697819p7.LIZ
            boolean r3 = r0.LIZLLL()
            goto L27
        L47:
            r3 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.webview.TTWebSdk.isAdblockEnable():boolean");
    }

    /* loaded from: classes14.dex */
    public static class FailMessage {
        public static final HashMap<Integer, String> MESSAGES;

        static {
            HashMap<Integer, String> map = new HashMap<>();
            MESSAGES = map;
            map.put(-1, "kernel disable in process");
            map.put(-2, "decompress is disabled in settings when preparing kernel.");
            map.put(-3, "dex2oat disable in settings when preparing kernel.");
            map.put(-4, "empty download url of settings");
            map.put(-6, "prepare abi is x86");
            map.put(-5, "load abi is x86");
            map.put(1, "download fail");
            map.put(2, "decompress fail");
            map.put(3, "dex2oat fail");
            map.put(4, "other fail");
            map.put(5, "pre-schedule error");
            map.put(6, "cannot connect to Internet");
            map.put(-100, "switch disable");
            map.put(100, "incompatible sdk and so version");
            map.put(101, "download md5 is empty");
            map.put(102, "decompress md5 is empty");
            map.put(103, "finish file not exists");
            map.put(104, "icu file not available");
            map.put(-101, "osapi is disable");
            map.put(-102, "host api is disable");
            map.put(105, "dex file not exits");
            map.put(-103, "so version from md5 file is incompatible from compiled so");
            map.put(-105, "load wrong runtime environment");
            map.put(-104, "load error supported androidX");
            map.put(-106, "unknown reason causes to reset to system webview");
            map.put(Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT), "error occurs when load webview");
            map.put(-111, "initTTWebView is too late to hook provider.");
            map.put(-112, "md5 sum is not correct.");
            map.put(-113, "User has crashed too many times.");
            map.put(-114, "Check so integrity failed");
            map.put(106, "RS Kernel with incorrect setting.");
        }

        public static String getMessage(int i) {
            String str = MESSAGES.get(Integer.valueOf(i));
            if (str == null) {
                return "";
            }
            return str;
        }
    }

    public static void enableLoadSoAfterSdkInit(boolean z) {
        TTWebContext.LJIJJLI = z;
    }

    public static void enableSetSettingLocal(boolean z) {
        TTWebContext.LJJIIJZLJL = z;
    }

    public static void enableTextLongClickMenu(boolean z) {
        TTWebContext.LJIJ = z;
    }

    public static void setCodeCacheSize(int i) {
        TTWebContext.LJJIJIIJI = i;
    }

    public static void setDelayedTimeForSetting(int i) {
        TTWebContext.LJIL = i;
    }

    public static void setHttpCacheSize(int i) {
        TTWebContext.LJJIJ = i;
    }

    public static void setMiniAppLastLaunchTime(long j) {
        TTWebContext.LJJJIL = j;
    }

    public static void setDualWebViewTypeEnable(boolean z) {
    }

    public static boolean enableTTWebView(String str) {
        return TTWebContext.LIZIZ(str);
    }

    public static void initTTWebView(Context context) {
        initTTWebView(context, null);
    }

    public static boolean isTTWebView(WebView webView) {
        return TTWebContext.LJIILLIIL(webView);
    }

    public static void clearStorage(final ValueCallback<Boolean> valueCallback) {
        TTWebContext.LJJ(new Runnable() { // from class: X.19p1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (TTWebContext.LJIILL() && !HotReloadManager.hasExecuteHotReload()) {
                    C21704019q7.LIZLLL("[Interface] call TTWebSdk clearStorage");
                    boolean z = false;
                    for (File file : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(TTWebContext.getInstance().LIZ).getParentFile().listFiles()) {
                        if (file.getName().equals("app_webview") || file.getName().startsWith("app_webview_") || file.getName().equals("org.chromium.android_webview")) {
                            z = true;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("TTWebSDK.clearStorage directory ");
                            sb.append(file.getAbsolutePath());
                            C21704119q8.LIZLLL(StringBuilderCache.release(sb));
                            C21699319pM.LIZIZ(file, false);
                        }
                    }
                    valueCallback.onReceiveValue(Boolean.valueOf(z));
                    return;
                }
                valueCallback.onReceiveValue(Boolean.FALSE);
            }
        });
    }

    public static void registerGlobalWebViewHandler(InvocationHandler invocationHandler) {
        if (invocationHandler != null) {
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) C452970Him.LIZ;
            if (!concurrentLinkedQueue.contains(invocationHandler)) {
                concurrentLinkedQueue.add(invocationHandler);
            }
        }
    }

    public static void setAppHandler(InterfaceC1281260jKz interfaceC1281260jKz) {
        synchronized (TTWebContext.class) {
            TTWebContext.LJJIII = interfaceC1281260jKz;
        }
    }

    public static void setAppInfoGetter(InterfaceC21699519pO interfaceC21699519pO) {
        C21704019q7.LIZLLL("[Interface] call TTWebSdk setAppInfoGetter");
        synchronized (TTWebContext.class) {
            TTWebContext.LJIJI = interfaceC21699519pO;
        }
    }

    public static void setConnectionGetter(InterfaceC20521115Bm interfaceC20521115Bm) {
        synchronized (TTWebContext.class) {
        }
    }

    public static void setDifferedSettingsUploadHandler(InterfaceC21695819on interfaceC21695819on) {
        synchronized (TTWebContext.class) {
        }
    }

    public static void setDownloadHandler(InterfaceC1281270jL0 interfaceC1281270jL0) {
        synchronized (TTWebContext.class) {
            TTWebContext.LJJI = interfaceC1281270jL0;
        }
    }

    public static void setPackageLoadedChecker(InterfaceC21708719qs interfaceC21708719qs) {
        synchronized (TTWebContext.class) {
        }
    }

    public static void setQuickAppHandler(QuickAppHandler quickAppHandler) {
        synchronized (TTWebContext.class) {
            TTWebContext.LJJII = quickAppHandler;
        }
    }

    public static void setRunningProcessName(String str) {
        synchronized (TTWebContext.class) {
        }
    }

    public static void setSccCloudServiceSceneID(long j) {
        if (isWebsdkInit.get()) {
            TTWebContext.getInstance();
            TTWebContext.LJJIL = j;
        }
    }

    public static boolean setSccEventListener(InterfaceC21707819qj interfaceC21707819qj) {
        synchronized (C21705719qO.class) {
            C21705719qO.LIZ = interfaceC21707819qj;
        }
        return true;
    }

    public static void setSccWhitelistChecker(InterfaceC21708419qp interfaceC21708419qp) {
        synchronized (C21705719qO.class) {
        }
    }

    public static void addGlobalResourceEventListener(ISdkToGlueSdk113.IGlobalResourceEventListener iGlobalResourceEventListener) {
        C21701719pk c21701719pk;
        if (isWebsdkInit.get() && (c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI) != null) {
            c21701719pk.addGlobalResourceEventListener((Object) iGlobalResourceEventListener);
        }
    }

    public static boolean clearTTWebView(Context context) {
        if (!isWebsdkInit.get()) {
            if (TTWebContext.LIZJ(context) != null) {
                return TTWebContext.LIZ(DeleteReason.DELETE_BY_CLIENT);
            }
            return false;
        }
        throw new IllegalStateException("clearTTWebView can't be called after init");
    }

    public static boolean isBuiltinTT(WebView webView) {
        if (!isTTWebView(webView) || !Setting.LIZLLL().LIZJ("sdk_is_builtin", false)) {
            return false;
        }
        return true;
    }

    public static boolean needInitIndependent(Context context) {
        String strLIZ;
        if (C439990H7a.LIZLLL(context) || ((strLIZ = C439990H7a.LIZ(context)) != null && strLIZ.contains("privileged_process"))) {
            return true;
        }
        return false;
    }

    public static void onCallMS(String str) {
        TTWebContext tTWebContext = TTWebContext.getInstance();
        tTWebContext.getClass();
        if (TTWebContext.LJI()) {
            tTWebContext.LIZIZ.LJIIJJI.onCallMS(str);
        }
    }

    public static void removeGlobalResourceEventListener(ISdkToGlueSdk113.IGlobalResourceEventListener iGlobalResourceEventListener) {
        C21701719pk c21701719pk;
        if (isWebsdkInit.get() && (c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI) != null) {
            c21701719pk.removeGlobalResourceEventListener((Object) iGlobalResourceEventListener);
        }
    }

    public static void setAdblockEventListener(InterfaceC20521015Bl interfaceC20521015Bl) {
        if (isWebsdkInit.get()) {
            TTWebContext.getInstance().LJI.getClass();
        }
    }

    public static void setControlSettings(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call TTWebSdk setControlSettings = ");
        sb.append(z);
        C21704119q8.LIZLLL(StringBuilderCache.release(sb));
        TTWebContext.LJJIJL = z;
    }

    public static boolean setCustomedHeaders(Map<String, String> map) {
        if (!isWebsdkInit.get()) {
            return false;
        }
        TTWebContext tTWebContext = TTWebContext.getInstance();
        tTWebContext.getClass();
        if (!TTWebContext.LJI()) {
            return false;
        }
        return tTWebContext.LIZIZ.LJIIJJI.setCustomedHeaders(map);
    }

    public static void setHostAbi(String str) {
        if (Arrays.asList("32", "64").contains(str)) {
            TTWebContext.LJJIIZ = str;
            return;
        }
        throw new IllegalArgumentException("wrong hostabibit !");
    }

    public static void setLoadPolicy(LoadPolicy loadPolicy) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Builtin] call TTWebSdk setLoadPolicy = ");
        sb.append(loadPolicy);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
        TTWebContext.LJJIIJ = loadPolicy;
    }

    public static void setNetworkInfoGetter(InterfaceC21708619qr interfaceC21708619qr) {
        C21704119q8.LIZLLL("call TTWebSdk setNetworkInfoGetter");
        synchronized (TTWebContext.class) {
        }
    }

    public static void setSettingsRequestActive(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Interface] call TTWebSdk#setSettingsRequestActive. flag:");
        sb.append(z);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
        TTWebContext.LJJJJI.set(z);
    }

    public static boolean setWebViewProviderProxyListener(InterfaceC21695919oo interfaceC21695919oo) {
        if (isWebsdkInit.get()) {
            TTWebContext.getInstance().getClass();
            return true;
        }
        return false;
    }

    public static void cancelPreload(String str) {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("cancelPreload: native library hasn't been loaded yet, early return.");
            } else {
                tTWebContext.LIZIZ.LJIIJJI.cancelPreload(str);
            }
        }
    }

    public static void clearPreloadCache(String str) {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("clearPreloadCache: native library hasn't been loaded yet, early return.");
            } else {
                tTWebContext.LIZIZ.LJIIJJI.clearPreloadCache(str);
            }
        }
    }

    public static WebSettings getPrerenderSettings(Context context) {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("getPrerenderSettings: native library hasn't been loaded yet, early return.");
                return null;
            }
            return tTWebContext.LIZIZ.LJIIJJI.getPrerenderSettings(context);
        }
        return null;
    }

    public static boolean isDarkModeSupported(WebView webView) {
        try {
            if (isWebSdkInit() && TTWebContext.LJIILLIIL(webView)) {
                C21701719pk c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI;
                if (c21701719pk != null) {
                    return c21701719pk.isDarkModeSupported();
                }
                return false;
            }
            return C0WFU.LIZIZ("FORCE_DARK");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.DarkmodeController", "isDarkModeSupported", "java/lang/Throwable", ProfileManager.VERSION);
            C21704119q8.LIZJ(th);
            return false;
        }
    }

    public static boolean isDarkStrategySupported(WebView webView) {
        try {
            if (isWebSdkInit() && TTWebContext.LJIILLIIL(webView)) {
                C21701719pk c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI;
                if (c21701719pk != null) {
                    return c21701719pk.isDarkStrategySupported();
                }
                return false;
            }
            return C0WFU.LIZIZ("FORCE_DARK_STRATEGY");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.DarkmodeController", "isDarkStrategySupported", "java/lang/Throwable", ProfileManager.VERSION);
            C21704119q8.LIZJ(th);
            return false;
        }
    }

    public static boolean isPrerenderExist(String str) {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("isPrerenderExist: native library hasn't been loaded yet, early return.");
                return false;
            }
            return tTWebContext.LIZIZ.LJIIJJI.isPrerenderExist(str);
        }
        return false;
    }

    public static boolean isWebViewSupportInterceptor(WebView webView) {
        if (!isTTWebView(webView)) {
            if (Build.VERSION.SDK_INT >= 26) {
                if (!(webView.getWebViewClient() instanceof WebViewClientWrapper)) {
                    return false;
                }
            } else {
                try {
                    Field declaredField = WebView.class.getDeclaredField("mProvider");
                    declaredField.setAccessible(true);
                    return ((WebViewProvider) declaredField.get(webView)) instanceof WebViewProviderProxy.RealGetter;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ly.we.TTWebSdk", "isWebViewSupportInterceptor", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                }
            }
        }
        return true;
    }

    public static void preresolveHosts(String[] strArr) {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("preresolveHosts: native library hasn't been loaded yet, early return.");
            } else {
                tTWebContext.LIZIZ.LJIIJJI.preresolveHosts(strArr);
            }
        }
    }

    public static void removePrerender(String str) {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("removePrerender: native library hasn't been loaded yet, early return.");
            } else {
                tTWebContext.LIZIZ.LJIIJJI.removePrerender(str);
            }
        }
    }

    public static void resetWebViewContext(Context context) {
        if (!TTWebContext.LJI()) {
            C21704119q8.LIZIZ("tt_webview", "Do not call it before TTWebView init.");
            return;
        }
        synchronized (TTWebContext.class) {
            TTWebContext.getInstance().LIZIZ.getClass();
            LibraryLoader.LJI(context);
        }
    }

    public static void setDebug(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call TTWebSdk setDebug = ");
        sb.append(z);
        C21704119q8.LIZLLL(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[Interface] setDebug :");
        sb2.append(z);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb2));
        C21699719pQ.LIZ = z;
    }

    public static void setSccEnable(boolean z) {
        C21705719qO.LIZIZ.set(z);
        if (!isWebsdkInit.get()) {
            return;
        }
        LibraryLoader libraryLoader = TTWebContext.getInstance().LIZIZ;
        if (libraryLoader.LJIIIZ() != null) {
            C21701719pk c21701719pk = libraryLoader.LJIIJJI;
            if (c21701719pk == null) {
                return;
            }
            c21701719pk.onSetSccEnable(z);
            return;
        }
        C21704019q7.LIZJ("[Interface] Please call the interface after the TTWebView was loaded.", new Exception());
        throw new RuntimeException("Please call the interface after the TTWebView was loaded.");
    }

    public static void setUseTTWebView(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Interface] call TTWebSdk setUseTTWebView ");
        sb.append(z);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
        TTWebContext.getInstance().getSdkSharedPrefs().LJIIL("Call by TTWebSdk", z);
    }

    public static void trimMemory(int i) {
        if (!isWebSdkInit()) {
            C21704119q8.LIZLLL("TTWebSdk::trimMemory, web sdk has not init");
            return;
        }
        TTWebContext tTWebContext = TTWebContext.getInstance();
        if (!tTWebContext.LJII.get()) {
            C21704119q8.LIZLLL("TTWebContext::trimMemory failed, TTWebView has not initialized native");
        } else {
            tTWebContext.LIZIZ.LJIIJJI.trimMemory(i);
        }
    }

    public static void tryLoadTTwebviewOnce(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call TTWebSdk tryLoadTTwebviewOnce = ");
        sb.append(z);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
        if (C439990H7a.LIZIZ(TTWebContext.getInstance().LIZ)) {
            if (z) {
                TTWebContext.LJIILIIL.incrementAndGet();
            }
            TTWebContext.getInstance().LJIILJJIL().post(new Runnable() { // from class: X.12d1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Setting.LJIIJJI = true;
                    C21701619pj.LJ().LJIIIIZZ();
                }
            });
            return;
        }
        throw new RuntimeException("TTWebView Setting must be pulled in main process");
    }

    public static void unregisterPiaManifest(String str) {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("unregisterPiaManifest: native library hasn't been loaded yet, early return.");
            } else {
                tTWebContext.LIZIZ.LJIIJJI.unregisterPiaManifest(str);
            }
        }
    }

    public static void setRenderProcessStatus(boolean z) {
        if (isWebsdkInit.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call TTWebSdk setRenderProcessStatus = ");
            sb.append(z);
            C21704119q8.LIZLLL(StringBuilderCache.release(sb));
            TTWebContext.getInstance().getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Call setRenderProcessStatus: ");
            sb2.append(z);
            C21704019q7.LIZLLL(StringBuilderCache.release(sb2));
            C21701619pj.LJ().LIZLLL = z ? 1 : 0;
        }
    }

    public static void setSettingByValue(String str) {
        TTWebContext tTWebContext = TTWebContext.getInstance();
        if (!C439990H7a.LIZIZ(tTWebContext.LIZ) && !TTWebContext.LJJIIJZLJL) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Settings] setSettingByValue ");
        sb.append(str);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
        tTWebContext.LJIIJ = str;
        Setting settingLIZLLL = Setting.LIZLLL();
        settingLIZLLL.getClass();
        if (str == null || str.isEmpty()) {
            return;
        }
        settingLIZLLL.LJIILL(null);
        C21701619pj.LJ().LJII(str);
        C21701819pl c21701819pl = C21701619pj.LJ().LIZIZ;
        if (c21701819pl != null) {
            synchronized (c21701819pl.LIZ) {
                ((HashSet) c21701819pl.LIZ).clear();
            }
        }
        TTWebContext.LJJII(new RunnableC21696619ov());
    }

    public static void setSettingsOrigin(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Interface] call TTWebSdk setSettingsOrigin:");
        sb.append(str);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
        C21701619pj.LJIIIZ = str;
        if (TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getBoolean("should_override_origin_setting_for_debug", false)) {
            SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
            if (sdkSharedPrefs.LIZIZ.getBoolean("should_override_origin_setting_for_debug", false)) {
                sdkSharedPrefs.LIZIZ.edit().putString("override_origin_setting_for_debug", str).apply();
            }
        }
    }

    public static void onDownloadProgress(long j, long j2) {
        TTWebContext.LJIIIZ().LIZJ(j, j2);
    }

    public static void setBoeBlockList(String str, String str2) {
        TTWebContext.LJJIJIIJIL = str;
        TTWebContext.LJJIJIL = str2;
    }

    public static void initTTWebView(Context context, C21705319qK c21705319qK) {
        initTTWebView(context, c21705319qK, false);
    }

    public static void pullSettings(boolean z, ISettingListener iSettingListener) {
        pullSettings(z, "", iSettingListener, false, 0L);
    }

    public static boolean enableFeature(String str, boolean z) {
        C21701719pk c21701719pk;
        if (isWebsdkInit.get() && (c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI) != null) {
            return c21701719pk.enableFeature(str, z);
        }
        return false;
    }

    public static boolean isFeatureSupport(String str, int i) {
        C21701719pk c21701719pk;
        if (isWebsdkInit.get() && (c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI) != null) {
            return c21701719pk.isFeatureSupport(str, i);
        }
        return false;
    }

    public static void preconnectUrl(String str, int i) {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("preconnectUrl: native library hasn't been loaded yet, early return.");
                return;
            }
            C21701719pk c21701719pk = tTWebContext.LIZIZ.LJIIJJI;
            if (c21701719pk == null) {
                return;
            }
            c21701719pk.preconnectUrl(str, i);
        }
    }

    public static void registerPiaManifest(String str, String str2) {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("registerPiaManifest: native library hasn't been loaded yet, early return.");
            } else {
                tTWebContext.LIZIZ.LJIIJJI.registerPiaManifest(str, str2);
            }
        }
    }

    public static void registerSpecificEventListener(String str, SpecificEventListener specificEventListener) {
        TTWebContext tTWebContext = TTWebContext.getInstance();
        synchronized (tTWebContext) {
            if (((HashMap) tTWebContext.LJIIL).containsKey(str)) {
                ((List) ((HashMap) tTWebContext.LJIIL).get(str)).add(specificEventListener);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(specificEventListener);
                ((HashMap) tTWebContext.LJIIL).put(str, arrayList);
            }
        }
    }

    public static void setForceDark(WebSettings webSettings, int i) {
        try {
            if (webSettings.getClass().getName().startsWith("com.bytedance")) {
                if (isWebSdkInit()) {
                    C21701719pk c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI;
                    if (c21701719pk != null && c21701719pk.isDarkModeSupported()) {
                        c21701719pk.setForceDark(webSettings, i);
                        return;
                    }
                    return;
                }
                C0WFU.LIZ(webSettings, i);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.DarkmodeController", "setForceDark", "java/lang/Throwable", ProfileManager.VERSION);
            C21704119q8.LIZJ(th);
        }
    }

    public static void setForceDarkStrategy(WebSettings webSettings, int i) {
        try {
            if (webSettings.getClass().getName().startsWith("com.bytedance")) {
                if (isWebSdkInit()) {
                    C21701719pk c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI;
                    if (c21701719pk != null && c21701719pk.isDarkStrategySupported()) {
                        c21701719pk.setForceDarkStrategy(webSettings, i);
                        return;
                    }
                    return;
                }
                C0WFU.LIZJ(webSettings, i);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.DarkmodeController", "setForceDarkStrategy", "java/lang/Throwable", ProfileManager.VERSION);
            C21704119q8.LIZJ(th);
        }
    }

    public static void setIsolateDirectorySuffix(Context context, String str) {
        if (!str.isEmpty()) {
            if (TTWebContext.LJIILLIIL.get()) {
                C21704119q8.LIZIZ("tt_webview", "Set data suffix should be called before native init");
            } else {
                synchronized (TTWebContext.class) {
                    TTWebContext.LJIIZILJ = str;
                }
            }
        }
    }

    public static void setPreconnectUrl(String str, int i) {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("setPreconnectUrl: native library hasn't been loaded yet, early return.");
            } else {
                tTWebContext.LIZIZ.LJIIJJI.setPreconnectUrl(str, i);
            }
        }
    }

    public static void setSccSafeBrowsingStyle(SafeBrowsingStyle safeBrowsingStyle, boolean z) {
        if (isWebsdkInit.get()) {
            LibraryLoader libraryLoader = TTWebContext.getInstance().LIZIZ;
            if (libraryLoader.LJIIIZ() != null) {
                C21701719pk c21701719pk = libraryLoader.LJIIJJI;
                if (c21701719pk != null) {
                    c21701719pk.setSccSafeBrowsingStyle(safeBrowsingStyle.getValue(), z);
                    return;
                }
                return;
            }
            C21704019q7.LIZJ("[Interface] Please call the interface after the TTWebView was loaded.", new Exception());
            throw new RuntimeException("Please call the interface after the TTWebView was loaded.");
        }
    }

    public static void unRegisterSpecificEventListener(String str, SpecificEventListener specificEventListener) {
        TTWebContext tTWebContext = TTWebContext.getInstance();
        synchronized (tTWebContext) {
            if (((HashMap) tTWebContext.LJIIL).containsKey(str)) {
                ((List) ((HashMap) tTWebContext.LJIIL).get(str)).remove(specificEventListener);
                if (((List) ((HashMap) tTWebContext.LJIIL).get(str)).size() == 0) {
                    ((HashMap) tTWebContext.LJIIL).remove(str);
                }
            }
        }
    }

    public static boolean setAdblockDesializeFile(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call TTWebSdk setAdblockDesializeFile  path = ");
        sb.append(str);
        sb.append(" md5 = ");
        sb.append(str2);
        C21704119q8.LIZLLL(StringBuilderCache.release(sb));
        if (!isWebsdkInit.get()) {
            return false;
        }
        TTWebContext.getInstance().LJI.getClass();
        TTAdblockContext.LIZIZ();
        ISdkToGlue iSdkToGlueLIZ = C21704819qF.LIZ();
        if (iSdkToGlueLIZ == null) {
            return false;
        }
        return ((C21701719pk) iSdkToGlueLIZ).setAdblockDeserializeFile(str, str2);
    }

    public static boolean setAdblockRulesPath(String[] strArr, String[] strArr2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call TTWebSdk setAdblockRulesPath  path = ");
        sb.append(Arrays.toString(strArr));
        sb.append(" md5 = ");
        sb.append(Arrays.toString(strArr2));
        C21704119q8.LIZLLL(StringBuilderCache.release(sb));
        if (!isWebsdkInit.get()) {
            return false;
        }
        TTWebContext.getInstance().LJI.getClass();
        TTAdblockContext.LIZIZ();
        ISdkToGlue iSdkToGlueLIZ = C21704819qF.LIZ();
        if (iSdkToGlueLIZ == null) {
            return false;
        }
        return ((C21701719pk) iSdkToGlueLIZ).setAdblockRulesPath(strArr, strArr2);
    }

    public static boolean setAdblockEnable(boolean z, ValueCallback<Boolean> valueCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call TTWebSdk setAdblockEnable  enable = ");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        boolean adblockEnable = false;
        C21704119q8.LIZLLL(strRelease);
        if (isWebsdkInit.get()) {
            TTWebContext.getInstance().LJI.getClass();
            TTAdblockContext.LIZIZ();
            if (TTAdblockContext.LIZLLL()) {
                ISdkToGlue iSdkToGlueLIZ = C21704819qF.LIZ();
                if (iSdkToGlueLIZ != null) {
                    adblockEnable = ((C21701719pk) iSdkToGlueLIZ).setAdblockEnable(z);
                }
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(Boolean.valueOf(adblockEnable));
                }
            } else {
                final TTAdblockClient tTAdblockClient = C21697819p7.LIZ;
                tTAdblockClient.LIZ.set(z);
                EventStatistics.LIZ("update_enable", "scc_adblock_status");
                EventStatistics.LIZ(Boolean.valueOf(z), "scc_adblock_enable");
                if (valueCallback != null) {
                    if (tTAdblockClient.LJ != null) {
                        valueCallback.onReceiveValue(Boolean.valueOf(tTAdblockClient.LIZLLL()));
                    } else {
                        tTAdblockClient.LJI.set(valueCallback);
                        TTWebContext.LJIJJ(new Runnable() { // from class: X.19pD
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                TTAdblockClient tTAdblockClient2 = tTAdblockClient;
                                tTAdblockClient2.LJFF(tTAdblockClient2.LIZLLL());
                            }
                        }, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                    }
                }
            }
            TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.edit().putBoolean("host_adblock_enable", z).apply();
            return true;
        }
        if (valueCallback != null) {
            valueCallback.onReceiveValue(Boolean.FALSE);
        }
        return false;
    }

    public interface QuickAppHandler {

        public enum QuickAppAction {
            QUICK_APP_ACTION_PROCEED(0),
            QUICK_APP_ACTION_CANCEL(1),
            QUICK_APP_ACTION_COMPLAIN(2);

            public final int value;

            QuickAppAction(int i) {
                this.value = i;
            }
        }
    }

    public static void pullSettings(boolean z, String str, ISettingListener iSettingListener) {
        pullSettings(z, str, iSettingListener, false, 0L);
    }

    public static boolean preloadResource(String str, byte[] bArr, String str2) {
        C21701719pk c21701719pk;
        if (isWebsdkInit.get() && TTWebContext.getInstance().LIZIZ != null && (c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI) != null) {
            return c21701719pk.preloadResource(str, bArr, str2);
        }
        return false;
    }

    public static void requestDiskCache(String str, String str2, ISdkToGlueSdk113.RequestDiskCacheCallback requestDiskCacheCallback) {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("requestDiskCache: native library hasn't been loaded yet, early return.");
            } else {
                tTWebContext.LIZIZ.LJIIJJI.requestDiskCache(str, str2, (Object) requestDiskCacheCallback);
            }
        }
    }

    public static void tryDownloadKernel(boolean z, LoadListener loadListener, String str) {
        C21704019q7.LIZLLL("[Interface] call TTWebSdk tryDownloadKernel");
        TTWebContext.LJIJJ = str;
        synchronized (TTWebContext.class) {
            TTWebContext.LJJIFFI.LJFF(loadListener);
        }
        TTWebContext.LJJ = true;
        Setting settingLIZLLL = Setting.LIZLLL();
        if (Setting.LJIILLIIL) {
            settingLIZLLL.LJIIL(0L, true);
        } else {
            settingLIZLLL.getClass();
            tryLoadTTwebviewOnce(z);
        }
    }

    public static void initTTWebView(Context context, C21705319qK c21705319qK, boolean z) {
        if (C21704019q7.LIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Load] Call TTWebSdk.initTTWebView(). process_name:");
            sb.append(C439990H7a.LIZ(context));
            C21704019q7.LIZLLL(StringBuilderCache.release(sb));
            if (isWebsdkInit.compareAndSet(false, true)) {
                try {
                    Trace.beginSection("TTWebSdk.initTTWebView");
                    C21702319pq.LJFF(C439990H7a.LIZIZ(context));
                    TTWebContext.LIZJ(context).LJJIIJ(c21705319qK);
                    return;
                } finally {
                    C21702319pq.LJ();
                    Trace.endSection();
                }
            }
            throw new IllegalStateException("initTTWebView can't be called more than once!");
        }
        throw new RuntimeException("We should call TTWebDataCenter.registerLogExCallback() before TTWebSdk.initTTWebView()!");
    }

    public static void setForceDark(WebSettings webSettings, int i, WebView webView) {
        try {
            if (isWebSdkInit() && TTWebContext.LJIILLIIL(webView)) {
                C21701719pk c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI;
                if (c21701719pk != null && c21701719pk.isDarkModeSupported()) {
                    c21701719pk.setForceDark(webSettings, i);
                    return;
                }
                return;
            }
            C0WFU.LIZ(webSettings, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.DarkmodeController", "setForceDark", "java/lang/Throwable", ProfileManager.VERSION);
            C21704119q8.LIZJ(th);
        }
    }

    public static void setForceDarkStrategy(WebSettings webSettings, int i, WebView webView) {
        try {
            if (isWebSdkInit() && TTWebContext.LJIILLIIL(webView)) {
                C21701719pk c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI;
                if (c21701719pk != null && c21701719pk.isDarkStrategySupported()) {
                    c21701719pk.setForceDarkStrategy(webSettings, i);
                    return;
                }
                return;
            }
            C0WFU.LIZJ(webSettings, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.DarkmodeController", "setForceDarkStrategy", "java/lang/Throwable", ProfileManager.VERSION);
            C21704119q8.LIZJ(th);
        }
    }

    public static boolean setRustRulesPath(String[] strArr, String[] strArr2, ValueCallback<Boolean> valueCallback) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call TTWebSdk setRustRulesPath  path = ");
        sb.append(Arrays.toString(strArr));
        sb.append(" md5 = ");
        sb.append(Arrays.toString(strArr2));
        boolean zLIZIZ = false;
        C21704119q8.LIZLLL(StringBuilderCache.release(sb));
        if (Looper.myLooper() != null && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            C21704119q8.LIZIZ("TTWebSdk.setRustRulesPath can't be called on UI thread");
            return false;
        }
        if (isWebsdkInit.get()) {
            TTWebContext.getInstance().LJI.getClass();
            TTAdblockContext.LIZIZ();
            if (TTAdblockContext.LIZLLL()) {
                ISdkToGlue iSdkToGlueLIZ = C21704819qF.LIZ();
                if (iSdkToGlueLIZ != null) {
                    zLIZIZ = ((C21701719pk) iSdkToGlueLIZ).setRustRulesPath(strArr, strArr2);
                }
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(Boolean.valueOf(zLIZIZ));
                }
            } else {
                TTAdblockClient tTAdblockClient = C21697819p7.LIZ;
                tTAdblockClient.getClass();
                EventStatistics.LIZ("update_rule_path", "scc_adblock_status");
                if (!tTAdblockClient.LIZIZ.get()) {
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(Boolean.FALSE);
                        return false;
                    }
                } else if (tTAdblockClient.LJ != null) {
                    zLIZIZ = tTAdblockClient.LIZIZ(strArr, strArr2);
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(Boolean.valueOf(zLIZIZ));
                        return zLIZIZ;
                    }
                } else {
                    tTAdblockClient.LJFF.set(new C21698119pA(strArr, strArr2, valueCallback));
                    return false;
                }
            }
            return zLIZIZ;
        }
        if (valueCallback != null) {
            valueCallback.onReceiveValue(Boolean.FALSE);
        }
        return false;
    }

    public static boolean prerenderUrl(String str, int i, int i2, WebSettings webSettings) {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("prerenderUrl: native library hasn't been loaded yet, early return.");
                return false;
            }
            return tTWebContext.LIZIZ.LJIIJJI.prerenderUrl(str, i, i2, webSettings);
        }
        return false;
    }

    public static void preloadUrl(String str, long j, String str2, String str3, boolean z) {
        if (isWebsdkInit.get()) {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            if (!TTWebContext.LJI()) {
                C21704119q8.LIZLLL("preloadUrl: native library hasn't been loaded yet, early return.");
            } else {
                tTWebContext.LIZIZ.LJIIJJI.preloadUrl(str, j, str2, str3, z);
            }
        }
    }

    public static boolean pullSettings(boolean z, String str, ISettingListener iSettingListener, boolean z2, long j) {
        final Setting settingLIZLLL = Setting.LIZLLL();
        settingLIZLLL.getClass();
        boolean z3 = true;
        if (z && !Setting.LJIILJJIL.compareAndSet(false, true)) {
            z3 = Setting.LJIILLIIL;
        } else if (z2) {
            settingLIZLLL.LJIILJJIL(Setting.RequestSource.PUSH_SYNC);
            settingLIZLLL.LIZJ = new C21705519qM(settingLIZLLL);
            settingLIZLLL.LJIIJ();
            try {
                if (!settingLIZLLL.LJFF.await(j, TimeUnit.SECONDS)) {
                    C21704019q7.LIZIZ("[Settings] OnConfigLoad Timeout! secondDelay: " + j);
                }
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.in.Setting", "executeSyncPull", "java/lang/InterruptedException", ProfileManager.VERSION);
                C21704019q7.LIZJ("[Settings] pullSettings error: ", e);
            }
            z3 = Setting.LJIILLIIL;
        } else {
            settingLIZLLL.LJIILJJIL(Setting.RequestSource.PUSH_ASYNC);
            TTWebContext.LJIL(5000L, new Runnable() { // from class: X.19qc
                @Override // java.lang.Runnable
                public final void run() {
                    settingLIZLLL.LJIIJ();
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Interface] Call pullSettings. result:");
        sb.append(z3);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
        return z3;
    }
}
