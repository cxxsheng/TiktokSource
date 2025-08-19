package com.ss.android.ugc.aweme.requesttask.background;

import X.C2219421Bmz;
import X.C2219431Bn0;
import X.InterfaceC789150Uqk;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes7.dex */
public class DownloadVideoCachePluginTask implements LegoTask {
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
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
            C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
            c2219431Bn0.LIZ = context;
            c2219431Bn0.LIZIZ = "com.ss.android.ugc.aweme.videocache_v2";
            c2219431Bn0.LIZJ = true;
            c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.0NIe
                @Override // X.InterfaceC789150Uqk
                public final void onFailed(String str, boolean z) {
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onFailed(String str, boolean z, int i) {
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onFailedInMainThread(String str, boolean z, int i) {
                    C789140Uqj.LIZ(this, str, z, i);
                }

                @Override // X.InterfaceC789150Uqk
                public final void onSuccess(String str, boolean z) {
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onSuccessInMainThread(String str, boolean z) {
                    C789140Uqj.LIZIZ(this, str, z);
                }
            };
            iPluginServiceCreateIPluginServicebyMonsterPlugin.install(new C2219421Bmz(c2219431Bn0));
        }
    }
}
