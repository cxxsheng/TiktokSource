package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey(LandingPageOptExperimentV2710.REPO_LAUNCH_LANDING_PAGE_OPT_V2710)
/* loaded from: classes21.dex */
public final class LandingPageOptExperimentV2710 {
    public static final int IN_OPT = 1;
    public static final int LANDING_PAGE_LIVE_PLAY = 16;
    public static final int LANDING_PAGE_MAIN_TAB_FAMILIAR_WEIGHT = 32;
    public static final int LANDING_PAGE_NOTIFICATION = 4;
    public static final int LANDING_PAGE_RECORD = 8;
    public static final int LANDING_PAGE_SEARCH_SHORTCUT = 2;

    @Group(isDefault = true, value = "不开启")
    public static final int NONE = 0;
    public static final String REPO_LAUNCH_LANDING_PAGE_OPT_V2710 = "launch_landing_page_opt_v2710";
    public static final LandingPageOptExperimentV2710 INSTANCE = new LandingPageOptExperimentV2710();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((LandingPageOptExperimentV2710$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperimentV2710$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 0;
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                i = Keva.getRepo("ab_repo_cold_boot").getInt(LandingPageOptExperimentV2710.REPO_LAUNCH_LANDING_PAGE_OPT_V2710, 0);
            }
            return Integer.valueOf(i);
        }
    });
    public static final Lazy inOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1128));
    public static final Lazy landingPageSearchShortCut$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1133));
    public static final Lazy landingPageNotification$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1131));
    public static final Lazy landingPageRecord$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1132));
    public static final Lazy landingPageLivePlay$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1130));
    public static final Lazy landingMainTabFamiliarWeight$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1129));

    public final boolean getInOpt() {
        return ((Boolean) inOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingMainTabFamiliarWeight() {
        return ((Boolean) landingMainTabFamiliarWeight$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageLivePlay() {
        return ((Boolean) landingPageLivePlay$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageNotification() {
        return ((Boolean) landingPageNotification$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageRecord() {
        return ((Boolean) landingPageRecord$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageSearchShortCut() {
        return ((Boolean) landingPageSearchShortCut$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
