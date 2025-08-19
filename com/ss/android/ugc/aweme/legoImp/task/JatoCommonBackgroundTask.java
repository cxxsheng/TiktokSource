package com.ss.android.ugc.aweme.legoImp.task;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.boost.HiddenApiOpt;
import com.bytedance.common.jato.boost.MalloptOptimizer;
import com.bytedance.common.jato.boost.PosionDeadObjectOpt;
import com.bytedance.common.jato.boost.RemoveWaitingForGCOpt;
import com.bytedance.common.jato.classlinker.AnnotationResolvingOpt;
import com.bytedance.common.jato.jit.JitBlock;
import com.bytedance.common.jato.jit.JitOptions;
import com.bytedance.common.jato.jit.JitTrimMapsOpt;
import com.bytedance.common.jato.jit.ProfileSaverOpt;
import com.bytedance.common.jato.scheduler.ClassVisiblyInitializedOpt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.AnnotationLoadingExperiment;
import com.ss.android.ugc.aweme.experiment.BypassHiddenApiOptExperiment;
import com.ss.android.ugc.aweme.experiment.ClassVisibleInitializedMaxExperiment;
import com.ss.android.ugc.aweme.experiment.ClassVisibleInitializedOptExperiment;
import com.ss.android.ugc.aweme.experiment.ClassVisibleInitializedUseMembarrierExperiment;
import com.ss.android.ugc.aweme.experiment.JITBlockCheckExperiment;
import com.ss.android.ugc.aweme.experiment.JitCompilerDebugInfoExperiment;
import com.ss.android.ugc.aweme.experiment.JitCompilerInlineMaxlineExperiment;
import com.ss.android.ugc.aweme.experiment.JitCompilerUExperiment;
import com.ss.android.ugc.aweme.experiment.JitOptionsConfig;
import com.ss.android.ugc.aweme.experiment.JitOptionsStartupExperiment;
import com.ss.android.ugc.aweme.experiment.JitTrimMapsExperiment;
import com.ss.android.ugc.aweme.experiment.MalloptCallOptimizerExperiment;
import com.ss.android.ugc.aweme.experiment.PosionDeadObjectOptExperiment;
import com.ss.android.ugc.aweme.experiment.ProfileSaverOptConfig;
import com.ss.android.ugc.aweme.experiment.ProfileSaverOptExperiment;
import com.ss.android.ugc.aweme.experiment.RemoveGcWaitingBlockExperiment;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Lazy;

/* loaded from: classes21.dex */
public final class JatoCommonBackgroundTask implements LegoTask {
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

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        ProfileSaverOptConfig profileSaverOptConfig;
        int iIntValue;
        JitOptionsConfig jitOptionsConfig;
        int iIntValue2;
        boolean z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 && i <= 34 && ((Boolean) AnnotationLoadingExperiment.LIZ.getValue()).booleanValue()) {
            AnnotationResolvingOpt.optimize();
        }
        if (i >= 29 && i <= 34 && (iIntValue2 = ((Number) RemoveGcWaitingBlockExperiment.LIZ.getValue()).intValue()) > 0) {
            if (iIntValue2 == 1) {
                z = true;
            } else {
                z = false;
            }
            try {
                RemoveWaitingForGCOpt.enable(z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.jat1", "remgcwaibl", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 30 && i2 <= 33 && ((Boolean) BypassHiddenApiOptExperiment.LIZ.getValue()).booleanValue()) {
            try {
                HiddenApiOpt.doOptimize();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.jat1", "hidapispe1up", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 <= 32 && i3 >= 29 && (jitOptionsConfig = (JitOptionsConfig) JitOptionsStartupExperiment.LIZ.getValue()) != null) {
            try {
                if (!((Boolean) JITBlockCheckExperiment.LIZIZ.getValue()).booleanValue() || !JitBlock.isLoadError(true)) {
                    JitOptions.setCompileThreshold(jitOptionsConfig.getCompileThreshold(), jitOptionsConfig.getWarmupThreshold(), jitOptionsConfig.getOsrThreshold(), jitOptionsConfig.getPriorityThreadWeight(), jitOptionsConfig.getInvokeTransitionWeight());
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.le.ta.jat1", "optjitopt5", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
            }
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29 && i4 <= 34) {
            if (Process.is64Bit()) {
                Lazy lazy = JitTrimMapsExperiment.LIZ;
                if (((Number) lazy.getValue()).intValue() > 0) {
                    JitTrimMapsOpt.enable(((Number) lazy.getValue()).intValue());
                }
            }
            if (i4 <= 33 && ((Boolean) PosionDeadObjectOptExperiment.LIZ.getValue()).booleanValue()) {
                try {
                    PosionDeadObjectOpt.bypassPoisonDeadObjects();
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.le.ta.jat1", "pos12dea3obopt", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 28 && (iIntValue = ((Number) MalloptCallOptimizerExperiment.LIZ.getValue()).intValue()) > 0) {
            try {
                MalloptOptimizer.optimize(iIntValue);
            } catch (Throwable th5) {
                CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.le.ta.jat1", "mal4calopt", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Lazy lazy2 = JitCompilerInlineMaxlineExperiment.LIZ;
            if (((Number) lazy2.getValue()).intValue() > 0 || ((Boolean) JitCompilerDebugInfoExperiment.LIZ.getValue()).booleanValue()) {
                try {
                    if (((Boolean) JitCompilerUExperiment.LIZ.getValue()).booleanValue()) {
                        JitOptions.compilerOptionsSupport14();
                    }
                    JitOptions.setCompilerOptionsExplicit(((Number) lazy2.getValue()).intValue(), !((Boolean) JitCompilerDebugInfoExperiment.LIZ.getValue()).booleanValue());
                } catch (Throwable th6) {
                    CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.le.ta.jat1", "jitcom24opt5opt", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
                }
            }
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30 && i5 <= 33 && Process.is64Bit() && ((Boolean) ClassVisibleInitializedOptExperiment.LIZ.getValue()).booleanValue()) {
            try {
                int iIntValue3 = ((Number) ClassVisibleInitializedMaxExperiment.LIZ.getValue()).intValue();
                if (iIntValue3 > 3) {
                    ClassVisiblyInitializedOpt.setMax(iIntValue3);
                }
                if (((Boolean) ClassVisibleInitializedUseMembarrierExperiment.LIZ.getValue()).booleanValue()) {
                    ClassVisiblyInitializedOpt.setUseMembarrier(true);
                }
                ClassVisiblyInitializedOpt.enable();
            } catch (Throwable th7) {
                CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.le.ta.jat1", "clavisini2opt", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th7);
            }
        }
        if (Build.VERSION.SDK_INT >= 29 && Process.is64Bit() && (profileSaverOptConfig = (ProfileSaverOptConfig) ProfileSaverOptExperiment.LIZ.getValue()) != null) {
            try {
                if (profileSaverOptConfig.getDisableInlineCache()) {
                    ProfileSaverOpt.disableInlineCache();
                }
                if (profileSaverOptConfig.getSaveBackup()) {
                    ProfileSaverOpt.profileSaveBackup();
                }
            } catch (Throwable th8) {
                CatcherTrace.reportThrowable(th8, "c.s.a.u.aw.le.ta.jat1", "prosav2opt", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th8);
            }
        }
    }
}
