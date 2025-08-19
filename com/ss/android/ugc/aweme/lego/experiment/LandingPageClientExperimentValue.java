package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey(LandingPageClientExperimentValue.REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE)
/* loaded from: classes21.dex */
public final class LandingPageClientExperimentValue {
    public static final int APM_OPT = 4;
    public static final int BASE_OPT = 1;

    @Group(isDefault = true, value = "默认值")
    public static final int DEFAULT = 0;
    public static final int FRESCO_DEEPLINK_OPT = 4096;
    public static final int FRESCO_PUSH_OPT = 8192;
    public static final int IM_OPT = 2;
    public static final int LIVE_ANR_OPT = 256;
    public static final int LIVE_INIT_OPT = 128;
    public static final int LIVE_OPT = 32;
    public static final int LIVE_SCHEMA_OPT = 64;
    public static final int LOCATION_OPT = 8;
    public static final int PATCH_OPT = 16;
    public static final int PRELOAD_FEED_OPT = 1024;
    public static final int PRELOAD_SPLASH_AD_OPT = 2048;
    public static final String REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VALUE = "launch_landing_page_client_experiment_value";
    public static final int ROUTE_OPT = 512;
    public static volatile boolean openApmOpt;
    public static volatile boolean openBaseOpt;
    public static volatile boolean openImOpt;
    public static volatile boolean openLiveOpt;
    public static volatile boolean openLocationOpt;
    public static volatile boolean openPreloadFeedOpt;
    public static final LandingPageClientExperimentValue INSTANCE = new LandingPageClientExperimentValue();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1061));
    public static final Lazy baseOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1048));
    public static final Lazy imOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1051));
    public static final Lazy apmOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1047));
    public static final Lazy locationOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1056));
    public static final Lazy patchOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1057));
    public static final Lazy liveOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1054));
    public static final Lazy liveSchemaOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1055));
    public static final Lazy liveInitOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1053));
    public static final Lazy liveAnrOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1052));
    public static final Lazy routeOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1060));
    public static final Lazy preloadFeedOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1058));
    public static final Lazy preloadSplashADOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1059));
    public static final Lazy frescoDeeplinkOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1049));
    public static final Lazy frescoPushOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1050));

    public final boolean getOpenApmOpt() {
        return openApmOpt;
    }

    public final boolean getOpenBaseOpt() {
        return openBaseOpt;
    }

    public final boolean getOpenImOpt() {
        return openImOpt;
    }

    public final boolean getOpenLiveOpt() {
        return openLiveOpt;
    }

    public final boolean getOpenLocationOpt() {
        return openLocationOpt;
    }

    public final boolean getOpenPreloadFeedOpt() {
        return openPreloadFeedOpt;
    }

    public final boolean getApmOpt() {
        return ((Boolean) apmOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getBaseOpt() {
        return ((Boolean) baseOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getFrescoDeeplinkOpt() {
        return ((Boolean) frescoDeeplinkOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getFrescoPushOpt() {
        return ((Boolean) frescoPushOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getImOpt() {
        return ((Boolean) imOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getLiveAnrOpt() {
        return ((Boolean) liveAnrOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getLiveInitOpt() {
        return ((Boolean) liveInitOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getLiveOpt() {
        return ((Boolean) liveOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getLiveSchemaOpt() {
        return ((Boolean) liveSchemaOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getLocationOpt() {
        return ((Boolean) locationOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getPatchOpt() {
        return ((Boolean) patchOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getPreloadFeedOpt() {
        return ((Boolean) preloadFeedOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getPreloadSplashADOpt() {
        return ((Boolean) preloadSplashADOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getRouteOpt() {
        return ((Boolean) routeOpt$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final void setOpenApmOpt(boolean z) {
        openApmOpt = z;
    }

    public final void setOpenBaseOpt(boolean z) {
        openBaseOpt = z;
    }

    public final void setOpenImOpt(boolean z) {
        openImOpt = z;
    }

    public final void setOpenLiveOpt(boolean z) {
        openLiveOpt = z;
    }

    public final void setOpenLocationOpt(boolean z) {
        openLocationOpt = z;
    }

    public final void setOpenPreloadFeedOpt(boolean z) {
        openPreloadFeedOpt = z;
    }
}
