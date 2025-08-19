package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1076200e0F;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPOrderFeedbackModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPOrderFeedbackModuleFactory LIZ;

    public static LPPOrderFeedbackModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPOrderFeedbackModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPOrderFeedbackModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPOrderFeedbackModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.ORDER_FEEDBACK;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (C1076200e0F.LIZ(lppParams)) {
            return true;
        }
        return false;
    }
}
