package com.ss.android.ugc.aweme.service;

import X.C858760Xfj;
import X.InterfaceC1277160jEN;
import X.InterfaceC1296730jjw;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;

/* loaded from: classes40.dex */
public interface HomeMainService {
    InterfaceC1296730jjw createScrollSwitchHelper(Context context, ScrollableViewPager scrollableViewPager, C858760Xfj c858760Xfj);

    InterfaceC1277160jEN getOpenAppBackLogWatcher();

    void sendPageRefreshEvent(FragmentActivity fragmentActivity, Integer num);
}
