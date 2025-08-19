package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey(LandingPageMicroGameExperiment.REPO_LAUNCH_LANDING_PAGE_MICRO_GAME_EXPERIMENT)
/* loaded from: classes21.dex */
public final class LandingPageMicroGameExperiment {

    @Group(isDefault = true, value = "默认值")
    public static final int DEFAULT = 0;
    public static final int ENABLE_DEEPLINK = 1;
    public static final int FLUSH_IN_BEFORE_SUPER_ON_RESUME = 2;
    public static final int OPEN_APM_OPT = 16;
    public static final int OPEN_BASE_OPT = 64;
    public static final int OPEN_IM_OPT = 8;
    public static final int OPEN_LIVE_OPT = 32;
    public static final int OPEN_LOCATION_OPT = 256;
    public static final int OPEN_PRELOAD_FEED_OPT = 128;
    public static final String REPO_LAUNCH_LANDING_PAGE_MICRO_GAME_EXPERIMENT = "launch_landing_page_micro_game_experiment";
    public static final int USE_LIVE_FAST_CHECK = 4;
    public static final LandingPageMicroGameExperiment INSTANCE = new LandingPageMicroGameExperiment();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((LandingPageMicroGameExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPageMicroGameExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 0;
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                i = Keva.getRepo("ab_repo_cold_boot").getInt(LandingPageMicroGameExperiment.REPO_LAUNCH_LANDING_PAGE_MICRO_GAME_EXPERIMENT, 0);
            }
            return Integer.valueOf(i);
        }
    });
    public static final Lazy enableDeepLink$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1100));
    public static final Lazy flushInBeforeSuperOnResume$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1101));
    public static final Lazy useLiveFastCheck$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1108));
    public static final Lazy openImOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1104));
    public static final Lazy openApmOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1102));
    public static final Lazy openLiveOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1105));
    public static final Lazy openBaseOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1103));
    public static final Lazy openPreloadFeedOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1107));
    public static final Lazy openLocationOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1106));

    public final boolean getEnableDeepLink() {
        return ((Boolean) enableDeepLink$delegate.getValue()).booleanValue();
    }

    public final boolean getFlushInBeforeSuperOnResume() {
        return ((Boolean) flushInBeforeSuperOnResume$delegate.getValue()).booleanValue();
    }

    public final boolean getOpenApmOpt() {
        return ((Boolean) openApmOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getOpenBaseOpt() {
        return ((Boolean) openBaseOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getOpenImOpt() {
        return ((Boolean) openImOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getOpenLiveOpt() {
        return ((Boolean) openLiveOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getOpenLocationOpt() {
        return ((Boolean) openLocationOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getOpenPreloadFeedOpt() {
        return ((Boolean) openPreloadFeedOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getUseLiveFastCheck() {
        return ((Boolean) useLiveFastCheck$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
