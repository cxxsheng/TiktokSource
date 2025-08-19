package com.ss.android.ugc.aweme.services;

import X.AbstractC1363490lTc;
import X.AnonymousClass1403;
import X.C12H5;
import X.C858760Xfj;
import X.InterfaceC1293390jeY;
import X.InterfaceC1296730jjw;
import X.InterfaceC1351260l9t;
import X.InterfaceC1351350lA2;
import X.InterfaceC19870112i0;
import X.InterfaceC545900LMj;
import android.app.Dialog;
import android.content.Context;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;

/* loaded from: classes44.dex */
public interface IBusinessComponentService {
    AnonymousClass1403 getAppStateReporter();

    InterfaceC545900LMj getBusinessBridgeService();

    InterfaceC1351260l9t getDetailPageOperatorProvider();

    InterfaceC19870112i0 getIMBusinessService();

    InterfaceC1293390jeY getLabService();

    C12H5 getMainHelperService();

    AbstractC1363490lTc getMaskLayerOptionsAdapter(Context context);

    InterfaceC1351350lA2 getMediumWebViewRefHolder();

    Dialog newOptionsDialog(Context context, LongPressDialogConfig longPressDialogConfig);

    InterfaceC1296730jjw newScrollSwitchHelper(Context context, ScrollableViewPager scrollableViewPager, C858760Xfj c858760Xfj);
}
