package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.more;

import X.C20231413zB;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b;
import java.util.Iterator;

/* loaded from: classes20.dex */
public final class c implements ViewPager.OnPageChangeListener {
    public final /* synthetic */ MiniAppLandingPageMoreActivity a;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public c(MiniAppLandingPageMoreActivity miniAppLandingPageMoreActivity) {
        this.a = miniAppLandingPageMoreActivity;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (i == 1) {
            this.a.g = true;
        } else {
            if (i != 0) {
                return;
            }
            this.a.g = false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        int itemCount;
        String str;
        MiniAppLandingPageMoreActivity miniAppLandingPageMoreActivity = this.a;
        Iterator<MiniAppLandingPageMoreFragment> it = miniAppLandingPageMoreActivity.h.iterator();
        while (it.hasNext()) {
            MiniAppLandingPageMoreFragment next = it.next();
            boolean z = miniAppLandingPageMoreActivity.g;
            if (!next.n) {
                int i2 = next.k;
                b bVar = next.d;
                if (bVar != null) {
                    itemCount = bVar.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (z) {
                    str = "draw";
                } else {
                    str = "click";
                }
                C20231413zB.LJIJI(i2, itemCount, str, true);
            }
        }
    }
}
