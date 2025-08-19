package com.bytedance.dux.tabs;

import X.C0S0M;
import X.C0XNL;
import X.C1059403yP;
import X.C1111104Gc;
import X.C1CUJ;
import X.C1CUK;
import X.C1CUL;
import X.C1CUN;
import X.C1CUO;
import X.C1CUP;
import X.InterfaceC1229990i0I;
import Y.AUListenerS211S0100000_26;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.core.util.Pools;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import t.TimonTransmit;

@ViewPager.DecorView
/* loaded from: classes43.dex */
public class DuxTabLayout extends HorizontalScrollView {
    public static final FastOutSlowInInterpolator K;
    public static final Pools.SynchronizedPool L;
    public ViewPager A;
    public PagerAdapter B;
    public C1CUP C;
    public C1CUL D;
    public C1CUN E;
    public boolean F;
    public boolean G;
    public InterfaceC1229990i0I H;
    public final Pools.SimplePool I;

    /* renamed from: J, reason: collision with root package name */
    public final int f7517J;
    public final ArrayList<Tab> a;
    public Tab b;
    public final C1CUK c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public ColorStateList j;
    public float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public int f7518m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f7519t;
    public int u;
    public boolean v;
    public C1CUO w;
    public final ArrayList<C1CUO> x;
    public C0S0M y;
    public ValueAnimator z;

    /* loaded from: classes33.dex */
    public static final class Tab {
        public Object LIZ;
        public Drawable LIZIZ;
        public CharSequence LIZJ;
        public CharSequence LIZLLL;
        public int LJ = -1;
        public View LJFF;
        public DuxTabLayout LJI;
        public C1CUJ LJII;

        public View getCustomView() {
            return this.LJFF;
        }

        public int getPosition() {
            return this.LJ;
        }

        public Object getTag() {
            return this.LIZ;
        }

        public C1CUJ getView() {
            return this.LJII;
        }

        public final void LIZJ() {
            C1CUJ c1cuj = this.LJII;
            if (c1cuj != null) {
                c1cuj.LIZ();
            }
        }

        public final void LIZ() {
            DuxTabLayout duxTabLayout = this.LJI;
            if (duxTabLayout != null) {
                duxTabLayout.LJIILJJIL(this, true);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public boolean isSelected() {
            DuxTabLayout duxTabLayout = this.LJI;
            if (duxTabLayout != null) {
                if (duxTabLayout.getSelectedTabPosition() == this.LJ) {
                    return true;
                }
                return false;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public Tab setTag(Object obj) {
            this.LIZ = obj;
            return this;
        }

        public final void LIZIZ(int i) {
            DuxTabLayout duxTabLayout = this.LJI;
            if (duxTabLayout != null) {
                this.LIZJ = duxTabLayout.getResources().getText(i);
                LIZJ();
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
    }

    public int getTabGravity() {
        return this.s;
    }

    public int getTabMaxWidth() {
        return this.n;
    }

    public int getTabMode() {
        return this.f7519t;
    }

    public ColorStateList getTabTextColors() {
        return this.j;
    }

    public int getTabCount() {
        return this.a.size();
    }

    public int getTabStripLeftPadding() {
        return this.c.getPaddingLeft();
    }

    public int getTabStripRightPadding() {
        return this.c.getPaddingRight();
    }

    private float getScrollPosition() {
        return r2.d + this.c.e;
    }

    private int getTabMinWidth() {
        int i = this.o;
        if (i != -1) {
            return i;
        }
        if (this.f7519t == 0) {
            return this.q;
        }
        return 0;
    }

    public int getSelectedTabPosition() {
        Tab tab = this.b;
        if (tab != null) {
            return tab.getPosition();
        }
        return -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.F) {
            setupWithViewPager(null);
            this.F = false;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        if (getTabScrollRange() > 0) {
            return true;
        }
        return false;
    }

    static {
        DuxComponent duxComponent = DuxComponent.DIALOG;
        K = new FastOutSlowInInterpolator();
        L = new Pools.SynchronizedPool(16);
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.c.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.A == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                LJIJ((ViewPager) parent, true);
            }
        }
    }

    private int getDefaultHeight() {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            Tab tab = this.a.get(i);
            if (tab != null && tab.LIZIZ != null && !TextUtils.isEmpty(tab.LIZJ)) {
                return 72;
            }
        }
        return 48;
    }

    public final void LJI() {
        int iMax;
        if (this.f7519t == 0) {
            iMax = Math.max(0, this.r - this.e);
        } else {
            iMax = 0;
        }
        ViewCompat.setPaddingRelative(this.c, iMax, 0, 0, 0);
        int i = this.f7519t;
        if (i != 0) {
            if (i == 1) {
                this.c.setGravity(1);
            }
        } else {
            this.c.setGravity(8388611);
        }
        LJIJJ(true);
    }

    public final void LJIIIZ() {
        if (this.z == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.z = valueAnimator;
            valueAnimator.setInterpolator(K);
            this.z.setDuration(200L);
            this.z.addUpdateListener(new AUListenerS211S0100000_26(this, 1));
        }
    }

    public final void LJIIL() {
        int currentItem;
        LJIILIIL();
        PagerAdapter pagerAdapter = this.B;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            for (int i = 0; i < count; i++) {
                Tab tabLJIIJJI = LJIIJJI(this.u);
                tabLJIIJJI.LIZJ = this.B.getPageTitle(i);
                tabLJIIJJI.LIZJ();
                LIZLLL(tabLJIIJJI, false);
            }
            ViewPager viewPager = this.A;
            if (viewPager != null && count > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                LJIILJJIL(LJIIJ(currentItem), true);
            }
        }
    }

    public final void LJIILIIL() {
        for (int childCount = this.c.getChildCount() - 1; childCount >= 0; childCount--) {
            C1CUJ c1cuj = (C1CUJ) this.c.getChildAt(childCount);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.c, childCount);
            if (c1cuj != null) {
                c1cuj.setTab(null);
                c1cuj.setSelected(false);
                this.I.release(c1cuj);
            }
            requestLayout();
        }
        Iterator<Tab> it = this.a.iterator();
        while (it.hasNext()) {
            Tab next = it.next();
            it.remove();
            next.LJI = null;
            next.LJII = null;
            next.LIZ = null;
            next.LIZIZ = null;
            next.LIZJ = null;
            next.LIZLLL = null;
            next.LJ = -1;
            next.LJFF = null;
            L.release(next);
        }
        this.b = null;
    }

