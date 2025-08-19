package com.tt.miniapp.monitor.performance;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.graphics.GraphicsMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.CommonEventHelper;
import com.tt.miniapp.monitor.performance.PerfDataPacker;
import com.tt.miniapp.monitor.performance.task.BaseMonitorTask;
import com.tt.miniapp.monitor.performance.task.BatteryMonitorTask;
import com.tt.miniapp.monitor.performance.task.CpuMonitorTask;
import com.tt.miniapp.monitor.performance.task.FpsMonitorTask;
import com.tt.miniapp.monitor.performance.task.GpuMonitorTask;
import com.tt.miniapp.monitor.performance.task.MemoryMonitorTask;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PerfMonitor {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public boolean mDebugMode;
    public FpsMonitorTask mFpsMonitorTask;
    public Handler mHandler;
    public InnerPerformanceListener mInnerListener;
    public PerformanceEntity.RouteRenderInfo mLastRouteRender;
    public CopyOnWriteArrayList<PerfMonitorListener> mListeners;
    public final List<LongTaskEntity> mLongTaskList;
    public volatile boolean mLongTaskMonitoring;
    public final MonitorConfig mMonitorConfig;
    public int mMonitorState;
    public PerfDataPacker mPacker;
    public PerformanceEntity mPerformanceEntity;
    public final List<BaseMonitorTask> mPollingTaskList;
    public final HashMap<Integer, Integer> mScrollFpsCollectCount;
    public PerformanceSettingEntity mSettingsEntity;
    public final ConcurrentHashMap<Integer, WebPerfRecord> mWebPerfRecord;

    public static final class Companion {
    }

    public interface InnerPerformanceListener {
        void onPerfData(Object obj);
    }

    public enum MonitorType {
        CPU,
        MEM,
        GPU,
        FPS,
        BATTERY,
        WEBVIEW,
        ANY
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MonitorType.values().length];
            try {
                iArr[MonitorType.CPU.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.mon.pe.PerfMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[MonitorType.MEM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.mon.pe.PerfMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[MonitorType.FPS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.mon.pe.PerfMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[MonitorType.GPU.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.mon.pe.PerfMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[MonitorType.BATTERY.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.m.mon.pe.PerfMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[MonitorType.WEBVIEW.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.tt.m.mon.pe.PerfMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[MonitorType.ANY.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.tt.m.mon.pe.PerfMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class LongTaskEntity {
        public long duration;

        public final long getDuration() {
            return this.duration;
        }

        public final void setDuration(long j) {
            this.duration = j;
        }

        public LongTaskEntity(long j) {
            this.duration = j;
        }
    }

    public static final class MonitorConfig {
        public boolean batteryCollect;
        public boolean cpuCollect;
        public boolean fpsCollect;
        public boolean gpuCollect;
        public boolean mHitSample;
        public boolean memCollect;
        public boolean webviewCollect;

        public final boolean getBatteryCollect() {
            return this.batteryCollect;
        }

        public final boolean getCpuCollect() {
            return this.cpuCollect;
        }

        public final boolean getFpsCollect() {
            return this.fpsCollect;
        }

        public final boolean getGpuCollect() {
            return this.gpuCollect;
        }

        public final boolean getMHitSample() {
            return this.mHitSample;
        }

        public final boolean getMemCollect() {
            return this.memCollect;
        }

        public final boolean getWebviewCollect() {
            return this.webviewCollect;
        }

        public final boolean any() {
            if (!this.memCollect && !this.cpuCollect && !this.gpuCollect && !this.batteryCollect && !this.fpsCollect && !this.webviewCollect) {
                return false;
            }
            return true;
        }

        public final void setBatteryCollect(boolean z) {
            this.batteryCollect = z;
        }

        public final void setCpuCollect(boolean z) {
            this.cpuCollect = z;
        }

        public final void setFpsCollect(boolean z) {
            this.fpsCollect = z;
        }

        public final void setGpuCollect(boolean z) {
            this.gpuCollect = z;
        }

        public final void setMHitSample(boolean z) {
            this.mHitSample = z;
        }

        public final void setMemCollect(boolean z) {
            this.memCollect = z;
        }

        public final void setWebviewCollect(boolean z) {
            this.webviewCollect = z;
        }
    }

    public enum MonitorScene {
        DEFAULT("default"),
        SCROLL("scroll"),
        SCROLL_X_SCREEN("xscreen"),
        NAVIGATE_TO("route:navigateTo");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        MonitorScene(String str) {
            this.value = str;
        }
    }

    public final PerformanceEntity getLastPerformanceLog() {
        return this.mPerformanceEntity;
    }

    public final void openDebugMode() {
        this.mDebugMode = true;
        startMonitor();
    }

    public final void closeDebugMode() {
        if (!this.mMonitorConfig.any()) {
            stopMonitor();
        }
        this.mDebugMode = false;
    }

    public final double getLastCpuRate() {
        PerfDataPacker perfDataPacker = this.mPacker;
        if (perfDataPacker != null) {
            return perfDataPacker.getLastCpuRate();
        }
        return 0.0d;
    }

    public final long getLastMemoryPss() {
        PerfDataPacker perfDataPacker = this.mPacker;
        if (perfDataPacker != null) {
            return perfDataPacker.getLastMemoryPss();
        }
        return 0L;
    }

    public final void stopMonitorFps() {
        if (!checkState(MonitorType.FPS)) {
            return;
        }
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 585));
    }

    public final PerformanceSettingEntity getSettingConfig() {
        PerformanceSettingEntity performanceSettingEntity = this.mSettingsEntity;
        if (performanceSettingEntity == null) {
            JSONObject jSONObject = SettingsDAO.getJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Settings.BDP_MONITOR_CONFIG);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            PerformanceSettingEntity performanceSettingEntityCreate = PerformanceSettingEntity.Companion.create(jSONObject);
            this.mSettingsEntity = performanceSettingEntityCreate;
            return performanceSettingEntityCreate;
        }
        return performanceSettingEntity;
    }

    public final void startMonitor() {
        initIfNeeded();
        synchronized (this) {
            if (this.mMonitorState != 2 && checkState(MonitorType.ANY)) {
                this.mMonitorState = 2;
                if (this.mMonitorConfig.getGpuCollect() && !GraphicsMonitor.isStart()) {
                    GraphicsMonitor.start();
                }
                Handler handler = this.mHandler;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.tt.miniapp.monitor.performance.PerfMonitor.startMonitor.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            PerfMonitor perfMonitor = PerfMonitor.this;
                            synchronized (perfMonitor.mPollingTaskList) {
                                Iterator<T> it = perfMonitor.mPollingTaskList.iterator();
                                while (it.hasNext()) {
                                    ((BaseMonitorTask) it.next()).collect(MonitorScene.DEFAULT);
                                }
                            }
                        }
                    });
                }
            }
        }
    }

    public final void stopMonitor() {
        synchronized (this) {
            if (this.mMonitorState == 2 && checkState(MonitorType.ANY)) {
                this.mMonitorState = 3;
                Handler handler = this.mHandler;
                if (handler != null) {
                    QmiHandler.removeCallbacksAndMessages2(handler, null);
                }
                if (GraphicsMonitor.isStart() && this.mMonitorConfig.getGpuCollect()) {
                    GraphicsMonitor.stop();
                }
            }
        }
    }

    private final void initMonitorConfig() {
        boolean z;
        boolean z2;
        PerformanceSettingEntity settingConfig = getSettingConfig();
        double d = settingConfig.filterRate;
        int iNextInt = new SecureRandom().nextInt(100);
        boolean z3 = false;
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("filterRate:");
            sb.append(d);
            BdpLogger.d("PerfMonitor", StringBuilderCache.release(sb));
        }
        if (iNextInt < d * 100) {
            z = true;
        } else {
            z = false;
        }
        if (DebugUtil.isLocalTest()) {
            z = true;
        }
        MonitorConfig monitorConfig = this.mMonitorConfig;
        if (!settingConfig.memCollect && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        monitorConfig.setMemCollect(z2);
        if (settingConfig.cpuCollect || z) {
            z3 = true;
        }
        monitorConfig.setCpuCollect(z3);
        monitorConfig.setGpuCollect(z);
        monitorConfig.setBatteryCollect(z);
        monitorConfig.setFpsCollect(z);
        monitorConfig.setMHitSample(z);
        monitorConfig.setWebviewCollect(z);
    }

    public final void release() {
        synchronized (this) {
            if (this.mMonitorState == 4) {
                return;
            }
            this.mMonitorState = 4;
            try {
                Handler handler = this.mHandler;
                if (handler != null) {
                    QmiHandler.removeCallbacksAndMessages2(handler, null);
                }
                synchronized (this.mScrollFpsCollectCount) {
                    this.mScrollFpsCollectCount.clear();
                }
                synchronized (this.mPollingTaskList) {
                    this.mPollingTaskList.clear();
                }
                this.mWebPerfRecord.clear();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.mon.pe.per36", "rel", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("PerfMonitor", "release monitor fail:", e);
            }
        }
    }

    private final void initIfNeeded() {
        synchronized (this) {
            if (!checkState(MonitorType.ANY)) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("PerfMonitor", "unsatisfied state");
                }
                return;
            }
            if (this.mMonitorState != 0) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("PerfMonitor", "monitor has init");
                }
                return;
            }
            this.mMonitorState = 1;
            if (this.mHandler == null) {
                Looper looper = HandlerThreadUtil.getBackgroundHandlerThread().getLooper();
                Intrinsics.checkNotNullExpressionValue(looper, "getBackgroundHandlerThread().looper");
                BdpHandler bdpHandler = new BdpHandler(looper);
                QmiHandler.setName2(bdpHandler, "PerfMonitor_initIfNeeded");
                this.mHandler = bdpHandler;
            }
            if (this.mInnerListener == null) {
                this.mInnerListener = new InnerPerformanceListener() { // from class: com.tt.miniapp.monitor.performance.PerfMonitor.initIfNeeded.2
                    @Override // com.tt.miniapp.monitor.performance.PerfMonitor.InnerPerformanceListener
                    public void onPerfData(Object obj) {
                        PerfMonitor.this.update(obj);
                    }
                };
            }
            if (this.mMonitorConfig.getGpuCollect() && !GraphicsMonitor.isStart()) {
                GraphicsMonitor.init();
            }
            synchronized (this.mPollingTaskList) {
                Handler handler = this.mHandler;
                if (this.mPollingTaskList.isEmpty() && handler != null) {
                    if (this.mMonitorConfig.getMemCollect()) {
                        MemoryMonitorTask memoryMonitorTask = new MemoryMonitorTask(this.appContext, handler, getSettingConfig().collectFrequency);
                        memoryMonitorTask.setMonitorListener(this.mInnerListener);
                        this.mPollingTaskList.add(memoryMonitorTask);
                    }
                    if (this.mMonitorConfig.getCpuCollect()) {
                        CpuMonitorTask cpuMonitorTask = new CpuMonitorTask(this.appContext, handler, getSettingConfig().collectFrequency);
                        cpuMonitorTask.setMonitorListener(this.mInnerListener);
                        this.mPollingTaskList.add(cpuMonitorTask);
                    }
                    if (this.mMonitorConfig.getGpuCollect()) {
                        GpuMonitorTask gpuMonitorTask = new GpuMonitorTask(this.appContext, handler, getSettingConfig().collectFrequency);
                        gpuMonitorTask.setMonitorListener(this.mInnerListener);
                        this.mPollingTaskList.add(gpuMonitorTask);
                    }
                    if (this.mMonitorConfig.getBatteryCollect()) {
                        BatteryMonitorTask batteryMonitorTask = new BatteryMonitorTask(this.appContext, handler, getSettingConfig().collectFrequency);
                        batteryMonitorTask.setMonitorListener(this.mInnerListener);
                        this.mPollingTaskList.add(batteryMonitorTask);
                    }
                }
            }
            boolean zIsGame = this.appContext.getAppInfo().isGame();
            if (this.mFpsMonitorTask == null && !zIsGame) {
                BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 584));
            }
        }
    }

    public final void manualFlushMemoryMonitor(long j) {
        PerfDataPacker perfDataPacker = this.mPacker;
        if (perfDataPacker != null) {
            perfDataPacker.manualFlushMemoryMonitor(j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final synchronized boolean checkState(com.tt.miniapp.monitor.performance.PerfMonitor.MonitorType r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            int r2 = r3.mMonitorState     // Catch: java.lang.Throwable -> L16
            r0 = 4
            r1 = 0
            if (r2 != r0) goto L9
            monitor-exit(r3)
            return r1
        L9:
            boolean r0 = r3.mDebugMode     // Catch: java.lang.Throwable -> L16
            if (r0 != 0) goto L13
            boolean r0 = r3.enableCollect(r4)     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L14
        L13:
            r1 = 1
        L14:
            monitor-exit(r3)
            return r1
        L16:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.monitor.performance.PerfMonitor.checkState(com.tt.miniapp.monitor.performance.PerfMonitor$MonitorType):boolean");
    }

    private final void handleLongTaskEntity(JSONObject jSONObject) {
        if (!this.mLongTaskMonitoring) {
            return;
        }
        synchronized (this.mLongTaskList) {
            this.mLongTaskList.add(new LongTaskEntity(jSONObject.optLong("duration")));
        }
    }

    public final synchronized void addMonitorListener(PerfMonitorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.mListeners == null) {
            this.mListeners = new CopyOnWriteArrayList<>();
        }
        CopyOnWriteArrayList<PerfMonitorListener> copyOnWriteArrayList = this.mListeners;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(listener);
        }
    }

    public final String generateInjectScript(JSONArray jSONArray) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("var __tt_pref_observer = new PerformanceObserver(function(list, obj) {var entries=list.getEntries();for(var i=0;i<entries.length;i++){if(__ttPerfBridge__&&typeof __ttPerfBridge__.onPerformanceEntryReceived==='function'){try{__ttPerfBridge__.onPerformanceEntryReceived(JSON.stringify(entries[i]))}catch(e){}}}});__tt_pref_observer.observe({entryTypes: ");
        sb.append(jSONArray);
        sb.append("});");
        return StringBuilderCache.release(sb);
    }

    public final void recordDialogShow(PerfDataPacker.DialogShowEntity param) {
        PerfDataPacker perfDataPacker;
        Intrinsics.checkNotNullParameter(param, "param");
        if (getSettingConfig().enableCollectAlert && (perfDataPacker = this.mPacker) != null) {
            perfDataPacker.offerDialogInfo(param);
        }
    }

    public final synchronized void removeMonitorListener(PerfMonitorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<PerfMonitorListener> copyOnWriteArrayList = this.mListeners;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(listener);
        }
    }

    public final synchronized void startPageRender(String pagePath) {
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        PerformanceEntity.RouteRenderInfo routeRenderInfo = new PerformanceEntity.RouteRenderInfo();
        this.mLastRouteRender = routeRenderInfo;
        routeRenderInfo.pagePath = pagePath;
        routeRenderInfo.startRenderTime = SystemClock.elapsedRealtime();
    }

    private final boolean isWebPerfCollectCompleted(int i) {
        int i2;
        WebPerfRecord webPerfRecord = this.mWebPerfRecord.get(Integer.valueOf(i));
        if (webPerfRecord == null || webPerfRecord.fpsCount < (i2 = getSettingConfig().fpsConfig.scrollViewCollectCountThreshold) || webPerfRecord.longTaskCount < i2) {
            return false;
        }
        return true;
    }

    public final synchronized void completePageRender(String pagePath) {
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        PerformanceEntity.RouteRenderInfo routeRenderInfo = this.mLastRouteRender;
        if (routeRenderInfo != null && TextUtils.equals(routeRenderInfo.pagePath, pagePath)) {
            PerformanceEntity.RouteRenderInfo routeRenderInfo2 = this.mLastRouteRender;
            if (routeRenderInfo2 != null) {
                routeRenderInfo2.completeRenderTime = SystemClock.elapsedRealtime();
            }
            PerformanceEntity.RouteRenderInfo routeRenderInfo3 = this.mLastRouteRender;
            Intrinsics.checkNotNull(routeRenderInfo3);
            update(routeRenderInfo3);
            return;
        }
        this.mLastRouteRender = null;
    }

    public final void startLongTaskMonitor(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int iHashCode = view.hashCode();
        WebPerfRecord webPerfRecord = this.mWebPerfRecord.get(Integer.valueOf(iHashCode));
        if (webPerfRecord == null) {
            webPerfRecord = new WebPerfRecord(0, 0, false);
            this.mWebPerfRecord.put(Integer.valueOf(iHashCode), webPerfRecord);
        }
        if (webPerfRecord.longTaskCount < getSettingConfig().fpsConfig.scrollViewCollectCountThreshold) {
            this.mLongTaskMonitoring = true;
        }
    }

    public PerfMonitor(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.mPollingTaskList = new ArrayList();
        this.mScrollFpsCollectCount = new HashMap<>();
        this.mLongTaskList = new ArrayList();
        this.mWebPerfRecord = new ConcurrentHashMap<>();
        MonitorConfig monitorConfig = new MonitorConfig();
        this.mMonitorConfig = monitorConfig;
        initMonitorConfig();
        this.mPacker = new PerfDataPacker(appContext, getSettingConfig(), monitorConfig);
        ((ForeBackgroundService) appContext.getService(ForeBackgroundService.class)).registerForeBackgroundListener(new ForeBackgroundService.DefaultForeBackgroundListener() { // from class: com.tt.miniapp.monitor.performance.PerfMonitor.1
            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onForeground() {
                PerfMonitor.this.startMonitor();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onBackground() {
                PerfMonitor.this.stopMonitor();
                PerfMonitor.this.stopMonitorFps();
                PerfDataPacker perfDataPacker = PerfMonitor.this.mPacker;
                if (perfDataPacker != null) {
                    perfDataPacker.flushAll();
                }
            }
        });
    }

    public final void disconnectWebView(final WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (!checkState(MonitorType.WEBVIEW)) {
            return;
        }
        final WebPerfRecord webPerfRecord = this.mWebPerfRecord.get(Integer.valueOf(webView.hashCode()));
        if (webPerfRecord != null && webPerfRecord.release) {
            return;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        Chain<N> map = chainCreate.map(new Function2<Flow, Object, Unit>() { // from class: com.tt.miniapp.monitor.performance.PerfMonitor.disconnectWebView.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Object obj) {
                Flow map2 = flow;
                Intrinsics.checkNotNullParameter(map2, "$this$map");
                WebPerfRecord webPerfRecord2 = webPerfRecord;
                if (webPerfRecord2 != null) {
                    webPerfRecord2.release = true;
                }
                webView.evaluateJavascript("if(__tt_pref_observer){__tt_pref_observer.disconnect()}", new ValueCallback() { // from class: com.tt.miniapp.monitor.performance.PerfMonitor.disconnectWebView.1.1
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(String str) {
                        if (DebugUtil.DEBUGLOG) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("disconnect result: ");
                            sb.append(str);
                            BdpLogger.d("PerfMonitor", StringBuilderCache.release(sb));
                        }
                    }
                });
                return Unit.INSTANCE;
            }
        });
        final AnonymousClass2 anonymousClass2 = (AnonymousClass2) new Function2<Flow, Throwable, Unit>() { // from class: com.tt.miniapp.monitor.performance.PerfMonitor.disconnectWebView.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(it, "it");
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("PerfMonitor", "disconnect WebView error", it);
                }
                return Unit.INSTANCE;
            }
        };
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.monitor.performance.PerfMonitor$disconnectWebView$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = anonymousClass2;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    public final boolean enableCollect(MonitorType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return this.mMonitorConfig.getCpuCollect();
            case 2:
                return this.mMonitorConfig.getMemCollect();
            case 3:
                return this.mMonitorConfig.getFpsCollect();
            case 4:
                return this.mMonitorConfig.getGpuCollect();
            case 5:
                return this.mMonitorConfig.getBatteryCollect();
            case 6:
                return this.mMonitorConfig.getWebviewCollect();
            case 7:
                return this.mMonitorConfig.any();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void observeWebView(final WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (!checkState(MonitorType.WEBVIEW)) {
            return;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        Chain map = chainCreate.map(new ALambdaS948S0100000_11(webView, 592)).map(new Function2<Flow, String, Unit>() { // from class: com.tt.miniapp.monitor.performance.PerfMonitor.observeWebView.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, String str) {
                Flow map2 = flow;
                String it = str;
                Intrinsics.checkNotNullParameter(map2, "$this$map");
                Intrinsics.checkNotNullParameter(it, "it");
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = new JSONArray(it);
                int length = jSONArray2.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArray2.optString(i);
                    if (StringsKt__StringsJVMKt.equals("longtask", strOptString, true) || StringsKt__StringsJVMKt.equals("FPSInfo", strOptString, true)) {
                        jSONArray.put(strOptString);
                    }
                }
                if (jSONArray.length() > 0) {
                    webView.evaluateJavascript(this.generateInjectScript(jSONArray), new ValueCallback() { // from class: com.tt.miniapp.monitor.performance.PerfMonitor.observeWebView.2.1
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(String str2) {
                            if (DebugUtil.DEBUGLOG) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("eval performance observer result ");
                                sb.append(str2);
                                BdpLogger.d("PerfMonitor", StringBuilderCache.release(sb));
                            }
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        });
        final AnonymousClass3 anonymousClass3 = (AnonymousClass3) new Function2<Flow, Throwable, Unit>() { // from class: com.tt.miniapp.monitor.performance.PerfMonitor.observeWebView.3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(it, "it");
                BdpLogger.e("PerfMonitor", "eval script error", it);
                return Unit.INSTANCE;
            }
        };
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.monitor.performance.PerfMonitor$observeWebView$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = anonymousClass3;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    public final void update(Object obj) {
        String string;
        if (this.mPerformanceEntity == null) {
            this.mPerformanceEntity = new PerformanceEntity();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        if (obj instanceof PerformanceEntity.MemoryInfo) {
            PerformanceEntity performanceEntity = this.mPerformanceEntity;
            if (performanceEntity != null) {
                performanceEntity.memoryInfo = (PerformanceEntity.MemoryInfo) obj;
            }
            PerfDataPacker perfDataPacker = this.mPacker;
            if (perfDataPacker != null) {
                perfDataPacker.offerMemoryInfo((PerformanceEntity.MemoryInfo) obj);
            }
            objectRef.element = "mem";
        } else if (obj instanceof PerformanceEntity.CpuInfo) {
            PerformanceEntity performanceEntity2 = this.mPerformanceEntity;
            if (performanceEntity2 != null) {
                performanceEntity2.cpuInfo = (PerformanceEntity.CpuInfo) obj;
            }
            PerfDataPacker perfDataPacker2 = this.mPacker;
            if (perfDataPacker2 != null) {
                perfDataPacker2.offerCpuInfo((PerformanceEntity.CpuInfo) obj);
            }
            objectRef.element = "cpu";
        } else if (obj instanceof PerformanceEntity.FpsInfo) {
            PerformanceEntity performanceEntity3 = this.mPerformanceEntity;
            if (performanceEntity3 != null) {
                performanceEntity3.fpsInfo = (PerformanceEntity.FpsInfo) obj;
            }
            PerfDataPacker perfDataPacker3 = this.mPacker;
            if (perfDataPacker3 != null) {
                perfDataPacker3.offerFpsInfo((PerformanceEntity.FpsInfo) obj);
            }
            objectRef.element = "fps";
        } else if (obj instanceof PerformanceEntity.RouteRenderInfo) {
            PerformanceEntity performanceEntity4 = this.mPerformanceEntity;
            if (performanceEntity4 != null) {
                performanceEntity4.routerRenderInfo = (PerformanceEntity.RouteRenderInfo) obj;
            }
        } else if (obj instanceof PerformanceEntity.GpuInfo) {
            PerformanceEntity performanceEntity5 = this.mPerformanceEntity;
            if (performanceEntity5 != null) {
                performanceEntity5.gpuInfo = (PerformanceEntity.GpuInfo) obj;
            }
            PerfDataPacker perfDataPacker4 = this.mPacker;
            if (perfDataPacker4 != null) {
                perfDataPacker4.offerGpuInfo((PerformanceEntity.GpuInfo) obj);
            }
            objectRef.element = "gpu";
        } else if (obj instanceof PerformanceEntity.BatteryInfo) {
            PerformanceEntity performanceEntity6 = this.mPerformanceEntity;
            if (performanceEntity6 != null) {
                performanceEntity6.batteryInfo = (PerformanceEntity.BatteryInfo) obj;
            }
            PerfDataPacker perfDataPacker5 = this.mPacker;
            if (perfDataPacker5 != null) {
                perfDataPacker5.offerBatteryInfo((PerformanceEntity.BatteryInfo) obj);
            }
            objectRef.element = "battery";
        }
        if (this.mListeners != null && (!r0.isEmpty())) {
            BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS536S0200000_11(this, (PerfMonitor) objectRef, (Ref.ObjectRef<String>) 133));
        }
        if (DebugUtil.DEBUGLOG) {
            Object[] objArr = new Object[2];
            objArr[0] = "performance data:";
            if (obj != null && (string = obj.toString()) != null) {
                str = string;
            }
            objArr[1] = str;
            BdpLogger.d("PerfMonitor", objArr);
        }
    }

    public final void onReceiveWebPerfEntity(WebView webView, JSONObject entity) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (!checkState(MonitorType.WEBVIEW)) {
            return;
        }
        if (isWebPerfCollectCompleted(webView.hashCode())) {
            disconnectWebView(webView);
            return;
        }
        String strOptString = entity.optString("entryType");
        if (Intrinsics.areEqual(strOptString, "longtask")) {
            handleLongTaskEntity(entity);
        } else {
            if (!Intrinsics.areEqual(strOptString, "FPSInfo")) {
                return;
            }
            handleFpsEntity(webView, entity);
        }
    }

    private final void handleFpsEntity(WebView webView, JSONObject jSONObject) {
        if (!TextUtils.equals(jSONObject.optString("type"), "scrolling")) {
            return;
        }
        int iHashCode = webView.hashCode();
        WebPerfRecord webPerfRecord = this.mWebPerfRecord.get(Integer.valueOf(iHashCode));
        if (webPerfRecord == null) {
            webPerfRecord = new WebPerfRecord(0, 0, false);
            this.mWebPerfRecord.put(Integer.valueOf(iHashCode), webPerfRecord);
        }
        if (webPerfRecord.fpsCount >= getSettingConfig().fpsConfig.scrollViewCollectCountThreshold) {
            return;
        }
        webPerfRecord.fpsCount++;
        CommonEventHelper.mpFpsMonitor(this.appContext, MonitorScene.SCROLL.getValue(), jSONObject.optDouble("max_fps", -1.0d), jSONObject.optDouble("min_fps", -1.0d), jSONObject.optDouble("avg_fps", -1.0d), 0, 0, jSONObject.optDouble("loss_frame_rate", -1.0d), "webview");
    }

    public final void startMonitorFps(Integer num, MonitorScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!checkState(MonitorType.FPS)) {
            return;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            if (scene == MonitorScene.SCROLL) {
                synchronized (this.mScrollFpsCollectCount) {
                    Integer num2 = this.mScrollFpsCollectCount.get(Integer.valueOf(iIntValue));
                    if (num2 == null) {
                        num2 = 0;
                    }
                    Intrinsics.checkNotNullExpressionValue(num2, "mScrollFpsCollectCount[it] ?: 0");
                    int iIntValue2 = num2.intValue();
                    if (iIntValue2 >= getSettingConfig().fpsConfig.scrollViewCollectCountThreshold) {
                        return;
                    } else {
                        this.mScrollFpsCollectCount.put(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2 + 1));
                    }
                }
            }
        }
        BdpPool.runOnMain(new ALambdaS536S0200000_11(this, scene, 132));
    }

    public final void stopLongTaskMonitor(View view, long j, String pagePath) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        if (!this.mLongTaskMonitoring) {
            return;
        }
        this.mLongTaskMonitoring = false;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("PerfMonitor", "fling duration", Long.valueOf(j));
        }
        if (j >= getSettingConfig().flingTimeUnit && !this.mLongTaskList.isEmpty()) {
            WebPerfRecord webPerfRecord = this.mWebPerfRecord.get(Integer.valueOf(view.hashCode()));
            if (webPerfRecord != null) {
                webPerfRecord.longTaskCount++;
            }
            synchronized (this.mLongTaskList) {
                arrayList = new ArrayList();
                arrayList.addAll(this.mLongTaskList);
                this.mLongTaskList.clear();
            }
            int size = arrayList.size();
            Iterator it = arrayList.iterator();
            long duration = 0;
            while (it.hasNext()) {
                duration += ((LongTaskEntity) it.next()).getDuration();
            }
            float f = size;
            CommonEventHelper.mpWebviewLongTaskMonitor(this.appContext, ((f * 1.0f) * getSettingConfig().flingTimeUnit) / j, (duration * 1.0f) / f, AppConfigParser.cutHtmlSuffix(pagePath));
        }
    }

    public final class WebPerfRecord {
        public int fpsCount;
        public int longTaskCount;
        public boolean release;

        public WebPerfRecord(int i, int i2, boolean z) {
            this.fpsCount = i;
            this.longTaskCount = i2;
            this.release = z;
        }
    }
}
