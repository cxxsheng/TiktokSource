package com.ss.android.ugc.aweme.hotspot.anim;

import X.C1865690yXc;
import X.C836190WkQ;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.hotspot.anim.ViewPagerEffectTransformer;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ViewPagerEffectTransformer implements ViewPager.PageTransformer {
    public final int LIZ;
    public final C836190WkQ LIZIZ;
    public final ScrollMonitor LIZJ;

    public static final class ScrollMonitor {
        public final VerticalViewPager LIZ;
        public final HotSpotMainViewModel LIZIZ;
        public int LIZJ;
        public int LIZLLL;
        public boolean LJ;
        public final Lazy LJFF;
        public int LJI;

        public ScrollMonitor(VerticalViewPager viewPager, HotSpotMainViewModel viewModel) {
            Intrinsics.checkNotNullParameter(viewPager, "viewPager");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.LIZ = viewPager;
            this.LIZIZ = viewModel;
            this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 303));
            this.LJI = -1;
            viewPager.LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0kLx
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    if (i == 0) {
                        ViewPagerEffectTransformer.ScrollMonitor scrollMonitor = this.a;
                        scrollMonitor.LJI = -1;
                        scrollMonitor.LIZJ = 0;
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                    ViewPagerEffectTransformer.ScrollMonitor scrollMonitor = this.a;
                    if (scrollMonitor.LJI == -1) {
                        scrollMonitor.LJI = scrollMonitor.LIZ.getCurrentItem();
                    }
                    int i3 = 1;
                    if (Math.abs(f - 0.0f) >= 1.0E-6f) {
                        ViewPagerEffectTransformer.ScrollMonitor scrollMonitor2 = this.a;
                        if (scrollMonitor2.LJI > i) {
                            i3 = 2;
                        }
                        scrollMonitor2.LIZJ = i3;
                    }
                }
            });
        }
    }

    public ViewPagerEffectTransformer(VerticalViewPager viewPager, HotSpotMainViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        AhaUtil.Companion.getClass();
        this.LIZ = C1865690yXc.LIZ(16.0f);
        this.LIZIZ = new C836190WkQ();
        this.LIZJ = new ScrollMonitor(viewPager, viewModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void transformPage(android.view.View r13, float r14) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.anim.ViewPagerEffectTransformer.transformPage(android.view.View, float):void");
    }
}
