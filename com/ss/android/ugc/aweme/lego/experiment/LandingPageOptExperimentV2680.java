package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey(LandingPageOptExperimentV2680.REPO_LAUNCH_LANDING_PAGE_OPT_V2680)
/* loaded from: classes21.dex */
public final class LandingPageOptExperimentV2680 {
    public static final int IN_OPT = 1;
    public static final int LANDING_PAGE_CHATROOM = 2;
    public static final int LANDING_PAGE_DETAIL_PUSH = 4;
    public static final int LANDING_PAGE_INTENT_OPT = 8;

    @Group(isDefault = true, value = "不开启")
    public static final int NONE = 0;
    public static final String REPO_LAUNCH_LANDING_PAGE_OPT_V2680 = "launch_landing_page_opt_v2680";
    public static final LandingPageOptExperimentV2680 INSTANCE = new LandingPageOptExperimentV2680();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((LandingPageOptExperimentV2680$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperimentV2680$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 0;
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                i = Keva.getRepo("ab_repo_cold_boot").getInt(LandingPageOptExperimentV2680.REPO_LAUNCH_LANDING_PAGE_OPT_V2680, 0);
            }
            return Integer.valueOf(i);
        }
    });
    public static final Lazy inOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1124));
    public static final Lazy landingPageChatRoom$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1125));
    public static final Lazy landingPageDetailPush$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1126));
    public static final Lazy landingPageIntentOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1127));

    public final boolean getInOpt() {
        return ((Boolean) inOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageChatRoom() {
        return ((Boolean) landingPageChatRoom$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageDetailPush() {
        return ((Boolean) landingPageDetailPush$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageIntentOpt() {
        return ((Boolean) landingPageIntentOpt$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
