package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import com.google.android.material.tabs.TabLayout;

/* loaded from: classes36.dex */
public final class p implements TabLayout.OnTabSelectedListener {
    public final /* synthetic */ MiniAppLandingPageActivityV2 a;

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
    }

    public p(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2) {
        this.a = miniAppLandingPageActivityV2;
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab tab) {
        this.a.c4(tab, true);
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
        this.a.c4(tab, false);
    }
}
