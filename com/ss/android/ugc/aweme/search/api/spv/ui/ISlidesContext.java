package com.ss.android.ugc.aweme.search.api.spv.ui;

import X.InterfaceC1661490tEG;
import X.InterfaceC1661750tEg;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.horizon.view.HandyViewPager;

/* loaded from: classes28.dex */
public interface ISlidesContext extends InterfaceC1661490tEG {
    InterfaceC1661750tEg getCurrentViewHolder();

    int getImageCount();

    InterfaceC1661750tEg getLastSelectedViewHolder();

    ViewGroup getParentContainer();

    View getPinchOriginView();

    View getProgressBar();

    HandyViewPager getSlidesViewPager();

    @Override // X.InterfaceC1661490tEG
    /* synthetic */ String getUniqueKey();
}
