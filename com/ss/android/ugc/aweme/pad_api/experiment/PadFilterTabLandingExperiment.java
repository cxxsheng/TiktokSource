package com.ss.android.ugc.aweme.pad_api.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("homepage_mediumvideo_landing_filter_id")
/* loaded from: classes.dex */
public final class PadFilterTabLandingExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PadFilterTabLandingExperiment$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.pad_api.experiment.PadFilterTabLandingExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "homepage_mediumvideo_landing_filter_id", 31744, "all");
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PadFilterTabLandingExperiment$landingTabValue$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.pad_api.experiment.PadFilterTabLandingExperiment$landingTabValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            if (PadSupportFilterTabExperiment.LIZ()) {
                Lazy lazy = PadFilterTabLandingExperiment.LIZ;
                if (!Intrinsics.areEqual(lazy.getValue(), "all")) {
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ml_video_filter_tab_landing", 1);
                    Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
                    if (!kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("has_landing", false)) {
                        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ml_video_filter_tab_landing", 1);
                        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2, "getRepo(...)");
                        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.storeBoolean("has_landing", true);
                        return (String) lazy.getValue();
                    }
                }
            }
            Lazy lazy2 = PadFilterTabLandingExperiment.LIZ;
            return "all";
        }
    });
}
