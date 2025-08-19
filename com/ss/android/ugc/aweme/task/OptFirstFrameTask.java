package com.ss.android.ugc.aweme.task;

import X.C02P6;
import X.C2319031FjG;
import X.C501440Jel;
import Y.AObjectS120S0000000_27;
import android.content.Context;
import android.os.Looper;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.LivePushPreGetService;
import com.ss.android.ugc.aweme.experiment.PreloadMiniAppServiceAB;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.PreloadMiniAppPluginTask;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.notice.LivePushPreGetServiceImpl;
import com.ss.android.ugc.aweme.process.MainProcessExitMonitor;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;

/* loaded from: classes21.dex */
public class OptFirstFrameTask implements LegoTask {
    public static final AtomicBoolean a = new AtomicBoolean(false);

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
    public final ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        LivePushPreGetService livePushPreGetServiceLIZIZ;
        LegouExperimentServiceDefault.LJIJJ().LJFF();
        MainProcessExitMonitor.LIZ.LIZIZ(context);
        if (!a.compareAndSet(false, true)) {
            return;
        }
        if (((Number) PreloadMiniAppServiceAB.LIZ.getValue()).intValue() > 0 || ((Boolean) PreloadMiniAppServiceAB.LIZIZ.getValue()).booleanValue()) {
            MiniAppServiceProxy.inst().setInvokeHandler(new C501440Jel());
        }
        Lazy lazy = PreloadMiniAppServiceAB.LIZLLL;
        if (((Number) lazy.getValue()).intValue() == 1) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add((LegoTask) new PreloadMiniAppPluginTask());
            transaction.commit();
        }
        if (Looper.myLooper() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
        }
        new AsyncLayoutInflater(context);
        if (((Number) lazy.getValue()).intValue() == 0) {
            MiniAppServiceProxy.inst().preloadService();
        }
        if (!C2319031FjG.LJ() && !ABManager.getInstance().getBooleanValue(true, "enable_pre_upload_by_user_enable", 31744, false)) {
            IExternalService.Companion.runOnReady(new AObjectS120S0000000_27(16));
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(LivePushPreGetService.class, false);
        if (serviceFromMap != null) {
            livePushPreGetServiceLIZIZ = (LivePushPreGetService) serviceFromMap;
        } else {
            livePushPreGetServiceLIZIZ = LivePushPreGetServiceImpl.LIZIZ();
        }
        livePushPreGetServiceLIZIZ.LIZ();
        C02P6.LIZJ(2);
    }
}