    public void setAutoFillWhenScrollable(boolean z) {
        this.v = z;
    }

    public void setContentInsetStart(int i) {
        this.r = i;
    }

    public void setCustomTabViewResId(int i) {
        this.u = i;
    }

    public void setOnTabClickListener(InterfaceC1229990i0I interfaceC1229990i0I) {
        this.H = interfaceC1229990i0I;
    }

    public void setScrollableTabMinWidth(int i) {
        this.q = i;
    }

    public void setTabBackgroundResId(int i) {
        this.f7518m = i;
    }

    public void setTabMaxWidth(int i) {
        this.p = i;
    }

    public void setTabMinWidth(int i) {
        this.o = i;
    }

    public void setTabPaddingBottom(int i) {
        this.h = i;
    }

    public void setTabPaddingEnd(int i) {
        this.g = i;
    }

    public void setTabPaddingStart(int i) {
        this.e = i;
    }

    public void setTabPaddingTop(int i) {
        this.f = i;
    }

    public void setTabTextAppearance(int i) {
        this.i = i;
    }

    public void setSelectedTabHorizontalPadding(int i) {
        this.c.f4640m = i;
    }

    public void setTabsFromPagerAdapter(PagerAdapter pagerAdapter) {
        LJIILL(pagerAdapter, false);
    }

    public void setupWithViewPager(ViewPager viewPager) {
        LJIJ(viewPager, false);
    }

    public final void LIZIZ(C1CUO c1cuo) {
        if (!this.x.contains(c1cuo)) {
            this.x.add(c1cuo);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        LJIIIZ();
        TimonTransmit.android_animation_Animator_addListener(this.z, animatorListener);
    }

    public void setSelectedTabIndicatorHeight(int i) {
        C1CUK c1cuk = this.c;
        if (c1cuk.a != i) {
            c1cuk.a = i;
            ViewCompat.postInvalidateOnAnimation(c1cuk);
        }
    }

    public void setSelectedTabIndicatorWidth(int i) {
        C1CUK c1cuk = this.c;
        if (c1cuk.b != i) {
            c1cuk.b = i;
            ViewCompat.postInvalidateOnAnimation(c1cuk);
        }
    }

    public void setTabGravity(int i) {
        if (this.s != i) {
            this.s = i;
            LJI();
        }
    }

    public void setTabMode(int i) {
        if (i != this.f7519t) {
            this.f7519t = i;
            LJI();
        }
    }

    private void setSelectedTabView(int i) {
        boolean z;
        int childCount = this.c.getChildCount();
        if (i < childCount) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.c.getChildAt(i2);
                if (i2 == i) {
                    z = true;
                } else {
                    z = false;
                }
                childAt.setSelected(z);
            }
        }
    }

