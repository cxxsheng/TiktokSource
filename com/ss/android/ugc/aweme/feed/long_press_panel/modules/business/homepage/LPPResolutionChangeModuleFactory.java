package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import com.ss.android.ugc.aweme.experiment.ResolutionSelectExperiment;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPResolutionChangeModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPResolutionChangeModuleFactory LIZ;

    public static LPPResolutionChangeModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPResolutionChangeModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPResolutionChangeModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPResolutionChangeModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.RESOLUTION;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (ResolutionSelectExperiment.LIZJ()) {
            return true;
        }
        return false;
    }
}
