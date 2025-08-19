package com.ss.android.ugc.aweme.launcher.config;

import X.C385001Uv;
import android.content.Context;
import com.bytedance.frameworks.baselib.network.http.cronet.TTAppStateManager;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;

/* loaded from: classes.dex */
public final class InitQuotaTaskHelper {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    @JvmStatic
    public static final void LIZ(final int i) {
        TTAppStateManager.AppStartState appStartState;
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("quota_update_launch_state_in_background", "com/ss/android/ugc/aweme/experiment/QuotaUpdateLaunchStateExperiment", "ExpGroup2", true)) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.launcher.config.InitQuotaTaskHelper$updateLaunchType$1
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
                    TTAppStateManager.AppStartState appStartState2;
                    int i2 = i;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                appStartState2 = TTAppStateManager.AppStartState.NormalStart;
                            } else {
                                appStartState2 = TTAppStateManager.AppStartState.HotStart;
                            }
                        } else {
                            appStartState2 = TTAppStateManager.AppStartState.WarmStart;
                        }
                    } else {
                        appStartState2 = TTAppStateManager.AppStartState.ColdStart;
                    }
                    TTAppStateManager.LIZIZ(appStartState2);
                }
            });
            transaction.commit();
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    appStartState = TTAppStateManager.AppStartState.NormalStart;
                } else {
                    appStartState = TTAppStateManager.AppStartState.HotStart;
                }
            } else {
                appStartState = TTAppStateManager.AppStartState.WarmStart;
            }
        } else {
            appStartState = TTAppStateManager.AppStartState.ColdStart;
        }
        TTAppStateManager.LIZIZ(appStartState);
    }
}
