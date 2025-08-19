package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1086240eGR;
import X.C1091880ePX;
import X.InterfaceC1082590eAY;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPDouPlusModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPDouPlusModuleFactory LIZ;

    public static LPPDouPlusModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPDouPlusModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPDouPlusModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPDouPlusModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.DOU_PLUS;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        List<? extends InterfaceC1082590eAY> list = C1091880ePX.g;
        if (!C1086240eGR.LIZ(lppParams.getAweme(), lppParams.y)) {
            return false;
        }
        return true;
    }
}
