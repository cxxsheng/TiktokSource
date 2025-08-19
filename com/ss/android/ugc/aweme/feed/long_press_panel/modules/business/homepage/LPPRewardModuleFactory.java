package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPRewardModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPRewardModuleFactory LIZ;

    public static LPPRewardModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPRewardModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPRewardModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPRewardModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.REWARD;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return true;
    }
}
