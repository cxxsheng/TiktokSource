package com.ss.android.ugc.aweme.search.entrance.visual.lpp;

import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.search_picture.ab.LongPressAddPictureSearchEntranceExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPSearchPictureModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPSearchPictureModuleFactory LIZ;

    public static LPPSearchPictureModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPSearchPictureModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPSearchPictureModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPSearchPictureModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.PICTURE_SEARCH;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (LongPressAddPictureSearchEntranceExperiment.LIZ()) {
            return true;
        }
        return false;
    }
}
