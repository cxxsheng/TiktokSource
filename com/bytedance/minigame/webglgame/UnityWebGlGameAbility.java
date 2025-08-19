package com.bytedance.minigame.webglgame;

import X.AbstractC484120Irv;
import X.C021N;
import X.C0HG1;
import X.C0J1Y;
import X.C0J5F;
import X.C0J5K;
import X.C0J9U;
import X.C0JGA;
import X.C0JTV;
import X.C472300IXh;
import X.C473820IbJ;
import X.C484140Irx;
import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextWatcher;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.launch.Restartable;
import com.bytedance.minigame.common.engine.UnityJsEngine;
import com.bytedance.minigame.common.pkg.UnityGamePkgReader;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordManager;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.minigame.webglgame.event.StarkWebGLEvent;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGlRealLauncher;
import com.bytedance.minigame.webglgame.model.UnityJsModel;
import com.bytedance.minigame.webglgame.service.vconsole.VConsoleService;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.monitor.GameInfoTask;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.util.BlankScreenUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.util.TimeMeter;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS80S0200100_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnityWebGlGameAbility extends AbstractC484120Irv implements Restartable, UnityGameWebGLLauncher.StarkWebGLLauncherListener {
    public final BdpAppContext appContext;
    public Bitmap cachedSnapshotBitmap;
    public boolean cpLoadingCompleted;
    public boolean domHasReady;
    public final MiniAppFileDao fileDao;
    public final Function1<Integer, Unit> firstFrameCallback;
    public final C472300IXh gameEngineInfo;
    public volatile boolean hasFirstPaintCallback;
    public boolean isGeneratingSnapshot;
    public boolean isReported;
    public boolean isResume;
    public final Function2<Throwable, TimeMeter, Unit> jsCoreLoadFailed;
    public final Function1<TimeMeter, Unit> jsCoreLoadSuccess;
    public final Function1<TextWatcher, Unit> keyBoardTextChangeListener;
    public final C0J5K rootView;
    public final Object snapshotLock;
    public View snapshotView;
    public UnityJsEngine webGlEngine;

    @Override // X.C0J2A
    public String getRenderType() {
        return "";
    }

    @Override // com.bytedance.minigame.bdp.unitycontainer.launch.Restartable
    public void restart() {
    }

    @Override // X.AbstractC484120Irv
    public BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final boolean getCpLoadingCompleted() {
        return this.cpLoadingCompleted;
    }

    public final boolean getDomHasReady() {
        return this.domHasReady;
    }

    @Override // X.AbstractC484120Irv
    public MiniAppFileDao getFileDao() {
        return this.fileDao;
    }

    @Override // X.AbstractC484120Irv
    public C472300IXh getGameEngineInfo() {
        return this.gameEngineInfo;
    }

    public final boolean getHasFirstPaintCallback() {
        return this.hasFirstPaintCallback;
    }

    public final UnityJsEngine getWebGlEngine() {
        return this.webGlEngine;
    }

    public final boolean isReported() {
        return this.isReported;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onStart() {
        StarkWebGLEvent.INSTANCE.reportEnterEvent();
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onStop() {
        UnityJsEngine unityJsEngine = this.webGlEngine;
        if (unityJsEngine != null) {
            unityJsEngine.onStop();
        }
    }

    private final void clearCacheSnapshot() {
        C0J9U.LJFF(new Runnable() { // from class: com.bytedance.minigame.webglgame.UnityWebGlGameAbility.clearCacheSnapshot.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UnityWebGlGameAbility unityWebGlGameAbility = UnityWebGlGameAbility.this;
                synchronized (unityWebGlGameAbility.snapshotLock) {
                    unityWebGlGameAbility.cachedSnapshotBitmap = null;
                }
            }
        }, ThreadPools.defaults(), true);
    }

    private final int getScreenOrientation() {
        return !getAppContext().getAppInfo().isLandScape() ? 1 : 0;
    }

    public final void addSnapShotView() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 347));
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void doPause() {
        super.doPause();
        UnityJsEngine unityJsEngine = this.webGlEngine;
        if (unityJsEngine != null) {
            unityJsEngine.onPause();
        }
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void doResume() {
        super.doResume();
        UnityJsEngine unityJsEngine = this.webGlEngine;
        if (unityJsEngine != null) {
            unityJsEngine.onResume();
        }
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onPause() {
        this.isResume = false;
        showSnapshot();
        doPause();
    }

    private final void detectBlank() {
        if (!BlankScreenUtil.LIZLLL()) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.bytedance.minigame.webglgame.UnityWebGlGameAbility.detectBlank.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                long jCurrentTimeMillis = System.currentTimeMillis();
                UnityWebGlGameAbility unityWebGlGameAbility = UnityWebGlGameAbility.this;
                if (BlankScreenUtil.LIZJ().LJII == 1) {
                    z = true;
                } else {
                    z = false;
                }
                Bitmap snapshot = unityWebGlGameAbility.getSnapshot(!z);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (snapshot == null) {
                    AbstractC484120Irv.Companion.getClass();
                    BdpLogger.e(AbstractC484120Irv.TAG, "snapshot is null");
                } else {
                    C473820IbJ c473820IbJ = new C473820IbJ(0);
                    c473820IbJ.LJIIIIZZ = jCurrentTimeMillis2;
                    BlankScreenUtil.LIZIZ(UnityWebGlGameAbility.this.getAppContext(), snapshot, jElapsedRealtime, c473820IbJ).certain(new ALambdaS80S0200100_11(UnityWebGlGameAbility.this, c473820IbJ, jCurrentTimeMillis, 2)).start();
                }
            }
        });
    }

    private final void registerServices() {
        getAppContext().registerService(VConsoleService.class, new VConsoleService(getAppContext()));
    }

    private final void showSnapshot() {
        View view = this.snapshotView;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            if (view.getVisibility() != 0) {
                C0J9U.LJFF(new Runnable() { // from class: com.bytedance.minigame.webglgame.UnityWebGlGameAbility.showSnapshot.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Bitmap snapshot = UnityWebGlGameAbility.this.getSnapshot(true);
                        if (snapshot == null) {
                            return;
                        }
                        final BitmapDrawable bitmapDrawable = new BitmapDrawable(UnityWebGlGameAbility.this.getAppContext().getApplicationContext().getResources(), snapshot);
                        final UnityWebGlGameAbility unityWebGlGameAbility = UnityWebGlGameAbility.this;
                        C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.webglgame.UnityWebGlGameAbility.showSnapshot.1.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                UnityWebGlGameAbility unityWebGlGameAbility2 = unityWebGlGameAbility;
                                if (!unityWebGlGameAbility2.isResume) {
                                    View view2 = unityWebGlGameAbility2.snapshotView;
                                    if (view2 != null) {
                                        view2.setBackground(bitmapDrawable);
                                    }
                                    View view3 = unityWebGlGameAbility.snapshotView;
                                    if (view3 != null) {
                                        view3.setVisibility(0);
                                    }
                                }
                            }
                        }, true);
                    }
                }, ThreadPools.defaults(), true);
            }
        }
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onResume() {
        this.isResume = true;
        BdpPool.postMain(100L, new Runnable() { // from class: com.bytedance.minigame.webglgame.UnityWebGlGameAbility.onResume.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view = UnityWebGlGameAbility.this.snapshotView;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = UnityWebGlGameAbility.this.snapshotView;
                if (view2 != null) {
                    view2.setBackground(null);
                }
            }
        });
        doResume();
        clearCacheSnapshot();
    }

    private final void printPackageFileMd5() {
        final String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        final String strName = getAppContext().getAppInfo().getVersionType().name();
        final String version = getAppContext().getAppInfo().getVersion();
        BdpPool.runOnAsyncIfMain(new Function0<Unit>() { // from class: com.bytedance.minigame.webglgame.UnityWebGlGameAbility.printPackageFileMd5.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws Throwable {
                FileInputStream fileInputStream;
                String strLIZIZ;
                String packageDir = StarkWebGLPaths.INSTANCE.getPackageDir(appId, strName, version);
                JSONObject jSONObject = new JSONObject();
                File[] fileArrListFiles = new File(packageDir).listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        String name = file.getName();
                        byte[] bArr = new byte[1024];
                        FileInputStream fileInputStream2 = null;
                        try {
                            try {
                                fileInputStream = new FileInputStream(file);
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = null;
                                if (0 != 0) {
                                }
                                throw th;
                            }
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            while (true) {
                                int i = fileInputStream.read(bArr);
                                if (i <= 0) {
                                    break;
                                }
                                messageDigest.update(bArr, 0, i);
                            }
                            strLIZIZ = C0HG1.LIZIZ(messageDigest.digest());
                            try {
                                fileInputStream.close();
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.mi.me.min1.ubasicbase.uc.ut.md54", "md5File", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                        } catch (Exception e3) {
                            e = e3;
                            fileInputStream2 = fileInputStream;
                            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.ut.md54", "md5File", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            if (fileInputStream2 != null) {
                                try {
                                    fileInputStream2.close();
                                } catch (IOException e4) {
                                    CatcherTrace.reportThrowable(e4, "c.mi.me.min1.ubasicbase.uc.ut.md54", "md5File", "java/io/IOException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                                }
                            }
                            strLIZIZ = "";
                            jSONObject.put(name, strLIZIZ);
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                fileInputStream.close();
                                throw th;
                            } catch (IOException e5) {
                                CatcherTrace.reportThrowable(e5, "c.mi.me.min1.ubasicbase.uc.ut.md54", "md5File", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                                throw th;
                            }
                        }
                        jSONObject.put(name, strLIZIZ);
                    }
                }
                AbstractC484120Irv.Companion.getClass();
                String str = AbstractC484120Irv.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("WebGL game ");
                sb.append(appId);
                sb.append(" package \ndir path: ");
                sb.append(packageDir);
                sb.append("\n md5: ");
                sb.append(jSONObject);
                BdpLogger.i(str, StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        });
    }

    public final View createPlaceholderView() {
        View view = new View(getAppContext().getApplicationContext());
        view.setBackgroundColor(R.attr.cacheColorHint);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
        final C0J5K c0j5k = this.rootView;
        if (c0j5k != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: com.bytedance.minigame.webglgame.UnityWebGlGameAbility$createPlaceholderView$1$1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    if (!c0j5k.LJFF() && C0J5F.LIZ(this.getAppContext().getAppInfo().getAppId())) {
                        return true;
                    }
                    return false;
                }
            });
        }
        return view;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onDestroy() {
        UnityJsEngine unityJsEngine = this.webGlEngine;
        if (unityJsEngine != null) {
            unityJsEngine.onDestroy();
        }
        printPackageFileMd5();
        BdpPool.postLogic(new Runnable() { // from class: com.bytedance.minigame.webglgame.UnityWebGlGameAbility.onDestroy.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StarkWebGLPaths starkWebGLPaths = StarkWebGLPaths.INSTANCE;
                String appId = UnityWebGlGameAbility.this.getAppContext().getAppInfo().getAppId();
                if (appId == null) {
                    appId = "";
                }
                starkWebGLPaths.cleanTempDir(appId);
            }
        });
        AbstractC484120Irv.Companion.getClass();
        String str = AbstractC484120Irv.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy - isReportLoadResult: ");
        UnityJsEngine.Companion companion = UnityJsEngine.Companion;
        sb.append(companion.isReportLoadResult());
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (!this.isReported && !companion.isReportLoadResult()) {
            StarkWebGLEvent.INSTANCE.reportLoadCancelEvent(getAppContext());
            this.isReported = true;
        }
    }

    public final void setCpLoadingCompleted(boolean z) {
        this.cpLoadingCompleted = z;
    }

    public final void setDomHasReady(boolean z) {
        this.domHasReady = z;
    }

    public final void setHasFirstPaintCallback(boolean z) {
        this.hasFirstPaintCallback = z;
    }

    public final void setReported(boolean z) {
        this.isReported = z;
    }

    public final void setWebGlEngine(UnityJsEngine unityJsEngine) {
        this.webGlEngine = unityJsEngine;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        UnityJsEngine unityJsEngine = this.webGlEngine;
        if (unityJsEngine != null) {
            unityJsEngine.onWindowFocusChanged(z);
        }
    }

    public final void fpsMonitor(final TMGRuntime tMGRuntime) {
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).postOnJsc("begin fps monitor task", new JsEngine.ScopeCallback() { // from class: com.bytedance.minigame.webglgame.UnityWebGlGameAbility.fpsMonitor.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public void run(JsScopedContext jsScopedContext) {
                C0JGA c0jga = new C0JGA(UnityWebGlGameAbility.this.getAppContext(), Choreographer.getInstance());
                PerformanceService performanceService = (PerformanceService) UnityWebGlGameAbility.this.getAppContext().getService(PerformanceService.class);
                performanceService.setFpsMonitorTask(c0jga);
                if (performanceService.isReportPerformance()) {
                    final GameInfoTask gameInfoTask = new GameInfoTask(UnityWebGlGameAbility.this.getAppContext());
                    ((PerformanceService) UnityWebGlGameAbility.this.getAppContext().getService(PerformanceService.class)).setGameInfoTask(gameInfoTask);
                    final TMGRuntime tMGRuntime2 = tMGRuntime;
                    final UnityWebGlGameAbility unityWebGlGameAbility = UnityWebGlGameAbility.this;
                    tMGRuntime.LJFF.post(new Runnable() { // from class: com.bytedance.minigame.webglgame.UnityWebGlGameAbility$fpsMonitor$1$run$gameInfoCollector$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z = C021N.LIZ;
                            final boolean z2 = C021N.LJ;
                            tMGRuntime2.LJFF.openMonitor();
                            final Handler jsHandler = tMGRuntime2.getJsHandler();
                            if (jsHandler != null) {
                                final TMGRuntime tMGRuntime3 = tMGRuntime2;
                                final GameInfoTask gameInfoTask2 = gameInfoTask;
                                final UnityWebGlGameAbility unityWebGlGameAbility2 = unityWebGlGameAbility;
                                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                booleanRef.element = true;
                                jsHandler.postDelayed(new Runnable() { // from class: com.bytedance.minigame.webglgame.UnityWebGlGameAbility$fpsMonitor$1$run$gameInfoCollector$1$1$1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        String monitorData = tMGRuntime3.LJFF.getMonitorData();
                                        gameInfoTask2.LJFF(monitorData);
                                        boolean zIsBackground = ((ForeBackgroundService) unityWebGlGameAbility2.getAppContext().getService(ForeBackgroundService.class)).isBackground();
                                        if (z2) {
                                            gameInfoTask2.LJFF(monitorData);
                                        } else if (!zIsBackground && !booleanRef.element) {
                                            gameInfoTask2.LJFF(monitorData);
                                        }
                                        booleanRef.element = zIsBackground;
                                        jsHandler.postDelayed(this, 1000L);
                                    }
                                }, 0L);
                            }
                        }
                    });
                }
            }
        });
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public Bitmap getSnapshot(boolean z) {
        long j;
        if (((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).interceptLifecycle()) {
            j = 800;
        } else {
            j = 0;
        }
        return getSnapshot(z, j);
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public boolean onKeyDownInner(int i, KeyEvent keyEvent) {
        return super.onKeyDownInner(i, keyEvent);
    }

    @Override // com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher.StarkWebGLLauncherListener
    public void launchGame(UnityJsModel webGLModel, Map<String, Object> result) {
        Intrinsics.checkNotNullParameter(webGLModel, "webGLModel");
        Intrinsics.checkNotNullParameter(result, "result");
        initWebGlEnv(webGLModel, result);
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void realFinishApp(int i, int i2) {
        if (!C0J1Y.LJFF(i2) && !C0JTV.LIZIZ()) {
            return;
        }
        detectBlank();
    }

    private final void initWebEngine(UnityJsModel unityJsModel, Map<String, Object> map) {
        UnityJsEngine unityJsEngine = new UnityJsEngine(getAppContext(), getFileDao(), this.rootView, getLaunchData());
        unityJsEngine.initJsEngine(unityJsModel, true, map, new ALambdaS948S0100000_11(this, 306), new ALambdaS948S0100000_11(this, 307), this.jsCoreLoadFailed, this.keyBoardTextChangeListener);
        this.webGlEngine = unityJsEngine;
    }

    private final void initWebGlEnv(UnityJsModel unityJsModel, Map<String, Object> map) {
        AbstractC484120Irv.Companion.getClass();
        BdpLogger.i(AbstractC484120Irv.TAG, "webgl game env ready");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(currentActivity, getScreenOrientation());
        }
        registerServices();
        initWebEngine(unityJsModel, map);
    }

    private final Bitmap getSnapshot(boolean z, long j) {
        Bitmap.Config config;
        Bitmap bitmap;
        IMglGameEngineAbility gameEngine;
        IMglGameEngineAbility gameEngine2;
        synchronized (this.snapshotLock) {
            Bitmap bitmap2 = this.cachedSnapshotBitmap;
            if (bitmap2 != null && z) {
                Intrinsics.checkNotNull(bitmap2);
                Bitmap bitmap3 = this.cachedSnapshotBitmap;
                Intrinsics.checkNotNull(bitmap3);
                return bitmap2.copy(bitmap3.getConfig(), true);
            }
            Bitmap bitmapCopy = null;
            if (!this.isGeneratingSnapshot) {
                this.isGeneratingSnapshot = true;
                UnityJsEngine unityJsEngine = this.webGlEngine;
                if (unityJsEngine != null) {
                    gameEngine = unityJsEngine.getGameEngine();
                } else {
                    gameEngine = null;
                }
                if (gameEngine == null && ((GameTimeline) getAppContext().getService(GameTimeline.class)).isPerformanceTest()) {
                    return null;
                }
                UnityJsEngine unityJsEngine2 = this.webGlEngine;
                if (unityJsEngine2 != null && (gameEngine2 = unityJsEngine2.getGameEngine()) != null) {
                    gameEngine2.post(new Runnable() { // from class: com.bytedance.minigame.webglgame.UnityWebGlGameAbility$getSnapshot$1$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Bitmap bitmapScreenshot = null;
                            try {
                                if (Build.VERSION.SDK_INT >= 26) {
                                    UnityJsEngine webGlEngine = this.this$0.getWebGlEngine();
                                    if (webGlEngine != null) {
                                        bitmapScreenshot = webGlEngine.screenshot(0);
                                    }
                                } else {
                                    UnityJsEngine webGlEngine2 = this.this$0.getWebGlEngine();
                                    if (webGlEngine2 != null) {
                                        bitmapScreenshot = webGlEngine2.screenshot(1);
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.mi.web4.UnityWebGlGameAbility$getSnapshot$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                AbstractC484120Irv.Companion.getClass();
                                BdpLogger.e(AbstractC484120Irv.TAG, "getSnapshot", th);
                            }
                            UnityWebGlGameAbility unityWebGlGameAbility = this.this$0;
                            synchronized (unityWebGlGameAbility.snapshotLock) {
                                unityWebGlGameAbility.cachedSnapshotBitmap = bitmapScreenshot;
                                unityWebGlGameAbility.isGeneratingSnapshot = false;
                                unityWebGlGameAbility.snapshotLock.notifyAll();
                            }
                        }
                    });
                    this.snapshotLock.notifyAll();
                }
            }
            try {
                this.snapshotLock.wait(j);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.web4.uni16", "gsn", "java/lang/InterruptedException", ProfileManager.VERSION);
                AbstractC484120Irv.Companion.getClass();
                BdpLogger.e(AbstractC484120Irv.TAG, "getSnapshot", e);
            }
            Bitmap bitmap4 = this.cachedSnapshotBitmap;
            if (bitmap4 != null && (config = bitmap4.getConfig()) != null && (bitmap = this.cachedSnapshotBitmap) != null) {
                bitmapCopy = bitmap.copy(config, true);
            }
            return bitmapCopy;
        }
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onCreate(SchemaInfo schemaInfo, LaunchData launchData) {
        UnityGameWebGlRealLauncher unityGameWebGlRealLauncher;
        boolean z;
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        super.onCreate(schemaInfo, launchData);
        C484140Irx c484140Irx = AbstractC484120Irv.Companion;
        c484140Irx.getClass();
        String str = AbstractC484120Irv.TAG;
        BdpLogger.i(str, "onCreate");
        getMiniGameLoadingService().updateGameLoadProgress(WebGlGameLoadingState.META_READY.getProgress());
        setNpthTags("webgl");
        WeakReference<UnityGameWebGlRealLauncher> webGLLauncher = UnityGamePkgReader.INSTANCE.getWebGLLauncher();
        if (webGLLauncher != null && (unityGameWebGlRealLauncher = webGLLauncher.get()) != null) {
            z = false;
        } else {
            unityGameWebGlRealLauncher = new UnityGameWebGlRealLauncher(getAppContext(), getFileDao(), launchData);
            z = true;
        }
        unityGameWebGlRealLauncher.setGameLoadingView(getMiniGameLoadingService());
        unityGameWebGlRealLauncher.setLaunchListener(this);
        if (z) {
            c484140Irx.getClass();
            BdpLogger.i(str, "needStart");
            unityGameWebGlRealLauncher.setAppContext(getAppContext());
            unityGameWebGlRealLauncher.start();
            return;
        }
        c484140Irx.getClass();
        BdpLogger.i(str, "not needStart");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UnityWebGlGameAbility(BdpAppContext appContext, MiniAppFileDao fileDao, C472300IXh gameEngineInfo, C0J5K c0j5k, Function1<? super Integer, Unit> firstFrameCallback, Function1<? super TextWatcher, Unit> keyBoardTextChangeListener, Function1<? super TimeMeter, Unit> jsCoreLoadSuccess, Function2<? super Throwable, ? super TimeMeter, Unit> jsCoreLoadFailed) {
        super(appContext, fileDao, gameEngineInfo);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        Intrinsics.checkNotNullParameter(firstFrameCallback, "firstFrameCallback");
        Intrinsics.checkNotNullParameter(keyBoardTextChangeListener, "keyBoardTextChangeListener");
        Intrinsics.checkNotNullParameter(jsCoreLoadSuccess, "jsCoreLoadSuccess");
        Intrinsics.checkNotNullParameter(jsCoreLoadFailed, "jsCoreLoadFailed");
        this.appContext = appContext;
        this.fileDao = fileDao;
        this.gameEngineInfo = gameEngineInfo;
        this.rootView = c0j5k;
        this.firstFrameCallback = firstFrameCallback;
        this.keyBoardTextChangeListener = keyBoardTextChangeListener;
        this.jsCoreLoadSuccess = jsCoreLoadSuccess;
        this.jsCoreLoadFailed = jsCoreLoadFailed;
        this.snapshotLock = new Object();
        try {
            JsRuntime orThrow = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrThrow();
            Intrinsics.checkNotNull(orThrow, "null cannot be cast to non-null type com.minigame.merge.miniapp.jsbridge.TMGRuntime");
            IMglGameEngineAbility iMglGameEngineAbility = ((TMGRuntime) orThrow).LJFF;
            ((GameRecordManager) getAppContext().getService(GameRecordManager.class)).setGameEngine(iMglGameEngineAbility);
            ((LoadStateManager) getAppContext().getService(LoadStateManager.class)).setCurGameEngine(iMglGameEngineAbility.getEngineType(), iMglGameEngineAbility.version());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.web4.uni16", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            AbstractC484120Irv.Companion.getClass();
            BdpLogger.e(AbstractC484120Irv.TAG, "loadJsRuntime error", th);
        }
    }
}
