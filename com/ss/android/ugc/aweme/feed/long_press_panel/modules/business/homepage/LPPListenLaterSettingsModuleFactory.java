package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPListenLaterSettingsModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPListenLaterSettingsModuleFactory LIZ;

    public static LPPListenLaterSettingsModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPListenLaterSettingsModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPListenLaterSettingsModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPListenLaterSettingsModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.LISTEN_LATER;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        Aweme aweme = lppParams.getAweme();
        if (aweme != null && MusicCardExtKt.LIZIZ(aweme)) {
            return true;
        }
        return false;
    }
}
