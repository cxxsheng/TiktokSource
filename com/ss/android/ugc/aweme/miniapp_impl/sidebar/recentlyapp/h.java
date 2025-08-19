package com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes14.dex */
public final class h extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ RecentlyUseAppsComponent a;

    public h(RecentlyUseAppsComponent recentlyUseAppsComponent) {
        this.a = recentlyUseAppsComponent;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
        int itemCount;
        ViewPager2 viewPager2;
        RecyclerView.Adapter adapter;
        ViewPager2 viewPager22 = this.a.f11259J;
        if (viewPager22 != null && (adapter = viewPager22.getAdapter()) != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        if (i == 0) {
            this.a.LJJLJLI();
            ViewPager2 viewPager23 = this.a.f11259J;
            if (viewPager23 != null) {
                Integer numValueOf = Integer.valueOf(viewPager23.getCurrentItem());
                int i2 = itemCount - 1;
                if (numValueOf != null) {
                    if (numValueOf.intValue() == i2) {
                        ViewPager2 viewPager24 = this.a.f11259J;
                        if (viewPager24 != null) {
                            RecentlyUseAppsComponent.LJJLIL(viewPager24, 1);
                            return;
                        }
                        return;
                    }
                    if (numValueOf.intValue() != 0 || (viewPager2 = this.a.f11259J) == null) {
                        return;
                    }
                    RecentlyUseAppsComponent.LJJLIL(viewPager2, itemCount - 2);
                }
            }
        }
    }
}
