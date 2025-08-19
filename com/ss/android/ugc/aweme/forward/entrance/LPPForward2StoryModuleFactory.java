package com.ss.android.ugc.aweme.forward.entrance;

import X.C13E4;
import X.C21629519e6;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPForward2StoryModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPForward2StoryModuleFactory LIZ;

    public static LPPForward2StoryModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPForward2StoryModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPForward2StoryModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPForward2StoryModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.TO_STORY;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (C21629519e6.LJJLIIIJLLLLLLLZ(lppParams.getAweme()) || C13E4.LIZJ(lppParams.getAweme(), lppParams.b) || ((aweme = lppParams.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isSimilarAdShowing())) {
            return false;
        }
        return true;
    }
}
