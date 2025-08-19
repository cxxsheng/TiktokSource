package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C2272281Dq3;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPListenAwemeModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPListenAwemeModuleFactory LIZ;

    public static LPPListenAwemeModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPListenAwemeModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPListenAwemeModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPListenAwemeModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.BG_PLAY;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        Bundle extras = lppParams.getExtras();
        if (extras == null || extras.getInt("hide_listen_aweme", 0) != 1) {
            C2272281Dq3 c2272281Dq3 = C2272281Dq3.LIZIZ;
            if (!c2272281Dq3.LIZJ(lppParams.getAweme()) || c2272281Dq3.LJII(lppParams.getAweme())) {
                return true;
            }
        }
        return false;
    }
}
