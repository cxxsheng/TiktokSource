package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_env_experiment")
/* loaded from: classes21.dex */
public final class EnvExperiment {
    public static final int COUNT_PENDING_INDEX = 40;
    public static final long COUNT_PENDING_MASK = 1099511627776L;

    @Group(isDefault = true, value = "默认值")
    public static final long DEFAULT = 0;
    public static final int HIGH_THREAD_COUNT_INDEX = 32;
    public static final long HIGH_THREAD_COUNT_MASK = 1095216660480L;
    public static final long INTERVAL_MASK = 65535;
    public static final int LOW_THREAD_COUNT_INDEX = 16;
    public static final long LOW_THREAD_COUNT_MASK = 16711680;
    public static final int NORMAL_THREAD_COUNT_INDEX = 24;
    public static final long NORMAL_THREAD_COUNT_MASK = 4278190080L;
    public static final String REPO_ENV_EXPERIMENT_VALUE = "repo_lego_env_experiment_value";
    public static final EnvExperiment INSTANCE = new EnvExperiment();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1012));
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1007));
    public static final Lazy interval$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1009));
    public static final Lazy lowThreadCount$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1010));
    public static final Lazy normalThreadCount$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1011));
    public static final Lazy highThreadCount$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1008));
    public static final Lazy countPending$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1006));

    public final boolean getCountPending() {
        return ((Boolean) countPending$delegate.getValue()).booleanValue();
    }

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    public final long getHighThreadCount() {
        return ((Number) highThreadCount$delegate.getValue()).longValue();
    }

    public final long getInterval() {
        return ((Number) interval$delegate.getValue()).longValue();
    }

    public final long getLowThreadCount() {
        return ((Number) lowThreadCount$delegate.getValue()).longValue();
    }

    public final long getNormalThreadCount() {
        return ((Number) normalThreadCount$delegate.getValue()).longValue();
    }

    public final long getValue() {
        return ((Number) value$delegate.getValue()).longValue();
    }
}
