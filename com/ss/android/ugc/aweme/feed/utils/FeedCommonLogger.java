package com.ss.android.ugc.aweme.feed.utils;

import X.InterfaceC1240890iHs;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class FeedCommonLogger implements InterfaceC1240890iHs {
    public static final FeedCommonLogger LIZ = new FeedCommonLogger();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(903));
    public static final AtomicBoolean LIZJ = new AtomicBoolean(true);
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public static final AtomicBoolean LJ = new AtomicBoolean(false);
    public static final List<Runnable> LJFF = new ArrayList();
    public static final Object LJI = new Object();

    @Override // X.InterfaceC1240890iHs
    public final void LIZLLL() {
        LJIIIIZZ().LIZLLL();
    }

    public static InterfaceC1240890iHs LJIIIIZZ() {
        return (InterfaceC1240890iHs) LIZIZ.getValue();
    }

    static {
        Lego.INSTANCE.commit(new LegoTask() { // from class: com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger.1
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
                return WorkType.BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context) {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                if (FeedCommonLogger.LIZJ.compareAndSet(true, false)) {
                    LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.0iCW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ArrayList arrayList;
                            AtomicBoolean atomicBoolean = FeedCommonLogger.LIZLLL;
                            atomicBoolean.set(true);
                            synchronized (FeedCommonLogger.LJI) {
                                FeedCommonLogger.LJ.set(true);
                                atomicBoolean.set(false);
                                List<Runnable> list = FeedCommonLogger.LJFF;
                                arrayList = new ArrayList(list);
                                if (true ^ arrayList.isEmpty()) {
                                    FeedCommonLogger feedCommonLogger2 = FeedCommonLogger.LIZ;
                                    InterfaceC1240890iHs interfaceC1240890iHsLJIIIIZZ = FeedCommonLogger.LJIIIIZZ();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("run ");
                                    sb.append(arrayList.size());
                                    sb.append(" pendingLogs");
                                    interfaceC1240890iHsLJIIIIZZ.d("createBootFinishTask", StringBuilderCache.release(sb));
                                }
                                ((ArrayList) list).clear();
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                    });
                }
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    public final void LIZ(final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LJIIJ(new Runnable() { // from class: X.0iHp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().LIZ(message);
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    public final void LIZJ(final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LJIIJ(new Runnable() { // from class: X.0iHl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().LIZJ(message);
            }
        });
    }

    public static void LJIIJ(Runnable runnable) {
        if (LJ.get()) {
            runnable.run();
        } else {
            if (LIZLLL.get()) {
                synchronized (LJI) {
                    ((ArrayList) LJFF).add(runnable);
                }
                return;
            }
            LegoExecutor.INSTANCE.getLegoHandler().post(runnable);
        }
    }

    @Override // X.InterfaceC1240890iHs
    public final void LIZIZ(final String message, final Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        LJIIJ(new Runnable() { // from class: X.0iHh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().LIZIZ(message, th);
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    public final void LJ(final String msg, final Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJIIJ(new Runnable() { // from class: X.0iHf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().LJ(msg, th);
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    @Deprecated(message = "use i() instead")
    public final void d(final String str, final String str2) {
        LJIIJ(new Runnable() { // from class: X.0iCX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().d(str, str2);
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    public final void debug(final String tag, final String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIIJ(new Runnable() { // from class: X.0iHk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().debug(tag, str);
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    public final void i(final String str, final String str2) {
        LJIIJ(new Runnable() { // from class: X.0iHm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().i(str, str2);
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    public final void info(final String tag, final String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIIJ(new Runnable() { // from class: X.0iHo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().info(tag, str);
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    public final void w(final String str, final String str2) {
        LJIIJ(new Runnable() { // from class: X.0iHq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().w(str, str2);
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    public final void warn(final String tag, final String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIIJ(new Runnable() { // from class: X.0iHr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().warn(tag, str);
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    public final void LJFF(final String str, final String str2, final JSONObject jSONObject) {
        LJIIJ(new Runnable() { // from class: X.0iHi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().LJFF(str, str2, jSONObject);
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    public final void e(final String str, final String str2, final Throwable th) {
        LJIIJ(new Runnable() { // from class: X.0iHe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().e(str, str2, th);
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    public final void error(final String tag, final String str, final Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIIJ(new Runnable() { // from class: X.0iHg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().error(tag, str, th);
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    public final void i(final String str, final String str2, final Map<String, String> map) {
        LJIIJ(new Runnable() { // from class: X.0iFR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().i(str, str2, map);
            }
        });
    }

    public final void LJIIIZ(int i, String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (i != 2 && i != 3) {
            if (i != 4) {
                if (i != 5) {
                    if (i == 6) {
                        error(tag, message, null);
                        return;
                    }
                    return;
                }
                warn(tag, message);
                return;
            }
            info(tag, message);
            return;
        }
        debug(tag, message);
    }

    @Override // X.InterfaceC1240890iHs
    public final void i(final String str, final String str2, final String str3) {
        LJIIJ(new Runnable() { // from class: X.0iHn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().i(str, str2, str3);
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    public final void LJII(final String str, final String str2, final Map<String, String> map, final Throwable th) {
        LJIIJ(new Runnable() { // from class: X.0iCY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().LJII(str, str2, map, th);
            }
        });
    }

    @Override // X.InterfaceC1240890iHs
    public final void LJI(final String str, final String str2, final String str3, final String str4, final String str5, final int i, final JSONObject jSONObject) {
        LJIIJ(new Runnable() { // from class: X.0iHj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                FeedCommonLogger.LJIIIIZZ().LJI(str, str2, str3, str4, str5, i, jSONObject);
            }
        });
    }
}
