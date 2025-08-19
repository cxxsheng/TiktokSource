package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey(LandingPageTest.REPO_LAUNCH_LANDING_PAGE_TEST)
/* loaded from: classes.dex */
public final class LandingPageTest {

    @Group(isDefault = true, value = "无")
    public static final int DEFAULT = 0;
    public static final String REPO_LAUNCH_LANDING_PAGE_TEST = "launch_landing_page_test";
    public static final LandingPageTest INSTANCE = new LandingPageTest();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((LandingPageTest$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPageTest$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 0;
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getInt(LandingPageTest.REPO_LAUNCH_LANDING_PAGE_TEST, 0);
            }
            return Integer.valueOf(i);
        }
    });

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
