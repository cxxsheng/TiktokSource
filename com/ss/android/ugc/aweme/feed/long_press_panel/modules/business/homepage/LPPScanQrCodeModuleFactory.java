package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C21629519e6;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPScanQrCodeModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPScanQrCodeModuleFactory LIZ;

    public static LPPScanQrCodeModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPScanQrCodeModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPScanQrCodeModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPScanQrCodeModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.QR_CODE;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        Aweme aweme = lppParams.getAweme();
        if (aweme != null && aweme.getAid() != null && C21629519e6.LJJIZ(lppParams.getAweme())) {
            return true;
        }
        return false;
    }
}