    public final int LJIIIIZZ(int i) {
        return Math.round(getResources().getDisplayMetrics().density * i);
    }

    public final Tab LJIIJ(int i) {
        if (i >= 0 && i < getTabCount()) {
            return this.a.get(i);
        }
        return null;
    }

    public final void LJIJI(LinearLayout.LayoutParams layoutParams) {
        if (this.f7519t == 1 && this.s == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        int i = this.d;
        if (i != 0) {
            layoutParams.leftMargin = i;
            layoutParams.rightMargin = i;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        LJ(view);
    }

    public void setOnTabSelectedListener(C1CUO c1cuo) {
        C1CUO c1cuo2 = this.w;
        if (c1cuo2 != null) {
            this.x.remove(c1cuo2);
        }
        this.w = c1cuo;
        if (c1cuo != null) {
            LIZIZ(c1cuo);
        }
    }

    public void setSelectedTabIndicatorColor(int i) {
        C1CUK c1cuk = this.c;
        if (c1cuk.c.getColor() != i) {
            c1cuk.c.setColor(i);
            ViewCompat.postInvalidateOnAnimation(c1cuk);
        }
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.j != colorStateList) {
            this.j = colorStateList;
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                this.a.get(i).LIZJ();
            }
        }
    }

    public void setTabTextSize(float f) {
        if (this.k != f) {
            this.k = f;
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                this.a.get(i).LIZJ();
            }
        }
    }

    public final void LJ(View view) {
        if (view instanceof C1059403yP) {
            Tab tabLJIIJJI = LJIIJJI(0);
            view.getClass();
            if (!TextUtils.isEmpty(view.getContentDescription())) {
                tabLJIIJJI.LIZLLL = view.getContentDescription();
                tabLJIIJJI.LIZJ();
            }
            LIZLLL(tabLJIIJJI, this.a.isEmpty());
            return;
        }
        if (!(view instanceof C1CUK) || indexOfChild(view) != -1) {
            return;
        }
        super.addView(view, 0, new FrameLayout.LayoutParams(-2, -1));
    }

    public final void LJIJJ(boolean z) {
        for (int i = 0; i < this.c.getChildCount(); i++) {
            View childAt = this.c.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            LJIJI((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.tab3.DuxTabLayout", "com_bytedance_dux_tabs_DuxTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setTabMargin(int i) {
        this.d = LJIIIIZZ(i);
        for (int i2 = 0; i2 < getTabCount(); i2++) {
            View childAt = this.c.getChildAt(i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            marginLayoutParams.leftMargin = LJIIIIZZ(i);
            marginLayoutParams.rightMargin = LJIIIIZZ(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, marginLayoutParams);
        }
    }

    public void setTabMode(String str) {
        str.getClass();
        if (!str.equals("scrollable")) {
            if (str.equals("fixed") && this.f7519t != 1) {
                this.f7519t = 1;
                LJI();
                return;
            }
            return;
        }
        if (this.f7519t == 0) {
            return;
        }
        this.f7519t = 0;
        LJI();
    }

    public final void LJFF(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() != null && ViewCompat.isLaidOut(this)) {
            C1CUK c1cuk = this.c;
            int childCount = c1cuk.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                if (c1cuk.getChildAt(i2).getWidth() > 0) {
                }
            }
            int scrollX = getScrollX();
            int iLJII = LJII(i, 0.0f);
            if (scrollX != iLJII) {
                LJIIIZ();
                this.z.setIntValues(scrollX, iLJII);
                this.z.start();
            }
            this.c.LIZ(i, CameraPositionSearchWaitTime.DEFAULT);
            return;
        }
        LJIILLIIL(i, 0.0f, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Tab LJIIJJI(int i) {
        C1CUJ c1cuj;
        Tab tab = (Tab) L.acquire();
        if (tab == null) {
            tab = new Tab();
        }
        tab.LJI = this;
        Pools.SimplePool simplePool = this.I;
        if (simplePool == null || (c1cuj = (C1CUJ) simplePool.acquire()) == null) {
            c1cuj = new C1CUJ(this, getContext());
        }
        c1cuj.setFocusable(true);
        c1cuj.setMinimumWidth(getTabMinWidth());
        tab.LJII = c1cuj;
        if (i > 0) {
            if (tab != c1cuj.a) {
                c1cuj.a = tab;
            }
            tab.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1cuj.getContext()), i, tab.LJII, false);
            tab.LIZJ();
            return tab;
        }
        c1cuj.setTab(tab);
        return tab;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i) {
        LJ(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        LJ(view);
    }

    public final void LIZLLL(Tab tab, boolean z) {
        LIZJ(tab, this.a.size(), z);
    }

    public final void LJIIZILJ(int i, int i2) {
        setTabTextColors(new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i2, i}));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1CUP] */
    public final void LJIILL(PagerAdapter pagerAdapter, boolean z) {
        C1CUP c1cup;
        PagerAdapter pagerAdapter2 = this.B;
        if (pagerAdapter2 != null && (c1cup = this.C) != null) {
            pagerAdapter2.unregisterDataSetObserver(c1cup);
        }
        this.B = pagerAdapter;
        if (z && pagerAdapter != null) {
            if (this.C == null) {
                this.C = new DataSetObserver() { // from class: X.1CUP
                    @Override // android.database.DataSetObserver
                    public final void onChanged() {
                        this.LIZ.LJIIL();
                    }

                    @Override // android.database.DataSetObserver
                    public final void onInvalidated() {
                        this.LIZ.LJIIL();
                    }
                };
            }
            pagerAdapter.registerDataSetObserver(this.C);
        }
        LJIIL();
    }

    public final int LJII(int i, float f) {
        View childAt;
        int width;
        int width2;
        int left = 0;
        if (this.f7519t != 0) {
            return 0;
        }
        View childAt2 = this.c.getChildAt(i);
        int i2 = i + 1;
        if (i2 < this.c.getChildCount()) {
            childAt = this.c.getChildAt(i2);
        } else {
            childAt = null;
        }
        if (childAt2 != null) {
            width = childAt2.getWidth();
        } else {
            width = 0;
        }
        if (childAt != null) {
            width2 = childAt.getWidth();
        } else {
            width2 = 0;
        }
        if (childAt2 != null) {
            left = childAt2.getLeft();
        }
        int width3 = (left + (width / 2)) - (getWidth() / 2);
        int i3 = (int) ((width + width2 + (this.d * 4)) * 0.5f * f);
        if (ViewCompat.getLayoutDirection(this) == 0) {
            return width3 + i3;
        }
        return width3 - i3;
    }

    public final void LJIILJJIL(Tab tab, boolean z) {
        int position;
        Tab tab2 = this.b;
        if (tab2 == tab) {
            if (tab2 != null) {
                for (int size = this.x.size() - 1; size >= 0; size--) {
                    this.x.get(size).LIZIZ(tab);
                }
                LJFF(tab.getPosition());
                return;
            }
            return;
        }
        if (tab != null) {
            position = tab.getPosition();
        } else {
            position = -1;
        }
        if (z) {
            if ((tab2 == null || tab2.getPosition() == -1) && position != -1) {
                LJIILLIIL(position, 0.0f, true, true);
            } else {
                LJFF(position);
            }
            if (position != -1) {
                setSelectedTabView(position);
            }
        }
        if (tab2 != null) {
            for (int size2 = this.x.size() - 1; size2 >= 0; size2--) {
                this.x.get(size2).LIZ(tab2);
            }
        }
        this.b = tab;
        if (tab != null) {
            for (int size3 = this.x.size() - 1; size3 >= 0; size3--) {
                this.x.get(size3).LIZJ(tab);
            }
        }
    }

    public final void LJIJ(ViewPager viewPager, boolean z) {
        ViewPager viewPager2 = this.A;
        if (viewPager2 != null) {
            C1CUL c1cul = this.D;
            if (c1cul != null) {
                viewPager2.removeOnPageChangeListener(c1cul);
            }
            C1CUN c1cun = this.E;
            if (c1cun != null) {
                this.A.removeOnAdapterChangeListener(c1cun);
            }
        }
        C0S0M c0s0m = this.y;
        if (c0s0m != null) {
            this.x.remove(c0s0m);
            this.y = null;
        }
        if (viewPager != null) {
            this.A = viewPager;
            if (this.D == null) {
                this.D = new C1CUL(this);
            }
            C1CUL c1cul2 = this.D;
            c1cul2.b = 0;
            c1cul2.c = 0;
            viewPager.addOnPageChangeListener(c1cul2);
            C0S0M c0s0m2 = new C0S0M(viewPager);
            this.y = c0s0m2;
            LIZIZ(c0s0m2);
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                LJIILL(adapter, true);
            }
            if (this.E == null) {
                this.E = new C1CUN(this);
            }
            C1CUN c1cun2 = this.E;
            c1cun2.a = true;
            viewPager.addOnAdapterChangeListener(c1cun2);
            LJIILLIIL(viewPager.getCurrentItem(), 0.0f, true, true);
        } else {
            this.A = null;
            LJIILL(null, false);
        }
        this.F = z;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iLJIIIIZZ = LJIIIIZZ(getDefaultHeight()) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i2 = View.MeasureSpec.makeMeasureSpec(iLJIIIIZZ, 1073741824);
            }
        } else {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(iLJIIIIZZ, View.MeasureSpec.getSize(i2)), 1073741824);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int iLJIIIIZZ2 = this.p;
            if (iLJIIIIZZ2 <= 0) {
                iLJIIIIZZ2 = size - LJIIIIZZ(56);
            }
            this.n = iLJIIIIZZ2;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i3 = this.f7519t;
            if (i3 != 0) {
                if (i3 != 1 || childAt.getMeasuredWidth() == getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), HorizontalScrollView.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
        }
    }

    public DuxTabLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        this.a = new ArrayList<>();
        this.n = UserPublishActiveness.INVALID_VALUE;
        this.x = new ArrayList<>();
        this.G = false;
        this.I = new Pools.SimplePool(12);
        setHorizontalScrollBarEnabled(false);
        C1CUK c1cuk = new C1CUK(this, context);
        this.c = c1cuk;
        super.addView(c1cuk, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040540, R.attr.__res_0x7f04085e, R.attr.__res_0x7f040a9c, R.attr.tabIndicatorFullWidth, R.attr.__res_0x7f040d36});
        try {
            boolean z = typedArrayObtainStyledAttributes.getBoolean(3, true);
            if (c1cuk.p != z) {
                c1cuk.p = z;
                ViewCompat.postInvalidateOnAnimation(c1cuk);
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
            if (c1cuk.b != dimensionPixelSize) {
                c1cuk.b = dimensionPixelSize;
                ViewCompat.postInvalidateOnAnimation(c1cuk);
            }
            boolean z2 = typedArrayObtainStyledAttributes.getBoolean(2, false);
            c1cuk.n = z2;
            if (z2) {
                Paint paint = new Paint();
                c1cuk.o = paint;
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1cuk.getContext(), R.color.__res_0x7f0600f2));
                c1cuk.o.setStyle(Paint.Style.FILL);
            }
            this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (typedArrayObtainStyledAttributes.getBoolean(1, false)) {
                float f = this.k;
                if (f > 0.0f) {
                    this.k = C1111104Gc.LIZLLL(Float.valueOf(f));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040b0f, R.attr.tabBackground, R.attr.tabIndicatorColor, R.attr.tabIndicatorFullWidth, R.attr.tabIndicatorHeight, R.attr.tabMinWidth, R.attr.tabMode, R.attr.__res_0x7f040b69, R.attr.tabSelectedTextColor, R.attr.tabTextColor, R.attr.__res_0x7f040b96, R.attr.tabPadding, R.attr.__res_0x7f040b9d, R.attr.tabGravity, R.attr.tabMaxWidth, R.attr.tabPaddingEnd, R.attr.tabPaddingStart, R.attr.__res_0x7f040c63, R.attr.__res_0x7f040c64, R.attr.__res_0x7f040daf, R.attr.__res_0x7f040db0, R.attr.__res_0x7f040db1, R.attr.__res_0x7f040db2, R.attr.__res_0x7f040db3, R.attr.__res_0x7f040db6}, 0, R.style.Widget_Design_TabLayout);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(4, 0);
            if (c1cuk.a != dimensionPixelSize2) {
                c1cuk.a = dimensionPixelSize2;
                ViewCompat.postInvalidateOnAnimation(c1cuk);
            }
            int color = typedArrayObtainStyledAttributes2.getColor(2, 0);
            if (c1cuk.c.getColor() != color) {
                c1cuk.c.setColor(color);
                ViewCompat.postInvalidateOnAnimation(c1cuk);
            }
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(11, 0);
            this.e = dimensionPixelSize3;
            this.f = dimensionPixelSize3;
            this.g = dimensionPixelSize3;
            this.h = dimensionPixelSize3;
            this.e = typedArrayObtainStyledAttributes2.getDimensionPixelSize(16, dimensionPixelSize3);
            this.f = typedArrayObtainStyledAttributes2.getDimensionPixelSize(18, this.f);
            this.g = typedArrayObtainStyledAttributes2.getDimensionPixelSize(15, this.g);
            this.h = typedArrayObtainStyledAttributes2.getDimensionPixelSize(17, this.h);
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, R.style.TextAppearance_Design_Tab);
            this.i = resourceId;
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(resourceId, new int[]{android.R.attr.textSize, android.R.attr.typeface, android.R.attr.textStyle, android.R.attr.textColor, android.R.attr.textColorHint, android.R.attr.textColorLink, android.R.attr.shadowColor, android.R.attr.shadowDx, android.R.attr.shadowDy, android.R.attr.shadowRadius, android.R.attr.fontFamily, android.R.attr.textFontWeight, R.attr.__res_0x7f0404ad, R.attr.fontFamily, R.attr.textAllCaps, R.attr.__res_0x7f040b9a});
            try {
                if (this.k <= 0.0f) {
                    this.k = typedArrayObtainStyledAttributes3.getDimensionPixelSize(0, 0);
                }
                this.j = typedArrayObtainStyledAttributes3.getColorStateList(3);
                typedArrayObtainStyledAttributes3.recycle();
                if (typedArrayObtainStyledAttributes2.hasValue(9)) {
                    this.j = typedArrayObtainStyledAttributes2.getColorStateList(9);
                }
                if (typedArrayObtainStyledAttributes2.hasValue(8)) {
                    this.j = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{typedArrayObtainStyledAttributes2.getColor(8, 0), this.j.getDefaultColor()});
                }
                this.o = typedArrayObtainStyledAttributes2.getDimensionPixelSize(5, -1);
                this.p = typedArrayObtainStyledAttributes2.getDimensionPixelSize(14, -1);
                this.f7518m = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
                this.r = typedArrayObtainStyledAttributes2.getDimensionPixelSize(19, 0);
                this.f7519t = typedArrayObtainStyledAttributes2.getInt(6, 1);
                this.s = typedArrayObtainStyledAttributes2.getInt(13, 0);
                typedArrayObtainStyledAttributes2.recycle();
                Resources resources = getResources();
                this.l = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
                this.q = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
                DuxUnitExtensionKt.dp2px(1.5f);
                DuxUnitExtensionKt.dp2px(1.5f);
                this.f7517J = getResources().getConfiguration().orientation;
                LJI();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes3.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        LJ(view);
    }

    public final void LIZJ(Tab tab, int i, boolean z) {
        if (tab.LJI == this) {
            tab.LJ = i;
            this.a.add(i, tab);
            int size = this.a.size();
            while (true) {
                i++;
                if (i >= size) {
                    break;
                } else {
                    this.a.get(i).LJ = i;
                }
            }
            C1CUJ c1cuj = tab.LJII;
            C1CUK c1cuk = this.c;
            int position = tab.getPosition();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            LJIJI(layoutParams);
            c1cuk.addView(c1cuj, position, layoutParams);
            if (z) {
                tab.LIZ();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    public final void LJIILLIIL(int i, float f, boolean z, boolean z2) {
        int iRound = Math.round(i + f);
        if (iRound >= 0 && iRound < this.c.getChildCount()) {
            if (z2) {
                C1CUK c1cuk = this.c;
                ValueAnimator valueAnimator = c1cuk.h;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    c1cuk.h.cancel();
                }
                c1cuk.d = i;
                c1cuk.e = f;
                c1cuk.LIZIZ();
            }
            ValueAnimator valueAnimator2 = this.z;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.z.cancel();
            }
            scrollTo(LJII(i, f), 0);
            if (z) {
                setSelectedTabView(iRound);
            }
        }
    }

    @Override // android.view.View
    public final boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        return super.overScrollBy(i, i2, i3, i4, i5, i6, 80, i8, z);
    }
}
