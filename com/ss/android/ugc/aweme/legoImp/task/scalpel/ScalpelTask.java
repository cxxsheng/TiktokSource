package com.ss.android.ugc.aweme.legoImp.task.scalpel;

import X.C0ITO;
import X.C0UOQ;
import X.C1260560inb;
import X.C1263490isK;
import X.C1263510isM;
import X.C1272820j7N;
import X.C1272840j7P;
import X.C1272850j7Q;
import X.C1272860j7R;
import X.C1272870j7S;
import X.C1272880j7T;
import X.C1272890j7U;
import X.C1272900j7V;
import X.C1272910j7W;
import X.C1272920j7X;
import X.C1272930j7Y;
import X.C1272940j7Z;
import X.C1272950j7a;
import X.C1272960j7b;
import X.C1272970j7c;
import X.C1272980j7d;
import X.C1272990j7e;
import X.C1273040j7j;
import X.C1273100j7p;
import X.C1273180j7x;
import X.C1273190j7y;
import X.C1273770j8u;
import X.C1274060j9N;
import X.C1274430j9y;
import X.C2075807xx;
import X.C2075907xy;
import X.C959610ayC;
import X.C962690b3A;
import X.C962960b3b;
import X.C962970b3c;
import X.InterfaceC1260640inj;
import X.InterfaceC1267160iyF;
import X.InterfaceC1272800j7L;
import X.InterfaceC1273120j7r;
import X.InterfaceC1273140j7t;
import X.InterfaceC1273160j7v;
import X.InterfaceC1273170j7w;
import X.InterfaceC1273430j8M;
import X.InterfaceC1273900j97;
import X.InterfaceC1274070j9O;
import X.InterfaceC1275280jBL;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS168S0200000_37;
import Y.ARunnableS17S0110000_27;
import Y.ARunnableS363S0100000_27;
import Y.ARunnableS373S0100000_37;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.FrameMetrics;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm6.hub.config.internal.ConfigManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.libcore.config.ScalpelPerfConfigHelper;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.datastore.FeedbackPerfDataConsumer;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.datastore.SCrashType;
import com.bytedance.libcore.perfcollector.ScalpelCpuPerfCollector;
import com.bytedance.libcore.perfcollector.ScalpelCrashRegister;
import com.bytedance.libcore.perfconfig.ScalpelPerfConfigManager;
import com.bytedance.libcore.perfdatamanager.PerfDataManager;
import com.bytedance.libcore.runnable.ScalpelRunnableCollector;
import com.bytedance.libcore.runnable.ScalpelRunnableTagHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.scalpel.background_task.BackgroundTaskMonitorV2;
import com.bytedance.scalpel.highfever.HighFeverMonitor;
import com.bytedance.scalpel.probe.ScalpelProbeDoctor;
import com.bytedance.tailor.Tailor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ScalpelPerfConfigExperiment;
import com.ss.android.ugc.aweme.experiment.ScalpelProbeExperiment;
import com.ss.android.ugc.aweme.experiment.ScalpelRemoteDumpConfigExperiment;
import com.ss.android.ugc.aweme.experiment.UIRefreshMonitor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.jarvis.JarvisUploader;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.init.ScalpelAppContext;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.init.ScalpelNetworkContext;
import com.ss.android.ugc.aweme.net.monitor.TrafficErrorManager;
import com.ss.android.ugc.aweme.scalpel.VideoUploadAB;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ScalpelTask implements LegoTask {
    public volatile boolean a;
    public List<Header> b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1288));

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        LIZ(false);
        if (StringsKt__StringsJVMKt.endsWith$default(String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()), "9900", false, 2, null)) {
            ConfigManager.getInstance().registerConfigListener(new InterfaceC1267160iyF() { // from class: X.0iyG
                /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
                @Override // X.InterfaceC1267160iyF
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(org.json.JSONObject r6) {
                    /*
                        r5 = this;
                        com.ss.android.ugc.aweme.legoImp.task.scalpel.ScalpelTask r0 = r5.LIZ
                        boolean r0 = r0.a
                        if (r0 == 0) goto Le
                        java.lang.String r1 = "ScalpelTask"
                        java.lang.String r0 = "skip init from slardar config changed, because scalpel init success"
                        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0)
                        return
                    Le:
                        java.lang.String r0 = "custom_event_settings"
                        org.json.JSONObject r1 = r6.optJSONObject(r0)     // Catch: java.lang.Exception -> L45
                        if (r1 == 0) goto L42
                        java.lang.String r0 = "allow_log_type"
                        org.json.JSONObject r1 = r1.optJSONObject(r0)     // Catch: java.lang.Exception -> L45
                        if (r1 == 0) goto L42
                        java.lang.String r0 = "probe_monitor_config"
                        int r0 = r1.optInt(r0)     // Catch: java.lang.Exception -> L45
                        r3 = 1
                        if (r0 != r3) goto L42
                    L27:
                        com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler     // Catch: java.lang.Exception -> L45
                        android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()     // Catch: java.lang.Exception -> L45
                        r2.<init>(r0)     // Catch: java.lang.Exception -> L45
                        java.lang.String r0 = "ScalpelTask$run$1_onConfigChanged"
                        com.bytedance.qmi.handler.base.QmiHandler.setName2(r2, r0)     // Catch: java.lang.Exception -> L45
                        com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = (com.ss.android.ugc.bytex.async.stack.TransmitHandler) r2     // Catch: java.lang.Exception -> L45
                        X.0iyH r1 = new X.0iyH     // Catch: java.lang.Exception -> L45
                        com.ss.android.ugc.aweme.legoImp.task.scalpel.ScalpelTask r0 = r5.LIZ     // Catch: java.lang.Exception -> L45
                        r1.<init>()     // Catch: java.lang.Exception -> L45
                        r2.post(r1)     // Catch: java.lang.Exception -> L45
                        goto L44
                    L42:
                        r3 = 0
                        goto L27
                    L44:
                        return
                    L45:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.le.ta.sca8.ScalpelTask$run$1"
                        java.lang.String r2 = "onConfigChanged"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1267170iyG.LIZ(org.json.JSONObject):void");
                }
            });
        }
        C1260560inb.LJIIIZ.LJIIIIZZ = new InterfaceC1260640inj() { // from class: X.0io9
            @Override // X.InterfaceC1260640inj
            public final void LIZ(C1260910ioA c1260910ioA, int i) throws JSONException, NumberFormatException {
                boolean z;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                Iterator<C1260920ioB> it = c1260910ioA.LIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C1260920ioB next = it.next();
                    ArrayList<Long> arrayList4 = next.LIZ;
                    Intrinsics.checkNotNullExpressionValue(arrayList4, "getStack(...)");
                    arrayList.add(arrayList4);
                    arrayList2.add(Integer.valueOf(next.LIZIZ));
                    arrayList3.add(Integer.valueOf(next.LIZJ));
                }
                String strLIZ = C468000IGt.LIZIZ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0");
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
                long j = Long.parseLong(strLIZ);
                try {
                    long j2 = c1260910ioA.LIZJ;
                    long j3 = c1260910ioA.LIZLLL;
                    long j4 = c1260910ioA.LJ;
                    long j5 = c1260910ioA.LJFF;
                    ArrayList<String> arrayList5 = c1260910ioA.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(arrayList5, "getSymbols(...)");
                    long j6 = i;
                    if (!ActivityLifeObserver.getInstance().isForeground()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    byte[] bArrLIZJ = C1274890jAi.LIZJ(arrayList, arrayList2, arrayList3, j2, j3, j4, j5, arrayList5, j6, j, z);
                    List<Header> listLIZLLL = this.LIZ.b;
                    if (listLIZLLL == null) {
                        listLIZLLL = new ScalpelNetworkContext().LIZLLL();
                        this.LIZ.b = listLIZLLL;
                    }
                    JarvisUploader.LIZIZ(bArrLIZJ, listLIZLLL);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.sca8.ScalpelTask$run$2", "onJank", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [X.0j7M] */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.0jBA] */
    public final void LIZ(boolean z) {
        boolean booleanValue;
        C1272960j7b c1272960j7b;
        InterfaceC1273900j97 interfaceC1273900j97;
        C2075807xx c2075807xx;
        float fLIZJ;
        float fLIZIZ;
        long jLIZLLL;
        double d;
        C1272840j7P c1272840j7P;
        final C959610ayC c959610ayC;
        boolean z2;
        boolean z3;
        C962970b3c c962970b3c;
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0ZxV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AccountProxyService.get().addTokenInitListener(new C0VYM() { // from class: X.0Zd1
                    @Override // X.C0VYM
                    public final void onInitComplete() {
                        if (C2178331A6y.LIZIZ()) {
                            LivePlayer.playerService().registerPlayerEventObserver(new ILivePlayerEventObserver() { // from class: X.0ZcU
                                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                                public final void LIZJ(ILivePlayerClient player) {
                                    Intrinsics.checkNotNullParameter(player, "player");
                                }

                                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                                public final void onRelease() {
                                }

                                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                                public final void onStallEnd() {
                                    ILivePlayerEventObserver.DefaultImpls.onStallEnd(this);
                                }

                                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                                public final void onStallStart() {
                                    ILivePlayerEventObserver.DefaultImpls.onStallStart(this);
                                }

                                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                                public final void onStreamTrafficOverUsed(ILivePlayerClient iLivePlayerClient) {
                                    ILivePlayerEventObserver.DefaultImpls.onStreamTrafficOverUsed(this, iLivePlayerClient);
                                }

                                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                                public final void LIZIZ(State curState) {
                                    Intrinsics.checkNotNullParameter(curState, "curState");
                                }

                                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                                public final void LIZLLL(LivePlayerClient player) {
                                    Intrinsics.checkNotNullParameter(player, "player");
                                }

                                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                                public final void onStreamPreparePlay(ILivePlayerClient iLivePlayerClient, LiveRequest liveRequest) {
                                    ILivePlayerEventObserver.DefaultImpls.onStreamPreparePlay(this, iLivePlayerClient, liveRequest);
                                }

                                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                                public final void LJ(ILivePlayerClient player, JSONObject message) {
                                    Intrinsics.checkNotNullParameter(player, "player");
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    if (Intrinsics.areEqual("playing", message.optString("event_key"))) {
                                        long jOptLong = message.optLong("download_size_delta", -1L);
                                        String strOptString = message.optString("live_stream_session_id", "");
                                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                        TrafficErrorManager.LIZ.LIZIZ(jOptLong, strOptString, "live");
                                    }
                                }

                                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                                public final void LIZ(State state, String str, C0ZP4 c0zp4) {
                                    ILivePlayerEventObserver.DefaultImpls.LIZ(state, str, c0zp4);
                                }
                            });
                        }
                    }
                });
            }
        });
        if (this.a) {
            CrashlyticsWrapper.log("ScalpelTask", "scalpel init success");
            return;
        }
        if (!z && !((Boolean) this.c.getValue()).booleanValue()) {
            CrashlyticsWrapper.log("ScalpelTask", "scalpel disabled");
            return;
        }
        this.a = true;
        C1272880j7T c1272880j7T = new C1272880j7T();
        if (((Boolean) this.c.getValue()).booleanValue()) {
            Lazy lazy = ScalpelInitializer.LIZ;
            C0UOQ c0uoqLIZ = ScalpelPerfConfigExperiment.LIZ();
            if (StringsKt__StringsJVMKt.endsWith$default(String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()), "9900", false, 2, null)) {
                z2 = true;
            } else {
                z2 = false;
            }
            double doubleValue = ABManager.getInstance().getDoubleValue(true, "scalpel_dump_memory_v2", 31744, 1.0d);
            boolean zBooleanValue = ((Boolean) ScalpelPerfConfigExperiment.LIZIZ.getValue()).booleanValue();
            boolean zLIZLLL = c0uoqLIZ.LIZLLL();
            if (!c0uoqLIZ.LIZJ() && !((Boolean) ScalpelInitializer.LIZIZ.getValue()).booleanValue()) {
                z3 = false;
            } else {
                z3 = true;
            }
            C1273190j7y c1273190j7y = new C1273190j7y(zBooleanValue, zLIZLLL, z3, c0uoqLIZ.LJ(), doubleValue, c0uoqLIZ.LIZIZ(), c0uoqLIZ.LJFF(), c0uoqLIZ.LIZ(), z2, true, System.currentTimeMillis() - 1800000, 384);
            if (((Boolean) ScalpelRemoteDumpConfigExperiment.LIZIZ.getValue()).booleanValue()) {
                C962960b3b c962960b3bLIZ = ScalpelRemoteDumpConfigExperiment.LIZ();
                c962970b3c = new C962970b3c(true, c962960b3bLIZ.LIZIZ(), c962960b3bLIZ.LIZ(), c962960b3bLIZ.LIZJ());
            } else {
                c962970b3c = new C962970b3c(0);
            }
            final C1273040j7j c1273040j7j = new C1273040j7j(c1273190j7y, c962970b3c);
            ((ArrayList) c1272880j7T.LIZ).add(new InterfaceC1273170j7w(c1273040j7j) { // from class: X.0j7k
                public final C1273040j7j LIZ;

                /* JADX WARN: Type inference failed for: r0v37, types: [X.0j8w] */
                @Override // X.InterfaceC1273170j7w
                public final void init() throws Exception {
                    Context applicationContext;
                    InterfaceC1272780j7J interfaceC1272780j7J;
                    Application application;
                    C1273190j7y c1273190j7y2 = C1272670j78.LIZ;
                    C1273040j7j config = this.LIZ;
                    Intrinsics.checkNotNullParameter(config, "config");
                    if (!C1272670j78.LIZJ) {
                        C1272670j78.LIZJ = true;
                        C1272670j78.LJ(false);
                        C1273190j7y c1273190j7y3 = config.LIZ;
                        if (c1273190j7y3.LIZ && !C1272670j78.LJ) {
                            C1272670j78.LJ = true;
                            C1272670j78.LIZ = c1273190j7y3;
                            C1273480j8R c1273480j8R = C1272670j78.LIZIZ;
                            synchronized (c1273480j8R) {
                                if (!c1273480j8R.LIZ) {
                                    c1273480j8R.LIZ = true;
                                    Lazy lazy2 = PerfDataManager.LIZ;
                                    PerfDataManager.LIZJ(FeedbackPerfDataConsumer.LIZ);
                                }
                            }
                            SAppContext sAppContext = SAppContext.LIZ;
                            Context context = sAppContext.context();
                            if (context == null) {
                                applicationContext = null;
                            } else {
                                applicationContext = context.getApplicationContext();
                            }
                            if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                                application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0j79
                                    public int a;
                                    public long b;

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                                        Intrinsics.checkNotNullParameter(activity, "activity");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityDestroyed(Activity activity) {
                                        Intrinsics.checkNotNullParameter(activity, "activity");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityPaused(Activity activity) {
                                        Intrinsics.checkNotNullParameter(activity, "activity");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityResumed(Activity activity) {
                                        Intrinsics.checkNotNullParameter(activity, "activity");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                                        Intrinsics.checkNotNullParameter(activity, "activity");
                                        Intrinsics.checkNotNullParameter(outState, "outState");
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityStarted(Activity activity) {
                                        Intrinsics.checkNotNullParameter(activity, "activity");
                                        this.a++;
                                    }

                                    @Override // android.app.Application.ActivityLifecycleCallbacks
                                    public final void onActivityStopped(Activity activity) {
                                        Intrinsics.checkNotNullParameter(activity, "activity");
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        int i = this.a - 1;
                                        this.a = i;
                                        if (i == 0 && jCurrentTimeMillis - this.b > 30000) {
                                            C1273190j7y c1273190j7y4 = C1272670j78.LIZ;
                                            if (C1272670j78.LIZJ) {
                                                C1273480j8R c1273480j8R2 = C1272670j78.LIZIZ;
                                                if (c1273480j8R2.LIZ) {
                                                    ARunnableS17S0110000_27 aRunnableS17S0110000_27 = new ARunnableS17S0110000_27(c1273480j8R2, true, 4);
                                                    C0ITO c0ito = C0ITO.LIZ;
                                                    if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(c0ito.LIZ().getLooper()), ThreadMethodProxy.currentThread())) {
                                                        aRunnableS17S0110000_27.run();
                                                    } else {
                                                        c0ito.LIZ().post(aRunnableS17S0110000_27);
                                                    }
                                                }
                                            }
                                            C1272670j78.LIZ();
                                            this.b = jCurrentTimeMillis;
                                        }
                                    }
                                });
                            }
                            C1273640j8h.LIZLLL = ScalpelPerfConfigHelper.LIZ();
                            ScalpelCpuPerfCollector scalpelCpuPerfCollector = ScalpelCpuPerfCollector.LIZIZ;
                            boolean zLIZ = ScalpelPerfConfigHelper.LIZ();
                            scalpelCpuPerfCollector.getClass();
                            ScalpelCpuPerfCollector.LJII = zLIZ;
                            if (!sAppContext.isDebug() || !c1273190j7y3.LJIIJJI || ((interfaceC1272780j7J = C1272790j7K.LIZ) != null && interfaceC1272780j7J.LIZ() != null)) {
                                C0ITO c0ito = C0ITO.LIZ;
                                c0ito.LIZ().postDelayed(new ARunnableS155S0000000_27(90), 75000L);
                                C1273510j8U c1273510j8U = new C1273510j8U();
                                C1272670j78.LJFF = c1273510j8U;
                                if (c1273510j8U.LIZIZ == null) {
                                    final boolean zIsMainProcess = sAppContext.isMainProcess();
                                    c1273510j8U.LIZIZ = new InterfaceC1273540j8X(zIsMainProcess) { // from class: X.0j8w
                                        public final boolean LIZ;

                                        @Override // X.InterfaceC1273540j8X
                                        public final void LIZLLL(List<Object> perfInfoList, boolean z4) {
                                            Intrinsics.checkNotNullParameter(perfInfoList, "perfInfoList");
                                        }

                                        @Override // X.InterfaceC1273570j8a
                                        public final void init() {
                                        }

                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r0v6, types: [X.0j8t] */
                                        /* JADX WARN: Type inference failed for: r0v7, types: [X.0j8v] */
                                        @Override // X.InterfaceC1273540j8X
                                        public final void start() {
                                            InterfaceC1273820j8z interfaceC1273820j8z;
                                            if (this.LIZ) {
                                                if (!ScalpelCrashRegister.LIZ && (interfaceC1273820j8z = (InterfaceC1273820j8z) ScalpelCrashRegister.LIZIZ.getValue()) != 0 && interfaceC1273820j8z.isInit()) {
                                                    ScalpelCrashRegister.LIZ = true;
                                                    interfaceC1273820j8z.LIZIZ(new InterfaceC1273830j90() { // from class: X.0j8t
                                                        @Override // X.InterfaceC1273830j90
                                                        public final void LIZ(SCrashType type, String str) {
                                                            Intrinsics.checkNotNullParameter(type, "type");
                                                            if (!TextUtils.isEmpty(str)) {
                                                                try {
                                                                    if (type != SCrashType.OOMCrash) {
                                                                        boolean z4 = ScalpelCrashRegister.LIZ;
                                                                        C1273870j94 c1273870j94 = new C1273870j94(System.currentTimeMillis(), type.getValue());
                                                                        PerfDataManager.LIZIZ(c1273870j94.LIZ, PerfInfoType.TypeCrash, c1273870j94.LIZ());
                                                                        C1272670j78.LIZ();
                                                                    }
                                                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                                                } catch (Throwable th) {
                                                                    CatcherTrace.reportThrowable(th, "c.b.lib.perfcollector.ScalpelCrashRegister$registerNpthCallback$1$1", "ocra", "java/lang/Throwable", ProfileManager.VERSION);
                                                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                                }
                                                            }
                                                        }
                                                    });
                                                    interfaceC1273820j8z.LIZ(new InterfaceC1273840j91() { // from class: X.0j8v
                                                        @Override // X.InterfaceC1273840j91
                                                        public final void LIZ(SCrashType type, long j) {
                                                            Intrinsics.checkNotNullParameter(type, "type");
                                                            boolean z4 = ScalpelCrashRegister.LIZ;
                                                            C1273870j94 c1273870j94 = new C1273870j94(j, type.getValue());
                                                            PerfDataManager.LIZIZ(c1273870j94.LIZ, PerfInfoType.TypeCrash, c1273870j94.LIZ());
                                                            C1272670j78.LIZ();
                                                        }
                                                    });
                                                    return;
                                                }
                                                return;
                                            }
                                            boolean z4 = ScalpelCrashRegister.LIZ;
                                        }

                                        {
                                            this.LIZ = zIsMainProcess;
                                        }
                                    };
                                }
                                C1273790j8w c1273790j8w = c1273510j8U.LIZIZ;
                                if (c1273790j8w != null) {
                                    c1273790j8w.start();
                                }
                                C1273510j8U c1273510j8U2 = C1272670j78.LJFF;
                                if (c1273510j8U2 != null) {
                                    c0ito.LIZ().postDelayed(new ARunnableS363S0100000_27(c1273510j8U2, 9), RangesKt___RangesKt.coerceAtLeast(0L, 45000L));
                                }
                            } else {
                                throw new Exception("Not Set FileUploader");
                            }
                        }
                        C962970b3c c962970b3c2 = config.LIZIZ;
                        if (c962970b3c2.LIZ) {
                            List<Integer> list = c962970b3c2.LIZIZ;
                            if (list != null) {
                                final int[] data = CollectionsKt___CollectionsKt.toIntArray(list);
                                Intrinsics.checkNotNullParameter(data, "data");
                                new C1273000j7f(data) { // from class: X.0j7q
                                };
                            }
                            Context context2 = SAppContext.LIZ.context();
                            if (context2 != null) {
                                long j = c962970b3c2.LIZJ * 24 * 60 * 60 * 1000;
                                if (j > 0) {
                                    C1273060j7l.LIZIZ = j;
                                }
                                C1273060j7l.LIZJ = new ArrayList<>();
                                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context2, null);
                                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
                                    C1273060j7l.LIZ = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "scalpel/feedback").getAbsolutePath();
                                    C0ITO.LIZ.LIZ().postDelayed(new ARunnableS155S0000000_27(76), 1000L);
                                }
                            }
                        }
                    }
                    C1272660j77.LIZ();
                }

                {
                    Intrinsics.checkNotNullParameter(c1273040j7j, "config");
                    this.LIZ = c1273040j7j;
                }
            });
        }
        if (VideoUploadAB.LIZ()) {
            final C1263490isK c1263490isK = null;
            ((ArrayList) c1272880j7T.LIZ).add(new InterfaceC1273170j7w(c1263490isK) { // from class: X.0j7B
                public final C1263490isK LIZ;

                @Override // X.InterfaceC1273170j7w
                public final void init() {
                    C1272670j78.LJ(false);
                    C1263490isK c1263490isK2 = this.LIZ;
                    if (c1263490isK2 == null) {
                        C1272720j7D.LIZ = new InterfaceC1272730j7E(C1263480isJ.LIZIZ()) { // from class: X.0isK
                            public final InterfaceC1263500isL LIZ;

                            {
                                this.LIZ = c1263480isJ;
                            }

                            @Override // X.InterfaceC1272730j7E
                            public final void LIZ(String str) {
                                InterfaceC1263500isL interfaceC1263500isL = this.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("16(^)");
                                sb.append("video_play");
                                sb.append("(^)");
                                sb.append("NewScene");
                                sb.append("(^)");
                                sb.append(str);
                                ((C1263480isJ) interfaceC1263500isL).LIZJ(4, StringBuilderCache.release(sb));
                            }

                            @Override // X.InterfaceC1272730j7E
                            public final void tag(String str) {
                                InterfaceC1263500isL interfaceC1263500isL = this.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("15(^)");
                                sb.append("SimPlayer");
                                sb.append("(^)");
                                sb.append(str);
                                ((C1263480isJ) interfaceC1263500isL).LIZJ(4, StringBuilderCache.release(sb));
                            }

                            @Override // X.InterfaceC1272730j7E
                            public void onEvent(String str, JSONObject jSONObject) throws JSONException {
                                C1263480isJ c1263480isJ = (C1263480isJ) this.LIZ;
                                c1263480isJ.getClass();
                                try {
                                    jSONObject.put("event_name", str);
                                    jSONObject.put("thread_name", ThreadMethodProxy.currentThread().getName());
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.lib.bu.ScalpelServerUploaderLogger", "e", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                StringBuilder sb = new StringBuilder();
                                sb.append("Event(^)");
                                sb.append(jCurrentTimeMillis);
                                sb.append("(^)17(^)");
                                sb.append(jSONObject);
                                sb.append("(^#)");
                                c1263480isJ.LIZIZ.add(sb.toString());
                                if (c1263480isJ.LIZJ.addAndGet(sb.length()) > 524288 && c1263480isJ.LIZ) {
                                    c1263480isJ.LIZLLL();
                                    c1263480isJ.LIZ = true;
                                }
                            }

                            @Override // X.InterfaceC1272730j7E
                            public final void log(int i, String str, String str2) {
                                InterfaceC1263500isL interfaceC1263500isL = this.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("14(^)");
                                sb.append("video_play");
                                sb.append("(^)");
                                sb.append(str);
                                sb.append("(^)");
                                sb.append(str2);
                                sb.append("(^)");
                                sb.append(ThreadMethodProxy.currentThread().getName());
                                ((C1263480isJ) interfaceC1263500isL).LIZJ(i, StringBuilderCache.release(sb));
                            }
                        };
                    } else {
                        C1272720j7D.LIZ = c1263490isK2;
                    }
                }

                {
                    this.LIZ = c1263490isK;
                }
            });
        }
        C1272920j7X c1272920j7X = new C1272920j7X(c1272880j7T.LIZ);
        C1272900j7V c1272900j7V = new C1272900j7V();
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_input_block_monitor", 31744, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.inp13", "isena", "java/lang/Exception", ProfileManager.VERSION);
            booleanValue = false;
        }
        if (booleanValue) {
            Lazy lazy2 = ScalpelInitializer.LIZ;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                c959610ayC = C962690b3A.LIZ;
                C959610ayC c959610ayC2 = (C959610ayC) settingsManager.getValueSafely("input_block_monitor_config", C959610ayC.class, c959610ayC);
                if (c959610ayC2 != null) {
                    c959610ayC = c959610ayC2;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set1.inp16", "ginpblmocon", "java/lang/Exception", ProfileManager.VERSION);
                c959610ayC = C962690b3A.LIZ;
            }
            final C1272950j7a c1272950j7a = new C1272950j7a();
            c1272950j7a.LIZ = LegoExecutor.INSTANCE.workExecutor(false);
            c1272950j7a.LIZIZ = true;
            c1272950j7a.LIZJ = c959610ayC.LIZ();
            c1272950j7a.LIZLLL = c959610ayC.LIZJ();
            new Object(c959610ayC) { // from class: X.0b3S
                {
                    Intrinsics.checkNotNullParameter(c959610ayC, "config");
                }
            };
            try {
                ((ArrayList) c1272900j7V.LIZ).add(new InterfaceC1273140j7t(c1272950j7a) { // from class: X.0j82
                    public final InterfaceC1273970j9E LIZ;

                    @Override // X.InterfaceC1273140j7t
                    public final int type() {
                        return 1;
                    }

                    @Override // X.InterfaceC1273140j7t
                    public final void init() {
                        C1273240j83 c1273240j83 = C1273240j83.LIZ;
                        InterfaceC1273970j9E config = this.LIZ;
                        InterfaceC1273960j9D interfaceC1273960j9D = new InterfaceC1273960j9D() { // from class: X.0j9A
                            @Override // X.InterfaceC1273960j9D
                            public final void LIZ(final InterfaceC1273970j9E config2) {
                                Application application;
                                Intrinsics.checkNotNullParameter(config2, "config");
                                if (config2.LIZJ()) {
                                    Context context = SAppContext.LIZ.context();
                                    if ((context instanceof Application) && (application = (Application) context) != null) {
                                        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks(config2) { // from class: X.0j9F
                                            public final InterfaceC1273970j9E a;

                                            @Override // android.app.Application.ActivityLifecycleCallbacks
                                            public final void onActivityDestroyed(Activity activity) {
                                                Intrinsics.checkNotNullParameter(activity, "activity");
                                            }

                                            @Override // android.app.Application.ActivityLifecycleCallbacks
                                            public final void onActivityPaused(Activity activity) {
                                                Intrinsics.checkNotNullParameter(activity, "activity");
                                            }

                                            @Override // android.app.Application.ActivityLifecycleCallbacks
                                            public final void onActivityResumed(Activity activity) {
                                                Intrinsics.checkNotNullParameter(activity, "activity");
                                            }

                                            @Override // android.app.Application.ActivityLifecycleCallbacks
                                            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                                                Intrinsics.checkNotNullParameter(activity, "activity");
                                                Intrinsics.checkNotNullParameter(outState, "outState");
                                            }

                                            @Override // android.app.Application.ActivityLifecycleCallbacks
                                            public final void onActivityStarted(Activity activity) {
                                                Intrinsics.checkNotNullParameter(activity, "activity");
                                            }

                                            @Override // android.app.Application.ActivityLifecycleCallbacks
                                            public final void onActivityStopped(Activity activity) {
                                                Intrinsics.checkNotNullParameter(activity, "activity");
                                            }

                                            {
                                                Intrinsics.checkNotNullParameter(config2, "config");
                                                this.a = config2;
                                            }

                                            @Override // android.app.Application.ActivityLifecycleCallbacks
                                            public final void onActivityCreated(Activity activity, Bundle bundle) {
                                                Intrinsics.checkNotNullParameter(activity, "activity");
                                                try {
                                                    if (Build.VERSION.SDK_INT < 24) {
                                                        return;
                                                    }
                                                    this.a.LIZIZ();
                                                    Window window = activity.getWindow();
                                                    final Window.Callback callback = window.getCallback();
                                                    Intrinsics.checkNotNullExpressionValue(callback, "window.callback");
                                                    final InterfaceC1273970j9E interfaceC1273970j9E = this.a;
                                                    window.setCallback(new Window.Callback(callback, interfaceC1273970j9E) { // from class: X.0zcj
                                                        public final Window.Callback a;
                                                        public final InterfaceC1273970j9E b;
                                                        public long c;

                                                        @Override // android.view.Window.Callback
                                                        public final void onAttachedToWindow() {
                                                            this.a.onAttachedToWindow();
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final void onContentChanged() {
                                                            this.a.onContentChanged();
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final void onDetachedFromWindow() {
                                                            this.a.onDetachedFromWindow();
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final boolean onSearchRequested() {
                                                            return this.a.onSearchRequested();
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
                                                            return this.a.dispatchGenericMotionEvent(motionEvent);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                                                            return this.a.dispatchKeyEvent(keyEvent);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
                                                            return this.a.dispatchKeyShortcutEvent(keyEvent);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
                                                            return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
                                                            return this.a.dispatchTrackballEvent(motionEvent);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final void onActionModeFinished(ActionMode actionMode) {
                                                            this.a.onActionModeFinished(actionMode);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final void onActionModeStarted(ActionMode actionMode) {
                                                            this.a.onActionModeStarted(actionMode);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final View onCreatePanelView(int i) {
                                                            return this.a.onCreatePanelView(i);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final boolean onSearchRequested(SearchEvent searchEvent) {
                                                            return this.a.onSearchRequested(searchEvent);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
                                                            this.a.onWindowAttributesChanged(layoutParams);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final void onWindowFocusChanged(boolean z4) {
                                                            this.a.onWindowFocusChanged(z4);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2) {
                                                            return this.a.onWindowStartingActionMode(callback2);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                                                            int action;
                                                            ExecutorService executorServiceLIZ;
                                                            if (motionEvent == null) {
                                                                action = 0;
                                                            } else {
                                                                action = motionEvent.getAction();
                                                            }
                                                            long jUptimeMillis = SystemClock.uptimeMillis();
                                                            if (motionEvent != null) {
                                                                long eventTime = jUptimeMillis - motionEvent.getEventTime();
                                                                if (jUptimeMillis - this.c >= this.b.LIZLLL() && eventTime >= this.b.LJFF()) {
                                                                    this.c = jUptimeMillis;
                                                                    ExecutorService executorServiceLIZ2 = this.b.LIZ();
                                                                    if (executorServiceLIZ2 != null) {
                                                                        executorServiceLIZ2.submit(new ARunnableS168S0200000_37(this, action, motionEvent, jUptimeMillis, eventTime, 18));
                                                                    }
                                                                }
                                                            }
                                                            boolean zDispatchTouchEvent = this.a.dispatchTouchEvent(motionEvent);
                                                            long jUptimeMillis2 = SystemClock.uptimeMillis();
                                                            long j = -jUptimeMillis;
                                                            this.b.LJ();
                                                            if (j >= 100 && (executorServiceLIZ = this.b.LIZ()) != null) {
                                                                executorServiceLIZ.submit(new ARunnableS373S0100000_37(this, action, jUptimeMillis, jUptimeMillis2, j, 18));
                                                            }
                                                            return zDispatchTouchEvent;
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final boolean onCreatePanelMenu(int i, Menu menu) {
                                                            Intrinsics.checkNotNullParameter(menu, "menu");
                                                            return this.a.onCreatePanelMenu(i, menu);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final boolean onMenuItemSelected(int i, MenuItem item) {
                                                            Intrinsics.checkNotNullParameter(item, "item");
                                                            return this.a.onMenuItemSelected(i, item);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final boolean onMenuOpened(int i, Menu menu) {
                                                            Intrinsics.checkNotNullParameter(menu, "menu");
                                                            return this.a.onMenuOpened(i, menu);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final void onPanelClosed(int i, Menu menu) {
                                                            Intrinsics.checkNotNullParameter(menu, "menu");
                                                            this.a.onPanelClosed(i, menu);
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2, int i) {
                                                            return this.a.onWindowStartingActionMode(callback2, i);
                                                        }

                                                        {
                                                            Intrinsics.checkNotNullParameter(callback, "originCallback");
                                                            Intrinsics.checkNotNullParameter(interfaceC1273970j9E, "config");
                                                            this.a = callback;
                                                            this.b = interfaceC1273970j9E;
                                                        }

                                                        @Override // android.view.Window.Callback
                                                        public final boolean onPreparePanel(int i, View view, Menu menu) {
                                                            Intrinsics.checkNotNullParameter(menu, "menu");
                                                            return this.a.onPreparePanel(i, view, menu);
                                                        }
                                                    });
                                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.b.sca8.inputblockjava.InputBlockActivityLifecycleCallbacks", "oaccr", "java/lang/Throwable", ProfileManager.VERSION);
                                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                }
                                            }
                                        });
                                    }
                                }
                                config2.LJI();
                                List enableTypeList = CollectionsKt__CollectionsKt.listOf((Object[]) new PerfInfoType[]{PerfInfoType.TypeBlockGc, PerfInfoType.TypeLock, PerfInfoType.TypeIo, PerfInfoType.TypeBinder});
                                Lazy lazy3 = ScalpelPerfConfigManager.LIZ;
                                synchronized (ScalpelPerfConfigManager.class) {
                                    Intrinsics.checkNotNullParameter(enableTypeList, "enableTypeList");
                                    PerfDataManager.LIZ(enableTypeList);
                                }
                            }
                        };
                        synchronized (c1273240j83) {
                            Intrinsics.checkNotNullParameter(config, "config");
                            if (C1273240j83.LIZIZ) {
                                return;
                            }
                            C1273240j83.LIZIZ = true;
                            interfaceC1273960j9D.LIZ(config);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1272950j7a, "config");
                        this.LIZ = c1272950j7a;
                    }
                });
            } catch (NoClassDefFoundError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.sca8.ini.ScalpelProbeManager$Builder", "enableInputBlockProbe", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                if (!SAppContext.LIZ.isDebug()) {
                    C1273100j7p.LIZIZ("Not implement scalpel:input_block_java and input_block_base", "Scalpel");
                } else {
                    throw new NoClassDefFoundError("Not implement scalpel:input_block_java and input_block_base");
                }
            }
        }
        if (ABManager.getInstance().getBooleanValue(true, "enable_scalpel_big_jank_v2", 31744, false)) {
            Lazy lazy3 = ScalpelInitializer.LIZ;
            try {
                SettingsManager settingsManager2 = SettingsManager.getInstance();
                c1272840j7P = C1272910j7W.LIZ;
                C1272840j7P c1272840j7P2 = (C1272840j7P) settingsManager2.getValueSafely("big_jank_monitor_config", C1272840j7P.class, c1272840j7P);
                if (c1272840j7P2 != null) {
                    c1272840j7P = c1272840j7P2;
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.set1.big16", "gbigjanmo", "java/lang/Exception", ProfileManager.VERSION);
                c1272840j7P = C1272910j7W.LIZ;
            }
            try {
                ((ArrayList) c1272900j7V.LIZ).add(new C1272850j7Q(new C1273180j7x(c1272840j7P.LIZIZ(), c1272840j7P.LIZ(), c1272840j7P.LIZLLL(), 8)));
            } catch (NoClassDefFoundError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.sca8.ini.ScalpelProbeManager$Builder", "enableBigJankProbe", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                if (!SAppContext.LIZ.isDebug()) {
                    C1273100j7p.LIZIZ("Not implement scalpel:input_block_java and input_block_base", "Scalpel");
                } else {
                    throw new NoClassDefFoundError("Not implement scalpel:input_block_java and input_block_base");
                }
            }
        }
        try {
            if (ABManager.getInstance().getBooleanValue(true, "enable_high_fever_monitor", 31744, false)) {
                Lazy lazy4 = ScalpelInitializer.LIZ;
                try {
                    SettingsManager settingsManager3 = SettingsManager.getInstance();
                    c2075807xx = C2075907xy.LIZ;
                    C2075807xx c2075807xx2 = (C2075807xx) settingsManager3.getValueSafely("high_fever_monitor", C2075807xx.class, c2075807xx);
                    if (c2075807xx2 != null) {
                        c2075807xx = c2075807xx2;
                    }
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.set1.hig2", "ghigfevmo", "java/lang/Exception", ProfileManager.VERSION);
                    c2075807xx = C2075907xy.LIZ;
                }
                if (ScalpelInitializer.LIZIZ()) {
                    fLIZJ = 18.0f;
                } else {
                    fLIZJ = c2075807xx.LIZJ();
                }
                if (ScalpelInitializer.LIZIZ()) {
                    fLIZIZ = 0.0f;
                } else {
                    fLIZIZ = c2075807xx.LIZIZ();
                }
                if (ScalpelInitializer.LIZIZ()) {
                    jLIZLLL = 60000;
                } else {
                    jLIZLLL = c2075807xx.LIZLLL();
                }
                if (ScalpelInitializer.LIZIZ()) {
                    d = 0.03d;
                } else {
                    d = 0.07d;
                }
                try {
                    ((ArrayList) c1272900j7V.LIZ).add(new C1272860j7R(new C1274430j9y(fLIZJ, fLIZIZ, jLIZLLL, d)));
                } catch (NoClassDefFoundError e7) {
                    CatcherTrace.reportThrowable(e7, "c.b.sca8.ini.ScalpelProbeManager$Builder", "enableHighFeverProbe", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                    if (!SAppContext.LIZ.isDebug()) {
                        C1273100j7p.LIZIZ("Not implement scalpel:big_jank_core", "Scalpel");
                    } else {
                        throw new NoClassDefFoundError("Not implement scalpel:big_jank_core");
                    }
                }
            }
        } catch (Exception e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.ex.hig3", "isena", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            if (ABManager.getInstance().getBooleanValue(true, "enable_background_task_monitor", 31744, false)) {
                try {
                    ((ArrayList) c1272900j7V.LIZ).add(new InterfaceC1273140j7t() { // from class: X.0j8C
                        @Override // X.InterfaceC1273140j7t
                        public final int type() {
                            return 4;
                        }

                        @Override // X.InterfaceC1273140j7t
                        public final void init() {
                            Lazy lazy5 = BackgroundTaskMonitorV2.LIZ;
                            ScalpelRunnableCollector.LIZLLL.incrementAndGet();
                            ScalpelRunnableCollector.LJFF = true;
                            Lazy lazy6 = ScalpelRunnableTagHelper.LIZ;
                            C440310H8g c440310H8g = C440310H8g.LIZ;
                            Handler handlerLIZ = c440310H8g.LIZ();
                            if (handlerLIZ != null) {
                                QmiHandler.removeCallbacks2(handlerLIZ, (Runnable) ScalpelRunnableTagHelper.LJ.getValue());
                            }
                            Handler handlerLIZ2 = c440310H8g.LIZ();
                            if (handlerLIZ2 != null) {
                                handlerLIZ2.postDelayed((Runnable) ScalpelRunnableTagHelper.LJ.getValue(), 60000L);
                            }
                            Object listener = BackgroundTaskMonitorV2.LIZLLL.getValue();
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            ((CopyOnWriteArrayList) ScalpelRunnableCollector.LIZ.getValue()).add(listener);
                        }
                    });
                } catch (NoClassDefFoundError e9) {
                    CatcherTrace.reportThrowable(e9, "c.b.sca8.ini.ScalpelProbeManager$Builder", "enableBackgroundTaskProbe", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                    if (!SAppContext.LIZ.isDebug()) {
                        C1273100j7p.LIZIZ("Not implement scalpel:background-task", "Scalpel");
                    } else {
                        throw new NoClassDefFoundError("Not implement scalpel:background-task");
                    }
                }
            }
        } catch (Exception e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.ex.sca45", "isena", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            ABManager aBManager = ABManager.getInstance();
            c1272960j7b = C1272970j7c.LIZ;
            C1272960j7b c1272960j7b2 = (C1272960j7b) aBManager.getValueSafely(true, "scalpel_big_json_config", 31744, C1272960j7b.class, c1272960j7b);
            if (c1272960j7b2 != null) {
                c1272960j7b = c1272960j7b2;
            }
        } catch (Exception e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.ex.sca42", "gsca2jper2con", "java/lang/Exception", ProfileManager.VERSION);
            c1272960j7b = C1272970j7c.LIZ;
        }
        if (c1272960j7b.LIZ()) {
            final C1272990j7e c1272990j7e = new C1272990j7e(c1272960j7b.LIZLLL(), c1272960j7b.LIZJ(), c1272960j7b.LIZIZ());
            try {
                ((ArrayList) c1272900j7V.LIZ).add(new InterfaceC1273140j7t(c1272990j7e) { // from class: X.0jB1
                    public final C1272990j7e LIZ;

                    @Override // X.InterfaceC1273140j7t
                    public final int type() {
                        return 9;
                    }

                    @Override // X.InterfaceC1273140j7t
                    public final void init() {
                        C1272990j7e config = this.LIZ;
                        Intrinsics.checkNotNullParameter(config, "config");
                        if (!C1275120jB5.LIZ) {
                            C1275120jB5.LIZ = true;
                            C1275050jAy c1275050jAy = C1275050jAy.LIZ;
                            InterfaceC1275130jB6 interfaceC1275130jB6 = new InterfaceC1275130jB6() { // from class: X.0jB2
                                @Override // X.InterfaceC1275130jB6
                                public final void LIZ() {
                                    if (C1275120jB5.LIZIZ) {
                                        return;
                                    }
                                    C0ITO.LIZ.LIZ().postDelayed(C1275120jB5.LIZJ, 30000L);
                                    C1275120jB5.LIZIZ = true;
                                }
                            };
                            c1275050jAy.getClass();
                            C1275050jAy.LJIIIIZZ = config;
                            C1275050jAy.LJIIIZ = interfaceC1275130jB6;
                            C1275050jAy.LJI.incrementAndGet();
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1272990j7e, "jsonConfig");
                        this.LIZ = c1272990j7e;
                    }
                });
            } catch (NoClassDefFoundError e12) {
                CatcherTrace.reportThrowable(e12, "c.b.sca8.ini.ScalpelProbeManager$Builder", "enableBigJsonProbe", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                if (!SAppContext.LIZ.isDebug()) {
                    C1273100j7p.LIZIZ("Not implement scalpel:big_json", "Scalpel");
                } else {
                    throw new NoClassDefFoundError("Not implement scalpel:big_json");
                }
            }
        }
        if (((Boolean) ScalpelProbeExperiment.LIZ.getValue()).booleanValue()) {
            final InterfaceC1275280jBL interfaceC1275280jBL = new InterfaceC1275280jBL() { // from class: X.0jBF
                @Override // X.InterfaceC1275280jBL
                public final InterfaceC1275290jBM LIZ() {
                    return new InterfaceC1275290jBM() { // from class: X.0jBG
                        @Override // X.InterfaceC1275290jBM
                        public final void LIZ(C1275240jBH event) {
                            Intrinsics.checkNotNullParameter(event, "event");
                        }

                        @Override // X.InterfaceC1275290jBM
                        public final void LIZIZ(C1275240jBH event, C1275210jBE config, boolean z4) throws JSONException {
                            Intrinsics.checkNotNullParameter(event, "event");
                            Intrinsics.checkNotNullParameter(config, "config");
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("probe_name", event.LIZ);
                            jSONObject.put("probe_issue", z4 ? 1 : 0);
                            jSONObject.put("probe_number_value", event.LJIIIIZZ);
                            jSONObject.put("probe_string_value", String.valueOf(event.LJIIIIZZ));
                            jSONObject.put("probe_start_state", String.valueOf(event.LJII));
                            jSONObject.put("probe_expect_state", String.valueOf(config.LIZ));
                            jSONObject.put("probe_terminal_state", String.valueOf(event.LJIIIIZZ));
                            jSONObject.put("probe_start_timestamp", event.LIZJ);
                            jSONObject.put("probe_end_timestamp", event.LIZLLL);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("scalpel_probe", jSONObject, "com.ss.android.ugc.aweme.legoImp.task.scalpel.init.ScalpelProbeDoctorConfig", "com.ss.android.ugc.aweme.legoImp.task.scalpel.init.ScalpelProbeDoctorConfig$reporter$1", "report", "(Lcom/bytedance/scalpel/probe/SBaseProbeEvent;Lcom/bytedance/scalpel/probe/SProbeConfig;Z)V", "0");
                        }
                    };
                }

                @Override // X.InterfaceC1275280jBL
                public final C1275210jBE LIZIZ() {
                    return new C1275210jBE(0);
                }
            };
            try {
                ((ArrayList) c1272900j7V.LIZ).add(new InterfaceC1273140j7t(interfaceC1275280jBL) { // from class: X.0j81
                    public final InterfaceC1275280jBL LIZ;

                    @Override // X.InterfaceC1273140j7t
                    public final int type() {
                        return 20;
                    }

                    @Override // X.InterfaceC1273140j7t
                    public final void init() {
                        Lazy lazy5 = ScalpelProbeDoctor.LIZ;
                        InterfaceC1275280jBL config = this.LIZ;
                        Intrinsics.checkNotNullParameter(config, "config");
                        ScalpelProbeDoctor.LIZIZ = config;
                        ScalpelProbeDoctor.LIZJ = true;
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1275280jBL, "config");
                        this.LIZ = interfaceC1275280jBL;
                    }
                });
            } catch (NoClassDefFoundError e13) {
                CatcherTrace.reportThrowable(e13, "c.b.sca8.ini.ScalpelProbeManager$Builder", "enableCustomizeProbe", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                if (!SAppContext.LIZ.isDebug()) {
                    C1273100j7p.LIZIZ("Not implement scalpel:probe", "Scalpel");
                } else {
                    throw new NoClassDefFoundError("Not implement scalpel:probe");
                }
            }
        }
        InterfaceC1273900j97 interfaceC1273900j972 = C1272820j7N.LIZ;
        if (interfaceC1273900j972 != null && !interfaceC1273900j972.LIZ() && (interfaceC1273900j97 = C1272820j7N.LIZ) != null) {
            interfaceC1273900j97.LIZIZ();
        }
        C1272940j7Z c1272940j7Z = new C1272940j7Z(c1272900j7V.LIZ);
        C1272890j7U c1272890j7U = new C1272890j7U();
        Lazy lazy5 = ScalpelInitializer.LIZ;
        final C1272870j7S c1272870j7S = new C1272870j7S();
        c1272870j7S.LIZ = true;
        c1272870j7S.LIZIZ = true;
        c1272870j7S.LIZJ = false;
        c1272870j7S.LIZLLL = new InterfaceC1273430j8M() { // from class: X.0j7u
            @Override // X.InterfaceC1273430j8M
            public final void s(String fullName, String simpleName) {
                Intrinsics.checkNotNullParameter(fullName, "fullName");
                Intrinsics.checkNotNullParameter(simpleName, "simpleName");
            }

            @Override // X.InterfaceC1273430j8M
            public final void t(String fullName, String simpleName) {
                Intrinsics.checkNotNullParameter(fullName, "fullName");
                Intrinsics.checkNotNullParameter(simpleName, "simpleName");
            }
        };
        ((ArrayList) c1272890j7U.LIZ).add(new InterfaceC1273160j7v(c1272870j7S) { // from class: X.0j8F
            public final C0WOX LIZ;

            @Override // X.InterfaceC1273160j7v
            public final void init() {
                Context applicationContext;
                Application application;
                Context context = SAppContext.LIZ.context();
                InterfaceC1273430j8M interfaceC1273430j8MLIZIZ = null;
                if (context == null) {
                    applicationContext = null;
                } else {
                    applicationContext = context.getApplicationContext();
                }
                if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                    C1273370j8G c1273370j8G = C1273370j8G.LIZ;
                    C0WOX c0wox = this.LIZ;
                    c1273370j8G.getClass();
                    if (!C1273370j8G.LIZJ) {
                        if (c0wox != null) {
                            interfaceC1273430j8MLIZIZ = c0wox.LIZIZ();
                        }
                        C1273370j8G.LIZLLL = new C1273390j8I(interfaceC1273430j8MLIZIZ);
                        C1273380j8H c1273380j8H = new C1273380j8H();
                        C1273370j8G.LJ = c1273380j8H;
                        application.registerActivityLifecycleCallbacks(c1273380j8H);
                        C1273370j8G.LIZIZ = c0wox;
                        C1273370j8G.LIZJ = true;
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(c1272870j7S, "config");
                this.LIZ = c1272870j7S;
            }
        });
        final ?? r6 = new InterfaceC1273900j97() { // from class: X.0jBA
            public final Map<C1275150jB8, AbstractC1275190jBC> LIZ = new LinkedHashMap();

            @Override // X.InterfaceC1273900j97
            public final int LJ() {
                return C1289940jYz.LIZIZ;
            }

            @Override // X.InterfaceC1273900j97
            public final float getFrameIntervalMillis() {
                return C1289940jYz.LIZ;
            }

            @Override // X.InterfaceC1273900j97
            public final boolean LIZ() {
                return MainThreadMonitor.LJJII.LJJIFFI;
            }

            @Override // X.InterfaceC1273900j97
            public final void LIZIZ() {
                MainThreadMonitor.LJJII.LJI();
            }

            @Override // X.InterfaceC1273900j97
            public final void LIZLLL(final C1275150jB8 c1275150jB8) {
                AbstractC1275190jBC abstractC1275190jBC = new AbstractC1275190jBC(c1275150jB8) { // from class: X.0jBB
                    public final C1275150jB8 a;

                    {
                        this.a = c1275150jB8;
                    }

                    @Override // X.AbstractC1275190jBC
                    public final void dispatchBegin(String str) {
                        super.dispatchBegin(str);
                        C1275150jB8 c1275150jB82 = this.a;
                        if (c1275150jB82 != null) {
                            c1275150jB82.LIZ(str);
                        }
                    }

                    @Override // X.AbstractC1275190jBC
                    public final void onFrameMetricsAvailable(String str, FrameMetrics frameMetrics, int i) {
                        super.onFrameMetricsAvailable(str, frameMetrics, i);
                    }

                    @Override // X.AbstractC1275190jBC
                    public final void doFrame(String str, long j, long j2) {
                        super.doFrame(str, j, j2);
                        C1275150jB8 c1275150jB82 = this.a;
                        if (c1275150jB82 != null) {
                            c1275150jB82.LIZJ(str, j, j2);
                        }
                    }

                    @Override // X.AbstractC1275190jBC
                    public final void dispatchEnd(long j, long j2, long j3, long j4, boolean z4) {
                        super.dispatchEnd(j, j2, j3, j4, z4);
                        C1275150jB8 c1275150jB82 = this.a;
                        if (c1275150jB82 != null) {
                            c1275150jB82.LIZIZ(j, j2, j3, j4, z4);
                        }
                    }
                };
                this.LIZ.put(c1275150jB8, abstractC1275190jBC);
                MainThreadMonitor.LJJII.LIZLLL(abstractC1275190jBC);
            }

            @Override // X.InterfaceC1273900j97
            public final ByteString LIZJ(byte[] data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return ByteString.Companion.of(Arrays.copyOf(data, data.length));
            }
        };
        final ?? r5 = new InterfaceC1272800j7L() { // from class: X.0j7M
            @Override // X.InterfaceC1272800j7L
            public final void LIZ(String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                Npth.dumpHprof(path);
            }

            @Override // X.InterfaceC1272800j7L
            public final void LIZIZ(String sourcePath, String targetPath) {
                Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
                Intrinsics.checkNotNullParameter(targetPath, "targetPath");
                Tailor.tailorHprof(sourcePath, targetPath);
            }
        };
        final C1273770j8u c1273770j8u = new C1273770j8u();
        ((ArrayList) c1272890j7U.LIZ).add(new InterfaceC1273160j7v(r6, r5, c1273770j8u) { // from class: X.0j7O
            public final InterfaceC1273900j97 LIZ;
            public final InterfaceC1272800j7L LIZIZ;
            public final InterfaceC1273820j8z LIZJ;

            @Override // X.InterfaceC1273160j7v
            public final void init() {
                C1272820j7N.LIZ = this.LIZ;
                C1272820j7N.LIZIZ = this.LIZIZ;
                C1272820j7N.LIZJ = this.LIZJ;
            }

            {
                this.LIZ = r6;
                this.LIZIZ = r5;
                this.LIZJ = c1273770j8u;
            }
        });
        C1272930j7Y c1272930j7Y = new C1272930j7Y(c1272890j7U.LIZ);
        ScalpelInitializer.LIZ();
        ScalpelAppContext appContext = (ScalpelAppContext) ScalpelInitializer.LIZJ.getValue();
        ScalpelNetworkContext networkContext = (ScalpelNetworkContext) ScalpelInitializer.LIZLLL.getValue();
        InterfaceC1273120j7r interfaceC1273120j7r = (InterfaceC1273120j7r) ScalpelInitializer.LJI.getValue();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(networkContext, "networkContext");
        if (!C1263510isM.LIZ) {
            if (!C1263510isM.LIZIZ) {
                C1263510isM.LIZ(appContext, networkContext, interfaceC1273120j7r);
            }
            List<? extends InterfaceC1273170j7w> list = c1272920j7X.LIZ;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1273170j7w) it.next()).init();
                }
                List<? extends InterfaceC1273140j7t> list2 = c1272940j7Z.LIZ;
                if (list2 != null) {
                    for (InterfaceC1273140j7t interfaceC1273140j7t : list2) {
                        C1272980j7d.LIZIZ(interfaceC1273140j7t.type());
                        interfaceC1273140j7t.init();
                    }
                    List<? extends InterfaceC1273160j7v> list3 = c1272930j7Y.LIZ;
                    if (list3 != null) {
                        Iterator<T> it2 = list3.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC1273160j7v) it2.next()).init();
                        }
                        if (!C1272980j7d.LIZJ) {
                            C1272980j7d.LIZJ = true;
                            C0ITO.LIZ.LIZ().postDelayed(new ARunnableS155S0000000_27(83), 50000L);
                        }
                        C1263510isM.LIZ = true;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("services");
                        throw null;
                    }
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("probeServices");
                    throw null;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("services");
                throw null;
            }
        }
        if (UIRefreshMonitor.LIZJ()) {
            C1272980j7d.LIZ().LIZIZ |= 128;
        }
        CopyOnWriteArrayList<InterfaceC1274070j9O> copyOnWriteArrayList = C1274060j9N.LIZ;
        C1274060j9N.LIZ.add(new InterfaceC1274070j9O() { // from class: X.0j9M
            @Override // X.InterfaceC1274070j9O
            public final void LIZ(long j, String sourceId, String business) {
                Intrinsics.checkNotNullParameter(sourceId, "sourceId");
                Intrinsics.checkNotNullParameter(business, "business");
                boolean z4 = HighFeverMonitor.LIZ;
                if (HighFeverMonitor.LIZIZ) {
                    if (HighFeverMonitor.LIZLLL().LIZIZ().containsKey(business)) {
                        ConcurrentHashMap<String, Long> concurrentHashMapLIZIZ = HighFeverMonitor.LIZLLL().LIZIZ();
                        Long l = HighFeverMonitor.LIZLLL().LIZIZ().get(business);
                        Intrinsics.checkNotNull(l);
                        concurrentHashMapLIZIZ.put(business, Long.valueOf(l.longValue() + j));
                        return;
                    }
                    HighFeverMonitor.LIZLLL().LIZIZ().put(business, Long.valueOf(j));
                }
            }
        });
    }
}
