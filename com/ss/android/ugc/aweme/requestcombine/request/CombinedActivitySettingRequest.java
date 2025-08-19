package com.ss.android.ugc.aweme.requestcombine.request;

import X.AbstractC1294860jgv;
import X.C461700Hwr;
import android.content.Context;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.requestcombine.model.ActivitySettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.specact.legacy.FestivalRequestImpl;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CombinedActivitySettingRequest extends AbstractC1294860jgv {
    public static final String LIZIZ;
    public BaseCombineMode LIZ;

    @Override // X.AbstractC1294860jgv
    public final String LIZIZ() {
        return "/aweme/v2/activity/settings/";
    }

    @Override // X.AbstractC1294860jgv
    public final BaseCombineMode LIZLLL() {
        return this.LIZ;
    }

    static {
        FestivalRequestImpl.LIZJ().LIZ();
        LIZIZ = "3,4,5,6,7,9,10";
    }

    @Override // X.AbstractC1294860jgv
    public final void LJ(Lego.RequestTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        transaction.addRequest(new LegoRequest() { // from class: com.ss.android.ugc.aweme.requestcombine.request.CombinedActivitySettingRequest$onFail$1
            @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Worker
            public final /* synthetic */ Worker.Result doWork() {
                return LegoRequest.CC.$default$doWork(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Condition getCondition() {
                return LegoRequest.CC.$default$getCondition(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ int getPriority() {
                return LegoRequest.CC.$default$getPriority(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ResourceType getResourceType() {
                return ResourceType.REMOTE_IO;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ScheduleType getScheduleType() {
                return LegoRequest.CC.$default$getScheduleType(this);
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

            @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ void run(Context context) {
                LegoRequest.CC.$default$run(this, context);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ int targetProcess() {
                return LegoComponent.CC.$default$targetProcess(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ TriggerType triggerType() {
                return TriggerType.TASK_BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoRequest
            public final RequestType type() {
                return RequestType.P0;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoRequest
            public final void request(Context context, boolean z) {
                FestivalRequestImpl.LIZJ().LIZIZ("", "", "", "", "", "", false, false, false);
            }
        });
    }

    @Override // X.AbstractC1294860jgv
    public final boolean LJFF(SettingCombineModel settingCombineModel) {
        SettingCombineDataModel data;
        ActivitySettingCombineModel activitySetting;
        if (settingCombineModel != null && (data = settingCombineModel.getData()) != null && (activitySetting = data.getActivitySetting()) != null && activitySetting.getActivitySetting() != null) {
            this.LIZ = activitySetting;
            FestivalRequestImpl.LIZJ().onActivitySettingSucceed(activitySetting.getActivitySetting());
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1294860jgv
    public final SettingCombineModel LJI(SettingCombineModel settingModel) {
        ActivitySettingCombineModel activitySetting;
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        if (!C461700Hwr.LIZJ()) {
            return settingModel;
        }
        SettingCombineDataModel data = settingModel.getData();
        if (data != null) {
            activitySetting = data.getActivitySetting();
        } else {
            activitySetting = null;
        }
        return new SettingCombineModel(new SettingCombineDataModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, activitySetting, null, null, null, null, null));
    }
}
