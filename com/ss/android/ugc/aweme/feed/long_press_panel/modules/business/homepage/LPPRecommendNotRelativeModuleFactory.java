package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1981707im;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPRecommendNotRelativeModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPRecommendNotRelativeModuleFactory LIZ;

    public static LPPRecommendNotRelativeModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPRecommendNotRelativeModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPRecommendNotRelativeModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPRecommendNotRelativeModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.NOT_RELATIVE;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if ((!Intrinsics.areEqual(lppParams.d, "homepage_follow") || !C1981707im.LIZ) && Intrinsics.areEqual(lppParams.b, "recommend_page")) {
            return true;
        }
        return false;
    }
}
