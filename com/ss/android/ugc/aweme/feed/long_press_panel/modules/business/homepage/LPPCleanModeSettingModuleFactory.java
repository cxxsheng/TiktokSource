package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1693090u3E;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.experiment.LPPEnableCleanModeAB;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPCleanModeSettingModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPCleanModeSettingModuleFactory LIZ;

    public static LPPCleanModeSettingModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPCleanModeSettingModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPCleanModeSettingModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPCleanModeSettingModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.CLEAN_MODE;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Bundle extras;
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (!LPPEnableCleanModeAB.LIZ() || (((extras = lppParams.getExtras()) != null && extras.getInt("hide_clean_mode", 0) == 1) || (C1693090u3E.LJII(lppParams.getAweme()) && !PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIIZILJ(lppParams.getAweme())))) {
            return false;
        }
        return true;
    }
}
