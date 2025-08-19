package com.ss.android.ugc.aweme.familiar.launch;

import X.C1301670jru;
import X.C19343610fH;
import X.C2219431Bn0;
import X.InterfaceC789150Uqk;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.framework.services.LocalBasicUserService;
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
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "禁止新增逻辑，社交内部业务请使用 [ISocialCommonBusinessInnerService.createSocialAppLaunchTask 新增任务]")
/* loaded from: classes35.dex */
public final class FamiliarLaunchLegoTask implements LegoTask {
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
        if (context != null && ToolUtils.isMainProcess(context)) {
            LocalBasicUserService localBasicUserService = LocalBasicUserService.INSTANCE;
            localBasicUserService.registerUpdateDatabaseFollowStatusTask();
            localBasicUserService.dealLocalBasicUserTaskOnAppLaunch();
            C19343610fH.LIZIZ.LJFF();
            final C1301670jru c1301670jru = new C1301670jru();
            final IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
            Intrinsics.checkNotNullExpressionValue(iPluginServiceCreateIPluginServicebyMonsterPlugin, "getService(...)");
            if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.ss.android.ugc.aweme.familiar_resources_plugin")) {
                C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
                c2219431Bn0.LIZIZ = "com.ss.android.ugc.aweme.familiar_resources_plugin";
                c2219431Bn0.LIZJ = true;
                c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.0l1Y
                    @Override // X.InterfaceC789150Uqk
                    public final /* synthetic */ void onFailedInMainThread(String str, boolean z, int i) {
                        C789140Uqj.LIZ(this, str, z, i);
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final /* synthetic */ void onSuccessInMainThread(String str, boolean z) {
                        C789140Uqj.LIZIZ(this, str, z);
                    }

                    @Override // X.InterfaceC789150Uqk
                    @Deprecated(message = "Deprecated in Java")
                    public final void onFailed(String str, boolean z) {
                        c1301670jru.getClass();
                        C1301670jru.LIZ("install failed");
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final void onSuccess(String str, boolean z) {
                        c1301670jru.getClass();
                        C1301670jru.LIZ("install success");
                        if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded(str)) {
                            c1301670jru.getClass();
                            C1301670jru.LIZ("start load");
                            if (iPluginServiceCreateIPluginServicebyMonsterPlugin.load(str)) {
                                c1301670jru.getClass();
                                C1301670jru.LIZ("load success");
                                return;
                            } else {
                                c1301670jru.getClass();
                                C1301670jru.LIZ("load failed");
                                return;
                            }
                        }
                        c1301670jru.getClass();
                        C1301670jru.LIZ("already loaded");
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final void onFailed(String str, boolean z, int i) {
                        C1301670jru c1301670jru2 = c1301670jru;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("install failed: ");
                        sb.append(i);
                        String strRelease = StringBuilderCache.release(sb);
                        c1301670jru2.getClass();
                        C1301670jru.LIZ(strRelease);
                    }
                };
                iPluginServiceCreateIPluginServicebyMonsterPlugin.install(c2219431Bn0.LIZ());
            }
        }
    }
}
