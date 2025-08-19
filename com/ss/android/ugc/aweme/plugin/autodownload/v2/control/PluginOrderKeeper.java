package com.ss.android.ugc.aweme.plugin.autodownload.v2.control;

import X.C2319651FkG;
import X.C2319721FkN;
import X.C457880Hqh;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderKeeper;
import com.ss.android.ugc.aweme.plugin.v2.service.PluginExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class PluginOrderKeeper {
    public static final Map<String, List<Runnable>> LIZ = new HashMap();
    public static final Map<String, List<Runnable>> LIZIZ = new HashMap();
    public static final ExecutorService LIZJ = ThreadPoolHelper.createExecutor(ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL).build());
    public static volatile boolean LIZLLL = true;

    static {
        Lego.Transaction transaction = new Lego.Transaction(null);
        transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderKeeper.1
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
                return WorkType.BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context) {
                PluginOrderKeeper.LIZJ();
            }
        });
        transaction.commit();
    }

    public static void LIZJ() {
        IPluginExperiment.LIZ.getClass();
        PluginExperiment.LJIIJJI().LJIIJ();
        PluginExperiment.LJIIJJI().LJI();
        if (LIZLLL) {
            ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.01gz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!PluginOrderKeeper.LIZLLL) {
                        return;
                    }
                    PluginOrderKeeper.LIZJ.execute(new Runnable() { // from class: X.01gy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!PluginOrderKeeper.LIZLLL) {
                                return;
                            }
                            C2319721FkN.LJI("PluginOrderKeeper plugin control end, release all", true);
                            Map<String, List<Runnable>> map = PluginOrderKeeper.LIZ;
                            PluginOrderKeeper.LIZLLL = false;
                            Iterator it = ((HashMap) PluginOrderKeeper.LIZIZ).entrySet().iterator();
                            while (it.hasNext()) {
                                for (Runnable runnable : (List) ((Map.Entry) it.next()).getValue()) {
                                    Map<String, List<Runnable>> map2 = PluginOrderKeeper.LIZ;
                                    try {
                                        runnable.run();
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.aut16.v2.con7.PluginOrderKeeper$realRememberRelease$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                            }
                            ((HashMap) PluginOrderKeeper.LIZIZ).clear();
                        }
                    });
                }
            }, 90L, TimeUnit.SECONDS);
        }
    }

    public static void LIZ(final Runnable consumer, final String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        if (C457880Hqh.LIZ(packageName)) {
            consumer.run();
        } else {
            LIZJ.execute(new Runnable() { // from class: X.1FjX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (C457880Hqh.LIZ(packageName)) {
                        consumer.run();
                        return;
                    }
                    Map<String, List<Runnable>> map = PluginOrderKeeper.LIZ;
                    String str = packageName;
                    HashMap map2 = (HashMap) map;
                    Object arrayList = map2.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map2.put(str, arrayList);
                    }
                    ((List) arrayList).add(consumer);
                }
            });
        }
    }

    public static void LIZIZ(final String packageName, final Runnable consumer) {
        String stringValue;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        if (!Mira.LIZIZ(packageName) && LIZLLL && !C2319651FkG.LIZJ() && ((stringValue = ABManager.getInstance().getStringValue(true, "plugin_order_skip_setting", 31744, "")) == null || StringsKt__StringsKt.isBlank(stringValue) || !new Regex(stringValue).matches(packageName))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PluginOrderKeeper doOnReadyOrWaitForRelease wait ");
            sb.append(packageName);
            C2319721FkN.LJI(StringBuilderCache.release(sb), true);
            LIZJ.execute(new Runnable() { // from class: X.1FjY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (PluginOrderKeeper.LIZLLL && !Mira.LIZIZ(packageName)) {
                        Map<String, List<Runnable>> map = PluginOrderKeeper.LIZIZ;
                        String str = packageName;
                        HashMap map2 = (HashMap) map;
                        Object arrayList = map2.get(str);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            map2.put(str, arrayList);
                        }
                        ((List) arrayList).add(consumer);
                        return;
                    }
                    consumer.run();
                }
            });
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PluginOrderKeeper doOnReadyOrWaitForRelease do it now ");
        sb2.append(packageName);
        C2319721FkN.LJI(StringBuilderCache.release(sb2), true);
        consumer.run();
    }
}
