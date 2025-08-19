package com.ss.android.ugc.aweme.experiment;

import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.condition.BootFinishCondition;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("permission_settings_request_ab")
/* loaded from: classes.dex */
public final class BDXPermissionSettingsExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BDXPermissionSettingsExp$sValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.BDXPermissionSettingsExp$sValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "permission_settings_request_ab", 31744, 0));
        }
    });

    public static final class OptTask implements LegoTask {
        public final Runnable a;

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
        public final /* synthetic */ Worker.Result doWork() {
            return LegoTask.CC.$default$doWork(this);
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

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final int getPriority() {
            Lazy lazy = BDXPermissionSettingsPriorityExp.LIZ;
            return ((Number) BDXPermissionSettingsPriorityExp.LIZ.getValue()).intValue();
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final Condition getCondition() {
            if (BDXPermissionSettingsExp.LIZ() == 3) {
                return BootFinishCondition.INSTANCE;
            }
            Condition condition$default$getCondition = LegoTask.CC.$default$getCondition(this);
            Intrinsics.checkNotNullExpressionValue(condition$default$getCondition, "getCondition(...)");
            return condition$default$getCondition;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final WorkType type() {
            if (BDXPermissionSettingsExp.LIZ() == 1) {
                return WorkType.BOOT_FINISH;
            }
            if (BDXPermissionSettingsExp.LIZ() == 3) {
                return WorkType.BACKGROUND;
            }
            return WorkType.IDLE;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            this.a.run();
        }

        public OptTask(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.a = runnable;
        }
    }

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
