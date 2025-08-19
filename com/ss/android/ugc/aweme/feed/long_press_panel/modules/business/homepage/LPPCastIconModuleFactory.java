package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1D7C;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastHubbleEnableExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastJXEnableExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPCastIconModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPCastIconModuleFactory LIZ;

    public static LPPCastIconModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPCastIconModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPCastIconModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPCastIconModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.CAST;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (!C1D7C.LIZIZ()) {
            return false;
        }
        ICastService.Companion companion = ICastService.LIZ;
        ICastService companion2 = companion.getInstance();
        VideoItemParams videoItemParamsLJII = lppParams.LJII();
        Aweme aweme2 = null;
        if (videoItemParamsLJII != null) {
            aweme = videoItemParamsLJII.getAweme();
        } else {
            aweme = null;
        }
        if (companion2.LJIIJ(aweme, lppParams.b, false)) {
            ICastService companion3 = companion.getInstance();
            VideoItemParams videoItemParamsLJII2 = lppParams.LJII();
            if (videoItemParamsLJII2 != null) {
                aweme2 = videoItemParamsLJII2.getAweme();
            }
            if (companion3.LJI(aweme2) < 0) {
                return true;
            }
        }
        if (!C1D7C.LJ() || !CastJXEnableExperiment.LIZ()) {
            if (!C1D7C.LJI() || !CastHubbleEnableExperiment.LIZ()) {
                return false;
            }
            return true;
        }
        return true;
    }
}
