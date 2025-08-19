package com.bytedance.ies.dmt.ui.widget.tablayout;

import X.C0XNL;
import X.C1059503yQ;
import X.C10SP;
import X.C10SX;
import X.C10SY;
import X.C10SZ;
import X.C2235411CUm;
import X.C2235421CUn;
import X.C2235431CUo;
import X.C2235451CUq;
import X.C2235461CUr;
import X.InterfaceC1168180gOb;
import X.InterfaceC1214170ham;
import X.InterfaceC1218670hi2;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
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
import com.bytedance.dux.tool.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dux.DuxComponentServiceImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@ViewPager.DecorView
/* loaded from: classes43.dex */
public class DmtTabLayout extends HorizontalScrollView {
    public static final FastOutSlowInInterpolator S = new FastOutSlowInInterpolator();
    public static final Pools.SynchronizedPool T = new Pools.SynchronizedPool(16);
    public C10SP A;
    public ValueAnimator B;
    public ViewPager C;
    public PagerAdapter D;
    public C2235461CUr E;
    public C2235431CUo F;
    public C2235451CUq G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f7588J;
    public C10SX K;
    public InterfaceC1214170ham L;
    public InterfaceC1168180gOb M;
    public final Pools.SimplePool N;

    /* renamed from: O, reason: collision with root package name */
    public Pools.SimplePool f7589O;
    public int P;
    public boolean Q;
    public boolean R;
    public boolean a;
    public final ArrayList<Tab> b;
    public Tab c;
    public final C2235421CUn d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public ColorStateList k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f7590m;
    public int n;
    public int o;
    public int p;
    public int q;
    public final int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f7591t;
    public int u;
    public int v;
    public boolean w;
    public OnTabSelectedListener x;
    public final ArrayList<OnTabSelectedListener> y;
    public final ArrayList<InterfaceC1218670hi2> z;

    public interface OnTabSelectedListener {
        void onTabReselected(Tab tab);

        void onTabSelected(Tab tab);

        void onTabUnselected(Tab tab);
    }

    /* loaded from: classes33.dex */
    public static final class Tab {
        public Object LIZ;
        public Drawable LIZIZ;
        public CharSequence LIZJ;
        public CharSequence LIZLLL;
        public int LJ = -1;
        public View LJFF;
        public DmtTabLayout LJI;
        public C2235411CUm LJII;

        public View getCustomView() {
            return this.LJFF;
        }

        public int getPosition() {
            return this.LJ;
        }

        public final void LIZLLL() {
            C2235411CUm c2235411CUm = this.LJII;
            if (c2235411CUm != null) {
                c2235411CUm.LIZ();
            }
        }

        public final boolean LIZ() {
            DmtTabLayout dmtTabLayout = this.LJI;
            if (dmtTabLayout != null) {
                if (dmtTabLayout.getSelectedTabPosition() == this.LJ) {
                    return true;
                }
                return false;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public final void LIZIZ() {
            DmtTabLayout dmtTabLayout = this.LJI;
            if (dmtTabLayout != null) {
                dmtTabLayout.LJIIZILJ(this, true);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public final void LIZJ(CharSequence charSequence) {
            this.LIZJ = charSequence;
            LIZLLL();
        }

        public Tab setCustomView(int i) {
            View viewLIZ;
            C10SX c10sx = this.LJII.h.K;
            if (c10sx == null || (viewLIZ = c10sx.LIZ(i)) == null) {
                Context context = this.LJII.getContext();
                C2235411CUm root = this.LJII;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(root, "root");
                C10SZ c10sz = C10SY.LIZIZ;
                if (c10sz != null) {
                    viewLIZ = c10sz.LIZ(context, i, root);
                } else {
                    viewLIZ = C10SY.LIZ.LIZ(context, i, root);
                }
            }
            this.LJFF = viewLIZ;
            LIZLLL();
            return this;
        }
    }

    public int getTabGravity() {
        return this.f7591t;
    }

    public int getTabMaxWidth() {
        return this.o;
    }

    public int getTabMode() {
        return this.u;
    }

    public ColorStateList getTabTextColors() {
        return this.k;
    }

    public final void LJIIIIZZ() {
        this.y.clear();
    }

    public int getTabCount() {
        return this.b.size();
    }

    public int getTabStripLeftPadding() {
        return this.d.getPaddingLeft();
    }

    public int getTabStripRightPadding() {
        return this.d.getPaddingRight();
    }

    private float getScrollPosition() {
        return r2.e + this.d.g;
    }

    private int getTabMinWidth() {
        int i = this.p;
        if (i != -1) {
            return i;
        }
        if (this.u == 0) {
            return this.r;
        }
        return 0;
    }

    public int getSelectedTabPosition() {
        Tab tab = this.c;
        if (tab != null) {
            return tab.getPosition();
        }
        return -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.H) {
            setupWithViewPager(null);
            this.H = false;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        if (getTabScrollRange() > 0) {
            return true;
        }
        return false;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.C == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                LJIL((ViewPager) parent, true);
            }
        }
    }

    private int getDefaultHeight() {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            Tab tab = this.b.get(i);
            if (tab != null && tab.LIZIZ != null && !TextUtils.isEmpty(tab.LIZJ)) {
                return 72;
            }
        }
        return 48;
    }

