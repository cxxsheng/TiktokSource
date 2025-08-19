package com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart;

import O.O;
import X.C595730NIa;
import android.content.Context;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridItemDataShrinkHelper;
import com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloader;
import com.bytedance.android.shopping.mall.model.ECMallGeckoPreloadConfig;
import com.bytedance.android.shopping.mall.utils.ECMallGeckoResourceHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.util.ECHybridCookieManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.MallColdStartAPI;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes7.dex */
public final class MallColdStartTask implements LegoTask {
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
        try {
            if (C595730NIa.LIZ == null) {
                C595730NIa.LIZ = Integer.valueOf(SettingsManager.getInstance().getIntValue("iesec_mall_cold_launch_request", 1));
            }
            Integer num = C595730NIa.LIZ;
            if (num != null && num.intValue() == 1) {
                MallColdStartAPI.Companion.LIZ();
            }
            ECMallGeckoResourceHelper eCMallGeckoResourceHelper = ECMallGeckoResourceHelper.a;
            if (((ECMallGeckoPreloadConfig) ECMallGeckoResourceHelper.b.getValue()).getEventExecuteEnable()) {
                EventCenter.registerJsEventSubscriber("ec.event.mallPreloadGecko", eCMallGeckoResourceHelper);
            }
            ECMallResourcePreloader eCMallResourcePreloader = ECMallResourcePreloader.a;
            if (ECMallResourcePreloader.LIZ().getEventExecuteEnable()) {
                EventCenter.registerJsEventSubscriber("ec.event.mallPreloadResource", eCMallResourcePreloader);
            }
            ECHybridCookieManager.INSTANCE.init();
            ECHybridItemDataShrinkHelper.Companion companion = ECHybridItemDataShrinkHelper.LIZLLL;
            if (ECHybridItemDataShrinkHelper.Companion.LIZJ().getDeleteOnBootFinish()) {
                ECHybridItemDataShrinkHelper.Companion.LIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.col6.mal29", "ru", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("EC_MALL", O.C("run MallColdStartTask error message:", e.getMessage()));
            EnsureManager.ensureNotReachHere(e);
        }
    }
}
