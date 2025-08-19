package com.ss.android.ugc.aweme.legoImp.task;

import X.C1254750ieE;
import X.InterfaceC1243420iLx;
import X.InterfaceC1243630iMI;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.SceneContextServiceImpl;
import com.bytedance.timon.scenecontext.api.ISceneContextService;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timonbase.report.TimonCombineLog;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class SceneContextTask implements LegoTask {
    public final Set<String> a = new LinkedHashSet();
    public final TransmitHandler b;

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

    public SceneContextTask() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SceneContextTask_<init>_handler");
        this.b = transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        Lazy lazy = TimonSceneContextDelayInit2BootFinish.LIZ;
        if (((Number) TimonSceneContextDelayInit2BootFinish.LIZ.getValue()).intValue() == 1) {
            return WorkType.BOOT_FINISH;
        }
        return WorkType.MAIN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.ss.android.ugc.aweme.legoImp.task.SceneContextTask$run$1] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Lazy lazy = TimonSceneContextEnable.LIZ;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!Intrinsics.areEqual(appContextManager.getChannel(), "local_test") && ((Number) TimonSceneContextEnable.LIZ.getValue()).intValue() != 1) {
            z = false;
        } else {
            z = true;
        }
        Lazy lazy2 = TimonSceneContextProducerReportEnable.LIZ;
        if (!Intrinsics.areEqual(appContextManager.getChannel(), "local_test") && ((Number) TimonSceneContextProducerReportEnable.LIZ.getValue()).intValue() != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean zAreEqual = Intrinsics.areEqual(appContextManager.getChannel(), "local_test");
        Lazy lazy3 = TimonSceneContextEnableActivityInvokePath.LIZ;
        if (!Intrinsics.areEqual(appContextManager.getChannel(), "local_test") && ((Number) TimonSceneContextEnableActivityInvokePath.LIZ.getValue()).intValue() != 1) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (((Number) TimonSceneContextDisableHighFreqMethod.LIZ.getValue()).intValue() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        final C1254750ieE c1254750ieE = new C1254750ieE(z, z2, zAreEqual, z3, z4);
        ISceneContextService iSceneContextServiceLJI = SceneContextServiceImpl.LJI();
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        iSceneContextServiceLJI.LJ(application, c1254750ieE);
        SceneContextServiceImpl.LJI().LIZIZ(new InterfaceC1243420iLx() { // from class: com.ss.android.ugc.aweme.legoImp.task.SceneContextTask.run.1
            @Override // X.InterfaceC1243420iLx
            public final void LIZ(final SceneInfoNode sceneInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Lazy lazy4 = TimonCombineLog.LIZ;
                if (TimonCombineLog.LJII) {
                    TimonCombineLog.LJFF("ui_action_producer", new InterfaceC1243630iMI(sceneInfo) { // from class: X.0iLw
                        public final SceneInfoNode LIZ;

                        @Override // X.InterfaceC1243630iMI
                        public final boolean LIZJ() {
                            return true;
                        }

                        @Override // X.InterfaceC1243630iMI
                        public final void LIZLLL() {
                        }

                        @Override // X.InterfaceC1243630iMI
                        public final JSONObject LIZ() {
                            return this.LIZ.toJson(ApplicationHolder.getApplication(), true);
                        }

                        @Override // X.InterfaceC1243630iMI
                        public final String LIZIZ() {
                            return String.valueOf(this.LIZ.hashCode());
                        }

                        {
                            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                            this.LIZ = sceneInfo;
                        }
                    }, null, false, 0, null, null, 252);
                }
                if (!Intrinsics.areEqual(AppContextManager.INSTANCE.getChannel(), "local_test")) {
                    return;
                }
                final String strValueOf = String.valueOf(sceneInfo.hashCode());
                if (!SceneContextTask.this.a.contains(strValueOf)) {
                    Lazy lazy5 = TMThreadUtils.LIZ;
                    TMThreadUtils.LIZ(new ALambdaS858S0100000_27(sceneInfo, 201));
                    final SceneContextTask sceneContextTask = SceneContextTask.this;
                    sceneContextTask.b.post(new Runnable() { // from class: X.02cW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            sceneContextTask.a.add(strValueOf);
                        }
                    });
                    if (c1254750ieE.LIZJ && sceneInfo.getProducer() == null && !CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.ss.android.ugc.aweme.main.MainActivity", "com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity"}).contains(sceneInfo.getName())) {
                        TMThreadUtils.LIZ(new ALambdaS552S0200000_27(sceneInfo, new Throwable(), 35));
                    }
                }
            }
        });
    }
}
