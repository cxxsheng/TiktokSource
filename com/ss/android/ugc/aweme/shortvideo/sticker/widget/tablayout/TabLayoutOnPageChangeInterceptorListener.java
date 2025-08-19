package com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout;

import X.C2235351CUg;

/* loaded from: classes2.dex */
public class TabLayoutOnPageChangeInterceptorListener extends C2235351CUg {
    public boolean LIZ(int i) {
        return false;
    }

    public void LIZIZ(int i) {
    }

    public TabLayoutOnPageChangeInterceptorListener(TabLayout tabLayout) {
        super(tabLayout);
    }

    @Override // X.C2235351CUg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        if (LIZ(i)) {
            return;
        }
        LIZIZ(i);
        super.onPageSelected(i);
    }
}
