package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1D7C;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceNewEntranceExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPMultiDeviceResumeModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPMultiDeviceResumeModuleFactory LIZ;

    public static LPPMultiDeviceResumeModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPMultiDeviceResumeModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPMultiDeviceResumeModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPMultiDeviceResumeModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.VIDEO_SYNCPLAY;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final boolean LIZIZ(LongPressPanelParams lppParams) {
        ArrayList<String> tabList;
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        if (!C1D7C.LIZJ()) {
            return false;
        }
        String str = lppParams.b;
        Aweme aweme = lppParams.getAweme();
        if (!MultiDeviceResumeNewExperiment.LIZLLL() || ((((tabList = MultiDeviceNewEntranceExperiment.INSTANCE.getTabList()) == null || !tabList.contains(str)) && !Intrinsics.areEqual(str, "homepage_hot")) || !MultiDeviceResumeUtils.LIZ(aweme) || !AccountProxyService.userService().isLogin())) {
            return false;
        }
        return true;
    }
}
