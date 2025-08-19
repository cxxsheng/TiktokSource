package com.ss.android.ugc.aweme.legoImp.task;

import X.C2178201A6l;
import android.content.Context;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.requestcombine.ColdLaunchRequestCombiner;
import com.ss.android.ugc.aweme.requesttask.idle.FetchLiveSettingRequest;
import com.ss.android.ugc.aweme.requesttask.normal.FetchNoticeCountRequest;
import com.ss.android.ugc.aweme.requesttask.normal.FetchSocialCountRequest;
import com.ss.android.ugc.aweme.requesttask.normal.FetchUserSettingRequest;
import com.ss.android.ugc.aweme.requesttask.p0.FetchCombineSettingRequest;
import com.ss.android.ugc.aweme.requesttask.p0.FetchUnifiedSettingRequest;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public abstract class BaseFetchCombineSettingsTask implements LegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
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

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C2178201A6l.LIZLLL(context)) {
            CrashlyticsWrapper.log("FetchCombineSettingsTask");
            if (ColdLaunchRequestCombiner.LIZ.LIZ()) {
                Lego.RequestTransaction requestTransaction = Lego.INSTANCE.requestTransaction();
                requestTransaction.addRequest((LegoRequest) new FetchCombineSettingRequest());
                requestTransaction.commit();
                return;
            }
            Lego.RequestTransaction requestTransaction2 = Lego.INSTANCE.requestTransaction();
            requestTransaction2.add((LegoRequest) new FetchUnifiedSettingRequest("undefined"));
            requestTransaction2.addRequest(ShareProxyService.shareService().getFetchShareSettingRequest());
            requestTransaction2.addRequest((LegoRequest) new FetchUserSettingRequest());
            requestTransaction2.addRequest((LegoRequest) new FetchNoticeCountRequest());
            FetchLiveSettingRequest fetchLiveSettingRequestLJLJLLL = LiveOuterService.LLLLLLIL().LJLJLLL();
            Intrinsics.checkNotNullExpressionValue(fetchLiveSettingRequestLJLJLLL, "provideFetchLiveSettingRequest(...)");
            requestTransaction2.addRequest((LegoRequest) fetchLiveSettingRequestLJLJLLL);
            requestTransaction2.addRequest(ComplianceServiceProvider.netWorkControlService().LIZ());
            requestTransaction2.addRequest((LegoRequest) new FetchSocialCountRequest());
            requestTransaction2.commit();
            return;
        }
        TeenModeServiceProxy.INSTANCE.registerComplianceNetWorkObserver();
    }
}
