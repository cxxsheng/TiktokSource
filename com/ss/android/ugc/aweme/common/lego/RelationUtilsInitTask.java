package com.ss.android.ugc.aweme.common.lego;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class RelationUtilsInitTask implements LegoTask {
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
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        if (SettingsManager.getInstance().getBooleanValue("rec_user_list_exit_keva_get_repo_support_multi_process", true)) {
            return 1;
        }
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RelationUtilsInitTask_run");
        transmitHandler.post(new Runnable() { // from class: X.0UkI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1141670fhq.LIZ.init();
                C808810VhM c808810VhM = C808810VhM.LIZ;
                if (AccountProxyService.userService().isLogin()) {
                    boolean z = C535280KsF.LIZ().getBoolean(C535280KsF.LIZJ(), false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isMobedFollowCardExitInfoToday: ");
                    sb.append(z);
                    C810840Vkd.LIZIZ(0, StringBuilderCache.release(sb));
                    if (!z) {
                        for (Map.Entry<Integer, Set<String>> entry : C808810VhM.LIZIZ.entrySet()) {
                            int i = 1 ^ (C808810VhM.LIZ.LJIILIIL(entry.getKey().intValue()) ? 1 : 0);
                            for (String str : entry.getValue()) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("follow_card_enter_from", str);
                                eventMapBuilderNewBuilder.appendParam("card_type", "card");
                                eventMapBuilderNewBuilder.appendParam("if_exit", i);
                                eventMapBuilderNewBuilder.appendParam("recommend_type", entry.getKey().intValue());
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_card_exit_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.recuser.core.model.RecUserListExitManager", "com.ss.android.ugc.aweme.recuser.core.model.RecUserListExitManager", "tryMobFollowCardExitInfo", "()V", "0");
                            }
                        }
                        String strLIZJ = C535280KsF.LIZJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("markMobedFollowCardExitInfoToday: key=");
                        sb2.append(strLIZJ);
                        C810840Vkd.LIZIZ(0, StringBuilderCache.release(sb2));
                        C535280KsF.LIZ().storeBoolean(strLIZJ, true);
                    }
                }
            }
        });
    }
}
