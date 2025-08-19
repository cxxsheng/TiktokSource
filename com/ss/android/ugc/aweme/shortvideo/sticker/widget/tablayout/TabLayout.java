package com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout;

import X.C0XNL;
import X.C1059603yR;
import X.C1374850llw;
import X.C2201711AzW;
import X.C2235331CUe;
import X.C2235341CUf;
import X.C2235351CUg;
import X.C2235371CUi;
import X.C2235401CUl;
import X.InterfaceC1367340lZp;
import X.InterfaceC2235391CUk;
import X.InterfaceC744600T2p;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.core.util.Pools;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import t.TimonTransmit;

@ViewPager.DecorView
/* loaded from: classes43.dex */
public class TabLayout extends HorizontalScrollView {
    public static final Pools.Pool<C1374850llw> sTabPool = new Pools.SynchronizedPool(16);
    public InterfaceC2235391CUk indicatorDrawProxy;
    public boolean isAutoFillWhenScrollable;
    public boolean isDefaultAddTab;
    public boolean isEnableDynamicTabMode;
    public boolean isForceHideIndicatorView;
    public boolean isHideIndicatorView;
    public boolean isSupportCustomIndicator;
    public C2235371CUi mAdapterChangeListener;
    public int mContentInsetStart;
    public InterfaceC744600T2p mCurrentVpSelectedListener;
    public float mIndicatorCornerX;
    public float mIndicatorCornerY;
    public int mMode;
    public int mOriginalScreenOrientation;
    public C2235351CUg mPageChangeListener;
    public PagerAdapter mPagerAdapter;
    public DataSetObserver mPagerAdapterObserver;
    public final int mRequestedTabMaxWidth;
    public final int mRequestedTabMinWidth;
    public ValueAnimator mScrollAnimator;
    public final int mScrollableTabMinWidth;
    public InterfaceC744600T2p mSelectedListener;
    public final ArrayList<InterfaceC744600T2p> mSelectedListeners;
    public C1374850llw mSelectedTab;
    public boolean mSetupViewPagerImplicitly;
    public final int mTabBackgroundResId;
    public int mTabGravity;
    public int mTabMargin;
    public int mTabMaxWidth;
    public int mTabPaddingBottom;
    public int mTabPaddingEnd;
    public int mTabPaddingStart;
    public int mTabPaddingTop;
    public C2235341CUf mTabStrip;
    public int mTabTextAppearance;
    public ColorStateList mTabTextColors;
    public float mTabTextMultiLineSize;
    public float mTabTextSize;
    public final Pools.Pool<C2235331CUe> mTabViewPool;
    public final ArrayList<C1374850llw> mTabs;
    public ViewPager mViewPager;
    public int maxFixedTabSize;
    public InterfaceC1367340lZp onTabClickListener;

    public boolean com_ss_android_ugc_aweme_shortvideo_sticker_widget_tablayout_TabLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_shortvideo_sticker_widget_tablayout_TabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setIndicatorDrawProxy(InterfaceC2235391CUk interfaceC2235391CUk) {
    }

    public C1374850llw getCurSelectedTab() {
        return this.mSelectedTab;
    }

    public int getTabGravity() {
        return this.mTabGravity;
    }

    public int getTabMaxWidth() {
        return this.mTabMaxWidth;
    }

    public int getTabMode() {
        return this.mMode;
    }

    public ColorStateList getTabTextColors() {
        return this.mTabTextColors;
    }

    public void clearOnTabSelectedListeners() {
        this.mSelectedListeners.clear();
    }

    public int getTabCount() {
        return this.mTabs.size();
    }

