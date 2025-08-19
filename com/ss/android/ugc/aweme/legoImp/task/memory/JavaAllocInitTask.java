package com.ss.android.ugc.aweme.legoImp.task.memory;

import X.C1261920ipn;
import X.C1262060iq1;
import X.C1262350iqU;
import X.C1262410iqa;
import X.C1267790izG;
import Y.ARunnableS155S0000000_27;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.JavaAllocAnrMonitorAB;
import com.ss.android.ugc.aweme.experiment.JavaAllocGCMonitorAB;
import com.ss.android.ugc.aweme.experiment.JavaAllocMonitorAB;
import com.ss.android.ugc.aweme.interfaces.IMemoryMonitor;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.memory.gc.GCIniter;
import com.ss.android.ugc.aweme.legoImp.task.memory.gc.GcCallbackReportAB;
import com.ss.android.ugc.aweme.legoImp.task.memory.hprof.LikoGcMonitor;
import com.ss.android.ugc.aweme.memory.JavaAllocGCMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.File;
import kotlin.Lazy;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes21.dex */
public final class JavaAllocInitTask implements LegoTask {
    public boolean a;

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
    public final void run(Context context) {
        boolean z;
        File[] fileArrListFiles;
        boolean z2 = false;
        if ((((Boolean) JavaAllocGCMonitorAB.LIZJ.getValue()).booleanValue() || ((Boolean) JavaAllocGCMonitorAB.LIZLLL.getValue()).booleanValue()) && JavaAllocGCMonitorAB.LIZ().LJ() != null) {
            if (((Boolean) JavaAllocGCMonitorAB.LIZLLL.getValue()).booleanValue()) {
                GCIniter.LIZIZ();
            }
            C1262410iqa c1262410iqa = LikoGcMonitor.LIZ;
            LikoGcMonitor.LIZLLL = JavaAllocGCMonitorAB.LIZ().LJ();
            LIZ(new JavaAllocGCMonitor(), false);
            z = true;
        } else {
            z = false;
        }
        if (((Boolean) JavaAllocAnrMonitorAB.LIZJ.getValue()).booleanValue() && JavaAllocAnrMonitorAB.LIZ().LJ() != null) {
            C1262060iq1 c1262060iq1LIZIZ = C1262060iq1.LIZIZ();
            c1262060iq1LIZIZ.getClass();
            try {
                File fileLIZJ = C1262060iq1.LIZJ();
                if (fileLIZJ != null && fileLIZJ.exists() && (fileArrListFiles = fileLIZJ.listFiles()) != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    File fileLIZLLL = c1262060iq1LIZIZ.LIZLLL();
                    File file = null;
                    long j = 0;
                    for (File file2 : fileArrListFiles) {
                        if (file2.isDirectory() && TextUtils.isDigitsOnly(file2.getName()) && (fileLIZLLL == null || !TextUtils.equals(file2.getName(), fileLIZLLL.getName()))) {
                            try {
                                long j2 = Long.parseLong(file2.getName());
                                if (j2 > jCurrentTimeMillis) {
                                    FileUtils.deleteFile(file2);
                                } else if (j2 > j) {
                                    if (file != null) {
                                        FileUtils.deleteFile(file);
                                    }
                                    file = file2;
                                    j = j2;
                                } else {
                                    FileUtils.deleteFile(file2);
                                }
                            } catch (NumberFormatException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem.jav", "delfiifnot1nee", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                FileUtils.deleteFile(file2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem.jav", "delfiifnot1nee", "java/lang/Throwable", ProfileManager.VERSION);
            }
            C1262410iqa c1262410iqa2 = LikoGcMonitor.LIZ;
            LikoGcMonitor.LIZLLL = JavaAllocAnrMonitorAB.LIZ().LJ();
            C1262060iq1.LIZIZ().LIZ = JavaAllocAnrMonitorAB.LIZ().LJIIJ();
            LIZ(new C1261920ipn() { // from class: X.0ipm
                @Override // X.C1261920ipn, X.InterfaceC1262360iqV
                public final IMemoryMonitor.Type getType() {
                    return IMemoryMonitor.Type.JavaAllocAnr;
                }

                @Override // X.C1261920ipn, X.InterfaceC1262360iqV
                public final void stop() {
                    super.stop();
                    C1261950ipq.LIZ = "anr";
                }

                @Override // X.C1261920ipn, X.InterfaceC1262360iqV
                public final C969020bDN LIZJ() {
                    return JavaAllocAnrMonitorAB.LIZ().LIZ();
                }

                @Override // X.C1261920ipn, X.InterfaceC1262360iqV
                public final void report() {
                    ThreadPoolHelper.getBackgroundExecutor().execute(new ARunnableS155S0000000_27(46));
                }

                @Override // X.C1261920ipn
                public final C1262160iqB LIZLLL() {
                    return new C1262160iqB(true, JavaAllocAnrMonitorAB.LIZ().LIZIZ(), JavaAllocAnrMonitorAB.LIZ().LIZJ(), JavaAllocAnrMonitorAB.LIZ().LJII(), JavaAllocAnrMonitorAB.LIZ().LJIIIIZZ());
                }

                @Override // X.C1261920ipn, X.InterfaceC1262360iqV
                public final boolean isEnable(String str) {
                    if (!((Boolean) JavaAllocAnrMonitorAB.LIZJ.getValue()).booleanValue() || RangesKt___RangesKt.random(new IntRange(0, 10000), Random.Default) >= JavaAllocAnrMonitorAB.LIZ().LJI()) {
                        return false;
                    }
                    if (!JavaAllocGCMonitor.LIZIZ.contains(str) && (str == null || !str.startsWith("gc_"))) {
                        return false;
                    }
                    return true;
                }
            }, false);
            z = true;
        }
        Lazy lazy = JavaAllocMonitorAB.LIZJ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            C1261920ipn c1261920ipn = new C1261920ipn();
            if (((Boolean) lazy.getValue()).booleanValue() && JavaAllocMonitorAB.LIZ().LIZLLL()) {
                z2 = true;
            }
            LIZ(c1261920ipn, z2);
        } else if (!z) {
            return;
        }
        if (GcCallbackReportAB.LIZ().LIZJ() > 0) {
            GCIniter.LIZ();
        }
    }

    public final void LIZ(C1261920ipn c1261920ipn, boolean z) {
        Npth.addTag("enable_java_alloc", ProfileManager.VERSION);
        C1262350iqU.LIZIZ().LIZ(c1261920ipn);
        if (!this.a && z) {
            this.a = C1267790izG.LIZIZ();
        }
    }
}
