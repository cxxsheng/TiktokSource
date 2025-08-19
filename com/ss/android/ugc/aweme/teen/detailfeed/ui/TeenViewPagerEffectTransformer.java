package com.ss.android.ugc.aweme.teen.detailfeed.ui;

import X.C1865690yXc;
import X.C836200WkR;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.TeenViewPagerEffectTransformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenViewPagerEffectTransformer implements ViewPager.PageTransformer {
    public final int LIZ;
    public final C836200WkR LIZIZ;
    public final ScrollMonitor LIZJ;

    public static final class ScrollMonitor {
        public final VerticalViewPager LIZ;
        public final Fragment LIZIZ;
        public final Lazy LIZJ;
        public int LIZLLL;
        public int LJ;
        public boolean LJFF;
        public final Lazy LJI;
        public int LJII;

        public ScrollMonitor(VerticalViewPager viewPager, Fragment fragment) {
            Intrinsics.checkNotNullParameter(viewPager, "viewPager");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.LIZ = viewPager;
            this.LIZIZ = fragment;
            this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 771));
            this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 770));
            this.LJII = -1;
            viewPager.LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0jz0
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    if (i == 0) {
                        TeenViewPagerEffectTransformer.ScrollMonitor scrollMonitor = this.a;
                        scrollMonitor.LJII = -1;
                        scrollMonitor.LIZLLL = 0;
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                    TeenViewPagerEffectTransformer.ScrollMonitor scrollMonitor = this.a;
                    if (scrollMonitor.LJII == -1) {
                        scrollMonitor.LJII = scrollMonitor.LIZ.getCurrentItem();
                    }
                    int i3 = 1;
                    if (Math.abs(f - 0.0f) >= 1.0E-6f) {
                        TeenViewPagerEffectTransformer.ScrollMonitor scrollMonitor2 = this.a;
                        if (scrollMonitor2.LJII > i) {
                            i3 = 2;
                        }
                        scrollMonitor2.LIZLLL = i3;
                    }
                }
            });
        }
    }

    public TeenViewPagerEffectTransformer(VerticalViewPager viewPager, Fragment fragment) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        AhaUtil.Companion.getClass();
        this.LIZ = C1865690yXc.LIZ(16.0f);
        this.LIZIZ = new C836200WkR();
        this.LIZJ = new ScrollMonitor(viewPager, fragment);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00e5  */
    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void transformPage(android.view.View r19, float r20) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.detailfeed.ui.TeenViewPagerEffectTransformer.transformPage(android.view.View, float):void");
    }
}
