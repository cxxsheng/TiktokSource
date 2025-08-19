package com.ss.android.ugc.aweme.legoImp.task.memory.hprof;

import X.C1238940iEj;
import X.C997103oM;
import Y.AConsumerS114S0100000_27;
import Y.AConsumerS279S0200000_27;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.IOOMCallback;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.sweep.tools.DumpThreadsUtil;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.memory.MemoryStateUtils;
import com.ss.android.ugc.aweme.rig.RigServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;

/* loaded from: classes21.dex */
public class LaunchPthreadDumpInitTask implements LegoTask {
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
        final C1238940iEj c1238940iEj;
        if (ToolUtils.isMainProcess(context) && (c1238940iEj = (C1238940iEj) ABManager.getInstance().getValueSafely(true, "enable_launch_pthread_dump_init", 31744, C1238940iEj.class, null)) != null && c1238940iEj.LIZ) {
            Runnable runnable = new Runnable() { // from class: X.0iJK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i = c1238940iEj.LIZIZ;
                    if (i > 0 && new SecureRandom().nextInt(i) == 0) {
                        final File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ApplicationHolder.getApplication()).getAbsolutePath(), "rig_pthread_dump");
                        if (!file.exists()) {
                            file.mkdir();
                        }
                        File file2 = new File(file.getAbsolutePath(), "threads.txt");
                        File file3 = new File(file.getAbsolutePath(), "pthreads.txt");
                        File file4 = new File(file.getAbsolutePath(), "rountines.txt");
                        if (file2.exists() && file3.exists() && file4.exists()) {
                            File file5 = new File(file.getAbsolutePath(), "pthread_dump.zip");
                            if (file5.exists()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file5);
                            }
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(file2.getAbsolutePath());
                            arrayList.add(file3.getAbsolutePath());
                            arrayList.add(file4.getAbsolutePath());
                            C0HQ2.LJFF(file.getAbsolutePath(), file5.getName(), arrayList);
                            if (file5.exists()) {
                                RigServiceImpl.LIZLLL().LIZIZ(file5, "", 1005).observeOn(Schedulers.io()).subscribe(new AConsumerS279S0200000_27(this, file, 2), new AConsumerS114S0100000_27(file, 61));
                            }
                        } else {
                            if (file2.exists()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                            }
                            if (file3.exists()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                            }
                            if (file4.exists()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
                            }
                        }
                        Npth.registerOOMCallback(new IOOMCallback() { // from class: X.0iJL
                            @Override // com.bytedance.crash.IOOMCallback
                            public final void onCrash(CrashType crashType, Throwable th, Thread thread, long j) {
                                DumpThreadsUtil.procDumpThreads(file.getAbsolutePath());
                                DumpThreadsUtil.pthreadDump(file.getAbsolutePath(), Build.VERSION.SDK_INT);
                            }
                        });
                    }
                }
            };
            long jCurrentTimeMillis = ImSdkSlowDbOpCostLimitSettings.DEFAULT - (System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ);
            if (jCurrentTimeMillis < 0) {
                jCurrentTimeMillis = 1;
            }
            MemoryStateUtils.LIZ().postDelayed(runnable, jCurrentTimeMillis);
        }
    }
}