    private LinearLayout.LayoutParams createLayoutParamsForTabs() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        updateTabViewLayoutParams(layoutParams);
        return layoutParams;
    }

    private float getScrollPosition() {
        return r2.c + this.mTabStrip.d;
    }

    private int getTabMinWidth() {
        int i = this.mRequestedTabMinWidth;
        if (i != -1) {
            return i;
        }
        if (this.mMode == 0) {
            return this.mScrollableTabMinWidth;
        }
        return 0;
    }

    public int getSelectedTabPosition() {
        C1374850llw c1374850llw = this.mSelectedTab;
        if (c1374850llw != null) {
            return c1374850llw.LIZLLL;
        }
        return -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mSetupViewPagerImplicitly) {
            setupWithViewPager(null);
            this.mSetupViewPagerImplicitly = false;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        if (getTabScrollRange() > 0) {
            return true;
        }
        return false;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.mTabStrip.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void updateAllTabs() {
        int size = this.mTabs.size();
        for (int i = 0; i < size; i++) {
            this.mTabs.get(i).LIZJ();
        }
    }

    public C1374850llw newTab() {
        C1374850llw c1374850llwAcquire = sTabPool.acquire();
        if (c1374850llwAcquire == null) {
            c1374850llwAcquire = new C1374850llw();
        }
        c1374850llwAcquire.LJI = this;
        c1374850llwAcquire.LJII = createTabView(c1374850llwAcquire);
        return c1374850llwAcquire;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mViewPager == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                setupWithViewPager((ViewPager) parent, true, true);
            }
        }
    }

    private void applyModeAndGravity() {
        int iMax;
        if (this.mMode == 0) {
            iMax = Math.max(0, this.mContentInsetStart - this.mTabPaddingStart);
        } else {
            iMax = 0;
        }
        ViewCompat.setPaddingRelative(this.mTabStrip, iMax, 0, 0, 0);
        int i = this.mMode;
        if (i != 0) {
            if (i == 1) {
                this.mTabStrip.setGravity(1);
            }
        } else {
            this.mTabStrip.setGravity(8388611);
        }
        updateTabViews(true);
    }

    private void ensureScrollAnimator() {
        if (this.mScrollAnimator == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.mScrollAnimator = valueAnimator;
            valueAnimator.setInterpolator(C2201711AzW.LIZ);
            this.mScrollAnimator.setDuration(300L);
            this.mScrollAnimator.addUpdateListener(new AUListenerS213S0100000_29(this, 97));
        }
    }

    private int getDefaultHeight() {
        int size = this.mTabs.size();
        for (int i = 0; i < size; i++) {
            C1374850llw c1374850llw = this.mTabs.get(i);
            if (c1374850llw != null && c1374850llw.LIZIZ != null && !TextUtils.isEmpty(c1374850llw.LIZJ)) {
                return 72;
            }
        }
        return 48;
    }

    public void removeAllTabs() {
        for (int childCount = this.mTabStrip.getChildCount() - 1; childCount >= 0; childCount--) {
            removeTabViewAt(childCount);
        }
        Iterator<C1374850llw> it = this.mTabs.iterator();
        while (it.hasNext()) {
            C1374850llw next = it.next();
            it.remove();
            next.LJI = null;
            next.LJII = null;
            next.LIZ = null;
            next.LIZIZ = null;
            next.LIZJ = null;
            next.LIZLLL = -1;
            next.LJ = null;
            sTabPool.release(next);
        }
        this.mSelectedTab = null;
    }

    public void unSelectTab() {
        if (this.mSelectedTab == null) {
            return;
        }
        C2235341CUf c2235341CUf = this.mTabStrip;
        ValueAnimator valueAnimator = c2235341CUf.j;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            c2235341CUf.j.cancel();
        }
        c2235341CUf.c = -1;
        c2235341CUf.d = 0.0f;
        c2235341CUf.LIZIZ();
        dispatchTabUnselected(this.mSelectedTab);
        this.mSelectedTab = null;
    }

    public void populateFromPagerAdapter() {
        int currentItem;
        if (!this.isDefaultAddTab) {
            return;
        }
        removeAllTabs();
        PagerAdapter pagerAdapter = this.mPagerAdapter;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            tryChangeTabMode(count);
            for (int i = 0; i < count; i++) {
                C1374850llw c1374850llwNewTab = newTab();
                c1374850llwNewTab.LIZJ = this.mPagerAdapter.getPageTitle(i);
                c1374850llwNewTab.LIZJ();
                addTab(c1374850llwNewTab, false);
            }
            ViewPager viewPager = this.mViewPager;
            if (viewPager != null && count > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                selectTab(getTabAt(currentItem));
            }
        }
    }

    public void setAutoFillWhenScrollable(boolean z) {
        this.isAutoFillWhenScrollable = z;
    }

    public void setDefaultAddTab(boolean z) {
        this.isDefaultAddTab = z;
    }

    public void setForceHideIndicatorView(boolean z) {
        this.isForceHideIndicatorView = z;
    }

    public void setHideIndicatorView(boolean z) {
        this.isHideIndicatorView = z;
    }

    public void setOnTabClickListener(InterfaceC1367340lZp interfaceC1367340lZp) {
        this.onTabClickListener = interfaceC1367340lZp;
    }

    public void setSelectedTabIndicatorCornerRadius(float f) {
        setSelectedTabIndicatorCornerRadius(f, f);
    }

    public void setSupportCustomIndicator(boolean z) {
        this.isSupportCustomIndicator = z;
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    public View getTabView(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mTabStrip, i);
    }

    public void removeOnTabSelectedListener(InterfaceC744600T2p interfaceC744600T2p) {
        this.mSelectedListeners.remove(interfaceC744600T2p);
    }

    public void selectTab(C1374850llw c1374850llw) {
        selectTab(c1374850llw, true, false);
    }

    public void setFixedIndicatorWidth(int i) {
        this.mTabStrip.e = i;
    }

    public void setTabMargin(int i) {
        setTabMarginByPixel(dpToPx(i));
    }

    public void setTabsFromPagerAdapter(PagerAdapter pagerAdapter) {
        setPagerAdapter(pagerAdapter, false);
    }

    public void setupWithViewPager(ViewPager viewPager) {
        setupWithViewPager(viewPager, true);
    }

    private void addTabView(C1374850llw c1374850llw) {
        this.mTabStrip.addView(c1374850llw.LJII, c1374850llw.LIZLLL, createLayoutParamsForTabs());
    }

    public void addOnTabSelectedListener(InterfaceC744600T2p interfaceC744600T2p) {
        if (!this.mSelectedListeners.contains(interfaceC744600T2p)) {
            this.mSelectedListeners.add(interfaceC744600T2p);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public void setOnTabSelectedListener(InterfaceC744600T2p interfaceC744600T2p) {
        InterfaceC744600T2p interfaceC744600T2p2 = this.mSelectedListener;
        if (interfaceC744600T2p2 != null) {
            removeOnTabSelectedListener(interfaceC744600T2p2);
        }
        this.mSelectedListener = interfaceC744600T2p;
        if (interfaceC744600T2p != null) {
            addOnTabSelectedListener(interfaceC744600T2p);
        }
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        ensureScrollAnimator();
        TimonTransmit.android_animation_Animator_addListener(this.mScrollAnimator, animatorListener);
    }

    public void setSelectedTabIndicatorHeight(int i) {
        C2235341CUf c2235341CUf = this.mTabStrip;
        if (c2235341CUf.a != i) {
            c2235341CUf.a = i;
            ViewCompat.postInvalidateOnAnimation(c2235341CUf);
        }
    }

    public void setTabGravity(int i) {
        if (this.mTabGravity != i) {
            this.mTabGravity = i;
            applyModeAndGravity();
        }
    }

    public void setTabMode(int i) {
        if (i != this.mMode) {
            this.mMode = i;
            applyModeAndGravity();
        }
    }

    public void setTabStripLeftMargin(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mTabStrip.getLayoutParams();
        layoutParams.leftMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mTabStrip, layoutParams);
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.mTabTextColors != colorStateList) {
            this.mTabTextColors = colorStateList;
            updateAllTabs();
        }
    }

    private void addTabFromItemView(C1059603yR c1059603yR) {
        C1374850llw c1374850llwNewTab = newTab();
        c1059603yR.getClass();
        if (!TextUtils.isEmpty(c1059603yR.getContentDescription())) {
            c1059603yR.getContentDescription();
            c1374850llwNewTab.LIZJ();
        }
        addTab(c1374850llwNewTab);
    }

    private void addViewInternal(View view) {
        if (view instanceof C1059603yR) {
            addTabFromItemView((C1059603yR) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    private void dispatchTabReselected(C1374850llw c1374850llw) {
        for (int size = this.mSelectedListeners.size() - 1; size >= 0; size--) {
            this.mSelectedListeners.get(size).LIZJ(c1374850llw);
        }
    }

    private void dispatchTabUnselected(C1374850llw c1374850llw) {
        for (int size = this.mSelectedListeners.size() - 1; size >= 0; size--) {
            this.mSelectedListeners.get(size).LIZIZ(c1374850llw);
        }
    }

    private void removeTabViewAt(int i) {
        C2235331CUe c2235331CUe = (C2235331CUe) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mTabStrip, i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.mTabStrip, i);
        if (c2235331CUe != null) {
            c2235331CUe.setTab(null);
            c2235331CUe.setSelected(false);
            this.mTabViewPool.release(c2235331CUe);
        }
        requestLayout();
    }

    private void setSelectedTabView(int i) {
        boolean z;
        int childCount = this.mTabStrip.getChildCount();
        if (i < childCount) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mTabStrip, i2);
                if (i2 == i) {
                    z = true;
                } else {
                    z = false;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setSelected(z);
            }
        }
    }

    private void tryChangeTabMode(int i) {
        if (this.isEnableDynamicTabMode) {
            if (i > this.maxFixedTabSize) {
                setTabMode(0);
            } else {
                setTabMode(1);
            }
        }
    }

    private void updateTabViewLayoutParams(LinearLayout.LayoutParams layoutParams) {
        if (this.mMode == 1 && this.mTabGravity == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        int i = this.mTabMargin;
        if (i != 0) {
            layoutParams.leftMargin = i;
            layoutParams.rightMargin = i;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        addViewInternal(view);
    }

    public int dpToPx(int i) {
        return Math.round(getResources().getDisplayMetrics().density * i);
    }

    public C1374850llw getTabAt(int i) {
        if (i >= 0 && i < getTabCount()) {
            return this.mTabs.get(i);
        }
        return null;
    }

    public void removeTab(C1374850llw c1374850llw) {
        if (c1374850llw.LJI == this) {
            removeTabAt(c1374850llw.LIZLLL);
            return;
        }
        throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
    }

    public void setSelectedTabIndicatorColor(int i) {
        C2235341CUf c2235341CUf = this.mTabStrip;
        if (c2235341CUf.b.getColor() != i) {
            c2235341CUf.b.setColor(i);
            ViewCompat.postInvalidateOnAnimation(c2235341CUf);
        }
    }

    private C2235331CUe createTabView(C1374850llw c1374850llw) {
        C2235331CUe c2235331CUe;
        Pools.Pool<C2235331CUe> pool = this.mTabViewPool;
        if (pool == null || (c2235331CUe = pool.acquire()) == null) {
            c2235331CUe = new C2235331CUe(this, getContext());
        }
        c2235331CUe.setTab(c1374850llw);
        c2235331CUe.setFocusable(true);
        c2235331CUe.setMinimumWidth(getTabMinWidth());
        return c2235331CUe;
    }

    public void addTab(C1374850llw c1374850llw) {
        addTab(c1374850llw, this.mTabs.isEmpty());
    }

    public void setTabMarginByPixel(int i) {
        this.mTabMargin = i;
        for (int i2 = 0; i2 < getTabCount(); i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mTabStrip, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            int i3 = this.mTabMargin;
            marginLayoutParams.leftMargin = i3;
            marginLayoutParams.rightMargin = i3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, marginLayoutParams);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.invalidate();
        }
    }

    public void updateTabViews(boolean z) {
        for (int i = 0; i < this.mTabStrip.getChildCount(); i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mTabStrip, i);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setMinimumWidth(getTabMinWidth());
            updateTabViewLayoutParams((LinearLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams());
            if (z) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.requestLayout();
            }
        }
    }

    private void animateToTab(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() != null && ViewCompat.isLaidOut(this)) {
            C2235341CUf c2235341CUf = this.mTabStrip;
            int childCount = c2235341CUf.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c2235341CUf, i2).getWidth() > 0) {
                }
            }
            int scrollX = getScrollX();
            int iCalculateScrollXForTab = calculateScrollXForTab(i, 0.0f);
            if (scrollX != iCalculateScrollXForTab) {
                ensureScrollAnimator();
                this.mScrollAnimator.setIntValues(scrollX, iCalculateScrollXForTab);
                this.mScrollAnimator.start();
            }
            this.mTabStrip.LIZ(i, 300);
            return;
        }
        setScrollPosition(i, 0.0f, true);
    }

    public void removeTabAt(int i) {
        int i2;
        C1374850llw c1374850llw = this.mSelectedTab;
        if (c1374850llw != null) {
            i2 = c1374850llw.LIZLLL;
        } else {
            i2 = 0;
        }
        removeTabViewAt(i);
        C1374850llw c1374850llwRemove = this.mTabs.remove(i);
        C1374850llw c1374850llw2 = null;
        if (c1374850llwRemove != null) {
            c1374850llwRemove.LJI = null;
            c1374850llwRemove.LJII = null;
            c1374850llwRemove.LIZ = null;
            c1374850llwRemove.LIZIZ = null;
            c1374850llwRemove.LIZJ = null;
            c1374850llwRemove.LIZLLL = -1;
            c1374850llwRemove.LJ = null;
            sTabPool.release(c1374850llwRemove);
        }
        int size = this.mTabs.size();
        for (int i3 = i; i3 < size; i3++) {
            this.mTabs.get(i3).LIZLLL = i3;
        }
        if (i2 == i) {
            if (!this.mTabs.isEmpty()) {
                c1374850llw2 = this.mTabs.get(Math.max(0, i - 1));
            }
            selectTab(c1374850llw2);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        addViewInternal(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInternal(view);
    }

    public void configDynamicTabMode(boolean z, int i) {
        this.isEnableDynamicTabMode = z;
        this.maxFixedTabSize = i;
    }

    public void setTabTextColors(int i, int i2) {
        setTabTextColors(createColorStateList(i, i2));
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void addTab(C1374850llw c1374850llw, int i) {
        addTab(c1374850llw, i, this.mTabs.isEmpty());
    }

    public void setupWithViewPager(ViewPager viewPager, boolean z) {
        setupWithViewPager(viewPager, z, false);
    }

    private void configureTab(C1374850llw c1374850llw, int i) {
        c1374850llw.LIZLLL = i;
        this.mTabs.add(i, c1374850llw);
        int size = this.mTabs.size();
        while (true) {
            i++;
            if (i < size) {
                this.mTabs.get(i).LIZLLL = i;
            } else {
                return;
            }
        }
    }

    public static ColorStateList createColorStateList(int i, int i2) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i2, i});
    }

    private void dispatchTabSelected(C1374850llw c1374850llw, boolean z) {
        for (int size = this.mSelectedListeners.size() - 1; size >= 0; size--) {
            this.mSelectedListeners.get(size).LIZ(c1374850llw, z);
        }
    }

    public void addTab(C1374850llw c1374850llw, boolean z) {
        addTab(c1374850llw, this.mTabs.size(), z);
    }

    public static boolean com_ss_android_ugc_aweme_shortvideo_sticker_widget_tablayout_TabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TabLayout tabLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(tabLayout.com_ss_android_ugc_aweme_shortvideo_sticker_widget_tablayout_TabLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, tabLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.w.tab14.TabLayout", "com_ss_android_ugc_aweme_shortvideo_sticker_widget_tablayout_TabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setPagerAdapter(PagerAdapter pagerAdapter, boolean z) {
        DataSetObserver dataSetObserver;
        PagerAdapter pagerAdapter2 = this.mPagerAdapter;
        if (pagerAdapter2 != null && (dataSetObserver = this.mPagerAdapterObserver) != null) {
            pagerAdapter2.unregisterDataSetObserver(dataSetObserver);
        }
        this.mPagerAdapter = pagerAdapter;
        if (z && pagerAdapter != null) {
            if (this.mPagerAdapterObserver == null) {
                this.mPagerAdapterObserver = new DataSetObserver() { // from class: X.1CUj
                    @Override // android.database.DataSetObserver
                    public final void onChanged() {
                        this.LIZ.populateFromPagerAdapter();
                    }

                    @Override // android.database.DataSetObserver
                    public final void onInvalidated() {
                        this.LIZ.populateFromPagerAdapter();
                    }
                };
            }
            pagerAdapter.registerDataSetObserver(this.mPagerAdapterObserver);
        }
        populateFromPagerAdapter();
    }

    public void setSelectedTabIndicatorCornerRadius(float f, float f2) {
        C2235341CUf c2235341CUf = this.mTabStrip;
        c2235341CUf.getClass();
        if (f >= 0.0f && f2 >= 0.0f) {
            if (c2235341CUf.h != f || c2235341CUf.i != f2) {
                c2235341CUf.h = f;
                c2235341CUf.i = f2;
                ViewCompat.postInvalidateOnAnimation(c2235341CUf);
            }
        }
    }

    public void smoothSelectTab(C1374850llw c1374850llw, boolean z) {
        int i;
        C1374850llw c1374850llw2 = this.mSelectedTab;
        if (c1374850llw2 == c1374850llw) {
            if (c1374850llw2 != null) {
                dispatchTabReselected(c1374850llw);
                smoothScrollTo(calculateScrollXForTab(c1374850llw.LIZLLL, 0.0f), 0);
                return;
            }
            return;
        }
        if (c1374850llw != null) {
            i = c1374850llw.LIZLLL;
        } else {
            i = -1;
        }
        if (z) {
            if ((c1374850llw2 == null || c1374850llw2.LIZLLL == -1) && i != -1) {
                setScrollPosition(i, 0.0f, true);
            } else {
                animateToTab(i);
            }
            if (i != -1) {
                setSelectedTabView(i);
            }
        }
        if (c1374850llw2 != null) {
            dispatchTabUnselected(c1374850llw2);
        }
        this.mSelectedTab = c1374850llw;
        if (c1374850llw == null) {
            return;
        }
        dispatchTabSelected(c1374850llw, false);
    }

    private int calculateScrollXForTab(int i, float f) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        int width;
        int width2 = 0;
        if (this.mMode != 0) {
            return 0;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mTabStrip, i);
        int i2 = i + 1;
        if (i2 < this.mTabStrip.getChildCount()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mTabStrip, i2);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
            width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getWidth();
        } else {
            width = 0;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            width2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth();
        }
        int left = (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLeft() + (width / 2)) - (getWidth() / 2);
        int i3 = (int) ((width + width2 + (this.mTabMargin * 4)) * 0.5f * f);
        if (ViewCompat.getLayoutDirection(this) == 0) {
            return left + i3;
        }
        return left - i3;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iDpToPx = dpToPx(getDefaultHeight()) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i2 = View.MeasureSpec.makeMeasureSpec(iDpToPx, 1073741824);
            }
        } else {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(iDpToPx, View.MeasureSpec.getSize(i2)), 1073741824);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int iDpToPx2 = this.mRequestedTabMaxWidth;
            if (iDpToPx2 <= 0) {
                iDpToPx2 = size - dpToPx(56);
            }
            this.mTabMaxWidth = iDpToPx2;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            int i3 = this.mMode;
            if (i3 != 0) {
                if (i3 != 1 || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() == getMeasuredWidth()) {
                    return;
                }
            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() >= getMeasuredWidth()) {
                return;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), HorizontalScrollView.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams().height));
        }
    }

    public void setScrollPosition(int i, float f, boolean z) {
        setScrollPosition(i, f, z, true);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInternal(view);
    }

    public void selectTab(C1374850llw c1374850llw, boolean z, boolean z2) {
        int i;
        C1374850llw c1374850llw2 = this.mSelectedTab;
        if (c1374850llw2 == c1374850llw) {
            if (c1374850llw2 != null) {
                dispatchTabReselected(c1374850llw);
                animateToTab(c1374850llw.LIZLLL);
                return;
            }
            return;
        }
        if (c1374850llw != null) {
            i = c1374850llw.LIZLLL;
        } else {
            i = -1;
        }
        if (z) {
            if ((c1374850llw2 == null || c1374850llw2.LIZLLL == -1) && i != -1) {
                setScrollPosition(i, 0.0f, true);
            } else {
                animateToTab(i);
            }
            if (i != -1) {
                setSelectedTabView(i);
            }
        }
        if (c1374850llw2 != null) {
            dispatchTabUnselected(c1374850llw2);
        }
        this.mSelectedTab = c1374850llw;
        if (c1374850llw != null) {
            dispatchTabSelected(c1374850llw, z2);
        }
    }

    private void setupWithViewPager(final ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 != null) {
            C2235351CUg c2235351CUg = this.mPageChangeListener;
            if (c2235351CUg != null) {
                viewPager2.removeOnPageChangeListener(c2235351CUg);
            }
            C2235371CUi c2235371CUi = this.mAdapterChangeListener;
            if (c2235371CUi != null) {
                this.mViewPager.removeOnAdapterChangeListener(c2235371CUi);
            }
        }
        InterfaceC744600T2p interfaceC744600T2p = this.mCurrentVpSelectedListener;
        if (interfaceC744600T2p != null) {
            removeOnTabSelectedListener(interfaceC744600T2p);
            this.mCurrentVpSelectedListener = null;
        }
        if (viewPager != null) {
            this.mViewPager = viewPager;
            if (this.mPageChangeListener == null) {
                this.mPageChangeListener = new C2235351CUg(this);
            }
            C2235351CUg c2235351CUg2 = this.mPageChangeListener;
            c2235351CUg2.c = 0;
            c2235351CUg2.b = 0;
            viewPager.addOnPageChangeListener(c2235351CUg2);
            InterfaceC744600T2p interfaceC744600T2p2 = new InterfaceC744600T2p(viewPager) { // from class: X.0lQK
                public final ViewPager LIZ;

                @Override // X.InterfaceC744600T2p
                public final void LIZIZ(C1374850llw c1374850llw) {
                }

                @Override // X.InterfaceC744600T2p
                public final void LIZJ(C1374850llw c1374850llw) {
                }

                {
                    this.LIZ = viewPager;
                }

                @Override // X.InterfaceC744600T2p
                public final void LIZ(C1374850llw c1374850llw, boolean z3) throws Resources.NotFoundException {
                    this.LIZ.setCurrentItem(c1374850llw.LIZLLL);
                }
            };
            this.mCurrentVpSelectedListener = interfaceC744600T2p2;
            addOnTabSelectedListener(interfaceC744600T2p2);
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                setPagerAdapter(adapter, z);
            }
            if (this.mAdapterChangeListener == null) {
                this.mAdapterChangeListener = new C2235371CUi(this);
            }
            C2235371CUi c2235371CUi2 = this.mAdapterChangeListener;
            c2235371CUi2.a = z;
            viewPager.addOnAdapterChangeListener(c2235371CUi2);
            setScrollPosition(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.mViewPager = null;
            setPagerAdapter(null, false);
        }
        this.mSetupViewPagerImplicitly = z2;
    }

    public void addTab(C1374850llw c1374850llw, int i, boolean z) {
        if (c1374850llw.LJI == this) {
            configureTab(c1374850llw, i);
            addTabView(c1374850llw);
            if (z) {
                c1374850llw.LIZIZ();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    public TabLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mTabs = new ArrayList<>();
        this.mTabMaxWidth = UserPublishActiveness.INVALID_VALUE;
        this.mSelectedListeners = new ArrayList<>();
        this.isDefaultAddTab = true;
        this.isSupportCustomIndicator = true;
        this.mTabViewPool = new Pools.SimplePool(12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C2235401CUl.LIZ);
        boolean z = !typedArrayObtainStyledAttributes.hasValue(0);
        typedArrayObtainStyledAttributes.recycle();
        if (!z) {
            setHorizontalScrollBarEnabled(false);
            C2235341CUf c2235341CUf = new C2235341CUf(this, context);
            this.mTabStrip = c2235341CUf;
            super.addView(c2235341CUf, 0, new FrameLayout.LayoutParams(-2, -1));
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040b0f, R.attr.tabBackground, R.attr.tabIndicatorColor, R.attr.tabIndicatorFullWidth, R.attr.tabIndicatorHeight, R.attr.tabMinWidth, R.attr.tabMode, R.attr.__res_0x7f040b69, R.attr.tabSelectedTextColor, R.attr.tabTextColor, R.attr.__res_0x7f040b96, R.attr.tabPadding, R.attr.__res_0x7f040b9d, R.attr.tabGravity, R.attr.tabMaxWidth, R.attr.tabPaddingEnd, R.attr.tabPaddingStart, R.attr.__res_0x7f040c63, R.attr.__res_0x7f040c64, R.attr.__res_0x7f040daf, R.attr.__res_0x7f040db0, R.attr.__res_0x7f040db1, R.attr.__res_0x7f040db2, R.attr.__res_0x7f040db3, R.attr.__res_0x7f040db6}, i, R.style.Widget_Design_TabLayout);
            C2235341CUf c2235341CUf2 = this.mTabStrip;
            int dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(4, 0);
            if (c2235341CUf2.a != dimensionPixelSize) {
                c2235341CUf2.a = dimensionPixelSize;
                ViewCompat.postInvalidateOnAnimation(c2235341CUf2);
            }
            C2235341CUf c2235341CUf3 = this.mTabStrip;
            int color = typedArrayObtainStyledAttributes2.getColor(2, 0);
            if (c2235341CUf3.b.getColor() != color) {
                c2235341CUf3.b.setColor(color);
                ViewCompat.postInvalidateOnAnimation(c2235341CUf3);
            }
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(11, 0);
            this.mTabPaddingBottom = dimensionPixelSize2;
            this.mTabPaddingEnd = dimensionPixelSize2;
            this.mTabPaddingTop = dimensionPixelSize2;
            this.mTabPaddingStart = dimensionPixelSize2;
            this.mTabPaddingStart = typedArrayObtainStyledAttributes2.getDimensionPixelSize(16, dimensionPixelSize2);
            this.mTabPaddingTop = typedArrayObtainStyledAttributes2.getDimensionPixelSize(18, this.mTabPaddingTop);
            this.mTabPaddingEnd = typedArrayObtainStyledAttributes2.getDimensionPixelSize(15, this.mTabPaddingEnd);
            this.mTabPaddingBottom = typedArrayObtainStyledAttributes2.getDimensionPixelSize(17, this.mTabPaddingBottom);
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, R.style.TextAppearance_Design_Tab);
            this.mTabTextAppearance = resourceId;
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(resourceId, new int[]{android.R.attr.textSize, android.R.attr.typeface, android.R.attr.textStyle, android.R.attr.textColor, android.R.attr.textColorHint, android.R.attr.textColorLink, android.R.attr.shadowColor, android.R.attr.shadowDx, android.R.attr.shadowDy, android.R.attr.shadowRadius, android.R.attr.fontFamily, android.R.attr.textFontWeight, R.attr.__res_0x7f0404ad, R.attr.fontFamily, R.attr.textAllCaps, R.attr.__res_0x7f040b9a});
            try {
                this.mTabTextSize = typedArrayObtainStyledAttributes3.getDimensionPixelSize(0, 0);
                this.mTabTextColors = typedArrayObtainStyledAttributes3.getColorStateList(3);
                typedArrayObtainStyledAttributes3.recycle();
                if (typedArrayObtainStyledAttributes2.hasValue(9)) {
                    this.mTabTextColors = typedArrayObtainStyledAttributes2.getColorStateList(9);
                }
                if (typedArrayObtainStyledAttributes2.hasValue(8)) {
                    this.mTabTextColors = createColorStateList(this.mTabTextColors.getDefaultColor(), typedArrayObtainStyledAttributes2.getColor(8, 0));
                }
                this.mRequestedTabMinWidth = typedArrayObtainStyledAttributes2.getDimensionPixelSize(5, -1);
                this.mRequestedTabMaxWidth = typedArrayObtainStyledAttributes2.getDimensionPixelSize(14, -1);
                this.mTabBackgroundResId = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
                this.mContentInsetStart = typedArrayObtainStyledAttributes2.getDimensionPixelSize(19, 0);
                this.mMode = typedArrayObtainStyledAttributes2.getInt(6, 1);
                this.mTabGravity = typedArrayObtainStyledAttributes2.getInt(13, 0);
                typedArrayObtainStyledAttributes2.recycle();
                Resources resources = getResources();
                this.mTabTextMultiLineSize = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
                this.mScrollableTabMinWidth = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
                this.mIndicatorCornerX = UIUtils.dip2Px(getContext(), 1.5f);
                this.mIndicatorCornerY = UIUtils.dip2Px(getContext(), 1.5f);
                this.mOriginalScreenOrientation = getResources().getConfiguration().orientation;
                applyModeAndGravity();
                return;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes3.recycle();
                throw th;
            }
        }
        throw new IllegalArgumentException("You need to use a Theme.AppCompat theme (or descendant) with the design library.");
    }

    public void setScrollPosition(int i, float f, boolean z, boolean z2) {
        int iRound = Math.round(i + f);
        if (iRound >= 0 && iRound < this.mTabStrip.getChildCount()) {
            if (z2) {
                C2235341CUf c2235341CUf = this.mTabStrip;
                ValueAnimator valueAnimator = c2235341CUf.j;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    c2235341CUf.j.cancel();
                }
                c2235341CUf.c = i;
                c2235341CUf.d = f;
                c2235341CUf.LIZIZ();
            }
            ValueAnimator valueAnimator2 = this.mScrollAnimator;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.mScrollAnimator.cancel();
            }
            scrollTo(calculateScrollXForTab(i, f), 0);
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
