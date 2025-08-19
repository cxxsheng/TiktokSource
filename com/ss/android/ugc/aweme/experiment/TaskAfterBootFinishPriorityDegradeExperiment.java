package com.ss.android.ugc.aweme.experiment;

import android.os.Looper;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("task_after_boot_finish_priority_degrade_experiment")
/* loaded from: classes.dex */
public final class TaskAfterBootFinishPriorityDegradeExperiment {
    public static volatile boolean LIZIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TaskAfterBootFinishPriorityDegradeExperiment$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.TaskAfterBootFinishPriorityDegradeExperiment$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "task_after_boot_finish_priority_degrade_experiment", 31744, false));
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((TaskAfterBootFinishPriorityDegradeExperiment$degradeThreadPriority$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.TaskAfterBootFinishPriorityDegradeExperiment$degradeThreadPriority$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "task_after_boot_finish_priority", 31744, 5));
        }
    });

    public static boolean LIZ() {
        if (LIZIZ && !Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && ((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ() {
        if (LIZ()) {
            int iIntValue = ((Number) LIZJ.getValue()).intValue();
            int iMyTid = Process.myTid();
            try {
                if (Process.getThreadPriority(iMyTid) < iIntValue) {
                    JatoXL.setPriority(iMyTid, iIntValue);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.tas20", "otabeg", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @JvmStatic
    public static final void LIZJ() {
        if (LIZ()) {
            try {
                JatoXL.resetPriority(Process.myTid());
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.tas20", "otaend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
