package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect;

import X.C1090970eO4;
import X.C1090990eO6;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPEffectCoverModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPEffectCoverModuleFactory LIZ;

    public static LPPEffectCoverModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPEffectCoverModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPEffectCoverModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPEffectCoverModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (C1090970eO4.LIZ(lppParams)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        NewFaceSticker newFaceSticker;
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (Intrinsics.areEqual(lppParams.g, "prop_list")) {
            C1090990eO6 c1090990eO6 = lppParams.o;
            if (c1090990eO6 != null && (newFaceSticker = c1090990eO6.LIZ) != null && newFaceSticker.hasDynamicCover()) {
                return LPPConfigModuleId.EFFECT_COVER_REMOVE;
            }
            return LPPConfigModuleId.EFFECT_COVER;
        }
        Aweme aweme = lppParams.getAweme();
        if (aweme != null && aweme.selectedAsEffectCover) {
            return LPPConfigModuleId.EFFECT_COVER_REMOVE;
        }
        return LPPConfigModuleId.EFFECT_COVER;
    }
}
