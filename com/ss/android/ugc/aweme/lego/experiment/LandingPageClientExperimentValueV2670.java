package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey(LandingPageClientExperimentValueV2670.REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE_V2670)
/* loaded from: classes21.dex */
public final class LandingPageClientExperimentValueV2670 {

    @Group(isDefault = true, value = "默认值")
    public static final int DEFAULT = 0;
    public static final int FLUSH_OPT = 1;
    public static final int FRESCO_OPT = 2;
    public static final int LUCKY_DOG_OPT = 8;
    public static final int LYNX_INIT_OPT = 16;
    public static final int PLAY_KIT_OPT = 4;
    public static final String REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE_V2670 = "launch_landing_page_client_experiment_value_v2670";
    public static final LandingPageClientExperimentValueV2670 INSTANCE = new LandingPageClientExperimentValueV2670();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1067));
    public static final Lazy flushOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1062));
    public static final Lazy frescoOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1063));
    public static final Lazy playKitOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1066));
    public static final Lazy luckyDogOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1064));
    public static final Lazy lynxInitOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1065));

    public final boolean getFlushOpt() {
        return ((Boolean) flushOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getFrescoOpt() {
        return ((Boolean) frescoOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getLuckyDogOpt() {
        return ((Boolean) luckyDogOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getLynxInitOpt() {
        return ((Boolean) lynxInitOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getPlayKitOpt() {
        return ((Boolean) playKitOpt$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
