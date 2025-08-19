package com.tt.miniapp.report.timeline;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.broadcast.AppbrandBroadcastService;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MpTimeLineReporterImpl extends MpTimeLineReporterService {
    public static final Companion Companion = new Companion();
    public boolean mEnableCollectionFEDTimeline;
    public final ArrayList<String> mFEDTimeLineList;
    public final BdpHandler mHandler;
    public final HandlerThread mHt;
    public final IDETimeLineSender mIDETimeLineSender;
    public long mLastAddPointCpuTime;
    public final Lazy receiver$delegate;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public int getTraceMode() {
        return this.mIDETimeLineSender.getTraceMode();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onAppShow() {
        addPoint("enter_foreground");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void sendJsEndCollectPoints() {
        this.mIDETimeLineSender.endCollectPoints();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void setWebViewStartTracing() {
        this.mIDETimeLineSender.setWebViewStartTracing();
    }

    private final MpTimeLineReporterImpl$receiver$2$1 getReceiver() {
        return (MpTimeLineReporterImpl$receiver$2$1) this.receiver$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public boolean isJsEnableTrace() {
        if (!this.mIDETimeLineSender.isEnableTrace() && !BdpTrace.ENABLE) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onAppHide() {
        addPoint("enter_background");
        flush("onAppHide");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onAppInfoInited() {
        this.mIDETimeLineSender.updateAppInfo(getAppContext().getAppInfo());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onDomReady() {
        this.mHandler.postDelayed(new Runnable() { // from class: com.tt.miniapp.report.timeline.MpTimeLineReporterImpl.onDomReady.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MpTimeLineReporterImpl.this.flushMonitor("domReady", true);
                MpTimeLineReporterImpl.this.printTimeLinePoints();
            }
        }, 1500L);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onFMP() {
        this.mHandler.postDelayed(new Runnable() { // from class: com.tt.miniapp.report.timeline.MpTimeLineReporterImpl.onFMP.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MpTimeLineReporterImpl.this.flushMonitor("fmp", true);
                MpTimeLineReporterImpl.this.printTimeLinePoints();
            }
        }, 1500L);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onActivityCreated() {
        if (isStartPointSwitch(getAppContext().getApplicationContext())) {
            return;
        }
        flush("activityCreated");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onAppCreate() {
        AppbrandBroadcastService appbrandBroadcastService = (AppbrandBroadcastService) getAppContext().getService(AppbrandBroadcastService.class);
        appbrandBroadcastService.registerReceiver(0, getReceiver());
        appbrandBroadcastService.registerReceiver(1, getReceiver());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onStartActivity() {
        if (!isStartPointSwitch(getAppContext().getApplicationContext())) {
            return;
        }
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.MpTimeLineReporterImpl.onStartActivity.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MpTimeLineReporterImpl.this.flush("activityCreated");
            }
        });
    }

    public final void printTimeLinePoints() {
        if (!BdpTrace.ENABLE) {
            return;
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.runnable(new ALambdaS842S0100000_11(this, 650));
        builder.tryCatch();
        builder.start();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        AppbrandBroadcastService appbrandBroadcastService = (AppbrandBroadcastService) getAppContext().getService(AppbrandBroadcastService.class);
        appbrandBroadcastService.unregisterReceiver(0, getReceiver());
        appbrandBroadcastService.unregisterReceiver(1, getReceiver());
        this.mEnableCollectionFEDTimeline = false;
        this.mFEDTimeLineList.clear();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public boolean isJSCEnableProfile(int i) {
        return this.mIDETimeLineSender.isJSCEnableProfile(i);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public boolean isWebViewEnableTrace(int i) {
        return this.mIDETimeLineSender.isWebViewEnableTrace(i);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void setTracingRenderViewId(int i) {
        this.mIDETimeLineSender.setRenderViewId(i);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void collectJSCProfileData(JSONObject[] dataSlices) {
        Intrinsics.checkNotNullParameter(dataSlices, "dataSlices");
        this.mIDETimeLineSender.collectJSCProfilerData(dataSlices);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void collectWebViewTraceData(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mIDETimeLineSender.collectWebViewTraceData(data);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void collectWebViewTraceDataCompleted(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mIDETimeLineSender.collectWebViewTraceDataCompleted(data);
    }

    public final boolean isStartPointSwitch(Context context) {
        if (SettingsDAO.getInt(context, 1, Settings.TT_TMA_SWITCH, Settings.TmaSwitch.ENABLE_TIMELINE_START_POINT_SWITCH) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void sendPointsDirectly(String points) {
        Intrinsics.checkNotNullParameter(points, "points");
        this.mIDETimeLineSender.sendPointsDirectly(points);
        if (this.mEnableCollectionFEDTimeline) {
            this.mFEDTimeLineList.add(points);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void addPoint(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!isJsEnableTrace()) {
            return;
        }
        addPoint(new MpPoint(name, ViewCompat.MEASURED_SIZE_MASK, System.currentTimeMillis(), SystemClock.elapsedRealtime(), null, false));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void flush(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flush, reason: ");
        sb.append(reason);
        BdpLogger.i("MpTimeLineReporter", StringBuilderCache.release(sb));
        this.mIDETimeLineSender.flush();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MpTimeLineReporterImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        HandlerThread backgroundHandlerThread = HandlerThreadUtil.getBackgroundHandlerThread();
        Intrinsics.checkNotNullExpressionValue(backgroundHandlerThread, "getBackgroundHandlerThread()");
        this.mHt = backgroundHandlerThread;
        Looper looper = backgroundHandlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "mHt.looper");
        BdpHandler bdpHandler = new BdpHandler(looper);
        QmiHandler.setName2(bdpHandler, "MpTimeLineReporterImpl_<init>_mHandler");
        this.mHandler = bdpHandler;
        Looper looper2 = backgroundHandlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper2, "mHt.looper");
        this.mIDETimeLineSender = new IDETimeLineSender(appContext, looper2);
        this.mLastAddPointCpuTime = SystemClock.elapsedRealtime();
        this.mEnableCollectionFEDTimeline = BdpTrace.ENABLE;
        this.mFEDTimeLineList = new ArrayList<>();
        this.receiver$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 651));
    }

    private final boolean addPoint(MpPoint mpPoint) {
        this.mIDETimeLineSender.addPoint(mpPoint);
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TL.ARD name:");
            sb.append(mpPoint.name);
            sb.append(" offsetMs:");
            sb.append(mpPoint.timestamp - System.currentTimeMillis());
            sb.append(" ext:");
            sb.append(mpPoint.getExtra());
            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.mLastAddPointCpuTime > 30000) {
            this.mLastAddPointCpuTime = jElapsedRealtime;
            flush("timing");
            return true;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void bindRenderViewIdAndRouteId(int i, String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        this.mIDETimeLineSender.bindRenderViewIdAndRouteId(i, routeId);
    }

    public final void flushMonitor(String str, final boolean z) {
        flush(str);
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.MpTimeLineReporterImpl.flushMonitor.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AppBrandMonitor.flush();
                if (z) {
                    MpTimeLineReporterImpl mpTimeLineReporterImpl = this;
                    if (mpTimeLineReporterImpl.isStartPointSwitch(mpTimeLineReporterImpl.getAppContext().getApplicationContext())) {
                        AppBrandMonitor.flushReport();
                    }
                }
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onReceiveWebViewMessage(JSONObject jo, String routeId) {
        Intrinsics.checkNotNullParameter(jo, "jo");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        this.mIDETimeLineSender.onReceiveWebViewMessage(jo, routeId);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void addPageTimelinePoints(String routeId, JSONArray points) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(points, "points");
        if (!isJsEnableTrace()) {
            return;
        }
        this.mIDETimeLineSender.addPageTimelinePoints(routeId, points);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            onAppShow();
        } else {
            if (event != Lifecycle.Event.ON_STOP) {
                return;
            }
            onAppHide();
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void addPoint(String name, Callable<JSONObject> callable) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!isJsEnableTrace()) {
            return;
        }
        addPoint(new MpPoint(name, ViewCompat.MEASURED_SIZE_MASK, System.currentTimeMillis(), SystemClock.elapsedRealtime(), callable, false));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void addPoint(String name, long j, long j2, Callable<JSONObject> callable) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!isJsEnableTrace()) {
            return;
        }
        addPoint(new MpPoint(name, ViewCompat.MEASURED_SIZE_MASK, j, j2, callable, true));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void addPoint(String name, int i, long j, long j2, Callable<JSONObject> callable, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!isJsEnableTrace()) {
            return;
        }
        addPoint(new MpPoint(name, i, j, j2, callable, z));
    }
}
