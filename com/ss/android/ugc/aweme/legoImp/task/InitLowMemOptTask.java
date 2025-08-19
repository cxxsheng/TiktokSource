package com.ss.android.ugc.aweme.legoImp.task;

import X.C0UGK;
import X.C1277760jFL;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.frameworks.baselib.network.http.cronet.TTNetThreadConfig;
import com.bytedance.ies.ugc.aweme.network.Network;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.experiment.MemLowConfig;
import com.ss.android.ugc.aweme.experiment.MemoryFontOptSwitch;
import com.ss.android.ugc.aweme.experiment.MemoryLowerFontOpt;
import com.ss.android.ugc.aweme.experiment.NetworkThreadPowerOpt;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.InitLowMemOptTask;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class InitLowMemOptTask implements LegoTask {
    public final TransmitHandler a;
    public final long b;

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
        return WorkType.BOOT_FINISH;
    }

    public InitLowMemOptTask() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InitLowMemOptTask_<init>_handler");
        this.a = transmitHandler;
        this.b = 1L;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        this.a.postDelayed(new Runnable() { // from class: X.0jFM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                if (((Boolean) MemLowConfig.MemoryTTWebviewSwitch.LIZ.getValue()).booleanValue()) {
                    InitLowMemOptTask initLowMemOptTask = this.a;
                    Context context2 = context;
                    initLowMemOptTask.getClass();
                    if (Intrinsics.areEqual("com.ss.android.ugc.aweme", ToolUtils.getCurProcessName(context2))) {
                        if (DeviceInfo.getAvailableInternalStorageSize() / 1073741824 <= this.a.b) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            MemLowConfig.LIZ().storeBoolean("mem_ttweview_opt", true);
                        } else {
                            MemLowConfig.LIZ().storeBoolean("mem_ttweview_opt", false);
                        }
                    }
                }
                Context context3 = context;
                if (context3 != null) {
                    this.a.getClass();
                    if (!Intrinsics.areEqual("com.ss.android.ugc.aweme.lite", ToolUtils.getCurProcessName(context3))) {
                        InitLowMemOptTask initLowMemOptTask2 = this.a;
                        Context context4 = context;
                        initLowMemOptTask2.getClass();
                        if (!Intrinsics.areEqual("com.ss.android.ugc.aweme", ToolUtils.getCurProcessName(context4))) {
                            return;
                        }
                    }
                    IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
                    final Context context5 = context;
                    final InitLowMemOptTask initLowMemOptTask3 = this.a;
                    orDefault$default.asyncService(context5, "", new SimpleServiceLoadCallback() { // from class: X.0jFN
                        /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onLoad(AsyncAVService service, long j) {
                            Intrinsics.checkNotNullParameter(service, "service");
                            if (service.uiService().recordService().hasFontResources()) {
                                InitLowMemOptTask initLowMemOptTask4 = initLowMemOptTask3;
                                Intrinsics.checkNotNull(context5);
                                initLowMemOptTask4.getClass();
                                CallScope callScope = new CallScope();
                                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                if (!callScope.getHasMatched()) {
                                    CallResult callResult = callScope.getCallResult();
                                    if (((Boolean) MemoryFontOptSwitch.LIZ.getValue()).booleanValue()) {
                                        Lazy lazy = MemoryLowerFontOpt.LIZ;
                                    }
                                    callResult.value = Unit.INSTANCE;
                                }
                                callScope.getCallResult();
                            }
                        }
                    });
                }
            }
        }, 20000L);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (!((Boolean) MemLowConfig.MemoryTTWebviewSwitch.LIZ.getValue()).booleanValue() && C1277760jFL.LIZ()) {
                MemLowConfig.LIZ().storeBoolean("mem_ttweview_opt", false);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (((Boolean) NetworkThreadPowerOpt.LIZ.getValue()).booleanValue()) {
            PowerSavingMode.LJ(new C0UGK() { // from class: X.13Ey
                @Override // X.C0UGK
                public final void LIZ(int i) {
                    if (i != 1 && i != 2) {
                        Network network = Network.LIZ;
                        Network.LIZJ(-100, 0, 0);
                    } else {
                        Network network2 = Network.LIZ;
                        Network.LIZJ(-100, 15, 15);
                        C1A5J.LIZ(TTNetThreadConfig.ThreadType.INIT_THREAD);
                        C1A5J.LIZ(TTNetThreadConfig.ThreadType.FILE_THREAD);
                    }
                }
            });
        }
    }
}
