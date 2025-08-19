package com.ss.android.ugc.aweme.feed.plato.core;

import X.InterfaceC1965107g6;
import X.InterfaceC202373140i;
import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.ab.AutoMoveViewPagerToNextOpt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedViewPagerContext implements InterfaceC1965107g6, ViewPager.OnPageChangeListener {
    public final BaseListFragmentPanel a;
    public String b;
    public int c;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    static {
        new Object() { // from class: X.0tWQ
        };
    }

    public final int LJIIIIZZ() {
        return this.a.getCurrentIndex();
    }

    public final boolean LJIIJ() {
        return this.a.isRefreshing();
    }

    public final VerticalViewPager LJFF() {
        BaseListFragmentPanel baseListFragmentPanel = this.a;
        if (baseListFragmentPanel == null) {
            return null;
        }
        return baseListFragmentPanel.getViewPager();
    }

    public final boolean LIZ() {
        if (this.a.getAdapter() != null && this.a.getViewPager() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1965107g6
    public final boolean LIZJ() {
        if (!LIZ()) {
            return false;
        }
        return this.a.getViewPager().v1;
    }

    @Override // X.InterfaceC1965107g6
    public final boolean LIZLLL() {
        if (!LIZ()) {
            return false;
        }
        return this.a.getViewPager().LIZLLL();
    }

    @Override // X.InterfaceC1965107g6
    public final void LJ() throws Resources.NotFoundException {
        if (!LIZ()) {
            return;
        }
        this.a.getViewPager().LJ();
    }

    public final int LJI() {
        if (!LIZ()) {
            return 0;
        }
        return this.a.getAdapter().getCount();
    }

    public final boolean LJIILIIL() {
        if (!LIZ() || this.a.getViewPager().getScrollState() != 0) {
            return false;
        }
        return true;
    }

    public final boolean LJIIIZ() {
        if (!LIZ()) {
            return false;
        }
        InterfaceC202373140i adapter = this.a.getAdapter();
        this.a.getViewPager();
        if (adapter.getCount() - 1 != this.a.getCurIndex()) {
            return false;
        }
        return true;
    }

    public final boolean LJIIJJI() {
        if ((this.a.getViewPager().getScrollState() == 1 || this.a.getViewPager().getScrollState() == 2) && Intrinsics.areEqual(this.b, "DOWN")) {
            return true;
        }
        return false;
    }

    public final boolean LJIIL() {
        if ((this.a.getViewPager().getScrollState() == 1 || this.a.getViewPager().getScrollState() == 2) && Intrinsics.areEqual(this.b, "UP")) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        this.c = i;
    }

    public final void LJIILLIIL(boolean z) {
        this.a.getViewPager().setDisableScroll(z);
    }

    public FeedViewPagerContext(BaseListFragmentPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.a = panel;
        this.b = "NONE";
        panel.getViewPager().LJFF(this);
    }

    @Override // X.InterfaceC1965107g6
    public final void LIZIZ(float f) {
        if (!LIZ()) {
            return;
        }
        this.a.getViewPager().LIZIZ(f);
    }

    public final Aweme LJII(int i) {
        if (!LIZ()) {
            return null;
        }
        InterfaceC202373140i adapter = this.a.getAdapter();
        if (i < 0 || i > adapter.getCount() - 1) {
            return null;
        }
        return this.a.getAwemeByIndex(i);
    }

    public final boolean LJIILJJIL(int i) {
        if (!LIZ()) {
            return false;
        }
        InterfaceC202373140i adapter = this.a.getAdapter();
        VerticalViewPager viewPager = this.a.getViewPager();
        if (i < 0 || i > adapter.getCount() - 1) {
            return false;
        }
        viewPager.LJJIL(i, false);
        return true;
    }

    public final boolean LJIILL(boolean z) {
        if (!LIZ()) {
            return false;
        }
        VerticalViewPager viewPager = this.a.getViewPager();
        if (this.a.getCurIndex() == 0) {
            return false;
        }
        BaseListFragmentPanel baseListFragmentPanel = this.a;
        if (baseListFragmentPanel.mViewPagerMoving) {
            return false;
        }
        if (!z) {
            viewPager.LJJIL(viewPager.getCurrentItem() - 1, false);
            return true;
        }
        baseListFragmentPanel.mViewPagerMoving = true;
        viewPager.setCanTouch(false);
        viewPager.setDisableScroll(true);
        viewPager.LJJIL(viewPager.getCurrentItem() - 1, true);
        return true;
    }

    public final boolean moveViewPagerToNext(boolean z) {
        if (!LIZ()) {
            return false;
        }
        InterfaceC202373140i adapter = this.a.getAdapter();
        VerticalViewPager viewPager = this.a.getViewPager();
        if (adapter.getCount() - 1 == this.a.getCurIndex()) {
            return false;
        }
        BaseListFragmentPanel baseListFragmentPanel = this.a;
        if (baseListFragmentPanel.mViewPagerMoving) {
            return false;
        }
        if (!z) {
            viewPager.LJJIL(viewPager.getCurrentItem() + 1, false);
            return true;
        }
        baseListFragmentPanel.mViewPagerMoving = true;
        viewPager.setCanTouch(false);
        viewPager.setDisableScroll(true);
        Lazy lazy = AutoMoveViewPagerToNextOpt.LIZ;
        if (((Boolean) AutoMoveViewPagerToNextOpt.LIZ.getValue()).booleanValue()) {
            viewPager.setCurrentItemWithDefaultVelocityOpt(viewPager.getCurrentItem() + 1);
            return true;
        }
        viewPager.LJJIL(viewPager.getCurrentItem() + 1, true);
        return true;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        String str;
        if (this.a.getViewPager().getScrollState() == 1 || this.a.getViewPager().getScrollState() == 2) {
            int i3 = this.c;
            if (i == i3 && f > 0.0f) {
                str = "UP";
            } else if (i < i3) {
                str = "DOWN";
            } else {
                str = "NONE";
            }
            this.b = str;
        }
    }
}