    public final void LJI() {
        int iMax;
        if (this.u == 0) {
            iMax = Math.max(0, this.s - this.f);
        } else {
            iMax = 0;
        }
        ViewCompat.setPaddingRelative(this.d, iMax, 0, 0, 0);
        int i = this.u;
        if (i != 0) {
            if (i == 1) {
                this.d.setGravity(1);
            }
        } else {
            this.d.setGravity(8388611);
        }
        LJJI(true);
    }

    public final void LJIIJJI() {
        if (this.B == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.B = valueAnimator;
            valueAnimator.setInterpolator(S);
            this.B.setDuration(200L);
            this.B.addUpdateListener(new AUListenerS205S0100000_20(this, 15));
        }
    }

    public final void LJIILL() {
        for (int childCount = this.d.getChildCount() - 1; childCount >= 0; childCount--) {
            LJIILLIIL(childCount);
        }
        Iterator<Tab> it = this.b.iterator();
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
            T.release(next);
        }
        this.c = null;
    }

    public final void LJIILJJIL() {
        int currentItem;
        LJIILL();
        PagerAdapter pagerAdapter = this.D;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            for (int i = 0; i < count; i++) {
                Tab tabLJIILIIL = LJIILIIL(this.v);
                tabLJIILIIL.LIZJ = this.D.getPageTitle(i);
                tabLJIILIIL.LIZLLL();
                LIZLLL(tabLJIILIIL, this.b.size(), false);
            }
            ViewPager viewPager = this.C;
            if (viewPager != null && count > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                LJIIZILJ(getTabAt(currentItem), true);
            }
        }
    }

    public void setAutoFillWhenScrollable(boolean z) {
        this.w = z;
    }

    public void setContentInsetStart(int i) {
        this.s = i;
    }

    public void setCustomViewInflate(C10SX c10sx) {
        this.K = c10sx;
    }

    public void setOnDispatchTouchEventListener(InterfaceC1168180gOb interfaceC1168180gOb) {
        this.M = interfaceC1168180gOb;
    }

    public void setOnTabClickListener(InterfaceC1214170ham interfaceC1214170ham) {
        this.L = interfaceC1214170ham;
    }

    public void setSkipUpdateTabMaxWidth(boolean z) {
        this.Q = z;
    }

    public void setSkipUpdateTabMaxWidthOnFold(boolean z) {
        this.R = z;
    }

    public void setSplitWidthEvenly(boolean z) {
        this.a = z;
    }

    public void setTabBackgroundResId(int i) {
        this.n = i;
    }

    public void setTabMaxWidth(int i) {
        this.q = i;
    }

    public void setTabMinWidth(int i) {
        this.p = i;
    }

    public void setTabPaddingBottom(int i) {
        this.i = i;
    }

    public void setTabPaddingEnd(int i) {
        this.h = i;
    }

    public void setTabPaddingStart(int i) {
        this.f = i;
    }

    public void setTabPaddingTop(int i) {
        this.g = i;
    }

    public void setTabTextAppearance(int i) {
        this.j = i;
    }

    public final View LJIIL(int i) {
        return this.d.getChildAt(i);
    }

    public void setSelectedTabHorizontalPadding(int i) {
        this.d.o = i;
    }

    public void setSelectedTabIndicatorBottomPadding(int i) {
        this.d.p = i;
    }

    public void setTabsFromPagerAdapter(PagerAdapter pagerAdapter) {
        LJIJ(pagerAdapter, false);
    }

    public void setupWithViewPager(ViewPager viewPager) {
        LJIL(viewPager, false);
    }

    public final void LJIIJ(int i) {
        this.I = true;
        this.f7589O = new Pools.SimplePool(i);
    }

    public void addOnTabSelectedListener(OnTabSelectedListener onTabSelectedListener) {
        if (!this.y.contains(onTabSelectedListener)) {
            this.y.add(onTabSelectedListener);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public void setCustomTabViewResId(int i) {
        this.v = i;
        if (this.f7589O != null) {
            while (this.f7589O.acquire() != null) {
            }
        }
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        LJIIJJI();
        TimonTransmit.android_animation_Animator_addListener(this.B, animatorListener);
    }

    public void setSelectedTabIndicatorHeight(int i) {
        C2235421CUn c2235421CUn = this.d;
        if (c2235421CUn.a != i) {
            c2235421CUn.a = i;
            ViewCompat.postInvalidateOnAnimation(c2235421CUn);
        }
    }

    public void setSelectedTabIndicatorRadius(int i) {
        C2235421CUn c2235421CUn = this.d;
        if (c2235421CUn.d != i) {
            c2235421CUn.d = i;
            ViewCompat.postInvalidateOnAnimation(c2235421CUn);
        }
    }

    public void setSelectedTabIndicatorWidth(int i) {
        C2235421CUn c2235421CUn = this.d;
        if (c2235421CUn.b != i) {
            c2235421CUn.b = i;
            ViewCompat.postInvalidateOnAnimation(c2235421CUn);
        }
    }

    public void setTabGravity(int i) {
        if (this.f7591t != i) {
            this.f7591t = i;
            LJI();
        }
    }

    public void setTabMode(int i) {
        if (i != this.u) {
            this.u = i;
            LJI();
        }
    }

    private void setSelectedTabView(int i) {
        boolean z;
        int childCount = this.d.getChildCount();
        if (i < childCount) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.d.getChildAt(i2);
                if (i2 == i) {
                    z = true;
                } else {
                    z = false;
                }
                childAt.setSelected(z);
            }
        }
    }

    public final int LJIIIZ(int i) {
        return Math.round(getResources().getDisplayMetrics().density * i);
    }

    public final void LJJ(LinearLayout.LayoutParams layoutParams) {
        if (this.u == 1 && this.f7591t == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        int i = this.e;
        if (i != 0) {
            layoutParams.leftMargin = i;
            layoutParams.rightMargin = i;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        LJ(view);
    }

    public Tab getTabAt(int i) {
        if (i >= 0 && i < getTabCount()) {
            return this.b.get(i);
        }
        return null;
    }

    public void setOnTabSelectedListener(OnTabSelectedListener onTabSelectedListener) {
        OnTabSelectedListener onTabSelectedListener2 = this.x;
        if (onTabSelectedListener2 != null) {
            this.y.remove(onTabSelectedListener2);
        }
        this.x = onTabSelectedListener;
        if (onTabSelectedListener != null) {
            addOnTabSelectedListener(onTabSelectedListener);
        }
    }

    public void setSelectedTabIndicatorColor(int i) {
        C2235421CUn c2235421CUn = this.d;
        if (c2235421CUn.c.getColor() != i) {
            c2235421CUn.c.setColor(i);
            ViewCompat.postInvalidateOnAnimation(c2235421CUn);
        }
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                this.b.get(i).LIZLLL();
            }
        }
    }

    public void setTabTextSize(float f) {
        if (this.l != f) {
            this.l = f;
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                this.b.get(i).LIZLLL();
            }
        }
    }

    public final void LJJI(boolean z) {
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            LJJ((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.tab14.DmtTabLayout", "com_bytedance_ies_dmt_ui_widget_tablayout_DmtTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setLeftView(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(view);
        linearLayout.addView(this.d, new FrameLayout.LayoutParams(-2, -1));
        super.addView(linearLayout, 0, new FrameLayout.LayoutParams(-2, -1));
    }

    public void setTabMargin(int i) {
        this.e = LJIIIZ(i);
        for (int i2 = 0; i2 < getTabCount(); i2++) {
            View childAt = this.d.getChildAt(i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            marginLayoutParams.leftMargin = LJIIIZ(i);
            marginLayoutParams.rightMargin = LJIIIZ(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, marginLayoutParams);
        }
    }

    public void setTabMode(String str) {
        str.getClass();
        if (!str.equals("scrollable")) {
            if (str.equals("fixed") && this.u != 1) {
                this.u = 1;
                LJI();
                return;
            }
            return;
        }
        if (this.u == 0) {
            return;
        }
        this.u = 0;
        LJI();
    }

    public final void LJ(View view) {
        if (view instanceof C1059503yQ) {
            Tab tabLJIILIIL = LJIILIIL(0);
            view.getClass();
            if (!TextUtils.isEmpty(view.getContentDescription())) {
                tabLJIILIIL.LIZLLL = view.getContentDescription();
                tabLJIILIIL.LIZLLL();
            }
            LIZLLL(tabLJIILIIL, this.b.size(), this.b.isEmpty());
            return;
        }
        if (!(view instanceof C2235421CUn) || indexOfChild(view) != -1) {
            return;
        }
        super.addView(view, 0, new FrameLayout.LayoutParams(-2, -1));
    }

    public final void LJFF(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() != null && ViewCompat.isLaidOut(this)) {
            C2235421CUn c2235421CUn = this.d;
            int childCount = c2235421CUn.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                if (c2235421CUn.getChildAt(i2).getWidth() > 0) {
                }
            }
            int scrollX = getScrollX();
            int iLJII = LJII(i, 0.0f);
            if (scrollX != iLJII) {
                LJIIJJI();
                this.B.setIntValues(scrollX, iLJII);
                this.B.start();
            }
            this.d.LIZ(i, CameraPositionSearchWaitTime.DEFAULT);
            return;
        }
        LJIJI(i, 0.0f, true, true);
    }

    public final void LJIILLIIL(int i) {
        Pools.SimplePool simplePool;
        C2235411CUm c2235411CUm = (C2235411CUm) this.d.getChildAt(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.d, i);
        if (c2235411CUm != null) {
            if (this.f7588J) {
                if (c2235411CUm.a != null) {
                    c2235411CUm.a = null;
                }
                c2235411CUm.setSelected(false);
                View view = c2235411CUm.d;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c2235411CUm, view);
                    DmtTabLayout dmtTabLayout = c2235411CUm.h;
                    if (dmtTabLayout.I && (simplePool = dmtTabLayout.f7589O) != null) {
                        simplePool.release(c2235411CUm.d);
                    }
                    c2235411CUm.d = null;
                }
                c2235411CUm.e = null;
                c2235411CUm.f = null;
            } else {
                c2235411CUm.setTab(null);
                c2235411CUm.setSelected(false);
            }
            this.N.release(c2235411CUm);
        }
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.Tab LJIILIIL(int r6) {
        /*
            r5 = this;
            androidx.core.util.Pools$SynchronizedPool r0 = com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.T
            java.lang.Object r4 = r0.acquire()
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab r4 = (com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.Tab) r4
            if (r4 != 0) goto Lf
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab r4 = new com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab
            r4.<init>()
        Lf:
            r4.LJI = r5
            androidx.core.util.Pools$SimplePool r0 = r5.N
            if (r0 == 0) goto L1d
            java.lang.Object r1 = r0.acquire()
            X.1CUm r1 = (X.C2235411CUm) r1
            if (r1 != 0) goto L26
        L1d:
            X.1CUm r1 = new X.1CUm
            android.content.Context r0 = r5.getContext()
            r1.<init>(r5, r0)
        L26:
            r0 = 1
            r1.setFocusable(r0)
            int r0 = r5.getTabMinWidth()
            r1.setMinimumWidth(r0)
            r4.LJII = r1
            if (r6 <= 0) goto L81
            boolean r0 = r5.I
            r3 = 2131404852(0x7f0aa834, float:1.8430682E38)
            if (r0 == 0) goto L66
            androidx.core.util.Pools$SimplePool r0 = r5.f7589O
            if (r0 == 0) goto L66
            java.lang.Object r2 = r0.acquire()
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto L66
            java.lang.Object r1 = r2.getTag(r3)
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L66
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            if (r0 != r6) goto L66
            X.1CUm r1 = r4.LJII
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab r0 = r1.a
            if (r4 == r0) goto L60
            r1.a = r4
        L60:
            r4.LJFF = r2
            r4.LIZLLL()
        L65:
            return r4
        L66:
            X.1CUm r1 = r4.LJII
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab r0 = r1.a
            if (r4 == r0) goto L6e
            r1.a = r4
        L6e:
            r4.setCustomView(r6)
            boolean r0 = r5.I
            if (r0 == 0) goto L65
            android.view.View r1 = r4.getCustomView()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1.setTag(r3, r0)
            return r4
        L81:
            r1.setTab(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.LJIILIIL(int):com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i) {
        LJ(view);
    }

    public DmtTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void LJIJJ(int i, int i2) {
        this.d.setPadding(i, 0, i2, 0);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        LJ(view);
    }

    public final void LJIJJLI(int i, int i2) {
        setTabTextColors(new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i2, i}));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1CUr] */
    public final void LJIJ(PagerAdapter pagerAdapter, boolean z) {
        C2235461CUr c2235461CUr;
        PagerAdapter pagerAdapter2 = this.D;
        if (pagerAdapter2 != null && (c2235461CUr = this.E) != null) {
            pagerAdapter2.unregisterDataSetObserver(c2235461CUr);
        }
        this.D = pagerAdapter;
        if (z && pagerAdapter != null) {
            if (this.E == null) {
                this.E = new DataSetObserver() { // from class: X.1CUr
                    @Override // android.database.DataSetObserver
                    public final void onChanged() {
                        this.LIZ.LJIILJJIL();
                    }

                    @Override // android.database.DataSetObserver
                    public final void onInvalidated() {
                        this.LIZ.LJIILJJIL();
                    }
                };
            }
            pagerAdapter.registerDataSetObserver(this.E);
        }
        LJIILJJIL();
    }

    public final int LJII(int i, float f) {
        View childAt;
        int width;
        int width2;
        int left = 0;
        if (this.u != 0) {
            return 0;
        }
        View childAt2 = this.d.getChildAt(i);
        int i2 = i + 1;
        if (i2 < this.d.getChildCount()) {
            childAt = this.d.getChildAt(i2);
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
        int left2 = ((left + this.d.getLeft()) + (width / 2)) - (getWidth() / 2);
        int i3 = (int) ((width + width2 + (this.e * 4)) * 0.5f * f);
        if (ViewCompat.getLayoutDirection(this) == 0) {
            return left2 + i3;
        }
        return left2 - i3;
    }

    public final void LJIIZILJ(Tab tab, boolean z) {
        int position;
        Tab tab2 = this.c;
        if (tab2 == tab) {
            if (tab2 != null) {
                for (int size = this.y.size() - 1; size >= 0; size--) {
                    this.y.get(size).onTabReselected(tab);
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
                LJIJI(position, 0.0f, true, true);
            } else {
                LJFF(position);
            }
            if (position != -1) {
                setSelectedTabView(position);
            }
        }
        if (tab2 != null) {
            for (int size2 = this.y.size() - 1; size2 >= 0; size2--) {
                this.y.get(size2).onTabUnselected(tab2);
            }
        }
        this.c = tab;
        if (tab != null) {
            for (int size3 = this.y.size() - 1; size3 >= 0; size3--) {
                this.y.get(size3).onTabSelected(tab);
            }
        }
    }

    public final void LJIL(ViewPager viewPager, boolean z) {
        ViewPager viewPager2 = this.C;
        if (viewPager2 != null) {
            C2235431CUo c2235431CUo = this.F;
            if (c2235431CUo != null) {
                viewPager2.removeOnPageChangeListener(c2235431CUo);
            }
            C2235451CUq c2235451CUq = this.G;
            if (c2235451CUq != null) {
                this.C.removeOnAdapterChangeListener(c2235451CUq);
            }
        }
        C10SP c10sp = this.A;
        if (c10sp != null) {
            this.y.remove(c10sp);
            this.A = null;
        }
        if (viewPager != null) {
            this.C = viewPager;
            if (this.F == null) {
                this.F = new C2235431CUo(this);
            }
            C2235431CUo c2235431CUo2 = this.F;
            c2235431CUo2.b = 0;
            c2235431CUo2.c = 0;
            viewPager.addOnPageChangeListener(c2235431CUo2);
            C10SP c10sp2 = new C10SP(viewPager);
            this.A = c10sp2;
            addOnTabSelectedListener(c10sp2);
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                LJIJ(adapter, true);
            }
            if (this.G == null) {
                this.G = new C2235451CUq(this);
            }
            C2235451CUq c2235451CUq2 = this.G;
            c2235451CUq2.a = true;
            viewPager.addOnAdapterChangeListener(c2235451CUq2);
            LJIJI(viewPager.getCurrentItem(), 0.0f, true, true);
        } else {
            this.C = null;
            LJIJ(null, false);
        }
        this.H = z;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int childCount;
        int iLJIIIZ = LJIIIZ(getDefaultHeight()) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i2 = View.MeasureSpec.makeMeasureSpec(iLJIIIZ, 1073741824);
            }
        } else {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(iLJIIIZ, View.MeasureSpec.getSize(i2)), 1073741824);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int iLJIIIZ2 = this.q;
            if (iLJIIIZ2 <= 0) {
                iLJIIIZ2 = size - LJIIIZ(56);
            }
            this.o = iLJIIIZ2;
            if ((DuxComponentServiceImpl.LIZ().isPad() || this.R) && !this.Q) {
                Context context = getContext();
                if (context != null) {
                    try {
                        WindowManager windowManager = (WindowManager) context.getSystemService("window");
                        if (windowManager != null) {
                            Display defaultDisplay = windowManager.getDefaultDisplay();
                            Point point = new Point();
                            if (defaultDisplay != null) {
                                defaultDisplay.getRealSize(point);
                                ScreenUtils.LIZIZ = point.y;
                                ScreenUtils.LIZ = point.x;
                            }
                        } else {
                            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                            ScreenUtils.LIZIZ = displayMetrics.heightPixels;
                            ScreenUtils.LIZ = displayMetrics.widthPixels;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.ut.scr55", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                if (this.d.getChildCount() > 0) {
                    childCount = this.d.getChildCount();
                } else {
                    childCount = 1;
                }
                this.o = (int) Math.ceil(ScreenUtils.getScreenWidth(getContext()) / (childCount * 1.0d));
            }
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i3 = this.u;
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

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        LJ(view);
    }

    public final void LIZLLL(Tab tab, int i, boolean z) {
        if (tab.LJI == this) {
            tab.LJ = i;
            this.b.add(i, tab);
            int size = this.b.size();
            while (true) {
                i++;
                if (i >= size) {
                    break;
                } else {
                    this.b.get(i).LJ = i;
                }
            }
            C2235411CUm c2235411CUm = tab.LJII;
            C2235421CUn c2235421CUn = this.d;
            int position = tab.getPosition();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            LJJ(layoutParams);
            c2235421CUn.addView(c2235411CUm, position, layoutParams);
            if (z) {
                tab.LIZIZ();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    public DmtTabLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.b = new ArrayList<>();
        this.o = UserPublishActiveness.INVALID_VALUE;
        this.y = new ArrayList<>();
        this.z = new ArrayList<>();
        this.I = false;
        this.f7588J = false;
        this.N = new Pools.SimplePool(12);
        this.Q = false;
        this.R = false;
        setHorizontalScrollBarEnabled(false);
        C2235421CUn c2235421CUn = new C2235421CUn(this, context);
        this.d = c2235421CUn;
        super.addView(c2235421CUn, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040b0f, R.attr.tabBackground, R.attr.tabIndicatorColor, R.attr.tabIndicatorFullWidth, R.attr.tabIndicatorHeight, R.attr.tabMinWidth, R.attr.tabMode, R.attr.__res_0x7f040b69, R.attr.tabSelectedTextColor, R.attr.tabTextColor, R.attr.__res_0x7f040b96, R.attr.tabPadding, R.attr.__res_0x7f040b9d, R.attr.tabGravity, R.attr.tabMaxWidth, R.attr.tabPaddingEnd, R.attr.tabPaddingStart, R.attr.__res_0x7f040c63, R.attr.__res_0x7f040c64, R.attr.__res_0x7f040daf, R.attr.__res_0x7f040db0, R.attr.__res_0x7f040db1, R.attr.__res_0x7f040db2, R.attr.__res_0x7f040db3, R.attr.__res_0x7f040db6}, i, R.style.Widget_Design_TabLayout);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        if (c2235421CUn.a != dimensionPixelSize) {
            c2235421CUn.a = dimensionPixelSize;
            ViewCompat.postInvalidateOnAnimation(c2235421CUn);
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        this.f = dimensionPixelSize2;
        this.g = dimensionPixelSize2;
        this.h = dimensionPixelSize2;
        this.i = dimensionPixelSize2;
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, dimensionPixelSize2);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(18, this.g);
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, this.h);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, this.i);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, R.style.TextAppearance_Design_Tab);
        this.j = resourceId;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, new int[]{android.R.attr.textSize, android.R.attr.typeface, android.R.attr.textStyle, android.R.attr.textColor, android.R.attr.textColorHint, android.R.attr.textColorLink, android.R.attr.shadowColor, android.R.attr.shadowDx, android.R.attr.shadowDy, android.R.attr.shadowRadius, android.R.attr.fontFamily, android.R.attr.textFontWeight, R.attr.__res_0x7f0404ad, R.attr.fontFamily, R.attr.textAllCaps, R.attr.__res_0x7f040b9a});
        try {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            if (c2235421CUn.c.getColor() != color) {
                c2235421CUn.c.setColor(color);
                ViewCompat.postInvalidateOnAnimation(c2235421CUn);
            }
            this.l = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0);
            this.k = typedArrayObtainStyledAttributes2.getColorStateList(3);
            typedArrayObtainStyledAttributes2.recycle();
            if (typedArrayObtainStyledAttributes.hasValue(9)) {
                this.k = typedArrayObtainStyledAttributes.getColorStateList(9);
            }
            if (typedArrayObtainStyledAttributes.hasValue(8)) {
                this.k = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{typedArrayObtainStyledAttributes.getColor(8, 0), this.k.getDefaultColor()});
            }
            this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, -1);
            this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, -1);
            this.n = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            this.s = typedArrayObtainStyledAttributes.getDimensionPixelSize(19, 0);
            this.u = typedArrayObtainStyledAttributes.getInt(6, 1);
            this.f7591t = typedArrayObtainStyledAttributes.getInt(13, 0);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040d36}, i, R.style.Widget_Design_TabLayout);
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes3.getDimensionPixelSize(0, 0);
            if (c2235421CUn.b != dimensionPixelSize3) {
                c2235421CUn.b = dimensionPixelSize3;
                ViewCompat.postInvalidateOnAnimation(c2235421CUn);
            }
            typedArrayObtainStyledAttributes3.recycle();
            Resources resources = getResources();
            this.f7590m = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.r = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            DuxUnitExtensionKt.LIZ(getContext(), 1.5f);
            DuxUnitExtensionKt.LIZ(getContext(), 1.5f);
            this.P = getResources().getConfiguration().orientation;
            LJI();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public final void LJIJI(int i, float f, boolean z, boolean z2) {
        int iRound = Math.round(i + f);
        if (iRound >= 0 && iRound < this.d.getChildCount()) {
            if (z2) {
                C2235421CUn c2235421CUn = this.d;
                ValueAnimator valueAnimator = c2235421CUn.j;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    c2235421CUn.j.cancel();
                }
                c2235421CUn.f = c2235421CUn.e;
                c2235421CUn.e = i;
                c2235421CUn.g = f;
                c2235421CUn.LIZIZ();
            }
            ValueAnimator valueAnimator2 = this.B;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.B.cancel();
            }
            scrollTo(LJII(i, f), 0);
            if (z) {
                setSelectedTabView(iRound);
            }
        }
    }

    @Override // android.view.View
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        return super.overScrollBy(i, i2, i3, i4, i5, i6, 80, i8, z);
    }
}
