package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C19VK;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPVisualSpeechModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPVisualSpeechModuleFactory LIZ;

    public static LPPVisualSpeechModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPVisualSpeechModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPVisualSpeechModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPVisualSpeechModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.VISUAL_SPEECH;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (C19VK.LIZ(lppParams.getAweme(), lppParams.b)) {
            return true;
        }
        return false;
    }
}
