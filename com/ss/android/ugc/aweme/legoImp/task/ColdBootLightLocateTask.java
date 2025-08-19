package com.ss.android.ugc.aweme.legoImp.task;

import X.C0WGJ;
import X.C1243460iM1;
import X.C1269920j2h;
import X.C832930WfA;
import X.C997103oM;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission_keeper.manager.PermissionKeeperManager;
import com.bytedance.timon.permission_keeper.scene_store.SceneStore;
import com.bytedance.timonbase.TMInjection;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes21.dex */
public final class ColdBootLightLocateTask implements LegoTask {
    public static boolean b;
    public static boolean c;
    public final boolean a;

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
        return WorkType.BACKGROUND;
    }

    public ColdBootLightLocateTask(boolean z) {
        this.a = z;
    }

    public static void LIZJ(boolean z) {
        Object obj = C1269920j2h.LIZLLL;
        synchronized (obj) {
            if (!z) {
                c = true;
            } else {
                b = true;
            }
            if (b && c) {
                C1269920j2h.LJ = true;
                obj.notifyAll();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009c A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(final android.content.Context r9) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.ColdBootLightLocateTask.run(android.content.Context):void");
    }

    public static void LIZ(long j, Context context, boolean z, boolean z2) {
        Object objCreateFailure;
        if (context != null) {
            String str = C0WGJ.LIZ;
            if (context.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                try {
                    objCreateFailure = (C832930WfA) TMInjection.LIZ().fromJson((JsonElement) C1243460iM1.LIZ("permission_keeper"), C832930WfA.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.tim.permission_keeper.TimonPermissionManager", "hape", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                C832930WfA c832930WfA = (C832930WfA) objCreateFailure;
                if (c832930WfA != null && c832930WfA.LIZJ() && c832930WfA.LJIIIIZZ()) {
                    PermissionKeeperManager.LJIIJ = c832930WfA;
                    if (SceneStore.LIZIZ.LIZ("scene_main", "android.permission.ACCESS_FINE_LOCATION") != 0) {
                        return;
                    }
                }
                SimpleLocationHelper.Companion.requestLightLocationUpdateBeforeInit(context, C997103oM.LIZ.LJIIIIZZ, z, z2, j);
            }
        }
    }
}
