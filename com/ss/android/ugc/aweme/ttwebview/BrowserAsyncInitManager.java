package com.ss.android.ugc.aweme.ttwebview;

import X.C440180H7t;
import X.InterfaceC1281310jL4;
import android.content.Context;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.lynx.webview.extension.BrowserPreInitExecutor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.aweme.ttwebview.BrowserAsyncInitManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class BrowserAsyncInitManager {
    public static boolean LIZJ;
    public static Function1<? super Boolean, Unit> LIZLLL;
    public static final boolean LJI;
    public static boolean LJII;
    public static final List<Runnable> LJIIIIZZ;
    public static Function0<Unit> LJIIIZ;
    public static final AtomicInteger LIZ = new AtomicInteger(0);
    public static final boolean LIZIZ = true;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.ttwebview.BrowserAsyncInitManager$mainThreadHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BrowserAsyncInitManager$mainThreadHandler$2_invoke");
            return transmitHandler;
        }
    });
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1401));

    /* loaded from: classes.dex */
    public static final class BootFinishTrigger implements LegoTask {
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
            BrowserAsyncInitManager.LJII = true;
            BrowserAsyncInitManager.LIZIZ(null);
        }
    }

    static {
        boolean z = false;
        String strLIZIZ = C440180H7t.LIZIZ();
        if (strLIZIZ != null && StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) "miniapp", false, 2, (Object) null)) {
            z = true;
        }
        LJI = z;
        LJIIIIZZ = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0022 A[Catch: all -> 0x003d, LOOP:0: B:13:0x001c->B:15:0x0022, LOOP_END, TryCatch #0 {, blocks: (B:5:0x0005, B:6:0x000b, B:8:0x000f, B:12:0x0015, B:13:0x001c, B:15:0x0022, B:16:0x0034), top: B:22:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.Runnable r4) {
        /*
            java.util.List<java.lang.Runnable> r3 = com.ss.android.ugc.aweme.ttwebview.BrowserAsyncInitManager.LJIIIIZZ
            monitor-enter(r3)
            if (r4 == 0) goto Lb
            r0 = r3
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L3d
            r0.add(r4)     // Catch: java.lang.Throwable -> L3d
        Lb:
            boolean r0 = com.ss.android.ugc.aweme.ttwebview.BrowserAsyncInitManager.LJII     // Catch: java.lang.Throwable -> L3d
            if (r0 != 0) goto L15
            boolean r0 = com.ss.android.ugc.aweme.ttwebview.BrowserAsyncInitManager.LJI     // Catch: java.lang.Throwable -> L3d
            if (r0 != 0) goto L15
            monitor-exit(r3)
            return
        L15:
            r0 = r3
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L3d
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L3d
        L1c:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L3d
            if (r0 == 0) goto L34
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L3d
            java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch: java.lang.Throwable -> L3d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ttwebview.BrowserAsyncInitManager.LJFF     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L3d
            java.util.concurrent.ThreadPoolExecutor r0 = (java.util.concurrent.ThreadPoolExecutor) r0     // Catch: java.lang.Throwable -> L3d
            r0.execute(r1)     // Catch: java.lang.Throwable -> L3d
            goto L1c
        L34:
            java.util.List<java.lang.Runnable> r0 = com.ss.android.ugc.aweme.ttwebview.BrowserAsyncInitManager.LJIIIIZZ     // Catch: java.lang.Throwable -> L3d
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L3d
            r0.clear()     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r3)
            return
        L3d:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ttwebview.BrowserAsyncInitManager.LIZIZ(java.lang.Runnable):void");
    }

    public static void LIZ(Context context) {
        if (context == null) {
            return;
        }
        if (((!LIZIZ || !ProcessUtils.isMainProcess(context)) && (!LJI || !LIZJ)) || !LIZ.compareAndSet(1, 2)) {
            return;
        }
        Function1<? super Boolean, Unit> function1 = LIZLLL;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoTask) new BootFinishTrigger());
        transaction.commit();
        BrowserPreInitExecutor browserPreInitExecutorLIZ = BrowserPreInitExecutor.LIZ();
        browserPreInitExecutorLIZ.LIZ = new InterfaceC1281310jL4() { // from class: X.0jL2
            @Override // X.InterfaceC1281310jL4
            public final void LIZ(Runnable runnable, BrowserPreInitExecutor.TaskThreadType taskThreadType) {
                final Function0<Unit> function0;
                if (taskThreadType == null) {
                    return;
                }
                int i = C1281300jL3.LIZ[taskThreadType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            AtomicInteger atomicInteger = BrowserAsyncInitManager.LIZ;
                            synchronized (atomicInteger) {
                                atomicInteger.set(4);
                                function0 = BrowserAsyncInitManager.LJIIIZ;
                                BrowserAsyncInitManager.LJIIIZ = null;
                            }
                            if (function0 != null) {
                                ((ThreadPoolExecutor) BrowserAsyncInitManager.LJFF.getValue()).execute(new Runnable() { // from class: X.0JbW
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        function0.invoke();
                                    }
                                });
                            }
                            Function1<? super Boolean, Unit> function12 = BrowserAsyncInitManager.LIZLLL;
                            if (function12 != null) {
                                function12.invoke(Boolean.TRUE);
                                return;
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    BrowserAsyncInitManager.LIZ.compareAndSet(2, 3);
                    BrowserAsyncInitManager.LIZIZ(runnable);
                    return;
                }
                BrowserAsyncInitManager.LIZ.compareAndSet(2, 3);
                ((Handler) BrowserAsyncInitManager.LJ.getValue()).post(runnable);
            }
        };
        browserPreInitExecutorLIZ.LIZJ();
    }
}
