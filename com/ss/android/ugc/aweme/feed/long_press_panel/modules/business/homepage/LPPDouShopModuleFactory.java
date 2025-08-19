package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1086240eGR;
import X.C1090980eO5;
import X.C1091880ePX;
import X.InterfaceC1082590eAY;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPDouShopModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPDouShopModuleFactory LIZ;

    public static LPPDouShopModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPDouShopModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPDouShopModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPDouShopModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.DOU_SHOP;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        List<? extends InterfaceC1082590eAY> list = C1091880ePX.g;
        if (C1086240eGR.LIZ(lppParams.getAweme(), lppParams.y) || !C1090980eO5.LIZ(lppParams.getAweme())) {
            return false;
        }
        return true;
    }
}
