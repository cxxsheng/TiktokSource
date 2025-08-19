package com.minigame.merge.miniapp.jsbridge;

import X.C472410IXs;
import X.InterfaceC472470IXy;
import Y.ACallableS0S2101000_11;
import Y.ACallableS398S0100000_11;
import android.content.Context;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.minigame.basic.util.TTGameStuckDetector;
import com.bytedance.minigame.merge.appbase.helium.MediaLoaderImpl;
import com.bytedance.minigame.merge.appbase.i18n.DynamicAppAssetsCompat;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineService;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.MediaLoaderListener;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.MonitorListener;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.OnInitListener;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.unisus.unicorn.LoadScriptSample;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.debugv2.MglJsRuntimeDebugger;
import com.minigame.merge.miniapp.fold.service.IMglFoldScreenService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.streamloader.FileAccessLogger;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.tt.miniapp.IJsRuntimeDebugger;
import com.tt.miniapp.IJsRuntimeProfiler;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JscLoader;
import com.tt.miniapp.jsbridge.JscType;
import com.tt.miniapp.monitor.thread.ThreadMonitor;
import com.tt.miniapp.report.timeline.TLPoint;
import com.tt.miniapp.report.timeline.TLPointCache;
import com.tt.miniapp.util.JsRuntimeErrorReporter;
import com.tt.miniapp.util.ProcessUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS473S0000000_11;
import kotlin.jvm.internal.ALambdaS163S0110000_11;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS24S0202000_11;
import kotlin.jvm.internal.ALambdaS3S2102000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class TMGRuntime extends JsRuntime {
    public static final Lazy<Boolean> LJJIJ;
    public final GameEngineType LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final IMglGameEngineAbility LJFF;
    public final AbsentValue<Throwable> LJI;
    public FrameLayout.LayoutParams LJII;
    public SurfaceView LJIIIIZZ;
    public BdpAppContext LJIIIZ;
    public MglJsRuntimeDebugger LJIIJ;
    public final boolean LJIIJJI;
    public Integer LJIIL;
    public Integer LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public final HashMap<String, Pair<Integer, Long>> LJIILLIIL;
    public long LJIIZILJ;
    public final AbsentValue<Boolean> LJIJ;
    public TTGameStuckDetector LJIJI;
    public InterfaceC472470IXy LJIJJ;
    public final TLPointCache LJIJJLI;
    public MiniAppFileDao LJIL;
    public long LJJ;
    public String LJJI;
    public int LJJIFFI;
    public long LJJII;
    public final AbsentValue<Event> LJJIII;
    public final AbsentValue<Throwable> LJJIIJ;
    public boolean LJJIIJZLJL;
    public final AbsentValue<Throwable> LJJIIZ;
    public boolean LJJIIZI;

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final String getJsCoreFileName() {
        return "tmg-core.js";
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final IJsRuntimeProfiler getProfiler() {
        return null;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final BdpAppContext getAppContext() {
        return this.LJIIIZ;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final IJsRuntimeDebugger getDebugger() {
        return LJFF();
    }

    static {
        new C472410IXs();
        LJJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(338));
    }

    public final MglJsRuntimeDebugger LJFF() {
        BdpAppContext bdpAppContext = this.LJIIIZ;
        if (bdpAppContext == null) {
            return null;
        }
        if (this.LJIIJ == null) {
            synchronized (this) {
                if (this.LJIIJ == null) {
                    this.LJIIJ = new MglJsRuntimeDebugger(bdpAppContext, this);
                }
            }
        }
        return this.LJIIJ;
    }

    public final SurfaceView LJIIIIZZ() {
        BdpLogger.i("TMGRuntime", "mgl--- obtain mSurfaceView");
        if (this.LJIIIIZZ == null) {
            LJI(false);
        }
        SurfaceView surfaceView = this.LJIIIIZZ;
        Intrinsics.checkNotNull(surfaceView);
        return surfaceView;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void jscQuit() {
        this.LJFF.cleanup();
        ThreadMonitor.removeLooper(this.LJIIIZ, "JSC");
        MglJsRuntimeDebugger mglJsRuntimeDebugger = this.LJIIJ;
        if (mglJsRuntimeDebugger != null) {
            mglJsRuntimeDebugger.destroy();
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void loadCoreJsStart() {
        TLPointCache tLPointCache = this.LJIJJLI;
        TLPoint tLPoint = new TLPoint("load_coreJs_begin");
        tLPoint.extra = new ACallableS398S0100000_11(this, 4);
        tLPointCache.addPoint(tLPoint);
    }

    public final Chain<Event> LJIIJJI() {
        synchronized (this.LJJIII) {
            AbsentValue<Event>.Value<Event> value = this.LJJIII.getValue();
            if (value != null) {
                return Chain.Companion.simple(value.getV());
            }
            return Chain.Companion.create().joinIfAbsent(this.LJJIII, new ALambdaS948S0100000_11(this, 426));
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final JscLoader createJscLoader() {
        if (this.LIZJ) {
            BdpLogger.i("TMGRuntime", "create sc jsLoader");
            Object objCreateStarkJsLoader = ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).createStarkJsLoader(this.context, this);
            Intrinsics.checkNotNull(objCreateStarkJsLoader, "null cannot be cast to non-null type com.tt.miniapp.jsbridge.JscLoader");
            return (JscLoader) objCreateStarkJsLoader;
        }
        BdpLogger.i("TMGRuntime", "create normal jsLoader");
        return super.createJscLoader();
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final Chain<Event> jscReady() {
        if (!this.LIZIZ) {
            return super.jscReady();
        }
        if (this.LJIJ.getValue() != null) {
            return super.jscReady();
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        return chainCreate.waitIfAbsent(this.LJIJ).join(new ALambdaS948S0100000_11(this, 424));
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void release() {
        BdpLogger.d("TMGRuntime", "GameRuntimeCache jsRuntime release");
        if (!isReleased().get()) {
            this.LJFF.destroyEngineInstance();
        }
        MglJsRuntimeDebugger mglJsRuntimeDebugger = this.LJIIJ;
        if (mglJsRuntimeDebugger != null) {
            mglJsRuntimeDebugger.disconnect();
        }
        TTGameStuckDetector tTGameStuckDetector = this.LJIJI;
        if (tTGameStuckDetector != null) {
            tTGameStuckDetector.destroy();
        }
        LJIIJ(null);
        LJIIIZ(null);
        super.release();
    }

    public final void LJIIJ(TTGameStuckDetector tTGameStuckDetector) {
        if (this.LJJIIZI && tTGameStuckDetector != null) {
            tTGameStuckDetector.startDetect();
        }
        this.LJIJI = tTGameStuckDetector;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final Function1<ObjectSerializer, Unit> getInitV8Env(BaseBundleModel baseBundle) {
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        return MiniGameV8Env.LIZ(baseBundle, this.LIZJ, this.LIZLLL);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final JSONObject getRuntimeV8Env(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return MiniGameV8Env.LIZIZ(appContext);
    }

    public final void LJIIIZ(InterfaceC472470IXy interfaceC472470IXy) {
        if (this.LJJIIZI && interfaceC472470IXy != null) {
            BdpLogger.d("TMGRuntime", "firstFramePaint, callback");
            interfaceC472470IXy.firstPaintCallback();
        }
        this.LJIJJ = interfaceC472470IXy;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void jscFatal(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS187S1100000_11(this, msg, 9));
    }

    public final void starkPrint(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpLogger.i("StarkLog", msg);
    }

    public final void bindAppContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LJIIIZ = appContext;
        logInfo("TMGRuntime", "bindAppContext");
        MglJsRuntimeDebugger mglJsRuntimeDebuggerLJFF = LJFF();
        if (mglJsRuntimeDebuggerLJFF != null) {
            mglJsRuntimeDebuggerLJFF.setup();
        }
        this.jsBridge.bindAppContext(appContext);
        this.LJFF.bindAppContext(appContext);
        jscReady().certain(new ALambdaS998S0100000_11(this, 37)).start();
    }

    public final synchronized void bindMiniFileDao(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        if (Intrinsics.areEqual(this.LJIL, fileDao)) {
            return;
        }
        if (this.LJIL != null && this.LJIIIZ != null) {
            throw new Exception("can not rebound fileDao!");
        }
        this.LJIL = fileDao;
        getJscLoader().bindFileDao(fileDao);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void exeJscRunError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        JsRuntimeErrorReporter jsRuntimeErrorReporter = JsRuntimeErrorReporter.getInstance();
        BdpAppContext bdpAppContext = this.LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("js context run fail: ");
        sb.append(e);
        jsRuntimeErrorReporter.report(bdpAppContext, StringBuilderCache.release(sb), "unCaughtScriptError");
    }

    public final void finishProcessOrMiniApp(String str) {
        if (ProcessUtils.isMainProcess(this.context)) {
            BdpAppContext bdpAppContext = this.LJIIIZ;
            if (bdpAppContext != null) {
                ThreadMonitor.removeLooper(bdpAppContext, "JSC");
                ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.JS_ENGINE_FAILURE, str);
                return;
            }
            return;
        }
        ProcessUtils.killCurrentMiniAppProcess();
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void loadCoreJs(JsScopedContext ctx) throws Exception {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        JsEngine mJsEngine = getMJsEngine();
        if (mJsEngine != null) {
            final BdpHandler mJsThreadHandler = getMJsThreadHandler();
            if (mJsThreadHandler != null) {
                mJsEngine.run(new JsEngine.ScopeCallback() { // from class: X.0IXx
                    @Override // com.he.jsbinding.JsEngine.ScopeCallback
                    public final void run(JsScopedContext jsScopedContext) {
                        this.LIZ.LJFF.setHandler(mJsThreadHandler);
                        TMGRuntime tMGRuntime = this.LIZ;
                        tMGRuntime.LJFF.setup(tMGRuntime.context, tMGRuntime.getJsEnv());
                    }
                });
                super.loadCoreJs(ctx);
                return;
            }
            throw new Exception("Impossible, jsHandler is null!");
        }
        throw new Exception("Impossible, JsEngine is null!");
    }

    public final void LJII(BdpAppContext bdpAppContext) {
        if (bdpAppContext != null && !this.LJIILL) {
            FrameLayout.LayoutParams foldScreenLayout = ((IMglFoldScreenService) BdpManager.getInst().getService(IMglFoldScreenService.class)).getFoldScreenLayout(bdpAppContext);
            if (foldScreenLayout != null) {
                this.LJII = foldScreenLayout;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mgl--- layout :width=");
                sb.append(foldScreenLayout.width);
                sb.append(";height=");
                sb.append(foldScreenLayout.height);
                BdpLogger.d("TMGRuntime", StringBuilderCache.release(sb));
            }
            this.LJIILL = true;
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void onJsLoaded(final LoadScriptSample sample) {
        Intrinsics.checkNotNullParameter(sample, "sample");
        super.onJsLoaded(sample);
        final BdpAppContext bdpAppContext = this.LJIIIZ;
        if (bdpAppContext == null) {
            return;
        }
        if (this.LJIIJJI && LJJIJ.getValue().booleanValue()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Runnable runnable = new Runnable() { // from class: X.0IXt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy<Boolean> lazy = TMGRuntime.LJJIJ;
                Lazy<Boolean> lazy2 = TMGRuntime.LJJIJ;
                if (!lazy2.getValue().booleanValue()) {
                    FileAccessLogger fileAccessLogger = (FileAccessLogger) bdpAppContext.getService(FileAccessLogger.class);
                    LoadScriptSample loadScriptSample = sample;
                    fileAccessLogger.logFileAccess(loadScriptSample.path, loadScriptSample.start);
                }
                if (!lazy2.getValue().booleanValue()) {
                    MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) bdpAppContext.getService(MpTimeLineReporterService.class);
                    ACallableS398S0100000_11 aCallableS398S0100000_11 = new ACallableS398S0100000_11(sample, 5);
                    mpTimeLineReporterService.addPoint("v8_load_script_begin", this.getTimelineType(), sample.start, 0L, aCallableS398S0100000_11, false);
                    mpTimeLineReporterService.addPoint("get_file_content_from_ttpkg_begin", this.getTimelineType(), sample.start, 0L, aCallableS398S0100000_11, false);
                    mpTimeLineReporterService.addPoint("v8_load_script_end", this.getTimelineType(), sample.end, 0L, aCallableS398S0100000_11, false);
                }
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportLoadScript path:");
        sb.append(sample.path);
        sb.append(",offsetMs:");
        sb.append(sample.start - jCurrentTimeMillis);
        sb.append(",loadDurMs:");
        sb.append(sample.end - sample.start);
        sb.append('.');
        builder.trace(StringBuilderCache.release(sb));
        builder.onLogic();
        builder.runnable(runnable);
        builder.start();
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final Chain<Event> prepareEnv(BdpAppContext appContext) {
        int i;
        boolean z;
        MiniAppFileDao miniAppFileDao;
        MiniAppMetaInfo miniAppMetaInfo;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        MetaInfo metaInfo = appContext.getAppInfo().getMetaInfo();
        if (metaInfo != null) {
            i = metaInfo.mixType;
        } else {
            i = 0;
        }
        if (i > 1 || ((miniAppFileDao = this.LJIL) != null && (miniAppMetaInfo = miniAppFileDao.metaInfo) != null && PluginManager.isGamePluginEnable(miniAppMetaInfo.appId))) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            BdpLogger.i("TMGRuntime", "disable game engine plugin");
            return super.prepareEnv(appContext).map(new ALambdaS587S0200000_11(appContext, this, 182));
        }
        BdpLogger.i("TMGRuntime", "enable game engine plugin");
        return Chain.Companion.create().join(new ALambdaS948S0100000_11(this, 425)).join(new ALambdaS587S0200000_11(this, appContext, 183)).map(new ALambdaS587S0200000_11(appContext, this, 184));
    }

    public final void LJI(boolean z) {
        SurfaceHolder holder;
        if (this.LJIIIIZZ != null) {
            return;
        }
        BdpLogger.d("TMGRuntime", "mgl--- init mSurfaceView");
        SurfaceView surfaceView = new SurfaceView(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
        this.LJIIIIZZ = surfaceView;
        surfaceView.setId(R.id.quv);
        SceneContextHookUtil.setViewInvokePoint(surfaceView, "com.minigame.merge.miniapp.jsbridge.TMGRuntime.initDoraGameView()");
        IMglGameEngineAbility iMglGameEngineAbility = this.LJFF;
        SurfaceView surfaceView2 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(surfaceView2);
        iMglGameEngineAbility.initView(surfaceView2);
        SurfaceView surfaceView3 = this.LJIIIIZZ;
        if (surfaceView3 != null && (holder = surfaceView3.getHolder()) != null) {
            SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0IYy
                public AsyncContext _async_context;

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceDestroyed(SurfaceHolder holder2) {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                    BdpLogger.d("TMGRuntime", "mgl--- surfaceDestroyed");
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceCreated(SurfaceHolder holder2) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                        BdpLogger.d("TMGRuntime", "mgl--- surfaceCreated");
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mgl--- surfaceChanged:width=");
                    sb.append(i2);
                    sb.append(";height=");
                    sb.append(i3);
                    BdpLogger.d("TMGRuntime", StringBuilderCache.release(sb));
                    TMGRuntime tMGRuntime = this.a;
                    if (tMGRuntime.LJIILJJIL) {
                        return;
                    }
                    Integer num = tMGRuntime.LJIIL;
                    Integer num2 = tMGRuntime.LJIILIIL;
                    if (num != null && num2 != null) {
                        if (num.intValue() == i2 && num2.intValue() == i3) {
                            return;
                        }
                        if (num.intValue() == i3 && num2.intValue() == i2) {
                            return;
                        }
                        this.a.LJIILJJIL = true;
                        BdpLogger.d("TMGRuntime", "mgl--- mpSurfaceSizeResult");
                        BdpAppContext bdpAppContext = this.a.LJIIIZ;
                        int iIntValue = num.intValue();
                        int iIntValue2 = num2.intValue();
                        int i4 = C482310Ip0.LIZIZ;
                        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_surface_size", bdpAppContext, null, null);
                        c473260IaPLIZ.LIZ.kv("surface_origin_width", Integer.valueOf(iIntValue));
                        c473260IaPLIZ.LIZ.kv("surface_origin_height", Integer.valueOf(iIntValue2));
                        c473260IaPLIZ.LIZ.kv("surface_width", Integer.valueOf(i2));
                        c473260IaPLIZ.LIZ.kv("surface_height", Integer.valueOf(i3));
                        c473260IaPLIZ.LIZ();
                    }
                }
            };
            CallbackContextCarrier.captureAndSet(callback);
            holder.addCallback(callback);
        }
        SurfaceView surfaceView4 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(surfaceView4);
        Context applicationContext = this.context.getApplicationContext();
        int screenWidth = DevicesUtil.getScreenWidth(applicationContext);
        int screenHeight = DevicesUtil.getScreenHeight(applicationContext);
        Chain chainSimple = Chain.Companion.simple(null);
        chainSimple.runOnAsync();
        chainSimple.joinIfAbsent(this.LJI, new ALambdaS24S0202000_11(this, screenWidth, screenHeight, surfaceView4, 0)).map(new ALambdaS163S0110000_11(z, this, 6)).map((TMGRuntime$initDoraGameView$2) new Function2<Flow, Throwable, Unit>() { // from class: com.minigame.merge.miniapp.jsbridge.TMGRuntime$initDoraGameView$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th) {
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                return Unit.INSTANCE;
            }
        }).start();
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void loadCoreJsEnd(JsScopedContext ctx, Throwable th) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        BdpLogger.d("TMGRuntime", "load coreJs end");
        super.loadCoreJsEnd(ctx, th);
        if (th == null) {
            TLPointCache tLPointCache = this.LJIJJLI;
            TLPoint tLPoint = new TLPoint("load_coreJs_end");
            tLPoint.extra = new ACallableS398S0100000_11(this, 3);
            tLPointCache.addPoint(tLPoint);
        }
    }

    public final Chain<Throwable> LJ(ViewGroup viewGroup, boolean z) {
        Throwable v;
        if (viewGroup != null && z) {
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.trace("addSurfaceView");
            chainCreate.runOnMain();
            return chainCreate.join(new ALambdaS587S0200000_11(this, viewGroup, 181)).certain(AFLambdaS473S0000000_11.get$arr$(15));
        }
        LJIIIIZZ();
        Chain.Companion companion = Chain.Companion;
        AbsentValue<Throwable>.Value<Throwable> value = this.LJI.getValue();
        if (value != null) {
            v = value.getV();
        } else {
            v = null;
        }
        return companion.simple(v);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void publish(String event, String str, int i) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(event, "event");
        BdpLogger.d("TMGRuntime", "invoke publish");
        if (str != null && str.length() > 120) {
            strSubstring = str.substring(0, 120);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsBridge.publish(");
        sb.append(event);
        sb.append("),webId:");
        sb.append(i);
        sb.append(",param:");
        sb.append(strSubstring);
        BdpPool.directRun(StringBuilderCache.release(sb), new ACallableS0S2101000_11(this, i, event, str, 1));
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void sendJscRunError(String str, String str2, int i, int i2) {
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS3S2102000_11(this, str, str2, i, i2, 1));
    }

    public TMGRuntime(Context context, BaseBundleModel baseBundleModel, GameEngineType gameEngineType, boolean z, boolean z2, boolean z3, String str) {
        boolean z4;
        super(context, baseBundleModel, JscType.Tmg.INSTANCE);
        this.LIZ = gameEngineType;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = str;
        this.LJI = new AbsentValue<>();
        if (z) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.LJIIJJI = z4;
        this.LJIILLIIL = new HashMap<>();
        this.LJIJ = new AbsentValue<>();
        this.LJIJJLI = new TLPointCache();
        this.LJJ = -1L;
        this.LJJIII = new AbsentValue<>();
        this.LJJIIJ = new AbsentValue<>();
        this.LJJIIZ = new AbsentValue<>();
        OnInitListener onInitListener = new OnInitListener() { // from class: X.0IXu
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.OnInitListener
            public final void firstPaintCallback() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("firstPaintCallback, isFirstFramePaint=");
                sb.append(this.LIZ.LJJIIZI);
                BdpLogger.d("TMGRuntime", StringBuilderCache.release(sb));
                TMGRuntime tMGRuntime = this.LIZ;
                tMGRuntime.LJJIIZI = true;
                TTGameStuckDetector tTGameStuckDetector = tMGRuntime.LJIJI;
                if (tTGameStuckDetector != null) {
                    tTGameStuckDetector.startDetect();
                }
                InterfaceC472470IXy interfaceC472470IXy = this.LIZ.LJIJJ;
                if (interfaceC472470IXy != null) {
                    interfaceC472470IXy.firstPaintCallback();
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.OnInitListener
            public final void onSetupError(Exception error) throws Exception {
                Intrinsics.checkNotNullParameter(error, "error");
                throw error;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.OnInitListener
            public final void onHandle(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                JsRuntimeErrorReporter jsRuntimeErrorReporter = JsRuntimeErrorReporter.getInstance();
                BdpAppContext bdpAppContext = this.LIZ.LJIIIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uncaughtExceptionHandler ");
                sb.append(msg);
                jsRuntimeErrorReporter.report(bdpAppContext, StringBuilderCache.release(sb), "unCaughtScriptError");
                TTGameStuckDetector tTGameStuckDetector = this.LIZ.LJIJI;
                if (tTGameStuckDetector != null) {
                    tTGameStuckDetector.addUnCaughtJSError();
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.OnInitListener
            public final void maybeGameLoaded(long j, float f) {
                GameTimeline gameTimeline;
                C472450IXw c472450IXw = new C472450IXw();
                c472450IXw.LIZLLL = f;
                c472450IXw.LIZJ = j;
                BdpAppContext bdpAppContext = this.LIZ.LJIIIZ;
                if (bdpAppContext != null && (gameTimeline = (GameTimeline) bdpAppContext.getService(GameTimeline.class)) != null) {
                    gameTimeline.onEngineInteractive(c472450IXw);
                }
            }
        };
        MonitorListener monitorListener = new MonitorListener() { // from class: X.0IZn
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.MonitorListener
            public final void event(String eventName, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C473260IaP c473260IaP = new C473260IaP(eventName, this.LIZ.LJIIIZ, null, null);
                if (map != null) {
                    for (String str2 : map.keySet()) {
                        c473260IaP.LIZIZ(map.get(str2), str2);
                    }
                }
                c473260IaP.LIZ();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.MonitorListener
            public final void monitorLog(String logType, JSONObject jSONObject) {
                SchemaInfo schemeInfo;
                Intrinsics.checkNotNullParameter(logType, "logType");
                BdpAppContext bdpAppContext = this.LIZ.LJIIIZ;
                MetaInfo metaInfo = null;
                if (bdpAppContext != null) {
                    schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
                    metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
                } else {
                    schemeInfo = null;
                }
                BdpAppMonitor.log(schemeInfo, metaInfo, logType, C482950Iq2.LIZIZ(bdpAppContext, schemeInfo, metaInfo, jSONObject));
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.MonitorListener
            public final void monitorEvent(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                C486640Ivz.LIZ(this.LIZ.LJIIIZ, null, serviceName, jSONObject2, jSONObject, jSONObject3);
            }
        };
        BdpLogger.i("TMGRuntime", "init TMGRuntime");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        IMglGameEngineAbility iMglGameEngineAbilityCreateGameEngine = ((IMglGameEngineService) BdpManager.getInst().getService(IMglGameEngineService.class)).createGameEngine(context, gameEngineType);
        iMglGameEngineAbilityCreateGameEngine.setMediaLoaderListener(new MediaLoaderListener() { // from class: X.0IY1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.MediaLoaderListener
            public final void onRequest(boolean z5, boolean z6, MediaLoaderListener.Responder responder) {
                BdpAppContext bdpAppContext = this.LIZ.LJIIIZ;
                if (bdpAppContext != null) {
                    new MediaLoaderImpl(bdpAppContext).onRequest(z5, z6, responder);
                }
            }
        });
        iMglGameEngineAbilityCreateGameEngine.init(this, onInitListener, monitorListener);
        this.LJJ = SystemClock.elapsedRealtime() - jElapsedRealtime;
        this.LJFF = iMglGameEngineAbilityCreateGameEngine;
        if (context != null) {
            DynamicAppAssetsCompat.ensureDynamicFeatureAssets(context, context.getAssets());
        }
    }
}
