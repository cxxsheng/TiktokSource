package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_cold_boot_panel_opt")
/* loaded from: classes.dex */
public final class ColdBootPanelInitOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ColdBootPanelInitOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.ColdBootPanelInitOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            if (JXNewUserFirstLaunchOptAB.LIZ()) {
                return Boolean.TRUE;
            }
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "feed_cold_boot_panel_opt", 31744, 0) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
