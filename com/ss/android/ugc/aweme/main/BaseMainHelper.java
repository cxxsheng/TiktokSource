package com.ss.android.ugc.aweme.main;

import X.AbstractC1270880j4F;
import X.C1277020jE9;
import X.C383850Eua;
import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.webkit.CookieSyncManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.image.BaseImageManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.BootFinishOptReplaceAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.main.experiment.BackFakeQuitExp;
import com.ss.android.ugc.aweme.search.api.back.ISearchBackService;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Unit;

/* loaded from: classes35.dex */
public abstract class BaseMainHelper {
    public Activity LIZ;
    public final NotificationManager LIZIZ;
    public long LIZJ;
    public long LIZLLL = -1;

    /* loaded from: classes21.dex */
    public static class ClearCacheTask implements LegoTask {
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

        public ClearCacheTask() {
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final WorkType type() {
            if (((Boolean) BootFinishOptReplaceAB.LIZLLL.getValue()).booleanValue()) {
                return WorkType.APP_BACKGROUND;
            }
            return WorkType.BOOT_FINISH;
        }

        public /* synthetic */ ClearCacheTask(int i) {
            this();
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            CrashlyticsWrapper.log("ClearCacheTask");
            new BaseImageManager(context).tryClearCache();
        }
    }

    public void LIZIZ() {
        LIZJ();
        this.LIZ.finish();
    }

    public void LIZJ() {
        if (this.LIZ == null) {
            return;
        }
        BusinessComponentServiceUtils.getMainHelperService().getClass();
        C1277020jE9 c1277020jE9LIZ = AbstractC1270880j4F.LIZ();
        c1277020jE9LIZ.getClass();
        SplashAdServices.getSplashServiceV2().LJIIJJI(c1277020jE9LIZ.LIZIZ);
        try {
            CookieSyncManager.getInstance().sync();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mai.bas224", "oappqui2", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZ() {
        Activity activity = this.LIZ;
        ISearchBackService iSearchBackService = (ISearchBackService) ServiceManagerExt.getOrNull(ISearchBackService.class);
        if (iSearchBackService != null && activity != null && !iSearchBackService.isDataEmpty() && iSearchBackService.backPressed(activity)) {
            return;
        }
        C383850Eua.LIZ((FragmentActivity) this.LIZ).a.tryEmit(Unit.INSTANCE);
        if (((Boolean) BackFakeQuitExp.LIZIZ.getValue()).booleanValue()) {
            boolean zMoveTaskToBack = this.LIZ.moveTaskToBack(true);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_success", Boolean.valueOf(zMoveTaskToBack));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("fake_quit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.main.BaseMainHelper", "com.ss.android.ugc.aweme.main.BaseMainHelper", "mobFakeQuitIsSuccess", "(Z)V", "0");
            if (!zMoveTaskToBack) {
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.HOME");
                intent.setFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ, intent);
                return;
            }
            return;
        }
        Intent intent2 = new Intent("android.intent.action.MAIN");
        intent2.addCategory("android.intent.category.HOME");
        intent2.setFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ, intent2);
    }

    public BaseMainHelper(FragmentActivity fragmentActivity) {
        this.LIZ = fragmentActivity;
        if (fragmentActivity != null) {
            this.LIZIZ = (NotificationManager) fragmentActivity.getSystemService("notification");
        }
    }
}
