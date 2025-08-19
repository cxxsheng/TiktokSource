package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("landing_page_expose_delay")
/* loaded from: classes.dex */
public final class LandingPageExposeDelay {

    @Group(isDefault = true, value = "默认值")
    public static final long DEFAULT = 0;
    public static final String REPO_LANDING_PAGE_EXPOSE_DELAY = "repo_landing_page_expose_delay";
    public static final LandingPageExposeDelay INSTANCE = new LandingPageExposeDelay();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((LandingPageExposeDelay$value$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPageExposeDelay$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long j = 0;
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getLong(LandingPageExposeDelay.REPO_LANDING_PAGE_EXPOSE_DELAY, 0L);
            }
            return Long.valueOf(j);
        }
    });

    public final long getValue() {
        return ((Number) value$delegate.getValue()).longValue();
    }

    public final void update() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeLong(REPO_LANDING_PAGE_EXPOSE_DELAY, ABManager.getInstance().getLongValue(true, "landing_page_expose_delay", 31744, 0L));
    }
}
