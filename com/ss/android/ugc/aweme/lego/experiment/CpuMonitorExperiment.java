package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_cpu_monitor_experiment")
/* loaded from: classes21.dex */
public final class CpuMonitorExperiment {

    @Group(isDefault = true, value = "默认值")
    public static final long DEFAULT = 0;
    public static final String REPO_LEGO_CPU_MONITOR_EXPERIMENT = "repo_lego_cpu_monitor_experiment";
    public static final CpuMonitorExperiment INSTANCE = new CpuMonitorExperiment();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1000));
    public static final Lazy interval$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(999));
    public static final Lazy background$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(997));
    public static final Lazy bootFinish$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(998));
    public static final Lazy appBackground$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(996));

    public final CpuMonitorValue getAppBackground() {
        return (CpuMonitorValue) appBackground$delegate.getValue();
    }

    public final CpuMonitorValue getBackground() {
        return (CpuMonitorValue) background$delegate.getValue();
    }

    public final CpuMonitorValue getBootFinish() {
        return (CpuMonitorValue) bootFinish$delegate.getValue();
    }

    public final long getInterval() {
        return ((Number) interval$delegate.getValue()).longValue();
    }

    public final long getValue$lego_release() {
        return ((Number) value$delegate.getValue()).longValue();
    }

    public final void updateConfig() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(REPO_LEGO_CPU_MONITOR_EXPERIMENT, ABManager.getInstance().getLongValue(true, "lego_cpu_monitor_experiment", 31744, 0L));
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(CpuMonitorExperimentPScore.REPO_LEGO_CPU_MONITOR_EXPERIMENT_P_SCORE, ABManager.getInstance().getLongValue(true, "lego_cpu_monitor_experiment_p_score", 31744, 0L));
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(CpuMonitorBackground.REPO_LEGO_CPU_MONITOR_BACKGROUND, ABManager.getInstance().getLongValue(true, "lego_cpu_monitor_background", 31744, 0L));
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(CpuMonitorBootFinish.REPO_LEGO_CPU_MONITOR_BOOT_FINISH, ABManager.getInstance().getLongValue(true, "lego_cpu_monitor_boot_finish", 31744, 0L));
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(CpuMonitorAppBackground.REPO_LEGO_CPU_MONITOR_APP_BACKGROUND, ABManager.getInstance().getLongValue(true, "lego_cpu_monitor_app_background", 31744, 0L));
    }
}
