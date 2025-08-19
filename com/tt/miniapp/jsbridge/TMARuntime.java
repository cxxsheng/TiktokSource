package com.tt.miniapp.jsbridge;

import X.C0IX7;
import android.content.Context;
import android.util.Log;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.proto.plugin.LoadMetric;
import com.bytedance.unisus.proto.plugin.PackageInfo;
import com.bytedance.unisus.unicorn.LoadScriptSample;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.unicorn.UniApp;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsObject;
import com.he.jsbinding.JsScopedContext;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.IJsRuntimeDebugger;
import com.tt.miniapp.IJsRuntimeProfiler;
import com.tt.miniapp.JsRuntimeDebugger;
import com.tt.miniapp.JsRuntimeProfiler;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.canvas.CanvasRendererService;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.jsbridge.EnumJsType;
import com.tt.miniapp.jsbridge.JscType;
import com.tt.miniapp.jsworker.DisableEvent;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.jsworker.NoPreloadCreateEvent;
import com.tt.miniapp.jsworker.NonsupportEvent;
import com.tt.miniapp.jsworker.PathNonsupport;
import com.tt.miniapp.jsworker.WorkerPrefetchSetting;
import com.tt.miniapp.monitor.thread.ThreadMonitor;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.timeline.LoadTimeLine;
import com.tt.miniapp.report.timeline.TLPoint;
import com.tt.miniapp.report.timeline.TLPointCache;
import com.tt.miniapp.streamloader.FileAccessLogger;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.util.JsRuntimeErrorReporter;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.websocket.JsRuntimeHdtDebugger;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS36S1110000_11;
import kotlin.jvm.internal.ALambdaS3S2102000_11;
import kotlin.jvm.internal.ALambdaS51S2200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TMARuntime extends JsRuntime {
    public static final Companion Companion = new Companion();
    public static final Lazy<Boolean> mCloseJsFileReport$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(547));
    public final boolean debug;
    public final JsRuntimeType jsRuntimeType;
    public BdpAppContext mAppContext;
    public MiniAppFileDao mBindFileDao;
    public final boolean mCloseTimelineJs;
    public final IJsRuntimeDebugger mDebugger;
    public final AbsentValue<Event> mIndustrySdkReadyResult;
    public AbsentValue<JsWorker> mJsWorkerValue;
    public JsRuntimeProfiler mProfiler;
    public final LinkedHashMap<String, PdfEvalInfo> newPdfPkgInfo;
    public final Object pdfLock;
    public final HashSet<String> preloadXPluginInfo;
    public final boolean profileWithoutPreload;
    public final TLPointCache tlPointCache;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JsRuntimeType.values().length];
            try {
                iArr[JsRuntimeType.LIVEINTERACT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.j.TMARuntime$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final TMARuntime create(Context context, BaseBundleModel baseBundleModel, boolean z, boolean z2, String str, JsRuntimeType jsRuntimeType, PreloadEntryType preloadEntryType) {
        return Companion.create(context, baseBundleModel, z, z2, str, jsRuntimeType, preloadEntryType);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void jscSetUp(JsScopedContext ctx, JsObject global) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(global, "global");
    }

    public void loadLynxCoreIfNeeded() {
    }

    public enum JsRuntimeType {
        NORMAL(LiveAudienceAvatarConfig.DEFAULT),
        LIVEINTERACT("liveInteract"),
        MERGELYNX("mergeLynx");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        JsRuntimeType(String str) {
            this.value = str;
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public BdpAppContext getAppContext() {
        return this.mAppContext;
    }

    public final MiniAppFileDao getBindFileDao() {
        return this.mBindFileDao;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public IJsRuntimeDebugger getDebugger() {
        return this.mDebugger;
    }

    public final JsRuntimeType getJsRuntimeType() {
        return this.jsRuntimeType;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public IJsRuntimeProfiler getProfiler() {
        return this.mProfiler;
    }

    private final void setIsAppConnected() {
        runOnJsc("setIsAppConnected", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.TMARuntime.setIsAppConnected.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                jsScopedContext.global().set("IsAppConnected", true);
            }
        });
    }

    public static final class Companion {
        public final boolean getMCloseJsFileReport() {
            return TMARuntime.mCloseJsFileReport$delegate.getValue().booleanValue();
        }

        @JvmStatic
        public final TMARuntime create(Context context, BaseBundleModel baseBundle, boolean z, boolean z2, String preloadId, JsRuntimeType jsRuntimeType, PreloadEntryType entryType) {
            TMARuntime tMARuntime;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
            Intrinsics.checkNotNullParameter(preloadId, "preloadId");
            Intrinsics.checkNotNullParameter(jsRuntimeType, "jsRuntimeType");
            Intrinsics.checkNotNullParameter(entryType, "entryType");
            TLPoint tLPoint = new TLPoint("create_jsEngine_begin");
            BdpPreloadTimelineUtil.jscCreatedStart(preloadId);
            if (jsRuntimeType == JsRuntimeType.MERGELYNX) {
                tMARuntime = ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).createLynxMergeRuntime(z, z2, baseBundle, entryType, preloadId);
                if (tMARuntime == null) {
                    BdpLogger.e("JsRuntime", "createLynxMergeRuntime fail, use normal Runtime");
                    tMARuntime = new TMARuntime(context, baseBundle, z, z2, jsRuntimeType);
                }
            } else {
                tMARuntime = new TMARuntime(context, baseBundle, z, z2, jsRuntimeType);
            }
            tMARuntime.getCreateInfo().setPreloadId(preloadId);
            tMARuntime.getCreateInfo().setEntryType(entryType);
            TLPoint tLPoint2 = new TLPoint("create_jsEngine_end");
            tMARuntime.tlPointCache.addNoClearPoint(tLPoint);
            tMARuntime.tlPointCache.addNoClearPoint(tLPoint2);
            return tMARuntime;
        }
    }

    public final LoadMetric[] getXPluginLoadMetric() {
        LoadMetric[] loadMetricArrPluginLoadMetric;
        UniApp uniApp = getUniApp();
        if (uniApp == null || (loadMetricArrPluginLoadMetric = uniApp.pluginLoadMetric()) == null) {
            return new LoadMetric[0];
        }
        return loadMetricArrPluginLoadMetric;
    }

    public final boolean isIndustrySdkReady() {
        return isJsFileExeSuc(EnumJsType.IndustrySdkService.INSTANCE.toSrcString());
    }

    public final Chain<Throwable> loadIndustrySdk() {
        return exeJsFileIfNot(EnumJsType.IndustrySdkService.INSTANCE.toSrcString(), null, false, null);
    }

    public final JsWorker getBindWorker() {
        AbsentValue<JsWorker>.Value<JsWorker> value = this.mJsWorkerValue.getValue();
        if (value != null) {
            return value.getV();
        }
        return null;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public String getJsCoreFileName() {
        if (WhenMappings.$EnumSwitchMapping$0[this.jsRuntimeType.ordinal()] == 1) {
            return "tma-core-live.js";
        }
        return "tma-core.js";
    }

    public final boolean isBackground() {
        ForeBackgroundService foreBackgroundService;
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null && (foreBackgroundService = (ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class)) != null) {
            return foreBackgroundService.isBackground();
        }
        return false;
    }

    public final boolean isWorkerInjectReady() {
        AbsentValue<JsWorker>.Value<JsWorker> value = this.mJsWorkerValue.getValue();
        if (value != null && value.getV() != null) {
            return true;
        }
        return false;
    }

    private final boolean enableHdtDebugger() {
        if (this.debug || !DebugUtil.debug() || !ChannelUtil.isLocalTest() || !ProcessUtils.isMainProcess() || !KevaSpAopHook.getSharedPreferences(BdpBaseApp.getApplication(), "stark_debug_settings", 0).getBoolean("debug.stark.enable", false)) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void jscQuit() {
        CanvasRendererService canvasRendererService;
        ThreadMonitor.removeLooper(this.mAppContext, "JSC");
        this.mDebugger.destroy();
        JsRuntimeProfiler jsRuntimeProfiler = this.mProfiler;
        if (jsRuntimeProfiler != null) {
            jsRuntimeProfiler.destroy();
        }
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null && (canvasRendererService = (CanvasRendererService) bdpAppContext.getService(CanvasRendererService.class)) != null) {
            canvasRendererService.destroy();
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void loadCoreJsStart() {
        if (!this.debug && !this.profileWithoutPreload) {
            this.mDebugger.setup();
        }
        if (this.profileWithoutPreload) {
            BdpLogger.i("JsRuntime", "profile without preload");
            startProfile();
        }
        TLPointCache tLPointCache = this.tlPointCache;
        TLPoint tLPointBuildLoadCoreJsPoint = LoadTimeLine.buildLoadCoreJsPoint("load_coreJs_begin", getJsCoreFileName());
        Intrinsics.checkNotNullExpressionValue(tLPointBuildLoadCoreJsPoint, "buildLoadCoreJsPoint(Loa…GIN, getJsCoreFileName())");
        tLPointCache.addPoint(tLPointBuildLoadCoreJsPoint);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void release() {
        JsWorker v;
        String uniqueId;
        this.mDebugger.disconnect();
        JsRuntimeProfiler jsRuntimeProfiler = this.mProfiler;
        if (jsRuntimeProfiler != null) {
            jsRuntimeProfiler.disconnect();
        }
        super.release();
        AbsentValue<JsWorker>.Value<JsWorker> value = this.mJsWorkerValue.getValue();
        if (value != null && (v = value.getV()) != null) {
            BdpAppContext bdpAppContext = this.mAppContext;
            if (bdpAppContext == null || (uniqueId = bdpAppContext.getUniqueId()) == null) {
                uniqueId = "";
            }
            v.unRegisterJsBridge(uniqueId);
        }
    }

    public final void startProfile() {
        if (!inJsThread()) {
            BdpLogger.e("JsRuntime", "should only start profile in js thread");
            return;
        }
        BdpLogger.i("JsRuntime", "start profile");
        if (this.mProfiler != null) {
            BdpLogger.w("JsRuntime", "profile already started");
            return;
        }
        JsRuntimeProfiler jsRuntimeProfiler = new JsRuntimeProfiler(this, new ALambdaS895S0100000_11(this, 116));
        jsRuntimeProfiler.setup();
        jsRuntimeProfiler.startProfile(100);
        this.mProfiler = jsRuntimeProfiler;
    }

    public final synchronized Map<String, C0IX7> getUniqueIdFirstReadXPluginFileInfo() {
        MiniAppFileDao bindFileDao = getBindFileDao();
        if (bindFileDao == null) {
            Map<String, C0IX7> mapEmptyMap = Collections.emptyMap();
            Intrinsics.checkNotNullExpressionValue(mapEmptyMap, "emptyMap()");
            return mapEmptyMap;
        }
        ConcurrentHashMap<String, C0IX7> concurrentHashMap = bindFileDao.metaInfo.LJIIIZ().uniqueIdFirstReadXPluginFile;
        synchronized (concurrentHashMap) {
            String str = bindFileDao.metaInfo.curUniqueId;
            LoadMetric[] xPluginLoadMetric = getXPluginLoadMetric();
            ArrayList arrayList = new ArrayList();
            for (LoadMetric loadMetric : xPluginLoadMetric) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('_');
                sb.append(loadMetric.id);
                if (!concurrentHashMap.containsKey(StringBuilderCache.release(sb))) {
                    arrayList.add(loadMetric);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LoadMetric loadMetric2 = (LoadMetric) it.next();
                PackageInfo packageInfo = (PackageInfo) ((Map) bindFileDao.metaInfo.LJJJJJ.getValue()).get(loadMetric2.id);
                if (packageInfo != null) {
                    C0IX7 c0ix7 = new C0IX7(packageInfo, "service.js", "jsc");
                    c0ix7.LJ = loadMetric2.complete;
                    long j = 1000;
                    c0ix7.LJFF = loadMetric2.startUs / j;
                    c0ix7.LJI = loadMetric2.readEndUs / j;
                    c0ix7.LJII = loadMetric2.errMsg;
                    c0ix7.LJIIIIZZ = loadMetric2.async;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append('_');
                    sb2.append(packageInfo.id);
                    concurrentHashMap.put(StringBuilderCache.release(sb2), c0ix7);
                }
            }
        }
        return concurrentHashMap;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public Function1<ObjectSerializer, Unit> getInitV8Env(BaseBundleModel baseBundle) {
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        return V8Env.INSTANCE.initEnv(baseBundle, false, this);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public JSONObject getRuntimeV8Env(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return V8Env.INSTANCE.runtimeEnv(appContext, this);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void jscFatal(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS187S1100000_11(this, msg, 27));
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public File transformSrcToFile(EnumJsType src) {
        Intrinsics.checkNotNullParameter(src, "src");
        if (src instanceof EnumJsType.IndustrySdkService) {
            return MiniAppIndustrySdkManager.getCurIndustrySdkDao().LIZIZ(EnumJsType.IndustrySdkService.INSTANCE.name);
        }
        return super.transformSrcToFile(src);
    }

    private final Chain<Throwable> loadIndustrySdkTask(BdpAppContext bdpAppContext) {
        String startPage;
        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (startPage = schemeInfo.getStartPage()) == null) {
            startPage = "";
        }
        if (PluginFileManager.LJI(startPage)) {
            return loadIndustrySdk();
        }
        return ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).loadMiniAppFileDao().join(new ALambdaS948S0100000_11(this, 567));
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void exeJscRunError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        JsRuntimeErrorReporter jsRuntimeErrorReporter = JsRuntimeErrorReporter.getInstance();
        BdpAppContext bdpAppContext = this.mAppContext;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("js context run fail: ");
        sb.append(e);
        jsRuntimeErrorReporter.report(bdpAppContext, StringBuilderCache.release(sb), "unCaughtScriptError");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("unCaughtScriptError: js context run fail: ");
        sb2.append(e);
        BlankViewUtil.mLastErrorLog = StringBuilderCache.release(sb2);
    }

    public final void finishProcessOrMiniApp(String str) {
        if (ProcessUtils.isMainProcess(this.context)) {
            BdpAppContext bdpAppContext = this.mAppContext;
            if (bdpAppContext != null) {
                ThreadMonitor.removeLooper(bdpAppContext, "JSC");
                ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.JS_ENGINE_FAILURE, str);
                return;
            }
            return;
        }
        ProcessUtils.killCurrentMiniAppProcess();
    }

    public final Chain<Event> industrySdkReady(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        synchronized (this.mIndustrySdkReadyResult) {
            AbsentValue<Event>.Value<Event> value = this.mIndustrySdkReadyResult.getValue();
            if (value != null) {
                return Chain.Companion.simple(value.getV());
            }
            return Chain.Companion.create().joinIfAbsent(this.mIndustrySdkReadyResult, new ALambdaS587S0200000_11(this, appContext, 233));
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public Chain<Event> prepareEnv(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return loadIndustrySdkTask(appContext).join(new ALambdaS948S0100000_11(this, 568)).join(new ALambdaS587S0200000_11(this, appContext, 234)).map(new ALambdaS587S0200000_11(appContext, this, 235));
    }

    public final void bindAppContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.mAppContext = appContext;
        logInfo("JsRuntime", "bindAppContext");
        this.mDebugger.setup();
        this.jsBridge.bindAppContext(appContext);
        setIsAppConnected();
        prepareEnv(appContext).start();
        jscReady().certain(new ALambdaS998S0100000_11(this, 69)).start();
        if (((RemoteDebugManager) appContext.getService(RemoteDebugManager.class)).isProfileWithPreload()) {
            BdpLogger.i("JsRuntime", "profile with preload");
            runOnJsc("profile", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.TMARuntime.bindAppContext.2
                @Override // com.he.jsbinding.JsEngine.ScopeCallback
                public final void run(JsScopedContext jsScopedContext) {
                    TMARuntime.this.startProfile();
                }
            });
        }
    }

    public final synchronized void bindMiniFileDao(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        if (Intrinsics.areEqual(this.mBindFileDao, fileDao)) {
            return;
        }
        if (this.mBindFileDao != null && this.mAppContext != null) {
            throw new Exception("can not rebound fileDao, because has bound app context!");
        }
        this.mBindFileDao = fileDao;
        getJscLoader().bindFileDao(fileDao);
        if (this.mJsWorkerValue.getValue() != null || this.mJsWorkerValue.getError() != null) {
            this.mJsWorkerValue = new AbsentValue<>();
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void onJsLoaded(final LoadScriptSample sample) {
        Intrinsics.checkNotNullParameter(sample, "sample");
        super.onJsLoaded(sample);
        final BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null) {
            return;
        }
        if (this.mCloseTimelineJs && Companion.getMCloseJsFileReport()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Runnable runnable = new Runnable() { // from class: com.tt.miniapp.jsbridge.TMARuntime$onJsLoaded$runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!TMARuntime.Companion.getMCloseJsFileReport()) {
                    FileAccessLogger fileAccessLogger = (FileAccessLogger) bdpAppContext.getService(FileAccessLogger.class);
                    LoadScriptSample loadScriptSample = sample;
                    fileAccessLogger.logFileAccess(loadScriptSample.path, loadScriptSample.start);
                    MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) bdpAppContext.getService(MpTimeLineReporterService.class);
                    final LoadScriptSample loadScriptSample2 = sample;
                    Callable<JSONObject> callable = new Callable() { // from class: com.tt.miniapp.jsbridge.TMARuntime$onJsLoaded$runnable$1$mpExtra$1
                        @Override // java.util.concurrent.Callable
                        public final JSONObject call() {
                            MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                            extraBuilder.kv("file_path", loadScriptSample2.path);
                            return extraBuilder.build();
                        }
                    };
                    int timelineType = this.getTimelineType();
                    mpTimeLineReporterService.addPoint("v8_load_script_begin", timelineType, sample.start, 0L, callable, false);
                    mpTimeLineReporterService.addPoint("get_file_content_from_ttpkg_begin", timelineType, sample.start, 0L, callable, false);
                    mpTimeLineReporterService.addPoint("get_file_content_from_ttpkg_end", timelineType, sample.loadCacheStart, 0L, callable, false);
                    mpTimeLineReporterService.addPoint("v8_load_script_end", timelineType, sample.end, 0L, callable, false);
                }
            }
        };
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LoadScriptSample: ");
            sb.append(sample);
            logInfo("JsRuntime", StringBuilderCache.release(sb));
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reportLoadScript path:");
        sb2.append(sample.path);
        sb2.append(",offsetMs:");
        sb2.append(sample.start - jCurrentTimeMillis);
        sb2.append(",loadDurMs:");
        sb2.append(sample.end - sample.start);
        sb2.append('.');
        builder.trace(StringBuilderCache.release(sb2));
        builder.onLogic();
        builder.runnable(runnable);
        builder.start();
    }

    public final Chain<AbsentValue<JsWorker>> tryBindWorker(String startPagePath) {
        boolean zIsLocalTest;
        IAppInfo appInfo;
        Intrinsics.checkNotNullParameter(startPagePath, "startPagePath");
        if (this.mJsWorkerValue.getError() != null) {
            return Chain.Companion.simple(this.mJsWorkerValue);
        }
        if (!WorkerPrefetchSetting.isWorkerEnable()) {
            this.mJsWorkerValue.setError(new DisableEvent("worker not enable"));
            return Chain.Companion.simple(this.mJsWorkerValue);
        }
        if (this.mJsWorkerValue.getValue() != null) {
            return Chain.Companion.simple(this.mJsWorkerValue);
        }
        String pagePath = AppConfigParser.getPagePath(startPagePath);
        MiniAppFileDao miniAppFileDao = this.mBindFileDao;
        if (miniAppFileDao == null) {
            this.mJsWorkerValue.setError(new Event("mBindFileDao not bound"));
            return Chain.Companion.simple(this.mJsWorkerValue);
        }
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null) {
            zIsLocalTest = appInfo.isLocalTest();
        } else {
            zIsLocalTest = false;
        }
        Chain<N> map = miniAppFileDao.loadAppConfig(pagePath).map(new ALambdaS36S1110000_11(pagePath, this, zIsLocalTest, 7));
        map.trace("tryInjectAndGetWorker");
        return map.joinIfAbsent(this.mJsWorkerValue, new ALambdaS180S1200000_11(this, miniAppFileDao, pagePath, 41)).certain(new ALambdaS998S0100000_11(this, 70));
    }

    public final void handleWorkerPrefetch(final String routeId, final String startPage) {
        final MiniAppFileDao miniAppFileDao;
        final boolean z;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(startPage, "startPage");
        final BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null || (miniAppFileDao = this.mBindFileDao) == null) {
            return;
        }
        AbsentValue<JsWorker>.Value<JsWorker> value = this.mJsWorkerValue.getValue();
        if (value != null && value.getV() != null) {
            z = true;
        } else {
            z = false;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = jCurrentTimeMillis;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = -1L;
        tryBindWorker(AppConfigParser.getPagePath(startPage)).join(new Function2<Flow, AbsentValue<JsWorker>, Chain<Throwable>>() { // from class: com.tt.miniapp.jsbridge.TMARuntime.handleWorkerPrefetch.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Chain<Throwable> invoke(Flow flow, AbsentValue<JsWorker> absentValue) {
                boolean z2;
                JsWorker v;
                Flow join = flow;
                AbsentValue<JsWorker> result = absentValue;
                Intrinsics.checkNotNullParameter(join, "$this$join");
                Intrinsics.checkNotNullParameter(result, "result");
                longRef.element = System.currentTimeMillis();
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (!z && !Intrinsics.areEqual(join.get("has_inject_prelaunch"), Boolean.TRUE)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                booleanRef2.element = z2;
                if (result.getError() != null) {
                    return Chain.Companion.simple(result.getError());
                }
                AbsentValue<JsWorker>.Value<JsWorker> value2 = result.getValue();
                if (value2 != null && (v = value2.getV()) != null) {
                    BdpPreloadTimelineUtil.workerUsed(v.getPreloadId(), routeId);
                    longRef2.element = v.getJsCoreLoadDuration();
                    return v.handlePrefetch(miniAppFileDao, bdpAppContext, this.jsBridge, startPage);
                }
                return Chain.Companion.simple(new Event("impossible"));
            }
        }).certain(new Function3<Flow, Throwable, Throwable, Unit>() { // from class: com.tt.miniapp.jsbridge.TMARuntime.handleWorkerPrefetch.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th, Throwable th2) {
                String stackTraceString;
                Flow certain = flow;
                Throwable th3 = th;
                Throwable th4 = th2;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                if (th3 != null) {
                    th4 = th3;
                }
                long j = longRef.element - jCurrentTimeMillis;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - longRef.element;
                if (th4 instanceof DisableEvent) {
                    stackTraceString = "disable";
                } else if (th4 instanceof NonsupportEvent) {
                    stackTraceString = "nonsupport";
                } else if (th4 instanceof NoPreloadCreateEvent) {
                    stackTraceString = "notPreload";
                } else if (th4 instanceof PathNonsupport) {
                    stackTraceString = "pathNonsupport";
                } else if (th4 != null) {
                    stackTraceString = Log.getStackTraceString(th4);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "{\n                    Lo…ng(err)\n                }");
                } else {
                    stackTraceString = "success";
                }
                ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).workerEvalResult(routeId, longRef.element, j, booleanRef.element, longRef2.element, jCurrentTimeMillis2, stackTraceString);
                if (th4 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#handlePrefetch (catch error) appId=");
                    sb.append(miniAppFileDao.metaInfo.appId);
                    BdpLogger.e("JsRuntime", StringBuilderCache.release(sb), th4);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#handlePrefetch (success) appId=");
                    sb2.append(miniAppFileDao.metaInfo.appId);
                    BdpLogger.i("JsRuntime", StringBuilderCache.release(sb2));
                }
                return Unit.INSTANCE;
            }
        }).start();
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void loadCoreJsEnd(JsScopedContext ctx, Throwable th) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        super.loadCoreJsEnd(ctx, th);
        if (th == null) {
            TLPointCache tLPointCache = this.tlPointCache;
            TLPoint tLPointBuildLoadCoreJsPoint = LoadTimeLine.buildLoadCoreJsPoint("load_coreJs_end", getJsCoreFileName());
            Intrinsics.checkNotNullExpressionValue(tLPointBuildLoadCoreJsPoint, "buildLoadCoreJsPoint(Loa…END, getJsCoreFileName())");
            tLPointCache.addPoint(tLPointBuildLoadCoreJsPoint);
        }
        try {
            if ((DebugUtil.debug() || DebugUtil.isLocalTest()) && isHelSDk() == null) {
                ctx.eval("'hel' in globalThis", (String) null);
                setHelSDk(Boolean.valueOf(ctx.popBoolean()));
            } else {
                setHelSDk(Boolean.FALSE);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.j.tma9", "locorjsend", "java/lang/Exception", ProfileManager.VERSION);
            setHelSDk(Boolean.FALSE);
        }
    }

    public final Chain<Throwable> preloadInjectWorker(final MiniAppFileDao fileDao, String pagePath, String preloadId) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Chain<AppConfig> chainLoadAppConfig = fileDao.loadAppConfig(pagePath);
        chainLoadAppConfig.postOnIO();
        return chainLoadAppConfig.join(new ALambdaS51S2200000_11(pagePath, fileDao, preloadId, this, 12)).certain(new Function3<Flow, Throwable, Throwable, Throwable>() { // from class: com.tt.miniapp.jsbridge.TMARuntime.preloadInjectWorker.2
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Throwable invoke(Flow flow, Throwable th, Throwable th2) {
                Flow certain = flow;
                Throwable th3 = th;
                Throwable th4 = th2;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                if (th3 == null) {
                    th3 = th4;
                }
                if (th3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#preloadInjectWorker (catch error) appId:");
                    sb.append(fileDao.metaInfo.appId);
                    BdpLogger.e("JsWorker", StringBuilderCache.release(sb), th3);
                    return th3;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#preloadInjectWorker (success) appId:");
                sb2.append(fileDao.metaInfo.appId);
                BdpLogger.i("JsWorker", StringBuilderCache.release(sb2));
                return th3;
            }
        });
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void publish(final String event, final String str, final int i) {
        String strRelease;
        String strSubstring;
        Intrinsics.checkNotNullParameter(event, "event");
        final BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("publish:");
            sb.append(event);
            sb.append(" app context has not bind. isReleased:");
            sb.append(isReleased());
            BdpLogger.e("important_key_log", StringBuilderCache.release(sb));
            return;
        }
        if (BdpTrace.ENABLE) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("JsBridge.publish(");
            sb2.append(event);
            sb2.append("),webId:");
            sb2.append(i);
            sb2.append(",param:");
            if (str != null && str.length() > 120) {
                strSubstring = str.substring(0, 120);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = str;
            }
            sb2.append(strSubstring);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        BdpPool.directRun(strRelease, new Callable() { // from class: com.tt.miniapp.jsbridge.TMARuntime.publish.1
            @Override // java.util.concurrent.Callable
            public final Void call() {
                try {
                    ((WebViewManager) bdpAppContext.getService(WebViewManager.class)).publish(i, event, str);
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.j.TMARuntime$publish$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                    return null;
                }
            }
        });
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public void sendJscRunError(String str, String str2, int i, int i2) throws JSONException {
        BdpAppContext bdpAppContext;
        PageTimeline pageTimeline;
        RuntimeContextLogService runtimeContextLogService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unCaughtScriptError: js context run fail: ");
        sb.append(str);
        BlankViewUtil.mLastErrorLog = StringBuilderCache.release(sb);
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS3S2102000_11(this, str, str2, i, i2, 2));
        if ((Intrinsics.areEqual(str2, "QUIT_JSC_STACK") || Intrinsics.areEqual(str2, "QUIT_LYNX_RUNTIME_ERROR")) && (bdpAppContext = this.mAppContext) != null && (pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class)) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", str2);
            jSONObject.put("timestamp", System.currentTimeMillis());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("params", jSONObject2);
            jSONObject2.put("err_msg", str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject.put("common", jSONObject3);
            jSONObject3.put("na_diagnose_type", "jsc_quit");
            pageTimeline.diagnosePointEvent(pageTimeline.getCurRouteId(), jSONObject);
        }
        BdpAppContext bdpAppContext2 = this.mAppContext;
        if (bdpAppContext2 != null && (runtimeContextLogService = (RuntimeContextLogService) bdpAppContext2.getService(RuntimeContextLogService.class)) != null) {
            runtimeContextLogService.jsErrorExtra(str, str2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMARuntime(Context context, BaseBundleModel baseBundle, boolean z, boolean z2, JsRuntimeType jsRuntimeType) {
        IJsRuntimeDebugger jsRuntimeDebugger;
        boolean z3;
        super(context, baseBundle, JscType.Tma.INSTANCE);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        Intrinsics.checkNotNullParameter(jsRuntimeType, "jsRuntimeType");
        this.debug = z;
        this.profileWithoutPreload = z2;
        this.jsRuntimeType = jsRuntimeType;
        if (enableHdtDebugger()) {
            jsRuntimeDebugger = new JsRuntimeHdtDebugger(this);
        } else {
            jsRuntimeDebugger = new JsRuntimeDebugger(this);
        }
        this.mDebugger = jsRuntimeDebugger;
        if (!z && !ChannelUtil.isLocalTest()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.mCloseTimelineJs = z3;
        this.tlPointCache = new TLPointCache();
        this.newPdfPkgInfo = new LinkedHashMap<>(0, 0.75f, true);
        this.preloadXPluginInfo = new HashSet<>();
        this.pdfLock = new Object();
        this.mIndustrySdkReadyResult = new AbsentValue<>();
        this.mJsWorkerValue = new AbsentValue<>();
    }
}
