package com.bytedance.ies.ugc.nunki.pythia;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("main_perf_level_exp")
/* loaded from: classes21.dex */
public final class MainPerfLevelExp {
    public static final Keva LIZ = Keva.getRepo("main_perf_level_repo");

    @Group(isDefault = true)
    public static final MainPerfLevelConfig LIZIZ = new MainPerfLevelConfig();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(126));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(125));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(128));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(NitaOptAB.OPEN_ALL));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(124));

    @JvmStatic
    public static final void LIZ() {
        Keva keva = LIZ;
        Lazy lazy = LJI;
        keva.storeInt("judge_type", ((MainPerfLevelConfig) lazy.getValue()).getJudgeType());
        keva.storeFloat("instant_value", ((MainPerfLevelConfig) lazy.getValue()).getInstantValue());
        keva.storeFloat("stable_value", ((MainPerfLevelConfig) lazy.getValue()).getStableValue());
        keva.storeFloat("recent_value", ((MainPerfLevelConfig) lazy.getValue()).getRecentValue());
    }
}
