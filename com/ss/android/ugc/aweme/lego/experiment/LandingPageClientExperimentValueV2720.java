package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey(LandingPageClientExperimentValueV2720.REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE_V2720)
/* loaded from: classes21.dex */
public final class LandingPageClientExperimentValueV2720 {

    @Group(isDefault = true, value = "默认值")
    public static final int DEFAULT = 0;
    public static final int HOME_LANDING_INIT_OPT = 4096;
    public static final int HOME_TAB_INIT_CHATROOM_OPT = 128;
    public static final int HOME_TAB_INIT_LIVE_OPT = 256;
    public static final int HOME_TAB_INIT_OPT = 64;
    public static final int HYBRID_MONITOR_INIT_OPT = 32;
    public static final int IM_LANDING_CHECK_OPT = 2048;
    public static final int LUCKY_DOG_CHAT_OPT = 8;
    public static final int LUCKY_DOG_LIVE_OPT = 16;
    public static final int LUCKY_DOG_OPT = 4;
    public static final int MAIN_PRELOAD_OPT = 1;
    public static final String REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE_V2720 = "launch_landing_page_client_experiment_value_v2720";
    public static final int REWARD_AD_INIT_OPT = 2;
    public static final int SPLASH_AD_DEPEND_OPT = 512;
    public static final int VIDEO_RECORD_OPT = 1024;
    public static final LandingPageClientExperimentValueV2720 INSTANCE = new LandingPageClientExperimentValueV2720();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1080));
    public static final Lazy mainPreloadOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1077));
    public static final Lazy rewardOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1078));
    public static final Lazy luckyDogOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1076));
    public static final Lazy luckyDogChatOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1074));
    public static final Lazy luckyDogLiveOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1075));
    public static final Lazy hybridMonitorOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1072));
    public static final Lazy homeTabOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1071));
    public static final Lazy homeTabChatroomOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1069));
    public static final Lazy homeTabLiveOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1070));
    public static final Lazy splashAdDependOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1079));
    public static final Lazy videoRecordOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1081));
    public static final Lazy imLandingCheckOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1073));
    public static final Lazy homeLandingInitOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1068));

    public final boolean getHomeLandingInitOpt() {
        return ((Boolean) homeLandingInitOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getHomeTabChatroomOpt() {
        return ((Boolean) homeTabChatroomOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getHomeTabLiveOpt() {
        return ((Boolean) homeTabLiveOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getHomeTabOpt() {
        return ((Boolean) homeTabOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getHybridMonitorOpt() {
        return ((Boolean) hybridMonitorOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getImLandingCheckOpt() {
        return ((Boolean) imLandingCheckOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getLuckyDogChatOpt() {
        return ((Boolean) luckyDogChatOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getLuckyDogLiveOpt() {
        return ((Boolean) luckyDogLiveOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getLuckyDogOpt() {
        return ((Boolean) luckyDogOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getMainPreloadOpt() {
        return ((Boolean) mainPreloadOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getRewardOpt() {
        return ((Boolean) rewardOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getSplashAdDependOpt() {
        return ((Boolean) splashAdDependOpt$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final boolean getVideoRecordOpt() {
        return ((Boolean) videoRecordOpt$delegate.getValue()).booleanValue();
    }
}
