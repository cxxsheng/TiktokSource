package com.minigame.merge.miniapp.preload;

import X.AbstractRunnableC484800It1;
import X.C484670Iso;
import X.C485420Iu1;
import android.content.ContextWrapper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ClassLoaderUtil;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.game.depend.BdpMiniGameDependService;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.jsbridge.GameRuntimeCache;
import com.minigame.merge.miniapp.report.TimeLogger;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.manager.InnerDomainPreConnect;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PreloadManager extends ContextService<C484670Iso> {
    public int a;
    public boolean b;
    public final PreloadTaskHandler c;
    public final PreloadTaskHandler d;
    public View mGameLoadingViewHolder;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public boolean enabled() {
        return this.b;
    }

    public int getLoadViewState() {
        return this.a;
    }

    public void cleanPreloadPage() {
        synchronized (this) {
        }
    }

    public void cleanPreloadJsRuntime() {
        PreloadTaskHandler preloadTaskHandler = this.c;
        preloadTaskHandler.getClass();
        preloadTaskHandler.LIZLLL.put("preloadJsTime", Boolean.TRUE);
    }

    public void preloadMdl() {
        if (ProcessUtil.isMainProcess(getAppContext().a)) {
            return;
        }
        BdpPool.postIOQuickly(new AbstractRunnableC484800It1() { // from class: X.0It4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jElapsedRealtime;
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("PreloadManager", "preloadMdl");
                }
                C484670Iso appContext = this.c.getAppContext();
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_VIDEO_ENGINE_CONFIG.toString());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TTVideoMDL isEnable, json = ");
                sb.append(jSONObjectLIZIZ);
                BdpLogger.i("TTVideoMDL", StringBuilderCache.release(sb));
                if (jSONObjectLIZIZ != null && jSONObjectLIZIZ.optBoolean("enable_mdl") && jSONObjectLIZIZ.optBoolean("preload_mdl")) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean zLIZIZ = C1798990wo2.LIZIZ(appContext);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    synchronized (C1798990wo2.class) {
                        if (C1798990wo2.LIZJ != 0) {
                            jElapsedRealtime = SystemClock.elapsedRealtime() - C1798990wo2.LIZJ;
                        } else {
                            jElapsedRealtime = -1;
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("TTVideoMDL prepare, result = ");
                    sb2.append(zLIZIZ);
                    sb2.append(", cost = ");
                    sb2.append(jCurrentTimeMillis2);
                    sb2.append(", elapsedTime = ");
                    sb2.append(jElapsedRealtime);
                    BdpLogger.i("TTVideoMDL", StringBuilderCache.release(sb2));
                } else {
                    BdpLogger.i("TTVideoMDL", "TTVideoMDL prepare, isEnable = false");
                }
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("PreloadManager", "preloadMdl finish");
                }
            }

            {
                super("preloadMdl", 3145728);
            }
        });
    }

    public PreloadManager(C484670Iso c484670Iso) {
        super(c484670Iso);
        this.b = true;
        this.c = new PreloadTaskHandler(c484670Iso, false);
        this.d = new PreloadTaskHandler(c484670Iso, true);
        if (HostAppInfoUtil.getHostApplication() != null) {
            this.b = C485420Iu1.LIZIZ(0, GameSettings.TT_TMA_SWITCH, GameSettings.TmaSwitch.PRELOAD_WEBVIEW) == 0;
        }
    }

    public View getPreloadedLoadingView(int i) {
        View view;
        if (i == 1) {
            view = null;
            this.mGameLoadingViewHolder = null;
        } else {
            view = this.mGameLoadingViewHolder;
        }
        if (view != null) {
            BdpLogger.i("PreloadManager", "preloadLoadingView content!!!");
            this.a = 1;
        }
        BdpLogger.i("PreloadManager", "preloadLoadingView got ", Integer.valueOf(hashCode()));
        return view;
    }

    public void preloadOnProcessInit(ContextWrapper contextWrapper) {
        AppBrandLogger.d("PreloadManager", "mgl--- GameRuntimeCache preloadOnProcessInit");
        if (!this.b) {
            ((TimeLogger) getAppContext().getService(TimeLogger.class)).logTimeDuration("PreloadManager_preloadOnProcessInit_return", String.valueOf(this.b));
            return;
        }
        ((TimeLogger) getAppContext().getService(TimeLogger.class)).logTimeDuration("PreloadManager_preload_start");
        GameRuntimeCache.LIZIZ(0, null);
        this.d.LIZ(new AbstractRunnableC484800It1() { // from class: X.0Isu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    AppBrandLogger.d("PreloadManager", "preLoadGameView");
                    this.c.mGameLoadingViewHolder = LayoutInflater.from(HostAppInfoUtil.getHostApplication()).inflate(R.layout.__res_0x7f0d2589, (ViewGroup) null);
                    if (((BdpMiniGameDependService) BdpManager.getInst().getService(BdpMiniGameDependService.class)).useIntegrateActivityProxy()) {
                        ((MiniGameViewService) this.c.getAppContext().getService(MiniGameViewService.class)).getMiniGameView();
                    }
                    AppBrandLogger.d("PreloadManager", "preLoadGameView finish");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.pre1.PreloadManager$8", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("PreloadManager", "preLoadGameView error", e);
                }
            }

            {
                super("preloadGameView", 2101248);
            }
        });
        this.d.LIZ(new AbstractRunnableC484800It1() { // from class: X.0It0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((MiniGameLaunchViewService) this.c.getAppContext().getService(MiniGameLaunchViewService.class)).preLoadLaunchLoadingView();
            }

            {
                super("preloadViewLaunchLoading", 2101248);
            }
        });
        this.c.LIZ(new AbstractRunnableC484800It1() { // from class: X.0Isv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AppBrandLogger.d("PreloadManager", "preloadRequest");
                InnerDomainPreConnect.INSTANCE.preConnect();
                AppBrandLogger.d("PreloadManager", "preloadRequest finish");
            }
        });
        this.d.LIZ(new AbstractRunnableC484800It1() { // from class: X.12ci
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r11 = this;
                    com.minigame.merge.miniapp.preload.PreloadManager r0 = r11.c
                    com.bytedance.bdp.appbase.context.BdpAppContext r0 = r0.getAppContext()
                    X.0Iso r0 = (X.C484670Iso) r0
                    android.app.Application r7 = r0.a
                    X.C19837212ch.LIZ()
                    int r0 = X.C19837212ch.LIZIZ
                    r10 = 1
                    java.lang.String r6 = "1"
                    java.lang.String r5 = "c.mi.me.m.uti.con17"
                    r4 = 0
                    r3 = -1
                    if (r0 != r3) goto L53
                    java.lang.String r0 = android.os.Build.BRAND     // Catch: java.lang.Throwable -> L5c
                    java.lang.String r1 = r0.toLowerCase()     // Catch: java.lang.Throwable -> L5c
                    java.lang.String r0 = "oppo"
                    boolean r0 = android.text.TextUtils.equals(r0, r1)     // Catch: java.lang.Throwable -> L5c
                    if (r0 == 0) goto L64
                    if (r7 == 0) goto L64
                    android.content.pm.PackageManager r1 = r7.getPackageManager()     // Catch: java.lang.Throwable -> L5c
                    java.lang.String r0 = "com.oppo.feature.screen.heteromorphism"
                    boolean r0 = r1.hasSystemFeature(r0)     // Catch: java.lang.Throwable -> L5c
                    if (r0 == 0) goto L64
                    if (r7 == 0) goto L64
                    android.util.DisplayMetrics r1 = new android.util.DisplayMetrics
                    r1.<init>()
                    java.lang.String r0 = "window"
                    java.lang.Object r0 = r7.getSystemService(r0)
                    android.view.WindowManager r0 = (android.view.WindowManager) r0
                    android.view.Display r0 = r0.getDefaultDisplay()
                    r0.getRealMetrics(r1)
                    int r1 = r1.heightPixels
                    r0 = 2280(0x8e8, float:3.195E-42)
                    if (r1 < r0) goto L64
                    r0 = 1
                L51:
                    X.C19837212ch.LIZIZ = r0
                L53:
                    int r0 = X.C19837212ch.LIZJ
                    java.lang.String r8 = "java/lang/Exception"
                    java.lang.String r2 = "com.huawei.android.util.HwNotchSizeUtil"
                    if (r0 != r3) goto L8c
                    goto L66
                L5c:
                    r2 = move-exception
                    java.lang.String r1 = "isoppcon19scr"
                    java.lang.String r0 = "java/lang/Throwable"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r1, r0, r6)
                L64:
                    r0 = 0
                    goto L51
                L66:
                    java.lang.ClassLoader r0 = com.bytedance.bdp.bdpbase.util.ClassLoaderUtil.getApplicationClassLoader()     // Catch: java.lang.Exception -> L83
                    java.lang.Class r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(r0, r2)     // Catch: java.lang.Exception -> L83
                    java.lang.String r1 = "hasNotchInScreen"
                    java.lang.Class[] r0 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L83
                    java.lang.reflect.Method r1 = r9.getMethod(r1, r0)     // Catch: java.lang.Exception -> L83
                    java.lang.Object[] r0 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L83
                    java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r9, r0)     // Catch: java.lang.Exception -> L83
                    java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> L83
                    boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L83
                    goto L8a
                L83:
                    r1 = move-exception
                    java.lang.String r0 = "ishwcon19scr"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r8, r6)
                    r0 = 0
                L8a:
                    X.C19837212ch.LIZJ = r0
                L8c:
                    int r0 = X.C19837212ch.LIZLLL
                    if (r0 != r3) goto Lc5
                    r0 = 2
                    int[] r3 = new int[r0]
                    r3 = {x00c6: FILL_ARRAY_DATA , data: [0, 0} // fill-array
                    if (r7 == 0) goto Lb8
                    java.lang.ClassLoader r0 = com.bytedance.bdp.bdpbase.util.ClassLoaderUtil.getApplicationClassLoader()     // Catch: java.lang.Exception -> Lb2 java.lang.Throwable -> Lb8
                    java.lang.Class r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(r0, r2)     // Catch: java.lang.Exception -> Lb2 java.lang.Throwable -> Lb8
                    java.lang.String r1 = "getNotchSize"
                    java.lang.Class[] r0 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> Lb2 java.lang.Throwable -> Lb8
                    java.lang.reflect.Method r1 = r2.getMethod(r1, r0)     // Catch: java.lang.Exception -> Lb2 java.lang.Throwable -> Lb8
                    java.lang.Object[] r0 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> Lb2 java.lang.Throwable -> Lb8
                    java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r2, r0)     // Catch: java.lang.Exception -> Lb2 java.lang.Throwable -> Lb8
                    int[] r0 = (int[]) r0     // Catch: java.lang.Exception -> Lb2 java.lang.Throwable -> Lb8
                    r3 = r0
                    goto Lb8
                Lb2:
                    r1 = move-exception
                    java.lang.String r0 = "gnot3si"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r8, r6)
                Lb8:
                    r0 = r3[r10]
                    if (r0 > 0) goto Lc3
                    r0 = 1105199104(0x41e00000, float:28.0)
                    float r0 = X.C496360JRv.LIZIZ(r0)
                    int r0 = (int) r0
                Lc3:
                    X.C19837212ch.LIZLLL = r0
                Lc5:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19837312ci.run():void");
            }

            {
                super("preloadSecrecyConcave", 3145728);
            }
        });
        this.d.LIZ(new AbstractRunnableC484800It1() { // from class: X.0Isw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).preload(this.c.getAppContext().a);
            }

            {
                super("preloadImageService", 3145728);
            }
        });
        this.c.LIZ(new AbstractRunnableC484800It1() { // from class: X.0It3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((DeviceInfoService) this.c.getAppContext().getService(DeviceInfoService.class)).getRealtimeDeviceInfo();
                ((DeviceInfoService) this.c.getAppContext().getService(DeviceInfoService.class)).getRegularDeviceInfo();
            }

            {
                super("preloadCpApiInvokeDeviceInfo", 3145728);
            }
        });
        this.c.LIZ(new AbstractRunnableC484800It1() { // from class: X.0Isz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AppBrandLogger.d("PreloadManager", "preloadClass");
                C484670Iso appContext = this.c.getAppContext();
                List<Class<?>> list = C489570J1s.LIZ;
                appContext.getApplicationContext();
                if (C485420Iu1.LIZ(false, GameSettings.BDP_PRELOAD_CONFIG, GameSettings.BdpPreloadConfig.PRELOAD_CLASS)) {
                    List<String> list2 = C489570J1s.LIZJ;
                    if (!list2.isEmpty()) {
                        C489570J1s.LIZIZ.addAll(list2);
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Iterator<String> it = C489570J1s.LIZIZ.iterator();
                    while (it.hasNext()) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(it.next(), true, ClassLoaderUtil.getApplicationClassLoader());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.pre1.ClassPreloader", "pre", "java/lang/Exception", ProfileManager.VERSION);
                            AppBrandLogger.e("ClassPreloader", "preload", e);
                        }
                    }
                    Iterator<Class<?>> it2 = C489570J1s.LIZ.iterator();
                    while (it2.hasNext()) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(it2.next().getName(), true, ClassLoaderUtil.getApplicationClassLoader());
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.mi.me.m.pre1.ClassPreloader", "pre", "java/lang/Exception", ProfileManager.VERSION);
                            AppBrandLogger.e("ClassPreloader", "preload", e2);
                        }
                    }
                    final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    ((MpTimeLineReporterService) appContext.getService(MpTimeLineReporterService.class)).addPoint("preload_class", new Callable<JSONObject>() { // from class: X.03oL
                        @Override // java.util.concurrent.Callable
                        public final JSONObject call() {
                            return new JSONObject().put("duration", jElapsedRealtime2);
                        }
                    });
                    AppBrandLogger.d("ClassPreloader", Long.valueOf(jElapsedRealtime2));
                }
                Iterator<AppBaseModule> it3 = this.c.getAppContext().m371getRegisteredAppBaseModules().iterator();
                while (it3.hasNext()) {
                    it3.next().preloadClass();
                }
                AppBrandLogger.d("PreloadManager", "preloadClass finish");
            }

            {
                super("preloadClass", 3145728);
            }
        });
        this.d.LIZJ();
        this.c.LIZJ();
    }
}
