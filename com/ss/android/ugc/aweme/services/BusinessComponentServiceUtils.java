package com.ss.android.ugc.aweme.services;

import X.AbstractC1363490lTc;
import X.AnonymousClass1403;
import X.C12H5;
import X.C858760Xfj;
import X.InterfaceC1012760cLv;
import X.InterfaceC1293390jeY;
import X.InterfaceC1296730jjw;
import X.InterfaceC1351260l9t;
import X.InterfaceC1351350lA2;
import X.InterfaceC19870112i0;
import X.InterfaceC545900LMj;
import X.InterfaceC917400Zs7;
import android.app.Dialog;
import android.content.Context;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.live.LiveOuterService;

/* loaded from: classes44.dex */
public class BusinessComponentServiceUtils {
    public static volatile IBusinessComponentService sBusinessComponentService;

    public static AnonymousClass1403 getAppStateReporter() {
        return getBusinessComponentService().getAppStateReporter();
    }

    public static InterfaceC545900LMj getBusinessBridgeService() {
        return getBusinessComponentService().getBusinessBridgeService();
    }

    public static IBusinessComponentService getBusinessComponentService() {
        if (sBusinessComponentService == null) {
            sBusinessComponentService = BusinessComponentServiceImpl.createIBusinessComponentServicebyMonsterPlugin(false);
        }
        return sBusinessComponentService;
    }

    public static InterfaceC1351260l9t getDetailPageOperatorProvider() {
        return getBusinessComponentService().getDetailPageOperatorProvider();
    }

    public static InterfaceC19870112i0 getIMBusinessService() {
        return getBusinessComponentService().getIMBusinessService();
    }

    public static InterfaceC1293390jeY getLabService() {
        return getBusinessComponentService().getLabService();
    }

    public static InterfaceC917400Zs7 getLiveAllService() {
        return LiveOuterService.LLLLLLIL().LLL();
    }

    public static InterfaceC1012760cLv getLiveStateManager() {
        return LiveOuterService.LLLLLLIL().LLIFFJFJJ();
    }

    public static C12H5 getMainHelperService() {
        return getBusinessComponentService().getMainHelperService();
    }

    public static InterfaceC1351350lA2 getMediumWebViewRefHolder() {
        return getBusinessComponentService().getMediumWebViewRefHolder();
    }

    public static AbstractC1363490lTc getMaskLayerOptionsAdapter(Context context) {
        return getBusinessComponentService().getMaskLayerOptionsAdapter(context);
    }

    public static Dialog newOptionsDialog(Context context, LongPressDialogConfig longPressDialogConfig) {
        return getBusinessComponentService().newOptionsDialog(context, longPressDialogConfig);
    }

    public static InterfaceC1296730jjw newScrollSwitchHelper(Context context, ScrollableViewPager scrollableViewPager, C858760Xfj c858760Xfj) {
        return getBusinessComponentService().newScrollSwitchHelper(context, scrollableViewPager, c858760Xfj);
    }
}
