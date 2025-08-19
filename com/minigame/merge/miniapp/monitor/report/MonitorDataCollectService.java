package com.minigame.merge.miniapp.monitor.report;

import X.C0JGD;
import X.C0JGE;
import X.C0JGI;
import X.C0JGJ;
import X.C0JGN;
import X.C484670Iso;
import X.C485420Iu1;
import android.os.HandlerThread;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.miniapp.monitor.GameInfoTask;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "小程序小游戏融合底座上不再通过 slardar 消费性能相关的数据")
/* loaded from: classes4.dex */
public final class MonitorDataCollectService extends ContextService<C484670Iso> {
    public final String a;
    public final int b;
    public final C0JGJ c;
    public final C0JGI d;
    public C0JGD e;
    public C0JGE f;
    public List<C0JGN> g;
    public final AtomicInteger h;

    public final C0JGJ getMonitorCategory() {
        return this.c;
    }

    public final C0JGI getMonitorMetric() {
        return this.d;
    }

    public final void startCollectData() {
        C0JGD c0jgd = this.e;
        if (c0jgd != null) {
            c0jgd.u = true;
            c0jgd.post(c0jgd.v);
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        C0JGE c0jge = this.f;
        if (c0jge != null) {
            List<C0JGN> list = this.g;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("monitorTaskList");
                list = null;
            }
            c0jge.LIZ(list);
        }
        C0JGD c0jgd = this.e;
        if (c0jgd == null) {
            return;
        }
        this.e = null;
        QmiHandler.removeCallbacksAndMessages2(c0jgd, null);
        ThreadMethodProxy.quit(c0jgd.getLooper());
    }

    public final void addMonitorTask(C0JGN task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C0JGD c0jgd = this.e;
        if (c0jgd != null) {
            List<C0JGN> list = this.g;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("monitorTaskList");
                list = null;
            }
            list.add(task);
            ((CopyOnWriteArrayList) c0jgd.r).add(task);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonitorDataCollectService(C484670Iso appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = "MonitorDataCollectService";
        this.b = 120;
        GameAppInfo gameAppInfo = appContext.e;
        Intrinsics.checkNotNullExpressionValue(gameAppInfo, "appContext.appInfo");
        this.c = new C0JGJ(gameAppInfo);
        this.d = new C0JGI(appContext.getUniqueId(), System.currentTimeMillis());
        this.h = new AtomicInteger();
    }

    public final void init(final IMglGameEngineAbility gameEngine) {
        Intrinsics.checkNotNullParameter(gameEngine, "gameEngine");
        getAppContext();
        GameSettings gameSettings = GameSettings.TT_TMA_ABTEST;
        if (C485420Iu1.LIZIZ(0, gameSettings, GameSettings.TmaABTest.ENABLE_MONITOR_REPORT) != 0) {
            getAppContext();
            JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(gameSettings, GameSettings.TmaABTest.MONITOR_LIST);
            if (jSONObjectLIZLLL.optInt("all", 0) == 1 || jSONObjectLIZLLL.optInt(getAppContext().e.getAppId(), 0) == 1) {
                if (this.e == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("monitor_collect#");
                    sb.append(this.h.incrementAndGet());
                    HandlerThread newHandlerThread = HandlerThreadUtil.getNewHandlerThread(StringBuilderCache.release(sb));
                    this.f = new C0JGE(getAppContext());
                    this.g = new ArrayList();
                    getAppContext();
                    int iOptInt = C485420Iu1.LIZLLL(gameSettings, GameSettings.TmaABTest.MONITOR_LIST).optInt("time_interval", this.b);
                    C0JGE c0jge = this.f;
                    Looper looper = newHandlerThread.getLooper();
                    long j = 1000 * iOptInt;
                    List<C0JGN> list = this.g;
                    if (list == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("monitorTaskList");
                        list = null;
                    }
                    C0JGD c0jgd = new C0JGD(c0jge, looper, j, list);
                    QmiHandler.setName2(c0jgd, "MonitorDataCollectService_init_monitorHandler");
                    this.e = c0jgd;
                }
                final GameInfoTask gameInfoTask = new GameInfoTask(getAppContext());
                C0JGD c0jgd2 = this.e;
                if (c0jgd2 != null) {
                    ((CopyOnWriteArrayList) c0jgd2.r).add(gameInfoTask);
                }
                gameEngine.post(new Runnable() { // from class: X.0J2v
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        gameEngine.openMonitor();
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "MonitorDataCollectService$init$1_run_handler");
                        final TransmitHandler transmitHandler2 = transmitHandler;
                        final IMglGameEngineAbility iMglGameEngineAbility = gameEngine;
                        final GameInfoTask gameInfoTask2 = gameInfoTask;
                        transmitHandler2.postDelayed(new Runnable() { // from class: X.0J2u
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String monitorData = iMglGameEngineAbility.getMonitorData();
                                if (monitorData != null) {
                                    gameInfoTask2.LJFF(monitorData);
                                }
                                transmitHandler2.postDelayed(this, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                            }
                        }, 0L);
                    }
                });
                return;
            }
        }
        BdpLogger.i(this.a, "can't collect monitor data, init return.");
    }
}
