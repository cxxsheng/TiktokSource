package com.bytedance.bdp.app.interactgame.biz.debug;

import X.C0JGQ;
import X.C0JGY;
import X.C493310JGc;
import X.HandlerC493300JGb;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractPerfMonitor;
import com.bytedance.bdp.app.interactgame.biz.monitor.GameInfoTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.common.graphics.GraphicsMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.monitor.performance.PerfDataPacker;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import com.tt.miniapp.monitor.performance.task.BaseMonitorTask;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractPerformanceService extends ContextService<BdpAppContext> {
    public static final C493310JGc Companion = new Object() { // from class: X.0JGc
    };
    public final HandlerC493300JGb a;
    public long b;
    public long c;
    public final boolean d;
    public final InteractPerfMonitor e;

    public final long getMGetEngineMonitorDataInterval() {
        return this.c;
    }

    public final long getMinimumInterval() {
        return this.b;
    }

    public final boolean isReportPerformance() {
        return this.d;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        cancelReportPerformance();
    }

    public final void startReportPerformance() {
        if (!this.d && !getAppContext().getAppInfo().isLocalTest()) {
            return;
        }
        BdpLogger.i("InteractPerformanceService", "startReportPerformance");
        HandlerC493300JGb handlerC493300JGb = this.a;
        if (handlerC493300JGb != null) {
            handlerC493300JGb.post(handlerC493300JGb.u);
        }
        final InteractPerfMonitor interactPerfMonitor = this.e;
        interactPerfMonitor.LIZJ();
        synchronized (interactPerfMonitor) {
            if (interactPerfMonitor.LJIIIIZZ != 2 && interactPerfMonitor.LIZ()) {
                interactPerfMonitor.LJIIIIZZ = 2;
                if (!GraphicsMonitor.isStart()) {
                    GraphicsMonitor.start();
                }
                TransmitHandler transmitHandler = interactPerfMonitor.LIZIZ;
                if (transmitHandler != null) {
                    transmitHandler.post(new Runnable() { // from class: X.0JTo
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InteractPerfMonitor interactPerfMonitor2 = interactPerfMonitor;
                            synchronized (interactPerfMonitor2.LJ) {
                                Iterator<BaseMonitorTask> it = interactPerfMonitor2.LJ.iterator();
                                while (it.hasNext()) {
                                    it.next().collect(PerfMonitor.MonitorScene.DEFAULT);
                                }
                            }
                        }
                    });
                }
            }
        }
    }

    public final void cancelReportPerformance() {
        HandlerC493300JGb handlerC493300JGb;
        if ((this.d || getAppContext().getAppInfo().isLocalTest()) && (handlerC493300JGb = this.a) != null) {
            BdpLogger.i("InteractPerformanceService", "cancelReportPerformance");
            InteractPerfMonitor interactPerfMonitor = this.e;
            synchronized (interactPerfMonitor) {
                if (interactPerfMonitor.LJIIIIZZ == 2 && interactPerfMonitor.LIZ()) {
                    interactPerfMonitor.LJIIIIZZ = 3;
                    TransmitHandler transmitHandler = interactPerfMonitor.LIZIZ;
                    if (transmitHandler != null) {
                        QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                    }
                    if (GraphicsMonitor.isStart()) {
                        GraphicsMonitor.stop();
                    }
                    PerfDataPacker perfDataPacker = interactPerfMonitor.LJIIIZ;
                    if (perfDataPacker != null) {
                        perfDataPacker.flushAll();
                    }
                }
            }
            try {
                BdpLogger.d("tma_MonitorHandler", "cancelMonitorHandler ", handlerC493300JGb.toString());
                QmiHandler.removeCallbacks2(handlerC493300JGb, handlerC493300JGb.u);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.mon.mon41", "can1", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("tma_MonitorHandler", e.getStackTrace());
            }
        }
    }

    public final void setMGetEngineMonitorDataInterval(long j) {
        this.c = j;
    }

    public final void setMinimumInterval(long j) {
        this.b = j;
        HandlerC493300JGb handlerC493300JGb = this.a;
        if (handlerC493300JGb != null) {
            handlerC493300JGb.s = j;
        }
    }

    @Deprecated(message = "小玩法暂时不关注 mp_fps_monitor 埋点")
    public final void setFpsMonitorTask(C0JGY task) {
        Intrinsics.checkNotNullParameter(task, "task");
        HandlerC493300JGb handlerC493300JGb = this.a;
        if (handlerC493300JGb != null) {
            ((CopyOnWriteArrayList) handlerC493300JGb.f1620t).add(task);
        }
    }

    public final void setGameInfoTask(GameInfoTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        HandlerC493300JGb handlerC493300JGb = this.a;
        if (handlerC493300JGb != null) {
            ((CopyOnWriteArrayList) handlerC493300JGb.f1620t).add(task);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0JGC] */
    public InteractPerformanceService(BdpAppContext context) {
        boolean z;
        HandlerC493300JGb handlerC493300JGb;
        Looper looper;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 5000L;
        this.c = 1000L;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_MONITOR_CONFIG});
        if (settings != null && settings.optInt("enable_sonic_monitor", 1) == 0 && !DebugUtil.debug()) {
            z = false;
        } else {
            z = true;
        }
        this.d = z;
        if (z || getAppContext().getAppInfo().isLocalTest()) {
            BdpLogger.i("InteractPerformanceService", "init InteractPerformanceService");
            if (this.a == null) {
                HandlerThread backgroundHandlerThread = HandlerThreadUtil.getBackgroundHandlerThread();
                final BdpAppContext appContext = getAppContext();
                ?? r2 = new C0JGQ(appContext) { // from class: X.0JGC
                    public final BdpAppContext LIZ;
                    public long LIZIZ;
                    public long LIZJ;
                    public long LIZLLL;
                    public final AtomicBoolean LJ;

                    public final C0JGK LIZIZ() {
                        IAppInfo appInfo = this.LIZ.getAppInfo();
                        C0JGK c0jgk = new C0JGK();
                        c0jgk.LIZ = appInfo.getAppId();
                        appInfo.getType();
                        c0jgk.LIZIZ = ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).getBaseBundleVerString();
                        return c0jgk;
                    }

                    {
                        Intrinsics.checkNotNullParameter(appContext, "mAppContext");
                        this.LIZ = appContext;
                        this.LIZIZ = System.currentTimeMillis();
                        this.LIZJ = System.currentTimeMillis();
                        this.LJ = new AtomicBoolean(true);
                    }

                    @Override // X.C0JGQ
                    public final void LIZ(List<? extends C0JGM> list) throws JSONException {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - this.LIZJ >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                            this.LIZJ = jCurrentTimeMillis;
                            long j = jCurrentTimeMillis - this.LIZIZ;
                            if (this.LJ.get()) {
                                if (j >= 30000) {
                                    this.LIZLLL = j;
                                    this.LIZIZ = jCurrentTimeMillis;
                                    this.LJ.set(false);
                                } else {
                                    return;
                                }
                            } else {
                                if (DebugUtil.debug()) {
                                    if (j < 120000) {
                                        return;
                                    }
                                } else if (j < 60000) {
                                    return;
                                }
                                this.LIZLLL = j;
                                this.LIZIZ = jCurrentTimeMillis;
                            }
                            C0JGK c0jgkLIZIZ = LIZIZ();
                            C0JGK c0jgkLIZIZ2 = LIZIZ();
                            Iterator<? extends C0JGM> it = list.iterator();
                            while (it.hasNext()) {
                                it.next().LIZJ(c0jgkLIZIZ, c0jgkLIZIZ2);
                            }
                            BdpAppContext bdpAppContext = this.LIZ;
                            JSONObject jSONObject = new JSONObject();
                            try {
                                if (TextUtils.isEmpty(c0jgkLIZIZ.LIZ)) {
                                    BdpLogger.e("tma_MonitorInfoPackTask", "TextUtils.isEmpty(entity.appID)");
                                } else {
                                    jSONObject.put("mp_id", c0jgkLIZIZ.LIZ);
                                    jSONObject.put("_param_for_special", "sonic_game");
                                    jSONObject.put("lib_version", c0jgkLIZIZ.LIZIZ);
                                    if (!this.LJ.get()) {
                                        float f = c0jgkLIZIZ.LIZJ;
                                        if (f >= 0.0f) {
                                            jSONObject.put("avg_game_fps", Float.valueOf(f));
                                        }
                                        float f2 = c0jgkLIZIZ.LIZLLL;
                                        if (f2 >= 0.0f) {
                                            jSONObject.put("avg_draw_call", Float.valueOf(f2));
                                        }
                                        float f3 = c0jgkLIZIZ.LJFF;
                                        if (f3 >= 0.0f) {
                                            jSONObject.put("avg_tri", Float.valueOf(f3));
                                        }
                                        float f4 = c0jgkLIZIZ.LJ;
                                        if (f4 >= 0.0f) {
                                            jSONObject.put("avg_vert", Float.valueOf(f4));
                                        }
                                        float f5 = c0jgkLIZIZ.LJI;
                                        if (f5 >= 0.0f) {
                                            jSONObject.put("min1_game_fps", Float.valueOf(f5));
                                        }
                                        int i = c0jgkLIZIZ.LJII;
                                        if (i >= 0) {
                                            jSONObject.put("avg_game_jank", i);
                                        }
                                        float f6 = c0jgkLIZIZ.LJIIIZ;
                                        float f7 = 1.0f;
                                        if (f6 >= 0.0f) {
                                            if (f6 > 1.0f) {
                                                f6 = 1.0f;
                                            }
                                            jSONObject.put("game_stutter", Float.valueOf(f6));
                                        } else {
                                            int i2 = c0jgkLIZIZ.LJIIIIZZ;
                                            if (i2 >= 0) {
                                                float f8 = (i2 * 1.0f) / (this.LIZLLL * 1000);
                                                if (f8 <= 1.0f) {
                                                    f7 = f8;
                                                }
                                                jSONObject.put("game_stutter", Float.valueOf(f7));
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.mon.mon17", "gperjsonob", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("tma_MonitorInfoPackTask", "getPerformanceJSONObject");
                            }
                            BdpLogger.d("tma_MonitorInfoPackTask", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            EcoCoreEvent.Builder builder = new EcoCoreEvent.Builder("mp_performance_report", bdpAppContext, null, null);
                            builder.addKVJsonObject(jSONObject);
                            builder.flush();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("avgCpuFront: ");
                            sb.append(jSONObject.optInt("avg_cpu_front", -1));
                            BdpLogger.d("tma_MonitorInfoPackTask", StringBuilderCache.release(sb));
                        }
                    }
                };
                if (backgroundHandlerThread != null && (looper = backgroundHandlerThread.getLooper()) != null) {
                    HandlerC493300JGb handlerC493300JGb2 = new HandlerC493300JGb(r2, looper, this.b, CollectionsKt__CollectionsKt.emptyList());
                    QmiHandler.setName2(handlerC493300JGb2, "InteractPerformanceService_<init>");
                    handlerC493300JGb = handlerC493300JGb2;
                } else {
                    handlerC493300JGb = null;
                }
                this.a = handlerC493300JGb;
            }
        }
        this.e = new InteractPerfMonitor(getAppContext());
    }
}
