package com.minigame.merge.miniapp.debug;

import X.C0JGA;
import X.C0JGB;
import X.C0JGD;
import X.C0JGH;
import X.C0JGL;
import X.C0JGN;
import X.C0JGP;
import X.C0JGR;
import X.C0JGS;
import X.C473410Iae;
import X.C485420Iu1;
import Y.ARunnableS347S0100000_11;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.monitor.GameInfoTask;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.monitor.performance.PerfDataPacker;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import com.tt.miniapp.monitor.performance.PerfMonitorListener;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PerformanceService extends ContextService<BdpAppContext> {
    public C0JGD a;
    public C0JGB b;
    public long c;
    public C0JGR d;
    public C0JGA e;
    public int f;
    public final long g;
    public Boolean h;
    public volatile List<C0JGN> i;
    public final PerfMonitor j;
    public final List<C473410Iae> k;

    public long getMinimumInterval() {
        return this.c;
    }

    public int getShareVideoCount() {
        return this.f;
    }

    public long getStartTime() {
        return this.g;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        cancelReportPerformance();
    }

    public double getLastCpuRate() {
        return this.j.getLastCpuRate();
    }

    public long getLastMemoryPss() {
        return this.j.getLastMemoryPss();
    }

    public int getLastFps() {
        C0JGA c0jga = this.e;
        if (c0jga == null) {
            return 0;
        }
        return c0jga.i.get();
    }

    public void onLoadGameJsSuccess() {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.runnable(new ARunnableS347S0100000_11(this, 48));
        builder.lifecycleOnlyDestroy(getAppContext());
        builder.start();
    }

    public synchronized JSONArray getPerformanceTimingArray() {
        JSONArray jSONArray;
        jSONArray = new JSONArray();
        Iterator it = ((ArrayList) this.k).iterator();
        while (it.hasNext()) {
            jSONArray.put(((C473410Iae) it.next()).LIZ());
        }
        return jSONArray;
    }

    public boolean isReportPerformance() {
        if (this.h == null) {
            HostAppInfoUtil.getHostApplication();
            this.h = Boolean.valueOf(C485420Iu1.LIZ(false, GameSettings.BDP_AGGRESSIVE_LOG_REPORT, GameSettings.BdpAggressivLogReport.ENABLE_MP_PERFORMANCE_REPORT));
        }
        return this.h.booleanValue();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0JGO] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0JGB] */
    public void startReportPerformance() {
        JsRuntimeService jsRuntimeService = (JsRuntimeService) getAppContext().getService(JsRuntimeService.class);
        C0JGD c0jgd = this.a;
        if (c0jgd == null) {
            final BdpAppContext appContext = getAppContext();
            final ?? r1 = new C0JGR() { // from class: X.0JGO
                @Override // X.C0JGR
                public final void LIZ(String str) {
                    C0JGR c0jgr = this.LIZ.d;
                    if (c0jgr != null) {
                        c0jgr.LIZ(str);
                    }
                }
            };
            final C0JGP c0jgp = new C0JGP(this);
            this.b = new C0JGL(appContext, r1, c0jgp) { // from class: X.0JGB
                public long LIZJ;
                public final C0JGR LJ;
                public final C0JGW LJFF;
                public final BdpAppContext LJI;
                public long LIZ = System.currentTimeMillis();
                public long LIZIZ = System.currentTimeMillis();
                public final AtomicBoolean LIZLLL = new AtomicBoolean(true);

                public final C0JGH LIZJ() {
                    IAppInfo appInfo = this.LJI.getAppInfo();
                    C0JGH c0jgh = new C0JGH();
                    if (appInfo != null) {
                        c0jgh.LIZ = appInfo.getAppId();
                        appInfo.isGame();
                        c0jgh.LIZIZ = ((JsRuntimeService) this.LJI.getService(JsRuntimeService.class)).getBaseBundleVerString();
                    }
                    return c0jgh;
                }

                @Override // X.C0JGL
                public final void LIZ(List<C0JGN> list) throws JSONException {
                    boolean zIsGame;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.LIZIZ >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        this.LIZIZ = jCurrentTimeMillis;
                        long j = jCurrentTimeMillis - this.LIZ;
                        if (this.LIZLLL.get()) {
                            if (j >= 30000) {
                                this.LIZJ = j;
                                this.LIZ = jCurrentTimeMillis;
                                this.LIZLLL.set(false);
                            } else {
                                return;
                            }
                        } else {
                            if (C0JTV.LIZIZ()) {
                                if (j < 60000) {
                                    return;
                                }
                            } else if (j < 120000) {
                                return;
                            }
                            this.LIZJ = j;
                            this.LIZ = jCurrentTimeMillis;
                        }
                        C0JGH c0jghLIZJ = LIZJ();
                        C0JGH c0jghLIZJ2 = LIZJ();
                        IAppInfo appInfo = this.LJI.getAppInfo();
                        if (appInfo != null) {
                            zIsGame = appInfo.isGame();
                        } else {
                            zIsGame = false;
                        }
                        int i = 0;
                        while (true) {
                            ArrayList arrayList = (ArrayList) list;
                            if (i >= arrayList.size()) {
                                break;
                            }
                            ((C0JGN) arrayList.get(i)).LIZIZ(c0jghLIZJ, c0jghLIZJ2, zIsGame);
                            i++;
                        }
                        if (c0jghLIZJ.LIZJ > 0) {
                            LJ(this.LJI, c0jghLIZJ);
                        }
                        if (c0jghLIZJ2.LIZJ > 0) {
                            LJ(this.LJI, c0jghLIZJ2);
                        }
                        if (c0jghLIZJ.LJI != -1.0f) {
                            BdpAppContext bdpAppContext = this.LJI;
                            JSONObject jSONObjectLIZLLL = LIZLLL(c0jghLIZJ);
                            BdpLogger.d("tmg_MonitorInfoPackTask", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL));
                            C473260IaP c473260IaP = new C473260IaP("mp_performance_report", bdpAppContext, null, null);
                            c473260IaP.LIZ.addKVJsonObject(jSONObjectLIZLLL);
                            c473260IaP.LIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("avgCpuFront: ");
                            sb.append(jSONObjectLIZLLL.optInt("avg_cpu_front", -1));
                            BdpLogger.d("tmg_MonitorInfoPackTask", StringBuilderCache.release(sb));
                            ((GameTimeline) this.LJI.getService(GameTimeline.class)).performanceMonitor(jSONObjectLIZLLL);
                        }
                        this.LJ.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZLLL(LIZJ())));
                        if (c0jghLIZJ.LIZJ > 0) {
                            ((C0JGP) this.LJFF).LIZ.updatePerformanceData(c0jghLIZJ);
                        }
                    }
                }

                public final JSONObject LIZLLL(C0JGH c0jgh) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.mon.mon17", "gperjsonob", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (TextUtils.isEmpty(c0jgh.LIZ)) {
                        AppBrandLogger.e("tmg_MonitorInfoPackTask", "TextUtils.isEmpty(entity.appID)");
                        return jSONObject;
                    }
                    jSONObject.put("mp_id", c0jgh.LIZ);
                    jSONObject.put("_param_for_special", "micro_game");
                    jSONObject.put("lib_version", c0jgh.LIZIZ);
                    if (!this.LIZLLL.get()) {
                        boolean z = C021N.LIZ;
                        if (C021N.LIZ(Float.valueOf(c0jgh.LJI))) {
                            jSONObject.put("avg_game_fps", c0jgh.LJI);
                        }
                        float f = c0jgh.LJII;
                        if (f >= 0.0f) {
                            jSONObject.put("avg_draw_call", f);
                        }
                        float f2 = c0jgh.LJIIIZ;
                        if (f2 >= 0.0f) {
                            jSONObject.put("avg_tri", f2);
                        }
                        float f3 = c0jgh.LJIIIIZZ;
                        if (f3 >= 0.0f) {
                            jSONObject.put("avg_vert", f3);
                        }
                        float f4 = c0jgh.LJIIJ;
                        if (f4 >= 0.0f) {
                            jSONObject.put("min1_game_fps", f4);
                        }
                        int i = c0jgh.LJIIL;
                        if (i >= 0) {
                            jSONObject.put("avg_game_jank", i);
                        }
                        if (c0jgh.LJIILJJIL >= 0.0f) {
                            jSONObject.put("game_stutter", Math.min(r1, 1.0f));
                            return jSONObject;
                        }
                        if (c0jgh.LJIILIIL >= 0) {
                            jSONObject.put("game_stutter", Math.min((r0 * 1.0f) / (this.LIZJ * 1000), 1.0f));
                            return jSONObject;
                        }
                    }
                    return jSONObject;
                }

                public static void LJ(BdpAppContext bdpAppContext, C0JGH c0jgh) {
                    C473260IaP c473260IaP = new C473260IaP("mp_fps_monitor", bdpAppContext, null, null);
                    c473260IaP.LIZ.kv("min_fps", Long.valueOf(c0jgh.LJ));
                    c473260IaP.LIZ.kv("max_fps", Long.valueOf(c0jgh.LJFF));
                    c473260IaP.LIZ.kv("avg_fps", Float.valueOf(c0jgh.LIZLLL));
                    c473260IaP.LIZ.kv("collect_count", Integer.valueOf(c0jgh.LIZJ));
                    c473260IaP.LIZ();
                }

                @Override // X.C0JGL
                public final void LIZIZ(List<C0JGN> list, C0JGS c0jgs) throws JSONException {
                    boolean zIsGame;
                    int i = 0;
                    this.LIZLLL.set(false);
                    C0JGH c0jghLIZJ = LIZJ();
                    C0JGH c0jghLIZJ2 = LIZJ();
                    IAppInfo appInfo = this.LJI.getAppInfo();
                    if (appInfo != null) {
                        zIsGame = appInfo.isGame();
                    } else {
                        zIsGame = false;
                    }
                    while (true) {
                        ArrayList arrayList = (ArrayList) list;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        ((C0JGN) arrayList.get(i)).LIZIZ(c0jghLIZJ, c0jghLIZJ2, zIsGame);
                        i++;
                    }
                    if (c0jghLIZJ.LJI != -1.0f) {
                        ((GameTimeline) this.LJI.getService(GameTimeline.class)).performanceMonitor(LIZLLL(c0jghLIZJ));
                    }
                    if (c0jgs != null) {
                        c0jgs.LIZ();
                    }
                }

                {
                    this.LJI = appContext;
                    this.LJ = r1;
                    this.LJFF = c0jgp;
                }
            };
            jsRuntimeService.postOnJsc(new JsEngine.ScopeCallback() { // from class: X.0JG9
                @Override // com.he.jsbinding.JsEngine.ScopeCallback
                public final void run(JsScopedContext jsScopedContext) {
                    PerformanceService performanceService = this.LIZ;
                    synchronized (performanceService) {
                        C0JGD c0jgd2 = new C0JGD(performanceService.b, Looper.myLooper(), performanceService.c, Collections.emptyList());
                        QmiHandler.setName2(c0jgd2, "PerformanceService_lambda$startReportPerformance$2_mMonitorHandler");
                        performanceService.a = c0jgd2;
                        if (!((ArrayList) performanceService.i).isEmpty()) {
                            C0JGD c0jgd3 = performanceService.a;
                            ((CopyOnWriteArrayList) c0jgd3.r).addAll(performanceService.i);
                            ((ArrayList) performanceService.i).clear();
                        }
                    }
                    C0JGD c0jgd4 = performanceService.a;
                    c0jgd4.u = true;
                    c0jgd4.post(c0jgd4.v);
                    performanceService.j.startMonitor();
                }
            });
            return;
        }
        c0jgd.u = true;
        c0jgd.post(c0jgd.v);
        this.j.startMonitor();
    }

    public void cancelReportPerformance() {
        C0JGD c0jgd = this.a;
        if (c0jgd != null) {
            BdpLogger.d("PerformanceService", "cancelReportPerformance ", c0jgd.toString());
            C0JGD c0jgd2 = this.a;
            c0jgd2.u = false;
            try {
                AppBrandLogger.d("tmg_MonitorHandler", "cancelMonitorHandler ", c0jgd2.toString());
                QmiHandler.removeCallbacks2(c0jgd2, c0jgd2.v);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.mon.mon41", "can1", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.stacktrace(6, "tmg_MonitorHandler", e.getStackTrace());
            }
        }
    }

    public void setFeedBack(C0JGR c0jgr) {
        this.d = c0jgr;
    }

    public void setShareVideoCount(int i) {
        this.f = i;
    }

    public void addPerformanceMonitorListener(PerfMonitorListener perfMonitorListener) {
        this.j.addMonitorListener(perfMonitorListener);
    }

    public void manualFlushPerf(long j) {
        this.j.manualFlushMemoryMonitor(j);
    }

    public void recordDialogShow(PerfDataPacker.DialogShowEntity dialogShowEntity) {
        this.j.recordDialogShow(dialogShowEntity);
    }

    public void removePerformanceMonitorListener(PerfMonitorListener perfMonitorListener) {
        this.j.removeMonitorListener(perfMonitorListener);
    }

    public void setReportPerformance(boolean z) {
        this.h = Boolean.valueOf(z);
    }

    public void setMinimumInterval(long j) {
        this.c = j;
        C0JGD c0jgd = this.a;
        if (c0jgd != null) {
            c0jgd.f1619t = j;
        }
    }

    public void setFpsMonitorTask(C0JGA c0jga) {
        this.e = c0jga;
        synchronized (this) {
            C0JGD c0jgd = this.a;
            if (c0jgd != null) {
                ((CopyOnWriteArrayList) c0jgd.r).add(c0jga);
            } else {
                ((ArrayList) this.i).add(c0jga);
            }
        }
    }

    public void setGameInfoTask(GameInfoTask gameInfoTask) {
        synchronized (this) {
            C0JGD c0jgd = this.a;
            if (c0jgd != null) {
                ((CopyOnWriteArrayList) c0jgd.r).add(gameInfoTask);
            } else {
                ((ArrayList) this.i).add(gameInfoTask);
            }
        }
    }

    public PerformanceService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.c = 5000L;
        this.g = System.currentTimeMillis();
        this.h = null;
        this.i = new ArrayList();
        this.j = new PerfMonitor(getAppContext());
        this.k = new ArrayList();
    }

    public void flushPerformanceTestData(final C0JGS c0jgs) {
        C0JGD c0jgd = this.a;
        if (c0jgd != null) {
            BdpLogger.d("PerformanceService", "flushPerformanceTestData ", c0jgd.toString());
            final C0JGD c0jgd2 = this.a;
            if (!c0jgd2.u) {
                if (c0jgs != null) {
                    c0jgs.LIZ();
                    return;
                }
                return;
            }
            c0jgd2.post(new Runnable() { // from class: X.0JGG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList arrayList = new ArrayList(c0jgd2.r);
                    for (int i = 0; i < arrayList.size(); i++) {
                        C0JGN c0jgn = (C0JGN) arrayList.get(i);
                        c0jgn.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - c0jgn.c >= c0jgn.b) {
                            c0jgn.c = jCurrentTimeMillis;
                            c0jgn.LIZ();
                        }
                    }
                    c0jgd2.s.LIZIZ(arrayList, c0jgs);
                }
            });
            return;
        }
        if (c0jgs == null) {
            return;
        }
        c0jgs.LIZ();
    }

    public void updatePerformanceData(C0JGH c0jgh) throws JSONException {
        MetaInfo metaInfo;
        PerformanceEntity.FpsInfo fpsInfo = new PerformanceEntity.FpsInfo();
        fpsInfo.canGameUse = true;
        try {
            double d = c0jgh.LJI;
            double d2 = c0jgh.LJIIJ;
            double d3 = c0jgh.LJIIJJI;
            if (getAppContext().getAppInfo().isSCGame() && (metaInfo = getAppContext().getAppInfo().getMetaInfo()) != null && ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).isNativeGame(metaInfo)) {
                d = c0jgh.LIZLLL;
                d2 = c0jgh.LJ;
                d3 = c0jgh.LJFF;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("avg_fps", d);
            jSONObject.put("max_fps", d3);
            jSONObject.put("min_fps", d2);
            jSONObject.put("avg_game_jank", c0jgh.LJIIL);
            jSONObject.put("game_stutter", c0jgh.LJIILJJIL);
            fpsInfo.gameExtra = jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.per29", "uperd", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("PerformanceService", "#updatePerformanceData", e);
        }
        this.j.update(fpsInfo);
    }

    public synchronized C473410Iae createPerformanceTimingObj(String str, long j, String str2) {
        C473410Iae c473410Iae;
        c473410Iae = new C473410Iae(str, j, str2);
        ((ArrayList) this.k).add(c473410Iae);
        return c473410Iae;
    }
}
