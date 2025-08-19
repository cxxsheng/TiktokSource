package com.ss.android.ugc.aweme.requesttask.normal;

import X.C0W5X;
import X.C2397761Imx;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FetchUserSettingRequest implements LegoRequest {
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
        return RequestType.IDLE;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
    public final void request(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (AccountProxyService.userService().isLogin()) {
            C2397761Imx.LIZIZ.getPushSettingsManager().LIZLLL(new C0W5X() { // from class: X.0W5E
                @Override // X.C0W5X
                public final boolean S() {
                    return false;
                }

                @Override // X.C0W5X
                public final void onFailed(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // X.C0W5X
                public final void onSuccess(PushSettings settings) {
                    String curUserId;
                    Intrinsics.checkNotNullParameter(settings, "settings");
                    INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
                    iNotificationManagerLIZ.LJIJ(Integer.valueOf(settings.LLJL()));
                    iNotificationManagerLIZ.LJJI(settings.LLJLLL());
                    IAccountUserService iAccountUserServiceUserService = AccountService.LIZLLL().userService();
                    if (iAccountUserServiceUserService == null) {
                        curUserId = GeckoXAdapter.INVALID_BUCKET_ID;
                    } else {
                        curUserId = iAccountUserServiceUserService.getCurUserId();
                    }
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("imbase_");
                    sb.append(curUserId);
                    SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(applicationContext, StringBuilderCache.release(sb), 0).edit();
                    boolean z2 = true;
                    if (settings.LLJL() != 1) {
                        z2 = false;
                    }
                    editorEdit.putBoolean("key_mt_inner_push_switch_on", z2).commit();
                    NotificationManager.LIZ().LJJIJIIJI(Integer.valueOf(settings.LLJJL()));
                    ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().setFrequencyControlSettings(settings.w6);
                    ((C0W60) ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getTickleService()).LIZ(settings, "FetchUserSettingRequest");
                    NotificationManager.LIZ().LJIIJJI(Integer.valueOf(settings.LLLLLZ()));
                    NotificationManager.LIZ().LJJJJIZL(Integer.valueOf(settings.LLJJ()));
                }
            }, false, true, "is_cold_start");
        }
    }
}
