package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C014Y;
import X.C1086250eGS;
import X.C1092010ePk;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPLocalPromotionModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPLocalPromotionModuleFactory LIZ;

    public static LPPLocalPromotionModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPLocalPromotionModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPLocalPromotionModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPLocalPromotionModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.LOCAL_PROMOTION;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (!C014Y.LIZ()) {
            return false;
        }
        String str = C1092010ePk.LIZLLL;
        if (!C1086250eGS.LIZ(lppParams.getAweme(), lppParams.y)) {
            return false;
        }
        return true;
    }
}
