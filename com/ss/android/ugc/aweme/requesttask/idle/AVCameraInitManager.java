package com.ss.android.ugc.aweme.requesttask.idle;

import X.AbstractC2314041FbD;
import X.C2313991Fb8;
import X.C2314001Fb9;
import X.InterfaceC671402cv;
import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.property.IndependentCameraRecordSnapBoost;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.util.performance.CameraPreloadTask;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes47.dex */
public final class AVCameraInitManager {
    public static boolean LIZIZ;
    public static final AVCameraInitManager LIZ = new AVCameraInitManager();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(434));
    public static long LIZLLL = -1;

    public static void LIZ(int i) {
        if (i < 2) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZLLL < 5000) {
            return;
        }
        LIZLLL = jCurrentTimeMillis;
        ActivityStack.addAppBackGroundListener((C2313991Fb8) LIZJ.getValue());
    }

    @JvmStatic
    public static final void LIZIZ(boolean z, int i, boolean z2, boolean z3, boolean z4) {
        LIZ.getClass();
        List<AbstractC2314041FbD> list = C2314001Fb9.LIZ;
        InterfaceC671402cv interfaceC671402cv = new InterfaceC671402cv() { // from class: X.02cu
            @Override // X.InterfaceC671402cv
            public final void LIZ(final RunnableC2314021FbB runnable) {
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.requesttask.idle.AVCameraInitManager$optimizeStrategy$1$start$1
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
                        runnable.run();
                    }
                });
                transaction.commit();
            }
        };
        if (C2314001Fb9.LIZLLL == null) {
            C2314001Fb9.LIZLLL = interfaceC671402cv;
            AnrManager.getInstance().registerListener(C2314001Fb9.LJI);
        }
        if (IndependentCameraRecordSnapBoost.LIZLLL) {
            Object value = CameraPreloadTask.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Executor executor = (Executor) value;
            Intrinsics.checkNotNullParameter(executor, "executor");
            C2314001Fb9.LIZIZ = executor;
            C2314001Fb9.LIZIZ(z, i, z2, false, z4);
            LIZ(i);
        }
        CameraPreloadTask.LIZ(z, i, false, z4, false);
        LIZ(i);
        if (!ToolsPreloadConfig.LIZLLL().getPreloadVESDK() && !z4) {
            LegoTask legoTaskInitTask = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).initService().initTask(4);
            if (LIZIZ) {
                return;
            }
            int intValue = ABManager.getInstance().getIntValue(true, "preload_vesdk_task", 31744, 0);
            if (intValue != 0) {
                if (intValue != 1) {
                    if (intValue == 2 && z3) {
                        LIZIZ = true;
                        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
                        Intrinsics.checkNotNull(legoTaskInitTask);
                        taskTransaction.addTask(legoTaskInitTask);
                        taskTransaction.commit();
                        return;
                    }
                    return;
                }
                if (i == 3) {
                    LIZIZ = true;
                    Lego.TaskTransaction taskTransaction2 = Lego.INSTANCE.taskTransaction();
                    Intrinsics.checkNotNull(legoTaskInitTask);
                    taskTransaction2.addTask(legoTaskInitTask);
                    taskTransaction2.commit();
                    return;
                }
                return;
            }
            LIZIZ = true;
            Lego.TaskTransaction taskTransaction3 = Lego.INSTANCE.taskTransaction();
            Intrinsics.checkNotNull(legoTaskInitTask);
            taskTransaction3.addTask(legoTaskInitTask);
            taskTransaction3.commit();
        }
    }
}
