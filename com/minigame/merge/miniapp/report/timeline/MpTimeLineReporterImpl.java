package com.minigame.merge.miniapp.report.timeline;

import X.AbstractC494130JJg;
import X.C472710IYw;
import X.C485420Iu1;
import X.C494100JJd;
import X.C494110JJe;
import X.C494120JJf;
import X.C494150JJi;
import X.C494250JJs;
import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.report.timeline.MpTimeLineReporterImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.broadcast.AppbrandBroadcastService;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MpTimeLineReporterImpl extends MpTimeLineReporterService {
    public static final C494250JJs Companion = new Object() { // from class: X.0JJs
    };
    public final BdpHandler a;
    public final C494150JJi b;
    public final C494100JJd c;
    public final C494120JJf d;
    public final C494110JJe e;
    public long f;
    public final Lazy g;
    public boolean mEnableCollectionFEDTimeline;
    public final ArrayList<String> mFEDTimeLineList;

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public boolean isJSCEnableProfile(int i) {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public boolean isWebViewEnableTrace(int i) {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onAppShow() {
        addPoint("enter_foreground");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public int getTraceMode() {
        AppBrandLogger.i("MpTimeLineReporter", "getTraceMode");
        return 0;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onAppHide() {
        addPoint("enter_background");
        flush("onAppHide");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onDomReady() {
        this.a.postDelayed(new Runnable() { // from class: X.0JJq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.flushMonitor("domReady", true);
                this.a.printTimeLinePoints();
            }
        }, 1500L);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onFMP() {
        this.a.postDelayed(new Runnable() { // from class: X.0JJo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.flushMonitor("fmp", true);
                this.a.printTimeLinePoints();
            }
        }, 1500L);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void sendJsEndCollectPoints() {
        this.c.d.obtainMessage(C494100JJd.f1623t).sendToTarget();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void setWebViewStartTracing() {
        AppBrandLogger.i("MpTimeLineReporter", "setWebViewStartTracing");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public boolean isJsEnableTrace() {
        if (!this.c.LIZLLL()) {
            getClass();
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onActivityCreated() {
        this.d.i = true;
        this.e.i = true;
        if (isStartPointSwitch(getAppContext().getApplicationContext())) {
            return;
        }
        flush("activityCreated");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onStartActivity() {
        if (!isStartPointSwitch(getAppContext().getApplicationContext())) {
            return;
        }
        this.a.post(new Runnable() { // from class: X.0JJp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.flush("activityCreated");
            }
        });
    }

    public final void printTimeLinePoints() {
        if (!BdpTrace.ENABLE) {
            return;
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.runnable(new ALambdaS842S0100000_11(this, 457));
        builder.tryCatch();
        builder.start();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onAppCreate() {
        AppbrandBroadcastService appbrandBroadcastService = (AppbrandBroadcastService) getAppContext().getService(AppbrandBroadcastService.class);
        appbrandBroadcastService.registerReceiver(0, (C472710IYw) this.g.getValue());
        appbrandBroadcastService.registerReceiver(1, (C472710IYw) this.g.getValue());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onAppInfoInited() {
        LJIIL(getAppContext().getAppInfo());
        this.c.LJIIL(getAppContext().getAppInfo());
        this.d.LJIIL(getAppContext().getAppInfo());
        this.e.LJIIL(getAppContext().getAppInfo());
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        AppbrandBroadcastService appbrandBroadcastService = (AppbrandBroadcastService) getAppContext().getService(AppbrandBroadcastService.class);
        appbrandBroadcastService.unregisterReceiver(0, (C472710IYw) this.g.getValue());
        appbrandBroadcastService.unregisterReceiver(1, (C472710IYw) this.g.getValue());
        this.mEnableCollectionFEDTimeline = false;
        this.mFEDTimeLineList.clear();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void setTracingRenderViewId(int i) {
        AppBrandLogger.i("MpTimeLineReporter", "setTracingRenderViewId");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void collectJSCProfileData(JSONObject[] dataSlices) {
        Intrinsics.checkNotNullParameter(dataSlices, "dataSlices");
        AppBrandLogger.i("MpTimeLineReporter", "collectJSCProfileData");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void collectWebViewTraceData(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AppBrandLogger.i("MpTimeLineReporter", "collectWebViewTraceData");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void collectWebViewTraceDataCompleted(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AppBrandLogger.i("MpTimeLineReporter", "collectWebViewTraceDataCompleted");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void reportTimelineGraph(final MpTimeLineReporterService.Callback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final C494150JJi c494150JJi = this.b;
        c494150JJi.getClass();
        c494150JJi.LIZIZ();
        c494150JJi.d.post(new Runnable() { // from class: X.0Itj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C494150JJi c494150JJi2 = c494150JJi;
                MpTimeLineReporterService.Callback<String> callback2 = callback;
                c494150JJi2.getClass();
                AppBrandLogger.d("GraphTimeLineSender", "doReportTimelineGraph");
                if (callback2 != null) {
                    callback2.onError("file not exist");
                }
            }
        });
    }

    public final void LIZ(MpPoint mpPoint) {
        LIZ(mpPoint);
        this.c.LIZ(mpPoint);
        this.d.LIZ(mpPoint);
        this.e.LIZ(mpPoint);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f > 30000) {
            this.f = jElapsedRealtime;
            flush("timing");
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void flush(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flush, reason: ");
        sb.append(reason);
        AppBrandLogger.i("MpTimeLineReporter", StringBuilderCache.release(sb));
        LIZIZ();
        this.c.LIZIZ();
        this.d.LIZIZ();
        this.e.LIZIZ();
    }

    public final boolean isStartPointSwitch(Context context) {
        if (getAppContext().getAppInfo().isInteractGame()) {
            if (SettingsDAO.getInt(context, 1, Settings.TT_TMA_SWITCH, Settings.TmaSwitch.ENABLE_TIMELINE_START_POINT_SWITCH) != 1) {
                return false;
            }
        } else if (C485420Iu1.LIZIZ(1, Settings.TT_TMA_SWITCH, Settings.TmaSwitch.ENABLE_TIMELINE_START_POINT_SWITCH) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void sendPointsDirectly(String points) {
        Intrinsics.checkNotNullParameter(points, "points");
        LJIIIZ(points);
        this.c.LJIIIZ(points);
        this.d.LJIIIZ(points);
        this.e.LJIIIZ(points);
        if (this.mEnableCollectionFEDTimeline) {
            this.mFEDTimeLineList.add(points);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0JJi] */
    public MpTimeLineReporterImpl(final BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        HandlerThread backgroundHandlerThread = HandlerThreadUtil.getBackgroundHandlerThread();
        Intrinsics.checkNotNullExpressionValue(backgroundHandlerThread, "getBackgroundHandlerThread()");
        Looper looper = backgroundHandlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "mHt.looper");
        BdpHandler bdpHandler = new BdpHandler(looper);
        QmiHandler.setName2(bdpHandler, "MpTimeLineReporterImpl_<init>_mHandler");
        this.a = bdpHandler;
        final Looper looper2 = backgroundHandlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper2, "mHt.looper");
        this.b = new AbstractC494130JJg(appContext, looper2) { // from class: X.0JJi
            @Override // X.AbstractC494130JJg
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.AbstractC494130JJg
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.AbstractC494130JJg
            public final boolean LJ() {
                return false;
            }

            @Override // X.AbstractC494130JJg
            public final void LJIIIIZZ(JSONArray ja) {
                Intrinsics.checkNotNullParameter(ja, "ja");
            }

            @Override // X.AbstractC494130JJg
            public final boolean LJFF() {
                if (this.e.size() >= 50) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC494130JJg
            public final void LJI(IAppInfo appInfo) {
                Intrinsics.checkNotNullParameter(appInfo, "appInfo");
                this.d.post(new RunnableC494170JJk(this));
            }

            @Override // X.AbstractC494130JJg
            public final void LJII(String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                try {
                    new JSONArray(content);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.ti.gra1", "rea1send", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(appContext, looper2);
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                Intrinsics.checkNotNullParameter(looper2, "looper");
            }
        };
        Looper looper3 = backgroundHandlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper3, "mHt.looper");
        this.c = new C494100JJd(appContext, looper3);
        Looper looper4 = backgroundHandlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper4, "mHt.looper");
        this.d = new C494120JJf(appContext, looper4);
        Looper looper5 = backgroundHandlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper5, "mHt.looper");
        this.e = new C494110JJe(appContext, looper5);
        this.f = SystemClock.elapsedRealtime();
        this.mEnableCollectionFEDTimeline = BdpTrace.ENABLE;
        this.mFEDTimeLineList = new ArrayList<>();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 458));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void addPoint(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LIZ(new MpPoint(name, ViewCompat.MEASURED_SIZE_MASK, System.currentTimeMillis(), SystemClock.elapsedRealtime(), null, false));
    }

    public final void flushMonitor(String str, final boolean z) {
        flush(str);
        this.a.post(new Runnable() { // from class: X.0IwA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpAppMonitor.flush();
                if (z) {
                    MpTimeLineReporterImpl mpTimeLineReporterImpl = this;
                    if (mpTimeLineReporterImpl.isStartPointSwitch(mpTimeLineReporterImpl.getAppContext().getApplicationContext())) {
                        BdpAppMonitor.flushReport();
                    }
                }
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void addPageTimelinePoints(String routeId, JSONArray points) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(points, "points");
        AppBrandLogger.i("MpTimeLineReporter", "addPageTimelinePoints");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void bindRenderViewIdAndRouteId(int i, String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        AppBrandLogger.i("MpTimeLineReporter", "bindRenderViewIdAndRouteId");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void onReceiveWebViewMessage(JSONObject jo, String routeId) {
        Intrinsics.checkNotNullParameter(jo, "jo");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        AppBrandLogger.i("MpTimeLineReporter", "receiveWebViewMessage");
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
    public void addPoint(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        LIZ(new MpPoint(name, i, System.currentTimeMillis(), SystemClock.elapsedRealtime(), null, false));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void addPoint(String name, Callable<JSONObject> callable) {
        Intrinsics.checkNotNullParameter(name, "name");
        LIZ(new MpPoint(name, ViewCompat.MEASURED_SIZE_MASK, System.currentTimeMillis(), SystemClock.elapsedRealtime(), callable, false));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void addPoint(String name, int i, Callable<JSONObject> callable) {
        Intrinsics.checkNotNullParameter(name, "name");
        LIZ(new MpPoint(name, i, System.currentTimeMillis(), SystemClock.elapsedRealtime(), callable, false));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void addPoint(String name, long j, long j2, Callable<JSONObject> callable) {
        Intrinsics.checkNotNullParameter(name, "name");
        LIZ(new MpPoint(name, ViewCompat.MEASURED_SIZE_MASK, j, j2, callable, true));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void addPoint(String name, long j, long j2, Callable<JSONObject> callable, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        LIZ(new MpPoint(name, ViewCompat.MEASURED_SIZE_MASK, j, j2, callable, z));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService
    public void addPoint(String name, int i, long j, long j2, Callable<JSONObject> callable, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        LIZ(new MpPoint(name, i, j, j2, callable, z));
    }
}
