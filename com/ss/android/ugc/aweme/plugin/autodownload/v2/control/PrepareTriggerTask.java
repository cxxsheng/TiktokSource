package com.ss.android.ugc.aweme.plugin.autodownload.v2.control;

import O.O;
import X.C2319431Fju;
import X.C2319501Fk1;
import X.C2319651FkG;
import X.C2319721FkN;
import X.InterfaceC1690550tz8;
import android.content.Context;
import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PrepareTriggerTask;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.aweme.plugin.config.PluginDownloadStateExt;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PrepareTriggerTask implements LegoTask {
    public final int a;
    public final SparseArray<ArrayList<C2319501Fk1>> b;
    public final Executor c;
    public final Executor d;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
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
    public final boolean serialExecute() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final ResourceType getResourceType() {
        return ResourceType.LOCAL_IO;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final int getPriority() {
        int i = this.a;
        if (i != 1 && i != 2 && i != 4) {
            return LegoTask.CC.$default$getPriority(this);
        }
        return -50;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        int i = this.a;
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    return WorkType.APP_BACKGROUND;
                }
            } else {
                return WorkType.BOOT_FINISH;
            }
        }
        return WorkType.BACKGROUND;
    }

    public final void LIZJ() {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            final ArrayList<C2319501Fk1> arrayListValueAt = this.b.valueAt(i);
            if (arrayListValueAt != null && !arrayListValueAt.isEmpty()) {
                int iKeyAt = this.b.keyAt(i);
                if (iKeyAt > 0) {
                    ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.1Fjr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LIZLLL(arrayListValueAt);
                        }
                    }, iKeyAt, TimeUnit.SECONDS);
                } else {
                    LIZLLL(arrayListValueAt);
                }
            }
        }
        PluginOrderKeeper.LIZJ();
    }

    public final void LIZLLL(final List<C2319501Fk1> list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("submitPrepareQueue: moment=");
        sb.append(this.a);
        sb.append(", queue=");
        sb.append(list);
        PluginLogger.LIZLLL("PrepareTriggerTask", StringBuilderCache.release(sb));
        this.c.execute(new Runnable(list, this) { // from class: X.1Fjp
            public CallbackRunnable _d_p;
            public final /* synthetic */ List<C2319501Fk1> a;

            @Override // java.lang.Runnable
            public final void run() {
                for (C2319501Fk1 c2319501Fk1 : this.a) {
                    if (C457880Hqh.LIZ(c2319501Fk1.LIZ)) {
                        PluginLogger.LIZLLL("PrepareTriggerTask", O.C("automatically download and install, already installed plugin: ", c2319501Fk1.LIZ));
                    } else if (c2319501Fk1.LIZIZ) {
                        try {
                            for (String str : C2319651FkG.LJI(c2319501Fk1.LIZ)) {
                                C2319531Fk4.LIZ();
                                C2319531Fk4.LJ(1, c2319501Fk1.LIZ);
                                new StringBuilder();
                                PluginLogger.LIZLLL("PrepareTriggerTask", O.C("automatically trigger download and install plugin: ", c2319501Fk1.LIZ));
                                C1289440jYB.LIZIZ(str, PluginDownloadStateExt.PRE_DOWNLOAD_TRIGGER);
                                C2319721FkN.LJIIJ(str, "PrepareTriggerTaskTrack");
                                C2320111Fl0.LJ().LIZIZ(0, str);
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.aut16.v2.con7.PrepareTriggerTask$submitPrepareQueue$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            }
        });
        this.d.execute(new Runnable() { // from class: X.1Fjo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (C2319501Fk1 c2319501Fk1 : list) {
                    if (c2319501Fk1.LIZJ) {
                        PrepareTriggerTask prepareTriggerTask = this;
                        try {
                            if (!Mira.LIZIZ(c2319501Fk1.LIZ)) {
                                String str = c2319501Fk1.LIZ;
                                prepareTriggerTask.LIZ(str, str);
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.aut16.v2.con7.PrepareTriggerTask$submitPrepareQueue$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (this.a == 4) {
            if (C2319431Fju.LJI == null) {
                synchronized (C2319431Fju.class) {
                    if (C2319431Fju.LJI == null) {
                        C2319431Fju.LJI = new C2319431Fju();
                    }
                }
            }
            C2319431Fju c2319431Fju = C2319431Fju.LJI;
            InterfaceC1690550tz8 interfaceC1690550tz8 = new InterfaceC1690550tz8() { // from class: X.1Fjs
                @Override // X.InterfaceC1690550tz8
                public final void LIZ(int i) {
                    this.LIZ.LIZJ();
                }
            };
            if (c2319431Fju.LIZLLL) {
                interfaceC1690550tz8.LIZ(0);
            }
            c2319431Fju.LJFF = interfaceC1690550tz8;
            return;
        }
        LIZJ();
    }

    public final void LIZ(String str, final String str2) {
        if (Mira.LIZIZ(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AutoPluginManagerV2 automatically load, already loaded plugin: ");
            sb.append(str2);
            C2319721FkN.LJI(StringBuilderCache.release(sb), true);
            return;
        }
        if (C2319651FkG.LIZLLL(str2)) {
            this.d.execute(new Runnable() { // from class: X.0Hu2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AutoPluginManagerV2 automatically load plugin because already installed: ");
                    sb2.append(str2);
                    C2319721FkN.LJI(StringBuilderCache.release(sb2), true);
                    C458010Hqu.LIZIZ().LJIIIIZZ(str2);
                }
            });
        } else {
            PluginOrderKeeper.LIZ(new Runnable() { // from class: X.1Fjq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object next;
                    Iterator<T> it = C2319651FkG.LJI(str2).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (!C457880Hqh.LIZ((String) next)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    String str3 = (String) next;
                    if (str3 != null) {
                        this.LIZ(str3, str2);
                        return;
                    }
                    Executor executor = this.d;
                    final String str4 = str2;
                    executor.execute(new Runnable() { // from class: X.0Hu3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("AutoPluginManagerV2 automatically load plugin when installed: ");
                            sb2.append(str4);
                            C2319721FkN.LJI(StringBuilderCache.release(sb2), true);
                            C458010Hqu.LIZIZ().LJIIIIZZ(str4);
                        }
                    });
                }
            }, str);
        }
    }

    public PrepareTriggerTask(int i, SparseArray<ArrayList<C2319501Fk1>> delayQueue, Executor preDownloadExecutor, Executor preLoadExecutor) {
        Intrinsics.checkNotNullParameter(delayQueue, "delayQueue");
        Intrinsics.checkNotNullParameter(preDownloadExecutor, "preDownloadExecutor");
        Intrinsics.checkNotNullParameter(preLoadExecutor, "preLoadExecutor");
        this.a = i;
        this.b = delayQueue;
        this.c = preDownloadExecutor;
        this.d = preLoadExecutor;
    }
}
