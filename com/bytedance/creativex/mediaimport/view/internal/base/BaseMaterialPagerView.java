package com.bytedance.creativex.mediaimport.view.internal.base;

import X.C568500MBh;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class BaseMaterialPagerView<DATA> {
    public final ViewPager LIZ;
    public final Lazy LIZIZ;

    public abstract List<C568500MBh<DATA>> LIZ();

    public abstract PagerAdapter LIZIZ();

    public BaseMaterialPagerView(ViewPager innerViewPager) {
        Intrinsics.checkNotNullParameter(innerViewPager, "innerViewPager");
        this.LIZ = innerViewPager;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29((BaseMaterialPagerView) this, 55));
    }

    public final boolean LIZJ(DATA data) {
        Iterator<C568500MBh<DATA>> it = LIZ().iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().LIZ, data)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() < 0) {
            return false;
        }
        LIZLLL(numValueOf.intValue(), false);
        return true;
    }

    public final void LIZLLL(int i, boolean z) {
        if (i < LIZIZ().getCount()) {
            this.LIZ.setCurrentItem(i, z);
        }
    }
}
