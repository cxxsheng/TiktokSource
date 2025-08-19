package com.ss.android.ugc.aweme.feed.recommend.panel;

import X.C1090410eNA;
import X.C13E4;
import X.C21629519e6;
import X.C2253641D2p;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPFamiliarRecommendModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPFamiliarRecommendModuleFactory LIZ;

    public static LPPFamiliarRecommendModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPFamiliarRecommendModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPFamiliarRecommendModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPFamiliarRecommendModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.FAMILIAR_RECOMMEND;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (C21629519e6.LJJLIIIJLLLLLLLZ(lppParams.getAweme()) || C13E4.LIZJ(lppParams.getAweme(), lppParams.b) || (((aweme = lppParams.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isSimilarAdShowing()) || !C1090410eNA.LIZ(lppParams) || !C2253641D2p.LIZIZ.LJJIIJZLJL())) {
            return false;
        }
        return true;
    }
}
