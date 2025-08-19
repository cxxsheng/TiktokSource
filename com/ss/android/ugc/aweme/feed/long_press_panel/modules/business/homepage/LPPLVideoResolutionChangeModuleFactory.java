package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import com.ss.android.ugc.aweme.feed.experiment.PadLVideoResolutionExperiment;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPLVideoResolutionChangeModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPLVideoResolutionChangeModuleFactory LIZ;

    public static LPPLVideoResolutionChangeModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPLVideoResolutionChangeModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPLVideoResolutionChangeModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPLVideoResolutionChangeModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.RESOLUTION;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && ((Boolean) PadLVideoResolutionExperiment.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
