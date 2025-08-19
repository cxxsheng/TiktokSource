package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.feed.model.AwemeExtension;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPCreateGroupShareModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPCreateGroupShareModuleFactory LIZ;

    public static LPPCreateGroupShareModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPCreateGroupShareModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPCreateGroupShareModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPCreateGroupShareModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.CREATE_GROUP_SHARE;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        Aweme aweme;
        AwemeControl awemeControl;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getGroupService().LJIILJJIL();
        if (AccountProxyService.get().userService().getCurUser().getOnlyCreateServiceGroup() || (aweme = lppParams.getAweme()) == null || (awemeControl = aweme.getAwemeControl()) == null || !awemeControl.canShare() || (((aweme2 = lppParams.getAweme()) != null && AwemeExtension.LIZLLL(aweme2)) || lppParams.L || lppParams.K)) {
            return false;
        }
        return true;
    }
}
