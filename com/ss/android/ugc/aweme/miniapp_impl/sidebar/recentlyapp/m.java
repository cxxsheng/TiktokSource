package com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp;

import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes14.dex */
public final class m extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ RecentlyUseAppsComponent a;

    public m(RecentlyUseAppsComponent recentlyUseAppsComponent) {
        this.a = recentlyUseAppsComponent;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        this.a.LJJLIIIJ(i);
    }
}
