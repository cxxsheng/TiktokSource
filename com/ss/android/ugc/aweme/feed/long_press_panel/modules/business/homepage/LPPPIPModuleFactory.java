package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1671290tU4;
import X.C2272281Dq3;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPPIPModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPPIPModuleFactory LIZ;

    public static LPPPIPModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPPIPModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPPIPModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LongPressPanelPIPModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            return LPPConfigModuleId.PADPIP;
        }
        return LPPConfigModuleId.PHONEPIP;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (BgPIPPlayOptConfig.LIZ()) {
            if (C1671290tU4.LJIIL(lppParams.getAweme())) {
                return true;
            }
            return false;
        }
        if (!C2272281Dq3.LIZIZ.LIZJ(lppParams.getAweme())) {
            return true;
        }
        return false;
    }
}
