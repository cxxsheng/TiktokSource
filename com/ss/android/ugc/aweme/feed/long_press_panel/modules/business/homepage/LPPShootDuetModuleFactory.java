package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C2272281Dq3;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPShootDuetModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPShootDuetModuleFactory LIZ;

    public static LPPShootDuetModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPShootDuetModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPShootDuetModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPShootDuetModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.DUET;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (!C2272281Dq3.LIZIZ.LJI(lppParams.getAweme())) {
            return true;
        }
        return false;
    }
}
