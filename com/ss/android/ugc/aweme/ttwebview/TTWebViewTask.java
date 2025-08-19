package com.ss.android.ugc.aweme.ttwebview;

import X.C0JYK;
import X.C19838812cx;
import X.C20465914vu;
import X.C20466214vx;
import X.C21695619ol;
import X.C21703819q5;
import X.C21704019q7;
import X.C21705319qK;
import X.C21708319qo;
import X.InterfaceC20466414vz;
import X.InterfaceC21695019of;
import X.InterfaceC21695719om;
import X.InterfaceC818710VxK;
import X.InterfaceC818720VxL;
import android.content.Context;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.lynx.webview.TTWebDataCenter;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.LogExCallback;
import com.bytedance.lynx.webview.internal.ProcessFeatureIndex;
import com.bytedance.lynx.webview.internal.SdkSharedPrefs;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import com.ss.android.agilelogger.ILogCacheCallback;
import com.ss.android.agilelogger.LogItem;
import com.ss.android.agilelogger.utils.FormatUtils;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.ttwebview.TTWebViewTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class TTWebViewTask implements Runnable {
    public static InterfaceC818720VxL c;
    public static InterfaceC818710VxK d;
    public CallbackRunnable _d_p;
    public final Context a;
    public C21705319qK b;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C19838812cx.LIZ = new TTNetAdapter();
            long jUptimeMillis = SystemClock.uptimeMillis();
            Context context = this.a;
            String curProcessName = ToolUtils.getCurProcessName(context);
            TTWebSdk.setRunningProcessName(curProcessName);
            if (curProcessName != null) {
                if (curProcessName.contains(":sandboxed_process")) {
                    if (Keva.getRepo("ab_repo_cold_boot").getBoolean("ttwebview_sandbox_log_switch", false)) {
                    }
                } else {
                    curProcessName.contains(":hamlet_scx");
                }
                LJII(context);
                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.ttwebview.TTWebViewTask.1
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
                        return 67108872;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                    public final /* synthetic */ TriggerType triggerType() {
                        return TriggerType.TASK_BOOT_FINISH;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask
                    public final WorkType type() {
                        return WorkType.BACKGROUND;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                    public final void run(Context context2) {
                        ALogConfig.Builder builder = new ALogConfig.Builder(context2);
                        builder.setMaxDirSize(20971520);
                        builder.LJ = 2097152;
                        ALog.init(builder.build());
                        ALog.setDebug(false);
                    }
                });
                transaction.commit();
            } else {
                LJII(context);
                Lego.Transaction transaction2 = Lego.INSTANCE.transaction();
                transaction2.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.ttwebview.TTWebViewTask.1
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
                        return 67108872;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                    public final /* synthetic */ TriggerType triggerType() {
                        return TriggerType.TASK_BOOT_FINISH;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask
                    public final WorkType type() {
                        return WorkType.BACKGROUND;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                    public final void run(Context context2) {
                        ALogConfig.Builder builder = new ALogConfig.Builder(context2);
                        builder.setMaxDirSize(20971520);
                        builder.LJ = 2097152;
                        ALog.init(builder.build());
                        ALog.setDebug(false);
                    }
                });
                transaction2.commit();
            }
            LIZLLL(context, curProcessName);
            if (this.b == null) {
                this.b = new C21705319qK() { // from class: X.19q6
                    @Override // X.C21705319qK
                    public final void LIZ() {
                    }

                    @Override // X.C21705319qK
                    public final void LIZLLL() {
                    }

                    @Override // X.C21705319qK
                    public final void LJ() {
                    }

                    @Override // X.C21705319qK
                    public final void LIZIZ() {
                        try {
                            HashMap map = new HashMap();
                            map.putAll(TTWebDataCenter.LIZ());
                            Npth.addTags(map);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ttw.TTWebViewTask$2", "ofin2", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                };
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ready to init settings:");
            sb.append(curProcessName);
            C21704019q7.LIZLLL(StringBuilderCache.release(sb));
            try {
                TTWebSdk.setAppInfoGetter(new C21708319qo());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ttw.ttw2", "inset1", "java/lang/Throwable", ProfileManager.VERSION);
                C21704019q7.LIZJ("[initSettings] error. ", th);
            }
            TTWebSdk.initTTWebView(context, this.b);
            BrowserAsyncInitManager.LIZ(context);
            if (ToolUtils.isMainProcess(context)) {
                C20466214vx c20466214vx = new C20466214vx("TTWebView", new InterfaceC20466414vz() { // from class: X.19qX
                    @Override // X.InterfaceC20466414vz
                    public final void LIZ(C20466014vv c20466014vv) {
                        TTWebSdk.pullSettings(false, null, null, false, 0L);
                    }
                });
                C20465914vu.LJI.getClass();
                C20465914vu.LIZ(c20466214vx);
            }
            final long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
            taskTransaction.addTask(new LegoTask() { // from class: com.ss.android.ugc.aweme.ttwebview.TTWebViewTask.4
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
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BACKGROUND;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context2) {
                    try {
                        TTWebViewTask tTWebViewTask = TTWebViewTask.this;
                        tTWebViewTask.LIZJ(jUptimeMillis2, tTWebViewTask.a);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ttw.TTWebViewTask$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
            taskTransaction.commit();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ttw.ttw2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            C21704019q7.LIZJ("initTTWebView: ", th2);
        }
    }

    public final void LJII(Context context) {
        final ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (!ALog.isInitSuccess() && Keva.getRepo("ab_repo_cold_boot").getBoolean("ttwebview_alog_cache_switch", false)) {
            atomicBoolean.set(true);
            ALog.setILogCacheCallback(new ILogCacheCallback() { // from class: X.19qP
                @Override // com.ss.android.agilelogger.ILogCacheCallback
                public final Queue<LogItem> getCachedLog() {
                    return concurrentLinkedQueue;
                }

                @Override // com.ss.android.agilelogger.ILogCacheCallback
                public final void notifyCacheLogConsumed() {
                    atomicBoolean.set(false);
                    concurrentLinkedQueue.clear();
                }
            });
        }
        TTWebDataCenter.registerLogexCallback(context, new LogExCallback() { // from class: X.19qA
            @Override // com.bytedance.lynx.webview.internal.LogExCallback
            public final void onLogExd(String str, String str2) {
                if (atomicBoolean.get()) {
                    Queue queue = concurrentLinkedQueue;
                    this.LIZJ.getClass();
                    queue.add(TTWebViewTask.LIZ(3, str, str2));
                    if (concurrentLinkedQueue.size() > 200) {
                        concurrentLinkedQueue.remove();
                        return;
                    }
                    return;
                }
                ALog.d(str, str2);
            }

            @Override // com.bytedance.lynx.webview.internal.LogExCallback
            public final void onLogExe(String str, String str2) {
                if (atomicBoolean.get()) {
                    Queue queue = concurrentLinkedQueue;
                    this.LIZJ.getClass();
                    queue.add(TTWebViewTask.LIZ(6, str, str2));
                    if (concurrentLinkedQueue.size() > 200) {
                        concurrentLinkedQueue.remove();
                        return;
                    }
                    return;
                }
                ALog.e(str, str2);
            }

            @Override // com.bytedance.lynx.webview.internal.LogExCallback
            public final void onLogExi(String str, String str2) {
                if (atomicBoolean.get()) {
                    Queue queue = concurrentLinkedQueue;
                    this.LIZJ.getClass();
                    queue.add(TTWebViewTask.LIZ(4, str, str2));
                    if (concurrentLinkedQueue.size() > 200) {
                        concurrentLinkedQueue.remove();
                        return;
                    }
                    return;
                }
                ALog.i(str, str2);
            }
        });
    }

    public TTWebViewTask(Context context, C21703819q5 c21703819q5) {
        this.a = context;
        this.b = c21703819q5;
    }

    public static void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject.put(next, jSONObject2.optString(next));
        }
    }

    public final void LIZLLL(Context context, String str) {
        boolean z;
        boolean z2 = false;
        if (str != null && str.contains("sandboxed_process")) {
            z = true;
        } else {
            z = false;
            if (str != null) {
            }
            if (ToolUtils.isMainProcess(context) && !z && !z2) {
                return;
            }
            InterfaceC21695019of interfaceC21695019of = new InterfaceC21695019of() { // from class: X.19qN
                @Override // X.InterfaceC21695019of
                public void onCommonEvent(int i, JSONObject jSONObject, JSONObject jSONObject2) {
                    this.LIZ.getClass();
                    TTWebViewTask.LJ(i, jSONObject, jSONObject2);
                    this.LIZ.getClass();
                    TTWebViewTask.LJI(i, "websdk_exception", jSONObject, jSONObject2);
                }

                @Override // X.InterfaceC21695019of
                public void onCrucialEvent(int i, JSONObject jSONObject, JSONObject jSONObject2) {
                    this.LIZ.getClass();
                    TTWebViewTask.LJ(i, jSONObject, jSONObject2);
                    this.LIZ.getClass();
                    TTWebViewTask.LJI(i, "websdk_important", jSONObject, jSONObject2);
                }
            };
            if (TTWebContext.LIZJ(context) == null && TTWebContext.getInstance().LJIJ(ProcessFeatureIndex.ENABLE_UPLOAD_EVENT.value())) {
                int i = EventStatistics.LIZ;
                synchronized (EventStatistics.class) {
                    EventStatistics.LJI = interfaceC21695019of;
                }
                return;
            }
        }
        if (str.toLowerCase().contains("miniapp")) {
            z2 = true;
        }
        if (ToolUtils.isMainProcess(context)) {
        }
        InterfaceC21695019of interfaceC21695019of2 = new InterfaceC21695019of() { // from class: X.19qN
            @Override // X.InterfaceC21695019of
            public void onCommonEvent(int i2, JSONObject jSONObject, JSONObject jSONObject2) {
                this.LIZ.getClass();
                TTWebViewTask.LJ(i2, jSONObject, jSONObject2);
                this.LIZ.getClass();
                TTWebViewTask.LJI(i2, "websdk_exception", jSONObject, jSONObject2);
            }

            @Override // X.InterfaceC21695019of
            public void onCrucialEvent(int i2, JSONObject jSONObject, JSONObject jSONObject2) {
                this.LIZ.getClass();
                TTWebViewTask.LJ(i2, jSONObject, jSONObject2);
                this.LIZ.getClass();
                TTWebViewTask.LJI(i2, "websdk_important", jSONObject, jSONObject2);
            }
        };
        if (TTWebContext.LIZJ(context) == null) {
        }
    }

    public final void LIZJ(long j, Context context) {
        try {
            Npth.addAttachUserData(new AttachUserData() { // from class: X.19pZ
                @Override // com.bytedance.crash.AttachUserData
                public final Map<? extends String, ? extends String> getUserData(CrashType crashType) throws JSONException {
                    String str;
                    int iIndexOf;
                    HashMap map = new HashMap();
                    if (TTWebSdk.isTTWebView()) {
                        str = "TTWebView";
                    } else {
                        str = "SystemWebView";
                    }
                    map.put("WebViewType", str);
                    TTWebContext tTWebContext = TTWebContext.getInstance();
                    C21701719pk c21701719pk = tTWebContext.LIZIZ.LJIIJJI;
                    Map<String, String> map2 = new HashMap<>();
                    if (c21701719pk != null && TTWebContext.LJI()) {
                        map2 = c21701719pk.getCrashInfo();
                    }
                    map2.put("so_load_version_code", TTWebContext.LJIIJJI(true));
                    map2.put("so_local_version_code", tTWebContext.LJIIL(true));
                    map.putAll(map2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append(TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getInt("useStatus", EventType.DISABLED_BY_SWITCH.getEventCode()));
                    map.put("UseStatus", StringBuilderCache.release(sb));
                    SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
                    sdkSharedPrefs.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(sdkSharedPrefs.LIZ);
                    sb2.append("crashNumber");
                    int numericValue = 0;
                    int i = sdkSharedPrefs.LIZIZ.getInt(StringBuilderCache.release(sb2), 0);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (i == 0) {
                        sdkSharedPrefs.LJIILIIL(jCurrentTimeMillis);
                    }
                    long jLJ = sdkSharedPrefs.LJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("addCrashNumber :");
                    sb3.append(i);
                    sb3.append(",currentTime:");
                    sb3.append(jCurrentTimeMillis);
                    sb3.append(",firstCrashTime:");
                    sb3.append(jLJ);
                    C21704019q7.LIZLLL(StringBuilderCache.release(sb3));
                    sdkSharedPrefs.LIZIZ.edit().putLong("last_crash_time", jCurrentTimeMillis).apply();
                    if (i >= 20 && jCurrentTimeMillis - jLJ < 86400000) {
                        sdkSharedPrefs.LJIIJ(0);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("The number of crashes exceeds 20. First fime:");
                        sb4.append(jLJ);
                        sdkSharedPrefs.LJIIL(StringBuilderCache.release(sb4), false);
                        sdkSharedPrefs.LIZIZ.edit().putBoolean("sys_adblock_enabled", false).apply();
                        sdkSharedPrefs.LJIIJJI(true);
                        EventStatistics.LJ(EventType.CRASH_TOO_MANNY, null);
                    } else if (jCurrentTimeMillis - jLJ >= 86400000) {
                        sdkSharedPrefs.LJIIJ(1);
                        sdkSharedPrefs.LJIILIIL(jCurrentTimeMillis);
                    } else {
                        sdkSharedPrefs.LJIIJ(i + 1);
                    }
                    try {
                        String str2 = (String) map.get("CrashInfo");
                        if (str2 != null && !str2.isEmpty() && (iIndexOf = str2.indexOf("webview_count:")) != -1) {
                            int i2 = iIndexOf + 14;
                            int length = str2.length();
                            while (i2 < length) {
                                int i3 = i2 + 1;
                                char cCharAt = str2.charAt(i2);
                                if (!Character.isDigit(cCharAt)) {
                                    break;
                                }
                                numericValue = (numericValue * 10) + Character.getNumericValue(cCharAt);
                                i2 = i3;
                            }
                            if (numericValue > 0) {
                                HashMap map3 = new HashMap();
                                String str3 = LiveAudienceAvatarConfig.DEFAULT;
                                if (numericValue > 5) {
                                    str3 = "more_than_five";
                                    if (numericValue > 10) {
                                        str3 = "more_than_ten";
                                    }
                                }
                                map3.put("webview_count_status", str3);
                                Npth.addTags(map3);
                                return map;
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ttw.ttw2", "prcrai", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    return map;
                }
            }, CrashType.ALL);
            InterfaceC21695719om interfaceC21695719om = new InterfaceC21695719om() { // from class: X.19qk
            };
            if (TTWebContext.LIZJ(context) != null) {
                C21695619ol.LIZ = interfaceC21695719om;
            }
            if (ToolUtils.isMainProcess(context)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("UseStatus", TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getInt("useStatus", EventType.DISABLED_BY_SWITCH.getEventCode()));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("startUp", j);
                LJ(2, jSONObject2, jSONObject);
                jSONObject.put("startUp", j);
                MonitorUtils.monitorStatusAndDuration("websdk_exception", 2, jSONObject, null);
            }
            C0JYK c0jyk = new C0JYK() { // from class: X.0KJl
                @Override // X.C0JYK
                public final void LIZ(String str, Map<String, Object> map, Map<String, Object> map2) {
                    try {
                        JSONObject jSONObject3 = new JSONObject(map);
                        JSONObject jSONObject4 = new JSONObject(map2);
                        this.LIZ.getClass();
                        TTWebViewTask.LJFF(str, jSONObject3, jSONObject4);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ttw.TTWebViewTask$9", "onDataReport", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            if (TTWebContext.LIZJ(context) != null && TTWebContext.getInstance().LJIJ(ProcessFeatureIndex.ENABLE_UPLOAD_DATA.value())) {
                int i = EventStatistics.LIZ;
                synchronized (EventStatistics.class) {
                    EventStatistics.LJII = c0jyk;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ttw.ttw2", "incatandset1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static LogItem LIZ(int i, String str, String str2) {
        LogItem logItemObtain = LogItem.obtain(i, str, str2, ThreadMethodProxy.currentThread().getId(), false);
        logItemObtain.mFormatType = FormatUtils.TYPE.MSG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("* DELAY_LOG[");
        sb.append(logItemObtain.mThreadId);
        sb.append("] * ");
        sb.append(str2);
        logItemObtain.mObj = StringBuilderCache.release(sb);
        return logItemObtain;
    }

    public static void LJ(int i, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        if (jSONObject2 == null) {
            jSONObject2 = jSONObject4;
        }
        if (jSONObject != null) {
            jSONObject3 = jSONObject;
        }
        try {
            jSONObject3.put("status", i);
            jSONObject3.put("sdk_update_version_code", String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()));
            LIZIZ(jSONObject3, jSONObject2);
            InterfaceC818720VxL interfaceC818720VxL = c;
            if (interfaceC818720VxL != null) {
                if (interfaceC818720VxL.LIZ(i)) {
                    c.run(jSONObject3);
                    return;
                }
                return;
            }
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ttwebveiw_sdk_detail", jSONObject3, "com.ss.android.ugc.aweme.ttwebview.TTWebViewTask", "com.ss.android.ugc.aweme.ttwebview.TTWebViewTask", "sendMsg", "(Ljava/lang/String;ILorg/json/JSONObject;Lorg/json/JSONObject;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ttw.ttw2", "senms", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJFF(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            jSONObject.put("sdk_update_version_code", String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()));
            InterfaceC818710VxK interfaceC818710VxK = d;
            if (interfaceC818710VxK != null) {
                interfaceC818710VxK.filter(str);
                InterfaceC818710VxK interfaceC818710VxK2 = d;
                JSONObject jSONObject3 = new JSONObject();
                LIZIZ(jSONObject3, jSONObject);
                LIZIZ(jSONObject3, jSONObject2);
                interfaceC818710VxK2.LIZ(str, jSONObject3);
                return;
            }
            LIZIZ(jSONObject, jSONObject2);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.ttwebview.TTWebViewTask", "com.ss.android.ugc.aweme.ttwebview.TTWebViewTask", "sendMsgPerformance", "(Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "0");
            MonitorUtils.monitorDuration(str, jSONObject, jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ttw.ttw2", "senmsper", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJI(int i, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        if (jSONObject2 == null) {
            jSONObject2 = jSONObject4;
        }
        if (jSONObject == null) {
            jSONObject = jSONObject3;
        }
        try {
            MonitorUtils.monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ttw.ttw2", "senolms", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
