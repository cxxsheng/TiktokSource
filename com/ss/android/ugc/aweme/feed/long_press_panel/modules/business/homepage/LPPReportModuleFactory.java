package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C13E4;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelReportExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPReportModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPReportModuleFactory LIZ;

    public static LPPReportModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPReportModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPReportModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPReportModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.REPORT;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (LongPressPanelReportExp.LIZ() && !C13E4.LIZJ(lppParams.getAweme(), lppParams.b)) {
            return true;
        }
        return false;
    }
}
