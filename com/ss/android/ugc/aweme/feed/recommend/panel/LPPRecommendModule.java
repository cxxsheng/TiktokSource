package com.ss.android.ugc.aweme.feed.recommend.panel;

import X.C1090410eNA;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPRecommendModule implements LPPModuleExtension {
    public static volatile LPPRecommendModule LIZ;

    public static LPPRecommendModule LIZJ() {
        if (LIZ == null) {
            synchronized (LPPRecommendModule.class) {
                if (LIZ == null) {
                    LIZ = new LPPRecommendModule();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension
    public final int type() {
        return 75;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension
    public final LongPressPanelAbsModule LIZ(LongPressPanelParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return new LPPFamiliarRecommendModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension
    public final boolean LIZIZ(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C1090410eNA.LIZ(params);
    }
}
