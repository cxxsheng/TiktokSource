package com.ss.android.ugc.aweme.legoImp.task;

import X.C1235250i8m;
import X.C1251120iYN;
import X.C1251150iYQ;
import X.C198500iq;
import android.content.Context;
import com.bytedance.ies.security.deeplink.IDeepLinkSecurityService;
import com.bytedance.ies.security.deeplink.impl.DeeplinkPrefetchImpl;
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

/* loaded from: classes21.dex */
public final class DeeplinkPrefetchTask implements LegoTask {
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
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        C1251120iYN c1251120iYN;
        if (C198500iq.LIZ && (c1251120iYN = C1251150iYQ.LIZLLL) != null && c1251120iYN.LJ()) {
            Lego.INSTANCE.commit(new LegoTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.DeeplinkPrefetchTask.run.1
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
                public final void run(Context context2) {
                    DeeplinkPrefetchTask.this.getClass();
                    IDeepLinkSecurityService iDeepLinkSecurityServiceLIZJ = DeeplinkPrefetchImpl.LIZJ();
                    if (iDeepLinkSecurityServiceLIZJ != null) {
                        C1235250i8m.LIZIZ("SecurityCenter", "roma preload by background");
                        iDeepLinkSecurityServiceLIZJ.LIZ(context2);
                    }
                }
            });
            return;
        }
        IDeepLinkSecurityService iDeepLinkSecurityServiceLIZJ = DeeplinkPrefetchImpl.LIZJ();
        if (iDeepLinkSecurityServiceLIZJ != null) {
            C1235250i8m.LIZIZ("SecurityCenter", "roma preload by background");
            iDeepLinkSecurityServiceLIZJ.LIZ(context);
        }
    }
}
