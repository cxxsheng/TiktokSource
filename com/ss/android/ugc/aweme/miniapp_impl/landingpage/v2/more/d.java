package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.more;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class d extends FragmentStatePagerAdapter {
    public final /* synthetic */ MiniAppLandingPageMoreActivity a;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.h.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public final Fragment getItem(int i) {
        MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment = this.a.h.get(i);
        Intrinsics.checkNotNullExpressionValue(miniAppLandingPageMoreFragment, "get(...)");
        return miniAppLandingPageMoreFragment;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return this.a.i.get(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MiniAppLandingPageMoreActivity miniAppLandingPageMoreActivity, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.a = miniAppLandingPageMoreActivity;
    }
}
