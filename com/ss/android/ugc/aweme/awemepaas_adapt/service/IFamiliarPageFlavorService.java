package com.ss.android.ugc.aweme.awemepaas_adapt.service;

import X.C1365220lWP;
import android.content.Context;
import java.util.List;

/* loaded from: classes38.dex */
public interface IFamiliarPageFlavorService {
    List<C1365220lWP> buildFamiliarPageTab(Context context);

    String getFamiliarHomeTabTitle(String str);

    Integer getIndicatorVisibilityOnSwipeRefreshOverScroll();

    Integer getTabTitleLayoutVisibilityOnSwipeRefreshStartManually();

    boolean shouldForceSwitchToFriendsFeed();
}
