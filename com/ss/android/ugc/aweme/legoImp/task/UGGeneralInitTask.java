package com.ss.android.ugc.aweme.legoImp.task;

import X.C1138880fdL;
import X.C1138980fdV;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.ug.legacy.api.ILiveWallPaperService;
import com.bytedance.android.ug.legacy.api.tile.ITileService;
import com.bytedance.android.ug.legacy.tile.TileServiceImpl;
import com.bytedance.android.ug.legacy.wallpaper.LiveWallPaperServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.ug.CoinStrategyParamsServiceImpl;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UGGeneralInitTask implements LegoTask {
    public C1138980fdV a;
    public final String b = "UGGeneralInitTask";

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

    public final void LIZ() {
        ALog.i(this.b, "UGGeneralInitTask exposeExpVid");
        try {
            ILiveWallPaperService iLiveWallPaperServiceLIZLLL = LiveWallPaperServiceImpl.LIZLLL();
            if (iLiveWallPaperServiceLIZLLL != null) {
                iLiveWallPaperServiceLIZLLL.LIZJ();
            }
            ITileService iTileServiceLJIIIZ = TileServiceImpl.LJIIIZ();
            if (iTileServiceLJIIIZ != null) {
                iTileServiceLJIIIZ.LIZIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.UGGeneralInitTask", "exp3expvid2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0fdV] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        ALog.i(this.b, "UGGeneralInitTask run");
        CoinStrategyParamsServiceImpl.LIZ().trySeparateSettingsRequest("in_after_first_frame");
        if (!TextUtils.isEmpty(DeviceidManager.INSTANCE.tryGetDeviceId())) {
            LIZ();
        } else {
            if (this.a == null) {
                this.a = new DeviceRegisterManager.OnDeviceConfigUpdateListener(context) { // from class: X.0fdV
                    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
                    public final void onDidLoadLocally(boolean z) {
                        if (z) {
                            this.a.LIZ();
                        }
                    }

                    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
                    public final void onRemoteConfigUpdate(boolean z, boolean z2) {
                        if (z) {
                            this.a.LIZ();
                        }
                    }

                    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
                    public final void onDeviceRegistrationInfoChanged(String did, String iid) {
                        Intrinsics.checkNotNullParameter(did, "did");
                        Intrinsics.checkNotNullParameter(iid, "iid");
                        if (!TextUtils.isEmpty(did)) {
                            this.a.LIZ();
                        }
                    }
                };
            }
            DeviceRegisterManager.addOnDeviceConfigUpdateListener(this.a);
        }
        C1138880fdL.LIZIZ.tryInit();
    }
}
