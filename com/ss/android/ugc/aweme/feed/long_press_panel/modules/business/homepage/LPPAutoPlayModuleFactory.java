package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPAutoPlayModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPAutoPlayModuleFactory LIZ;

    public static LPPAutoPlayModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPAutoPlayModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPAutoPlayModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPAutoPlayModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            return LPPConfigModuleId.AUTO_FEED_PAD;
        }
        return LPPConfigModuleId.AUTO_FEED;
    }
}
