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

@ABKey("lego_env_running_costs")
/* loaded from: classes21.dex */
public final class EnvRunningCosts {
    public static final String REPO_LEGO_ENV_RUNNING_COSTS_IMMEDIATELY = "repo_lego_env_running_costs_immediately";
    public static final String REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_DEFAULT = "repo_lego_env_running_costs_normal_default";
    public static final String REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_HIGH = "repo_lego_env_running_costs_normal_high";
    public static final String REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_HIGH_TYPE0 = "repo_lego_env_running_costs_normal_high_type0";
    public static final String REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_HIGH_TYPE1 = "repo_lego_env_running_costs_normal_high_type1";
    public static final String REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_LOW = "repo_lego_env_running_costs_normal_low";
    public static final EnvRunningCosts INSTANCE = new EnvRunningCosts();

    @Group(isDefault = true, value = "默认值")
    public static final RunningCosts DEFAULT = new RunningCosts();
    public static final Lazy immediately$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1013));
    public static final Lazy normalHigh$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1015));
    public static final Lazy normalHighType1$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1017));
    public static final Lazy normalHighType0$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1016));
    public static final Lazy normalDefault$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1014));
    public static final Lazy normalLow$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1018));

    public final long getImmediately() {
        return ((Number) immediately$delegate.getValue()).longValue();
    }

    public final long getNormalDefault() {
        return ((Number) normalDefault$delegate.getValue()).longValue();
    }

    public final long getNormalHigh() {
        return ((Number) normalHigh$delegate.getValue()).longValue();
    }

    public final long getNormalHighType0() {
        return ((Number) normalHighType0$delegate.getValue()).longValue();
    }

    public final long getNormalHighType1() {
        return ((Number) normalHighType1$delegate.getValue()).longValue();
    }

    public final long getNormalLow() {
        return ((Number) normalLow$delegate.getValue()).longValue();
    }

    public final void update() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
        RunningCosts runningCosts = (RunningCosts) ABManager.getInstance().getValueSafely(true, "lego_env_running_costs", 31744, RunningCosts.class, DEFAULT);
        if (runningCosts != null) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(REPO_LEGO_ENV_RUNNING_COSTS_IMMEDIATELY, runningCosts.getImmediately());
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_HIGH, runningCosts.getNormalHigh());
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_HIGH_TYPE1, runningCosts.getNormalHighType1());
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_HIGH_TYPE0, runningCosts.getNormalHighType0());
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_DEFAULT, runningCosts.getNormalDefault());
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_LOW, runningCosts.getNormalLow());
            return;
        }
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(REPO_LEGO_ENV_RUNNING_COSTS_IMMEDIATELY, -1L);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_HIGH, -1L);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_HIGH_TYPE1, -1L);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_HIGH_TYPE0, -1L);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_DEFAULT, -1L);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(REPO_LEGO_ENV_RUNNING_COSTS_NORMAL_LOW, -1L);
    }
}
