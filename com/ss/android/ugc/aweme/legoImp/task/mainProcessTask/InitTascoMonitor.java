package com.ss.android.ugc.aweme.legoImp.task.mainProcessTask;

import X.C1280020jIz;
import X.C1280030jJ0;
import X.C1280040jJ1;
import X.C1280060jJ3;
import X.C1280070jJ4;
import X.C1280080jJ5;
import X.C1280090jJ6;
import Y.ARunnableS363S0100000_27;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LaunchConfigTaskOptExperiment3140;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class InitTascoMonitor implements LegoTask {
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
        C1280080jJ5 c1280080jJ5;
        FileInputStream fileInputStream;
        DataInputStream dataInputStream;
        boolean z;
        if (((Boolean) LaunchConfigTaskOptExperiment3140.LJIIIZ.getValue()).booleanValue()) {
            return;
        }
        C1280020jIz c1280020jIz = C1280020jIz.LIZ;
        Intrinsics.checkNotNull(context);
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C1280020jIz.LJ) {
            c1280020jIz.LIZ(context);
            File file = C1280020jIz.LJFF;
            if (file != null) {
                try {
                    try {
                        fileInputStream = new FileInputStream(file);
                        Throwable th = null;
                        try {
                            dataInputStream = new DataInputStream(fileInputStream);
                        } catch (Throwable th2) {
                            try {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.thr2.tas9", "pre2ena", "java/lang/Throwable", ProfileManager.VERSION);
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    th = th2;
                                    CloseableKt.closeFinally(fileInputStream, th);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.thr2.tas9", "pre2ena", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    try {
                        if (dataInputStream.readInt() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C1280020jIz.LIZLLL = z;
                        CloseableKt.closeFinally(dataInputStream, null);
                        CloseableKt.closeFinally(fileInputStream, null);
                    } catch (Throwable th5) {
                        th = th5;
                        try {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.thr2.tas9", "pre2ena", "java/lang/Throwable", ProfileManager.VERSION);
                        } catch (Throwable th6) {
                            th = th6;
                            th = null;
                        }
                        try {
                            throw th;
                        } catch (Throwable th7) {
                            th = th7;
                            CloseableKt.closeFinally(dataInputStream, th);
                            throw th;
                        }
                    }
                } finally {
                    C1280020jIz.LJ = true;
                }
            }
        }
        if (C1280020jIz.LIZLLL) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1280060jJ3 c1280060jJ3 = new C1280070jJ4().LIZ;
            c1280060jJ3.LIZ = 600000L;
            c1280060jJ3.LIZIZ = 5;
            c1280060jJ3.LIZJ = 10;
            c1280060jJ3.LIZLLL = C1280020jIz.LIZJ;
            if (C1280040jJ1.LIZ == null) {
                C1280040jJ1.LIZ = c1280060jJ3;
                if (C1280030jJ0.LJI == null) {
                    synchronized (C1280030jJ0.class) {
                        if (C1280030jJ0.LJI == null) {
                            C1280030jJ0.LJI = new C1280030jJ0();
                        }
                    }
                }
                C1280030jJ0 c1280030jJ0 = C1280030jJ0.LJI;
                c1280030jJ0.LIZ.scheduleAtFixedRate(new ARunnableS363S0100000_27(c1280030jJ0, 82), C1280040jJ1.LIZ.LIZ, C1280040jJ1.LIZ.LIZ, TimeUnit.MILLISECONDS);
                if (C1280040jJ1.LIZJ == null) {
                    c1280080jJ5 = new C1280080jJ5(new C1280090jJ6());
                } else {
                    c1280080jJ5 = new C1280080jJ5(C1280040jJ1.LIZJ.clone());
                }
                c1280080jJ5.LIZ.getClass();
                C1280090jJ6 c1280090jJ6 = c1280080jJ5.LIZ;
                c1280090jJ6.getClass();
                if (C1280040jJ1.LIZJ == null) {
                    C1280040jJ1.LIZJ = c1280090jJ6;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tasco monitor init in ");
                    sb.append(jCurrentTimeMillis2);
                    sb.append(" ms, periodic delay 600000, exec timeout 120000, count limit thread 20, task 200, cool down 300000, ref clear size 10");
                    StringBuilderCache.release(sb);
                    return;
                }
                throw new IllegalStateException();
            }
            throw new IllegalStateException();
        }
    }
}
