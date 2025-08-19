package com.ss.android.legoimpl;

import X.C1986907jc;
import X.C713902jm;
import X.C714002jn;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.ThreadOptAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;

/* loaded from: classes19.dex */
public final class ThreadBootFinishOptTask implements LegoTask {
    public boolean a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(377));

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

    public final int LIZ() {
        return ((Number) this.b.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        final C713902jm c713902jm;
        if (C1986907jc.LJIIIIZZ.LIZIZ()) {
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            appMonitor.getActivityCreatedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 46), 25), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(254), 25));
            appMonitor.getActivityResumedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 47), 25), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(255), 25));
        }
        if (Math.abs(((Number) ThreadOptAB.LIZ.getValue()).intValue()) % 10 == 2) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ThreadBootFinishOptTask_run");
            transmitHandler.post(new Runnable() { // from class: X.0Up4
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:6:0x001b A[PHI: r0
                  0x001b: PHI (r0v6 int) = (r0v5 int), (r0v7 int) binds: [B:3:0x0015, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r3 = this;
                        int r2 = android.os.Process.myTid()
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.ThreadOptAB.LIZ
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Number r0 = (java.lang.Number) r0
                        int r0 = r0.intValue()
                        int r0 = r0 / 10
                        int r1 = -r0
                        r0 = -20
                        if (r1 < r0) goto L1b
                        r0 = 19
                        if (r1 <= r0) goto L1c
                    L1b:
                        r1 = r0
                    L1c:
                        com.bytedance.common.jato.JatoXL.setPriority(r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC788110Up4.run():void");
                }
            });
        }
        if (!JatoXL.isInited()) {
            return;
        }
        try {
            ABManager aBManager = ABManager.getInstance();
            c713902jm = C714002jn.LIZ;
            C713902jm c713902jm2 = (C713902jm) aBManager.getValueSafely(true, "thread_opt_ab_exp_v2", 31744, C713902jm.class, c713902jm);
            if (c713902jm2 != null) {
                c713902jm = c713902jm2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.thr16", "gthoptv2con", "java/lang/Exception", ProfileManager.VERSION);
            c713902jm = C714002jn.LIZ;
        }
        if (!c713902jm.LIZ()) {
            return;
        }
        int iMyPid = Process.myPid();
        if (c713902jm.LIZJ()) {
            JatoXL.bindBigCore();
        }
        int iLIZLLL = c713902jm.LIZLLL();
        if (iLIZLLL < -20 || iLIZLLL > 19) {
            iLIZLLL = 0;
        }
        JatoXL.setPriority(iMyPid, iLIZLLL);
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.02jl
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00a8 A[SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws java.io.IOException, java.lang.NumberFormatException {
                /*
                    r16 = this;
                    java.io.File r2 = new java.io.File
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "/proc/"
                    r1.append(r0)
                    int r0 = android.os.Process.myPid()
                    r1.append(r0)
                    java.lang.String r0 = "/task/"
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.<init>(r0)
                    boolean r0 = r2.isDirectory()
                    if (r0 == 0) goto Ld3
                    java.io.File[] r7 = r2.listFiles()
                    r12 = 0
                    r3 = -1
                    if (r7 == 0) goto Ld4
                    int r6 = r7.length
                    r5 = 0
                L2e:
                    if (r5 >= r6) goto Lb2
                    r0 = r7[r5]
                    r15 = 0
                    java.io.BufferedReader r9 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L60
                    java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L60
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L60
                    java.lang.String r0 = r0.getPath()     // Catch: java.lang.Throwable -> L60
                    r1.append(r0)     // Catch: java.lang.Throwable -> L60
                    java.lang.String r0 = "/stat"
                    r1.append(r0)     // Catch: java.lang.Throwable -> L60
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L60
                    r2.<init>(r0)     // Catch: java.lang.Throwable -> L60
                    r0 = 100
                    r9.<init>(r2, r0)     // Catch: java.lang.Throwable -> L60
                    java.lang.String r10 = r9.readLine()     // Catch: java.lang.Throwable -> L5e
                    java.lang.String r0 = "readLine(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)     // Catch: java.lang.Throwable -> L5e
                    goto L76
                L5e:
                    r8 = move-exception
                    goto L62
                L60:
                    r8 = move-exception
                    r9 = r15
                L62:
                    java.lang.String r4 = "c.s.a.leg2.ThreadBootFinishOptTask$run$2"
                    java.lang.String r2 = "ru"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r4, r2, r1, r0)     // Catch: java.lang.Throwable -> Lab
                    if (r9 == 0) goto L73
                    r9.close()
                L73:
                    java.lang.String r10 = ""
                    goto L79
                L76:
                    r9.close()
                L79:
                    int r0 = r10.length()
                    r8 = 1
                    if (r0 == 0) goto La8
                    java.lang.String r0 = " "
                    java.lang.String[] r11 = new java.lang.String[]{r0}
                    r14 = 6
                    r13 = r12
                    java.util.List r1 = kotlin.text.StringsKt.split$default(r10, r11, r12, r13, r14, r15)
                    java.lang.String[] r0 = new java.lang.String[r12]
                    java.lang.Object[] r4 = r1.toArray(r0)
                    java.lang.String[] r4 = (java.lang.String[]) r4
                    int r0 = r4.length
                    r2 = 2
                    if (r0 <= r2) goto La8
                    r1 = r4[r8]
                    java.lang.String r0 = "(Jit"
                    boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r12, r2, r15)
                    if (r0 == 0) goto La8
                    r0 = r4[r12]
                    int r3 = java.lang.Integer.parseInt(r0)
                La8:
                    int r5 = r5 + 1
                    goto L2e
                Lab:
                    r0 = move-exception
                    if (r9 == 0) goto Lb1
                    r9.close()
                Lb1:
                    throw r0
                Lb2:
                    if (r3 < 0) goto Ld4
                    r1 = r16
                    X.02jm r0 = r1
                    boolean r0 = r0.LIZIZ()
                    if (r0 == 0) goto Lc1
                    com.bytedance.common.jato.JatoXL.bindBigCore(r3)
                Lc1:
                    X.02jm r0 = r1
                    int r1 = r0.LIZLLL()
                    r0 = -20
                    if (r1 < r0) goto Ld0
                    r0 = 19
                    if (r1 > r0) goto Ld0
                    r12 = r1
                Ld0:
                    com.bytedance.common.jato.JatoXL.setPriority(r3, r12)
                Ld3:
                    return
                Ld4:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC713802jl.run():void");
            }
        });
    }
}
