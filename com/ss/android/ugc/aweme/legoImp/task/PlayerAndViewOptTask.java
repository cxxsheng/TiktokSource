package com.ss.android.ugc.aweme.legoImp.task;

import X.C1220930hlg;
import X.C709802j7;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.experiment.PlayerSettingCenterPreInit;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes.dex */
public class PlayerAndViewOptTask implements LegoTask {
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
        if (C709802j7.LIZIZ()) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.01BT
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (ABManager.getInstance().getBooleanValue(true, "player_setting_preload_ab_value", 31744, false)) {
                            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.01BU
                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.01Bf
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                PlayerSettingCenterPreInit.LIZIZ(PlayerSettingCenterPreInit.LIZJ);
                                            }
                                        });
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ex.PlayerSettings", "lambda$loadPlayerSettingCenter$3", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                            });
                            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.01BR
                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        C01BO.LIZLLL();
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ex.PlayerSettings", "lambda$loadPreloaderExperimentAsync$1", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                            });
                            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.01BQ
                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        C01BO.LIZJ();
                                        C01BO.LIZIZ();
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ex.PlayerSettings", "lambda$loadPlayerExperimentAsync$4", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                            });
                            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.01BS
                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        C01BO.LIZ();
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ex.PlayerSettings", "lambda$loadOtherABAsync$5", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ex.pla66", "isena", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (C709802j7.LIZIZ()) {
            C1220930hlg.LJ = true;
        }
    }
}
