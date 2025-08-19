package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.sysoptimizer.fdleak.BuildConfig;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey(LandingPageOptExperiment.REPO_LAUNCH_LANDING_PAGE_OPT)
/* loaded from: classes21.dex */
public final class LandingPageOptExperiment {
    public static final int IN_OPT = 1;
    public static final int LANDING_PAGE_ACCOUNT = 8192;
    public static final int LANDING_PAGE_CLOSE_FEED_EVENT_UPLOAD = 4096;
    public static final int LANDING_PAGE_DETAIL = 8;
    public static final int LANDING_PAGE_MAIN_TAB_FAMILIAR = 2048;
    public static final int LANDING_PAGE_NOTIFICATION_DETAIL = 16;
    public static final int LANDING_PAGE_OPEN_PLATFORM_PUBLISH = 256;
    public static final int LANDING_PAGE_OPEN_PLATFORM_SHARE = 512;
    public static final int LANDING_PAGE_PAGE_OPEN_AUTHORIZED = 1024;
    public static final int LANDING_PAGE_PAY = 32;
    public static final int LANDING_PAGE_SEARCH = 128;
    public static final int LANDING_PAGE_SEARCH_2 = 4096;
    public static final int LANDING_PAGE_USER_PROFILE = 64;

    @Group(isDefault = true, value = "禁用")
    public static final int NONE = 0;
    public static final String REPO_LAUNCH_LANDING_PAGE_OPT = "launch_landing_page_opt";
    public static final int SCHEMA_CHECK = 2;
    public static final LandingPageOptExperiment INSTANCE = new LandingPageOptExperiment();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((LandingPageOptExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 0;
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                i = Keva.getRepo("ab_repo_cold_boot").getInt(LandingPageOptExperiment.REPO_LAUNCH_LANDING_PAGE_OPT, 0);
            }
            return Integer.valueOf(i);
        }
    });
    public static final Lazy inOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1110));
    public static final Lazy useSchemaCheck$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1123));
    public static final Lazy inOptWithCheck$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1111));
    public static final Lazy landingPageDetail$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1114));
    public static final Lazy landingPageNotificationDetail$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(BuildConfig.VERSION_CODE));
    public static final Lazy landingPagePay$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1119));
    public static final Lazy landingPageUserProfile$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1122));
    public static final Lazy landingPageSearch$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1120));
    public static final Lazy landingPageOpenPlatformPublish$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1117));
    public static final Lazy landingPageOpenPlatformShare$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1118));
    public static final Lazy landingPageOpenPlatformAuthorized$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1116));
    public static final Lazy landingMainTabFamiliar$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1112));
    public static final Lazy closeEventUpload$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1109));
    public static final Lazy landingPageSearch2$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1121));
    public static final Lazy landingPageAccount$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1113));

    public final boolean getCloseEventUpload() {
        return ((Boolean) closeEventUpload$delegate.getValue()).booleanValue();
    }

    public final boolean getInOpt() {
        return ((Boolean) inOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getInOptWithCheck() {
        return ((Boolean) inOptWithCheck$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingMainTabFamiliar() {
        return ((Boolean) landingMainTabFamiliar$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageAccount() {
        return ((Boolean) landingPageAccount$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageDetail() {
        return ((Boolean) landingPageDetail$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageNotificationDetail() {
        return ((Boolean) landingPageNotificationDetail$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageOpenPlatformAuthorized() {
        return ((Boolean) landingPageOpenPlatformAuthorized$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageOpenPlatformPublish() {
        return ((Boolean) landingPageOpenPlatformPublish$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageOpenPlatformShare() {
        return ((Boolean) landingPageOpenPlatformShare$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPagePay() {
        return ((Boolean) landingPagePay$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageSearch() {
        return ((Boolean) landingPageSearch$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageSearch2() {
        return ((Boolean) landingPageSearch2$delegate.getValue()).booleanValue();
    }

    public final boolean getLandingPageUserProfile() {
        return ((Boolean) landingPageUserProfile$delegate.getValue()).booleanValue();
    }

    public final boolean getUseSchemaCheck() {
        return ((Boolean) useSchemaCheck$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
