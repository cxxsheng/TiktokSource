package com.bytedance.ies.uikit.menu;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.menu.SlidingMenu;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes46.dex */
public class CustomViewAbove extends ViewGroup {
    public static final Interpolator sInterpolator = new Interpolator() { // from class: com.bytedance.ies.uikit.menu.CustomViewAbove.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public int mActivePointerId;
    public SlidingMenu.OnClosedListener mClosedListener;
    public View mContent;
    public int mCurItem;
    public boolean mEnabled;
    public List<View> mIgnoredViews;
    public OnPageChangeListener mInternalPageChangeListener;
    public OnPageChangeListener mOnPageChangeListener;
    public SlidingMenu.OnOpenedListener mOpenedListener;
    public float mScrollX;
    public Scroller mScroller;
    public boolean mScrolling;
    public boolean mScrollingCacheEnabled;
    public int mTouchMode;
    public CustomViewBehind mViewBehind;

    public interface OnPageChangeListener {
        void onPageScrolled(int i, float f, int i2);

        void onPageSelected(int i);
    }

    public static class SimpleOnPageChangeListener implements OnPageChangeListener {
        public void onPageScrollStateChanged(int i) {
        }

        @Override // com.bytedance.ies.uikit.menu.CustomViewAbove.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // com.bytedance.ies.uikit.menu.CustomViewAbove.OnPageChangeListener
        public void onPageSelected(int i) {
        }
    }

    public boolean com_bytedance_ies_uikit_menu_CustomViewAbove__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_menu_CustomViewAbove_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public View getContent() {
        return this.mContent;
    }

    public int getCurrentItem() {
        return this.mCurItem;
    }

    public int getTouchMode() {
        return this.mTouchMode;
    }

    public boolean isSlidingEnabled() {
        return this.mEnabled;
    }

    public void clearIgnoredViews() {
        this.mIgnoredViews.clear();
    }

    public int getDestScrollX() {
        return getDestScrollX(this.mCurItem);
    }

    public int getBehindWidth() {
        CustomViewBehind customViewBehind = this.mViewBehind;
        if (customViewBehind == null) {
            return 0;
        }
        return customViewBehind.getBehindWidth();
    }

    public int getContentLeft() {
        return this.mContent.getLeft() + this.mContent.getPaddingLeft();
    }

    public int getLeftBound() {
        return this.mViewBehind.getAbsLeftBound(this.mContent);
    }

    public int getRightBound() {
        return this.mViewBehind.getAbsRightBound(this.mContent);
    }

    public boolean isMenuOpen() {
        int i = this.mCurItem;
        if (i != 0 && i != 2) {
            return false;
        }
        return true;
    }

    public boolean pageLeft() {
        int i = this.mCurItem;
        if (i > 0) {
            setCurrentItem(i - 1, true);
            return true;
        }
        return false;
    }

    public boolean pageRight() {
        int i = this.mCurItem;
        if (i < 1) {
            setCurrentItem(i + 1, true);
            return true;
        }
        return false;
    }

    public float getPercentOpen() {
        return Math.abs(this.mScrollX - this.mContent.getLeft()) / getBehindWidth();
    }

    public void completeScroll() {
        if (this.mScrolling) {
            setScrollingCacheEnabled(false);
            this.mScroller.abortAnimation();
            int scrollX = getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                scrollTo(currX, currY);
            }
            if (isMenuOpen()) {
                SlidingMenu.OnOpenedListener onOpenedListener = this.mOpenedListener;
                if (onOpenedListener != null) {
                    onOpenedListener.onOpened();
                }
            } else {
                SlidingMenu.OnClosedListener onClosedListener = this.mClosedListener;
                if (onClosedListener != null) {
                    onClosedListener.onClosed();
                }
            }
        }
        this.mScrolling = false;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.mScroller.isFinished() && this.mScroller.computeScrollOffset()) {
            int scrollX = getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                scrollTo(currX, currY);
                pageScrolled(currX);
            }
            invalidate();
            return;
        }
        completeScroll();
    }

    public void initCustomViewAbove() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        this.mScroller = new Scroller(getContext(), sInterpolator);
        setInternalPageChangeListener(new SimpleOnPageChangeListener() { // from class: com.bytedance.ies.uikit.menu.CustomViewAbove.2
            @Override // com.bytedance.ies.uikit.menu.CustomViewAbove.SimpleOnPageChangeListener, com.bytedance.ies.uikit.menu.CustomViewAbove.OnPageChangeListener
            public void onPageSelected(int i) {
                CustomViewBehind customViewBehind = CustomViewAbove.this.mViewBehind;
                if (customViewBehind != null) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                return;
                            }
                        } else {
                            customViewBehind.setChildrenEnabled(false);
                            return;
                        }
                    }
                    customViewBehind.setChildrenEnabled(true);
                }
            }
        });
    }

    public void setCustomViewBehind(CustomViewBehind customViewBehind) {
        this.mViewBehind = customViewBehind;
    }

    public void setOnClosedListener(SlidingMenu.OnClosedListener onClosedListener) {
        this.mClosedListener = onClosedListener;
    }

    public void setOnOpenedListener(SlidingMenu.OnOpenedListener onOpenedListener) {
        this.mOpenedListener = onOpenedListener;
    }

    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.mOnPageChangeListener = onPageChangeListener;
    }

    public void setSlidingEnabled(boolean z) {
        this.mEnabled = z;
    }

    public void setTouchMode(int i) {
        this.mTouchMode = i;
    }

    public CustomViewAbove(Context context) {
        this(context, null);
    }

    public void removeIgnoredView(View view) {
        this.mIgnoredViews.remove(view);
    }

    public OnPageChangeListener setInternalPageChangeListener(OnPageChangeListener onPageChangeListener) {
        OnPageChangeListener onPageChangeListener2 = this.mInternalPageChangeListener;
        this.mInternalPageChangeListener = onPageChangeListener;
        return onPageChangeListener2;
    }

    public void setScrollingCacheEnabled(boolean z) {
        if (this.mScrollingCacheEnabled != z) {
            this.mScrollingCacheEnabled = z;
        }
    }

    public void addIgnoredView(View view) {
        if (!this.mIgnoredViews.contains(view)) {
            this.mIgnoredViews.add(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyEvent(keyEvent) && !executeKeyEvent(keyEvent)) {
            return false;
        }
        return true;
    }

    public void pageScrolled(int i) {
        int width = getWidth();
        int i2 = i / width;
        int i3 = i % width;
        onPageScrolled(i2, i3 / width, i3);
    }

    public void setContent(View view) {
        View view2 = this.mContent;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view2);
        }
        this.mContent = view;
        addView(view);
    }

    public void setCurrentItem(int i) {
        setCurrentItemInternal(i, true, false);
    }

    public float distanceInfluenceForSnapDuration(float f) {
        return (float) Math.sin((float) ((f - 0.5f) * 0.4712389167638204d));
    }

    public int getChildWidth(int i) {
        if (i != 0) {
            if (i != 1) {
                return 0;
            }
            return this.mContent.getWidth();
        }
        return getBehindWidth();
    }

    public int getDestScrollX(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return 0;
                }
            } else {
                return this.mContent.getLeft();
            }
        }
        return this.mViewBehind.getMenuLeft(this.mContent, i);
    }

    public boolean menuTouchInQuickReturn(MotionEvent motionEvent) {
        return this.mViewBehind.menuTouchInQuickReturn(this.mContent, this.mCurItem, motionEvent.getX() + this.mScrollX);
    }

    public void setAboveOffset(int i) {
        View view = this.mContent;
        view.setPadding(i, view.getPaddingTop(), this.mContent.getPaddingRight(), this.mContent.getPaddingBottom());
    }

    public boolean thisSlideAllowed(float f) {
        if (isMenuOpen()) {
            return this.mViewBehind.menuOpenSlideAllowed(f);
        }
        return this.mViewBehind.menuClosedSlideAllowed(f);
    }

    private boolean isInIgnoredView(MotionEvent motionEvent) {
        Rect rect = new Rect();
        Iterator<View> it = this.mIgnoredViews.iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(it.next(), rect);
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.mViewBehind.drawShadow(this.mContent, canvas);
        this.mViewBehind.drawFade(this.mContent, canvas, getPercentOpen());
        this.mViewBehind.drawSelector(this.mContent, canvas, getPercentOpen());
    }

    public boolean executeKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return arrowScroll(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return arrowScroll(1);
                        }
                        return false;
                    }
                    return false;
                }
                return arrowScroll(66);
            }
            return arrowScroll(17);
        }
        return false;
    }

    public boolean thisTouchAllowed(MotionEvent motionEvent) {
        int x = (int) (motionEvent.getX() + this.mScrollX);
        if (isMenuOpen()) {
            return this.mViewBehind.menuOpenTouchAllowed(this.mContent, this.mCurItem, x);
        }
        int i = this.mTouchMode;
        if (i != 0) {
            if (i != 1) {
                return false;
            }
            return !isInIgnoredView(motionEvent);
        }
        return this.mViewBehind.marginTouchAllowed(this.mContent, x);
    }

    public boolean arrowScroll(int i) {
        boolean zPageLeft;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            if (i == 17) {
                zPageLeft = viewFindNextFocus.requestFocus();
            } else if (i == 66) {
                if (viewFindFocus != null && viewFindNextFocus.getLeft() <= viewFindFocus.getLeft()) {
                    zPageLeft = pageRight();
                } else {
                    zPageLeft = viewFindNextFocus.requestFocus();
                }
            } else {
                return false;
            }
        } else if (i != 17 && i != 1) {
            if (i == 66 || i == 2) {
                zPageLeft = pageRight();
            } else {
                return false;
            }
        } else {
            zPageLeft = pageLeft();
        }
        if (zPageLeft) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return zPageLeft;
    }

    public void setCurrentItem(int i, boolean z) {
        setCurrentItemInternal(i, z, false);
    }

    public void smoothScrollTo(int i, int i2) {
        smoothScrollTo(i, i2, 0);
    }

    public CustomViewAbove(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mActivePointerId = -1;
        this.mEnabled = true;
        this.mIgnoredViews = new ArrayList();
        this.mTouchMode = 0;
        this.mScrollX = 0.0f;
        initCustomViewAbove();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int defaultSize = ViewGroup.getDefaultSize(0, i);
        int defaultSize2 = ViewGroup.getDefaultSize(0, i2);
        setMeasuredDimension(defaultSize, defaultSize2);
        this.mContent.measure(ViewGroup.getChildMeasureSpec(i, 0, defaultSize), ViewGroup.getChildMeasureSpec(i2, 0, defaultSize2));
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
        this.mScrollX = i;
        if (this.mEnabled) {
            this.mViewBehind.scrollBehindTo(this.mContent, i, i2);
        }
        ((SlidingMenu) getParent()).manageLayers(getPercentOpen());
    }

    public static boolean com_bytedance_ies_uikit_menu_CustomViewAbove_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CustomViewAbove customViewAbove, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(customViewAbove.com_bytedance_ies_uikit_menu_CustomViewAbove__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, customViewAbove);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.men.CustomViewAbove", "com_bytedance_ies_uikit_menu_CustomViewAbove_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setCurrentItemInternal(int i, boolean z, boolean z2) {
        setCurrentItemInternal(i, z, z2, 0);
    }

    public void onPageScrolled(int i, float f, int i2) {
        OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i, f, i2);
        }
        OnPageChangeListener onPageChangeListener2 = this.mInternalPageChangeListener;
        if (onPageChangeListener2 != null) {
            onPageChangeListener2.onPageScrolled(i, f, i2);
        }
    }

    public void smoothScrollTo(int i, int i2, int i3) {
        int iRound;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        int i4 = i - scrollX;
        int i5 = i2 - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        if (i4 == 0 && i5 == 0) {
            completeScroll();
            if (isMenuOpen()) {
                SlidingMenu.OnOpenedListener onOpenedListener = this.mOpenedListener;
                if (onOpenedListener != null) {
                    onOpenedListener.onOpened();
                    return;
                }
                return;
            }
            SlidingMenu.OnClosedListener onClosedListener = this.mClosedListener;
            if (onClosedListener == null) {
                return;
            }
            onClosedListener.onClosed();
            return;
        }
        setScrollingCacheEnabled(true);
        this.mScrolling = true;
        int behindWidth = getBehindWidth();
        float f = behindWidth / 2;
        float fDistanceInfluenceForSnapDuration = f + (distanceInfluenceForSnapDuration(Math.min(1.0f, (Math.abs(i4) * 1.0f) / behindWidth)) * f);
        int iAbs = Math.abs(i3);
        if (iAbs > 0) {
            iRound = Math.round(Math.abs(fDistanceInfluenceForSnapDuration / iAbs) * 1000.0f) * 4;
        } else {
            Math.abs(i4);
            iRound = 600;
        }
        this.mScroller.startScroll(scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i4, i5, Math.min(iRound, 600));
        invalidate();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            completeScroll();
            scrollTo(getDestScrollX(this.mCurItem), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        }
    }

    public void setCurrentItemInternal(int i, boolean z, boolean z2, int i2) {
        boolean z3;
        if (!z2 && this.mCurItem == i) {
            setScrollingCacheEnabled(false);
            return;
        }
        int menuPage = this.mViewBehind.getMenuPage(i);
        if (this.mCurItem != menuPage) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.mCurItem = menuPage;
        int destScrollX = getDestScrollX(menuPage);
        if (z3) {
            OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageSelected(menuPage);
            }
            OnPageChangeListener onPageChangeListener2 = this.mInternalPageChangeListener;
            if (onPageChangeListener2 != null) {
                onPageChangeListener2.onPageSelected(menuPage);
            }
        }
        if (z) {
            smoothScrollTo(destScrollX, 0, i2);
        } else {
            completeScroll();
            scrollTo(destScrollX, 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.mContent.layout(0, 0, i3 - i, i4 - i2);
    }

    public boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= childAt.getTop() && i4 < childAt.getBottom() && canScroll(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z && ViewCompat.canScrollHorizontally(view, -i)) {
            return true;
        }
        return false;
    }
}
