package com.relax.relaxui.behaviors.scroll;

import X.C2288021EaL;
import X.C2288171Eaa;
import X.C2288181Eab;
import X.C2288221Eaf;
import X.C2288251Eai;
import X.InterfaceC2288231Eag;
import Y.ARunnableS0S0200010_49;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityWrapper;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.list.container.UIListContainer;
import com.lynx.tasm.behavior.ui.utils.LynxUIHelper;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.event.LynxScrollEvent;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.arena.GestureArenaManager;
import com.lynx.tasm.gesture.detector.GestureDetector;
import com.lynx.tasm.gesture.handler.BaseGestureHandler;
import com.lynx.tasm.utils.PixelUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.relax.relaxui.behaviors.scroll.UIScrollView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class UIScrollView extends AbsLynxUIScroll<C2288171Eaa> implements GestureArenaMember {
    public UIBounceView mBounceView;
    public String mCurrentItemKey;
    public C2288251Eai mDelegate;
    public boolean mEnableContentSizeChangedEvent;
    public boolean mEnableNewBounce;
    public boolean mEnableScroll;
    public boolean mEnableScrollEndEvent;
    public boolean mEnableScrollEvent;
    public boolean mEnableScrollStartEvent;
    public boolean mEnableScrollTap;
    public boolean mEnableScrollToLowerEdgeEvent;
    public boolean mEnableScrollToLowerEvent;
    public boolean mEnableScrollToNormalStateEvent;
    public boolean mEnableScrollToUpperEdgeEvent;
    public boolean mEnableScrollToUpperEvent;
    public boolean mEnableScrollY;
    public boolean mEnableSticky;
    public UIBounceView mEndUIBounce;
    public int mFadingEdgeLength;
    public Map<Integer, BaseGestureHandler> mGestureHandlers;
    public int mListSign;
    public int mLowerThreshold;
    public int mPendingInitialScrollOffset;
    public int mPendingInitialScrollToIndex;
    public int mPendingScrollOffset;
    public int mPendingScrollToIndex;
    public boolean mPreferenceConsumeGesture;
    public int mPreviousStatus;
    public HashMap<String, Integer> mPropMap;
    public Callback mScrollToCallback;
    public String mScrollToCallbackInfo;
    public UIBounceView mStartUIBounce;
    public int mUpperThreshold;
    public boolean mUsePagingTouchSlop;

    public static boolean isLower(int i) {
        return (i & 2) != 0;
    }

    public static boolean isUpper(int i) {
        return (i & 1) != 0;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isAccessibilityHostUI() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isScrollContainer() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isAccessibilityDirectionVertical() {
        return this.mEnableScrollY;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public View getAccessibilityHostView() {
        return getRealParentView();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Rect getBoundRectForOverflow() {
        return super.getClipBounds();
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public int getMemberScrollX() {
        return getScrollX();
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public int getMemberScrollY() {
        return getScrollY();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollY() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView);
    }

    private String constructListStateCacheKey() {
        return constructListStateCacheKey(getTagName(), this.mCurrentItemKey, getIdSelector());
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollX() {
        return ((C2288171Eaa) this.mView).getHScrollView().getScrollX();
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public void onInvalidate() {
        if (this.mView != 0 && isEnableNewGesture()) {
            ViewCompat.postInvalidateOnAnimation(this.mView);
        }
    }

    private LynxBaseUI getParentList() {
        LynxBaseUI lynxBaseUIFindLynxUIBySign = getLynxContext().getLynxUIOwner().findLynxUIBySign(this.mListSign);
        if (!(lynxBaseUIFindLynxUIBySign instanceof UIList) && !(lynxBaseUIFindLynxUIBySign instanceof UIListContainer)) {
            return null;
        }
        return lynxBaseUIFindLynxUIBySign;
    }

    private void handleScrollDirection() {
        if (this.mEnableScrollY) {
            ((C2288171Eaa) this.mView).setOrientation(1);
        } else {
            ((C2288171Eaa) this.mView).setOrientation(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public View getRealParentView() {
        C2288171Eaa c2288171Eaa = (C2288171Eaa) getView();
        if (!this.mEnableScrollY && c2288171Eaa != null) {
            return c2288171Eaa.getHScrollView();
        }
        return c2288171Eaa;
    }

    public int getScrollRange() {
        int contentWidth;
        if (this.mEnableScrollY) {
            contentWidth = ((C2288171Eaa) this.mView).getContentHeight();
        } else {
            contentWidth = ((C2288171Eaa) this.mView).getContentWidth();
        }
        return contentWidth - getViewportSize();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public void invalidate() {
        ((C2288171Eaa) this.mView).getLinearLayout().invalidate();
        this.mView.invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        ((C2288171Eaa) this.mView).setPadding(i, this.mPaddingTop + this.mBorderTopWidth, i2, this.mPaddingBottom + this.mBorderBottomWidth);
    }

    public void onScrollSticky() {
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        for (int i = 0; i < this.mChildren.size(); i++) {
            this.mChildren.get(i).checkStickyOnParentScroll(scrollX, scrollY);
        }
    }

    public boolean canInvokeScrollImmediately() {
        int width;
        int width2;
        LinearLayout linearLayout = ((C2288171Eaa) this.mView).getLinearLayout();
        if (this.mEnableScrollY) {
            width = this.mView.getHeight();
        } else {
            width = this.mView.getWidth();
        }
        if (this.mEnableScrollY) {
            width2 = linearLayout.getHeight();
        } else {
            width2 = linearLayout.getWidth();
        }
        if (width != 0 && width2 != 0) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        this.mScrollToCallback = null;
        ArrayList<InterfaceC2288231Eag> arrayList = ((C2288171Eaa) this.mView).f4829m;
        if (arrayList != null) {
            arrayList.clear();
        }
        GestureArenaManager gestureArenaManager = getGestureArenaManager();
        if (gestureArenaManager != null) {
            gestureArenaManager.removeMember(this);
        }
        Map<Integer, BaseGestureHandler> map = this.mGestureHandlers;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.gesture.GestureArenaMember
    public Map<Integer, BaseGestureHandler> getGestureHandlers() {
        if (!isEnableNewGesture()) {
            return null;
        }
        if (this.mGestureHandlers == null) {
            this.mGestureHandlers = BaseGestureHandler.convertToGestureHandler(getSign(), getLynxContext(), this, getGestureDetectorMap());
        }
        return this.mGestureHandlers;
    }

    public int getViewportSize() {
        int width;
        int paddingRight;
        if (this.mEnableScrollY) {
            width = getHeight() - this.mView.getPaddingBottom();
            paddingRight = this.mView.getPaddingTop();
        } else {
            width = getWidth() - this.mView.getPaddingLeft();
            paddingRight = this.mView.getPaddingRight();
        }
        return width - paddingRight;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReload() {
        super.onNodeReload();
        if (this.mLynxDirection == 2) {
            ((C2288171Eaa) getView()).LJII(getScrollRange(), 0, false);
        } else {
            ((C2288171Eaa) getView()).LJII(0, 0, false);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        GestureArenaManager gestureArenaManager;
        super.onPropsUpdated();
        if (!this.mEnableScrollY) {
            ((C2288171Eaa) this.mView).getHScrollView().setEnableNewBounce(this.mEnableNewBounce);
        }
        if (this.mGestureHandlers != null && (gestureArenaManager = getGestureArenaManager()) != null && !gestureArenaManager.isMemberExist(getGestureArenaMemberId())) {
            this.mGestureArenaMemberId = gestureArenaManager.addMember(this);
        }
        updateAccessibilityDelegate();
    }

    public void resetOffset() {
        if (this.mEnableScrollY) {
            ((C2288171Eaa) this.mView).LJII(0, 0, false);
        } else if (this.mLynxDirection == 2) {
            T t2 = this.mView;
            ((C2288171Eaa) t2).LJII(((C2288171Eaa) t2).getContentWidth() - this.mView.getWidth(), 0, false);
        } else {
            ((C2288171Eaa) this.mView).LJII(0, 0, false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.1Eai] */
    private void updateAccessibilityDelegate() {
        int i;
        LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mContext.getLynxAccessibilityWrapper();
        if (lynxAccessibilityWrapper != null) {
            if (lynxAccessibilityWrapper.enableDelegate() || lynxAccessibilityWrapper.enableHelper()) {
                if (this.mDelegate == null) {
                    this.mDelegate = new AccessibilityDelegateCompat() { // from class: X.1Eai
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                            boolean z;
                            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                            int scrollRange = this.a.getScrollRange();
                            if (this.a.mEnableScroll && scrollRange > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            accessibilityEvent.setScrollable(z);
                            accessibilityEvent.setScrollX(((C2288171Eaa) this.a.mView).getRealScrollX());
                            accessibilityEvent.setScrollY(((C2288171Eaa) this.a.mView).getRealScrollY());
                            UIScrollView uIScrollView = this.a;
                            if (uIScrollView.mEnableScrollY) {
                                accessibilityEvent.setMaxScrollX(((C2288171Eaa) uIScrollView.mView).getRealScrollX());
                                accessibilityEvent.setMaxScrollY(scrollRange);
                            } else {
                                accessibilityEvent.setMaxScrollX(scrollRange);
                                accessibilityEvent.setMaxScrollY(((C2288171Eaa) this.a.mView).getRealScrollY());
                            }
                        }

                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                            boolean z;
                            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                            int scrollRange = this.a.getScrollRange();
                            if (this.a.mEnableScroll && scrollRange > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            accessibilityNodeInfoCompat.setScrollable(z);
                            if (z) {
                                UIScrollView uIScrollView = this.a;
                                if (uIScrollView.mEnableScrollY) {
                                    if (((C2288171Eaa) uIScrollView.mView).getRealScrollY() > 0) {
                                        accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                                        return;
                                    } else {
                                        if (((C2288171Eaa) this.a.mView).getRealScrollY() >= scrollRange) {
                                            return;
                                        }
                                        accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                                        return;
                                    }
                                }
                                if (((C2288171Eaa) uIScrollView.mView).getRealScrollX() > 0) {
                                    accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                                } else {
                                    if (((C2288171Eaa) this.a.mView).getRealScrollX() >= scrollRange) {
                                        return;
                                    }
                                    accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                                }
                            }
                        }

                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
                            int viewportSize = this.a.getViewportSize();
                            int scrollRange = this.a.getScrollRange();
                            UIScrollView uIScrollView = this.a;
                            if (!uIScrollView.mEnableScroll || scrollRange <= 0) {
                                return false;
                            }
                            int realScrollX = ((C2288171Eaa) uIScrollView.mView).getRealScrollX();
                            int realScrollY = ((C2288171Eaa) this.a.mView).getRealScrollY();
                            if (i2 != 4096) {
                                if (i2 != 8192) {
                                    return false;
                                }
                                if (this.a.mEnableScrollY) {
                                    int iMax = Math.max(realScrollY - (viewportSize / 2), 0);
                                    if (iMax != realScrollY) {
                                        ((C2288171Eaa) this.a.mView).LJII(0, iMax, true);
                                    }
                                } else {
                                    int iMax2 = Math.max(realScrollX - (viewportSize / 2), 0);
                                    if (iMax2 != realScrollX) {
                                        ((C2288171Eaa) this.a.mView).LJII(iMax2, 0, true);
                                        return true;
                                    }
                                }
                                return true;
                            }
                            if (this.a.mEnableScrollY) {
                                int iMin = Math.min((viewportSize / 2) + realScrollY, scrollRange);
                                if (iMin != realScrollY) {
                                    ((C2288171Eaa) this.a.mView).LJII(0, iMin, true);
                                }
                            } else {
                                int iMin2 = Math.min((viewportSize / 2) + realScrollX, scrollRange);
                                if (iMin2 != realScrollX) {
                                    ((C2288171Eaa) this.a.mView).LJII(iMin2, 0, true);
                                    return true;
                                }
                            }
                            return true;
                        }
                    };
                }
                if (this.mEnableScrollY) {
                    ViewCompat.setAccessibilityDelegate(this.mView, this.mDelegate);
                    ViewCompat.setAccessibilityDelegate(((C2288171Eaa) this.mView).getHScrollView(), null);
                } else {
                    ViewCompat.setAccessibilityDelegate(this.mView, null);
                    ViewCompat.setAccessibilityDelegate(((C2288171Eaa) this.mView).getHScrollView(), this.mDelegate);
                }
                if (lynxAccessibilityWrapper.enableHelper()) {
                    T t2 = this.mView;
                    int i2 = 1;
                    if (this.mEnableScrollY) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    ViewCompat.setImportantForAccessibility(t2, i);
                    C2288181Eab hScrollView = ((C2288171Eaa) this.mView).getHScrollView();
                    if (this.mEnableScrollY) {
                        i2 = 2;
                    }
                    ViewCompat.setImportantForAccessibility(hScrollView, i2);
                    ViewCompat.setImportantForAccessibility(((C2288171Eaa) this.mView).getLinearLayout(), 2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void handleComputeScroll() {
        if (this.mPendingInitialScrollOffset > 0 && (this.mFirstRender || getParentList() == null || !getParentList().initialPropsFlushed("initialScrollOffset", constructListStateCacheKey()))) {
            if (getParentList() != null) {
                getParentList().setInitialPropsHasFlushed("initialScrollOffset", constructListStateCacheKey());
            }
            if (this.mEnableScrollY && this.mPendingInitialScrollOffset + getHeight() <= ((C2288171Eaa) getView()).getContentHeight()) {
                ((C2288171Eaa) getView()).LJII(((C2288171Eaa) getView()).getRealScrollX(), this.mPendingInitialScrollOffset, false);
                setPendingInitialScrollOffset(0);
            } else if (!this.mEnableScrollY && this.mPendingInitialScrollOffset + getWidth() <= ((C2288171Eaa) getView()).getContentWidth()) {
                ((C2288171Eaa) getView()).LJII(this.mPendingInitialScrollOffset, ((C2288171Eaa) getView()).getRealScrollY(), false);
                setPendingInitialScrollOffset(0);
            }
        }
        if (this.mPendingInitialScrollToIndex != -1) {
            if (this.mFirstRender || getParentList() == null || !getParentList().initialPropsFlushed("initialScrollIndex", constructListStateCacheKey())) {
                if (getParentList() != null) {
                    getParentList().setInitialPropsHasFlushed("initialScrollIndex", constructListStateCacheKey());
                }
                ((C2288171Eaa) this.mView).setScrollToIndex(this.mPendingInitialScrollToIndex);
            }
            this.mPendingInitialScrollToIndex = -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        UIBounceView uIBounceView;
        int width;
        if (getOverflow() != 0) {
            ((ViewGroup) this.mView).setClipChildren(false);
            if (((C2288171Eaa) this.mView).getHScrollView() != null) {
                ((C2288171Eaa) this.mView).getHScrollView().setClipChildren(false);
            }
            if (((C2288171Eaa) this.mView).getLinearLayout() != null) {
                ((C2288171Eaa) this.mView).getLinearLayout().setClipToPadding(false);
            }
        }
        if (this.mEnableNewBounce) {
            if (!this.mEnableScrollY) {
                UIBounceView uIBounceView2 = this.mStartUIBounce;
                if (uIBounceView2 != null) {
                    width = uIBounceView2.getWidth();
                } else {
                    width = 0;
                }
                C2288181Eab hScrollView = ((C2288171Eaa) this.mView).getHScrollView();
                int scrollRange = getScrollRange();
                C2288221Eaf c2288221Eaf = hScrollView.r;
                if (c2288221Eaf != null) {
                    if (scrollRange != c2288221Eaf.LIZLLL || width != c2288221Eaf.LJ) {
                        hScrollView.requestLayout();
                    }
                    C2288221Eaf c2288221Eaf2 = hScrollView.r;
                    c2288221Eaf2.LIZLLL = scrollRange;
                    c2288221Eaf2.LJ = width;
                }
            } else if (this.mEnableScrollY && (uIBounceView = this.mStartUIBounce) != null) {
                uIBounceView.getHeight();
            }
        }
        super.layout();
        int i = this.mPendingScrollOffset;
        if (i > 0) {
            if (this.mEnableScrollY && i + getHeight() <= ((C2288171Eaa) getView()).getContentHeight()) {
                ((C2288171Eaa) getView()).LJII(((C2288171Eaa) getView()).getRealScrollX(), this.mPendingScrollOffset, false);
                this.mPendingScrollOffset = 0;
            } else {
                if (this.mEnableScrollY || this.mPendingScrollOffset + getWidth() > ((C2288171Eaa) getView()).getContentWidth()) {
                    return;
                }
                ((C2288171Eaa) getView()).LJII(this.mPendingScrollOffset, ((C2288171Eaa) getView()).getRealScrollY(), false);
                this.mPendingScrollOffset = 0;
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        boolean z;
        if (((C2288171Eaa) this.mView).getOrientation() == 0) {
            z = true;
        } else {
            z = false;
        }
        int width = getWidth();
        int height = getHeight();
        for (int i = 0; i < getChildCount(); i++) {
            LynxBaseUI childAt = getChildAt(i);
            if (z) {
                width = Math.max(width, childAt.getWidth() + childAt.getLeft() + childAt.getMarginRight() + this.mPaddingRight);
            } else {
                height = Math.max(height, childAt.getHeight() + childAt.getTop() + childAt.getMarginBottom() + this.mPaddingBottom);
            }
        }
        if (((C2288171Eaa) this.mView).getContentWidth() != width || ((C2288171Eaa) this.mView).getContentHeight() != height) {
            onContentSizeChanged(width, height);
            C2288171Eaa c2288171Eaa = (C2288171Eaa) this.mView;
            c2288171Eaa.l = height;
            c2288171Eaa.k = width;
            C2288021EaL c2288021EaL = c2288171Eaa.d;
            if (c2288021EaL != null) {
                c2288021EaL.requestLayout();
            }
            C2288171Eaa c2288171Eaa2 = (C2288171Eaa) this.mView;
            c2288171Eaa2.LJI(c2288171Eaa2.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView));
        }
        super.measure();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReady() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onNodeReady();
        int i = this.mFadingEdgeLength;
        if (i > 0) {
            this.mView.setFadingEdgeLength(i);
            this.mView.setHorizontalFadingEdgeEnabled(!this.mEnableScrollY);
            this.mView.setVerticalFadingEdgeEnabled(this.mEnableScrollY);
        }
        if (this.mUsePagingTouchSlop) {
            if (!this.mEnableScrollY) {
                C2288181Eab hScrollView = ((C2288171Eaa) this.mView).getHScrollView();
                hScrollView.getClass();
                try {
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(hScrollView.getContext());
                    Field declaredField = HorizontalScrollView.class.getDeclaredField("mTouchSlop");
                    if (viewConfiguration != null && declaredField != null) {
                        int scaledPagingTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                        declaredField.setAccessible(true);
                        declaredField.set(hScrollView, Integer.valueOf(scaledPagingTouchSlop));
                        hScrollView.f = scaledPagingTouchSlop;
                    }
                } catch (IllegalAccessException unused) {
                    LLog.e("LynxNestedHorizontalScrollView", "Failed to get mTouchSlop field of HorizontalScrollView!");
                } catch (NoSuchFieldException unused2) {
                    LLog.e("LynxNestedHorizontalScrollView", "Failed to get mTouchSlop field of HorizontalScrollView!");
                }
            } else {
                T t2 = this.mView;
                t2.getClass();
                try {
                    ViewConfiguration viewConfiguration2 = ViewConfiguration.get(t2.getContext());
                    Field declaredField2 = NestedScrollView.class.getDeclaredField("mTouchSlop");
                    if (viewConfiguration2 != null && declaredField2 != null) {
                        int scaledPagingTouchSlop2 = viewConfiguration2.getScaledPagingTouchSlop();
                        declaredField2.setAccessible(true);
                        declaredField2.set(t2, Integer.valueOf(scaledPagingTouchSlop2));
                    }
                } catch (IllegalAccessException unused3) {
                    LLog.e("relax_scroll", "Failed to get mTouchSlop field of NestedScrollView!");
                } catch (NoSuchFieldException unused4) {
                    LLog.e("relax_scroll", "Failed to get mTouchSlop field of NestedScrollView!");
                }
            }
        }
        this.mFirstRender = false;
    }

    @LynxProp(defaultBoolean = false, name = "android-enable-new-bounce")
    public void setEnableNewBounce(boolean z) {
        this.mEnableNewBounce = z;
    }

    @Override // com.relax.relaxui.behaviors.scroll.AbsLynxUIScroll
    public void setLowerThreshole(int i) {
        this.mLowerThreshold = i;
    }

    @LynxProp(defaultBoolean = false, name = "android-preference-consume-gesture")
    public void setPreferenceConsumeGesture(boolean z) {
        this.mPreferenceConsumeGesture = z;
    }

    @Override // com.relax.relaxui.behaviors.scroll.AbsLynxUIScroll
    public void setScrollTap(boolean z) {
        this.mEnableScrollTap = z;
    }

    @Override // com.relax.relaxui.behaviors.scroll.AbsLynxUIScroll
    public void setUpperThreshole(int i) {
        this.mUpperThreshold = i;
    }

    @Override // com.relax.relaxui.behaviors.scroll.AbsLynxUIScroll
    public void scrollToIndex(int i) {
        scrollToIndexInner(i, false);
    }

    @Override // com.relax.relaxui.behaviors.scroll.AbsLynxUIScroll
    public void setScrollLeft(int i) {
        setScrollLeftInner(i, true, false);
    }

    @Override // com.relax.relaxui.behaviors.scroll.AbsLynxUIScroll
    public void setScrollTop(int i) {
        setScrollTopInner(i, true, false);
    }

    @Override // com.relax.relaxui.behaviors.scroll.AbsLynxUIScroll
    public void setScrollX(boolean z) {
        this.mEnableScrollY = !z;
        handleScrollDirection();
    }

    @Override // com.relax.relaxui.behaviors.scroll.AbsLynxUIScroll
    public void setScrollY(boolean z) {
        this.mEnableScrollY = z;
        handleScrollDirection();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void consumeGesture(boolean z) {
        C2288171Eaa c2288171Eaa = (C2288171Eaa) this.mView;
        c2288171Eaa.b = Boolean.valueOf(z);
        if (z) {
            c2288171Eaa.a = false;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2288171Eaa createView(Context context) {
        final C2288171Eaa c2288171Eaa = new C2288171Eaa(context, this);
        c2288171Eaa.setOnScrollListener(new InterfaceC2288231Eag() { // from class: X.1Eah
            @Override // X.InterfaceC2288231Eag
            public final void onFling() {
                UIScrollView uIScrollView = this.LIZIZ;
                T t2 = uIScrollView.mView;
                if (t2 != 0 && uIScrollView.isEnableScrollMonitor()) {
                    this.LIZIZ.getLynxContext().getLynxViewClient().onFling(new LynxViewClient.ScrollInfo(t2, this.LIZIZ.getTagName(), this.LIZIZ.getScrollMonitorTag()));
                }
            }

            @Override // X.InterfaceC2288231Eag
            public final void onScrollStart() {
                this.LIZIZ.getLynxContext().getFluencyTraceHelper().start(this.LIZIZ.getSign(), "scroll", this.LIZIZ.getScrollMonitorTag());
                UIScrollView uIScrollView = this.LIZIZ;
                if (uIScrollView.mEnableSticky) {
                    uIScrollView.onScrollSticky();
                }
                UIScrollView uIScrollView2 = this.LIZIZ;
                if (uIScrollView2.mEnableScrollStartEvent) {
                    uIScrollView2.sendCustomEvent(uIScrollView2.getScrollX(), this.LIZIZ.getScrollY(), this.LIZIZ.getScrollX(), this.LIZIZ.getScrollY(), "scrollstart");
                }
                if (this.LIZIZ.isEnableScrollMonitor()) {
                    this.LIZIZ.getLynxContext().getLynxViewClient().onScrollStart(new LynxViewClient.ScrollInfo(c2288171Eaa, this.LIZIZ.getTagName(), this.LIZIZ.getScrollMonitorTag()));
                }
            }

            @Override // X.InterfaceC2288231Eag
            public final void onScrollStop() {
                this.LIZIZ.getLynxContext().getFluencyTraceHelper().stop(this.LIZIZ.getSign());
                UIScrollView uIScrollView = this.LIZIZ;
                if (uIScrollView.mEnableScrollEndEvent) {
                    uIScrollView.sendCustomEvent(uIScrollView.getScrollX(), this.LIZIZ.getScrollY(), this.LIZIZ.getScrollX(), this.LIZIZ.getScrollY(), "scrollend");
                }
                if (this.LIZIZ.isEnableScrollMonitor() && this.LIZIZ.getLynxContext().getLynxViewClient() != null) {
                    this.LIZIZ.getLynxContext().getLynxViewClient().onScrollStop(new LynxViewClient.ScrollInfo(c2288171Eaa, this.LIZIZ.getTagName(), this.LIZIZ.getScrollMonitorTag()));
                }
            }

            @Override // X.InterfaceC2288231Eag
            public final void onScrollStateChanged(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onScrollStateChanged: ");
                sb.append(i);
                LLog.i("LynxUIScrollView", StringBuilderCache.release(sb));
                this.LIZIZ.recognizeGestureInternal(i);
                UIScrollView uIScrollView = this.LIZIZ;
                Callback callback = uIScrollView.mScrollToCallback;
                if (callback != null && i == 0 && ((C2288171Eaa) uIScrollView.mView).B == 3) {
                    String str = uIScrollView.mScrollToCallbackInfo;
                    uIScrollView.mScrollToCallback = null;
                    uIScrollView.mScrollToCallbackInfo = "";
                    callback.invoke(0, str);
                }
            }

            @Override // X.InterfaceC2288231Eag
            public final void onScrollChanged(int i, int i2, int i3, int i4) {
                UIScrollView uIScrollView = this.LIZIZ;
                if (uIScrollView.mEnableSticky) {
                    uIScrollView.onScrollSticky();
                }
                UIScrollView uIScrollView2 = this.LIZIZ;
                if (uIScrollView2.mEnableScrollEvent) {
                    uIScrollView2.sendCustomEvent(i, i2, i3, i4, "scroll");
                }
                UIScrollView uIScrollView3 = this.LIZIZ;
                if (uIScrollView3.mEnableScrollToLowerEvent || uIScrollView3.mEnableScrollToUpperEvent) {
                    int iUpdateBorderStatus = uIScrollView3.updateBorderStatus(i, i2);
                    if (this.LIZIZ.mEnableScrollToLowerEvent && UIScrollView.isLower(iUpdateBorderStatus) && !UIScrollView.isLower(this.LIZIZ.mPreviousStatus)) {
                        UIScrollView uIScrollView4 = this.LIZIZ;
                        uIScrollView4.sendCustomEvent(uIScrollView4.getScrollX(), this.LIZIZ.getScrollY(), this.LIZIZ.getScrollX(), this.LIZIZ.getScrollY(), "scrolltolower");
                    } else if (this.LIZIZ.mEnableScrollToUpperEvent && UIScrollView.isUpper(iUpdateBorderStatus) && !UIScrollView.isUpper(this.LIZIZ.mPreviousStatus)) {
                        UIScrollView uIScrollView5 = this.LIZIZ;
                        uIScrollView5.sendCustomEvent(uIScrollView5.getScrollX(), this.LIZIZ.getScrollY(), this.LIZIZ.getScrollX(), this.LIZIZ.getScrollY(), "scrolltoupper");
                    }
                    this.LIZIZ.mPreviousStatus = iUpdateBorderStatus;
                }
            }
        });
        return c2288171Eaa;
    }

    public void flingX(double d) {
        T t2 = this.mView;
        if (t2 == 0) {
            return;
        }
        ((C2288171Eaa) t2).getHScrollView().fling((int) d);
    }

    public void flingY(double d) {
        T t2 = this.mView;
        if (t2 == 0) {
            return;
        }
        ((NestedScrollView) t2).fling((int) d);
    }

    @Override // com.relax.relaxui.behaviors.scroll.AbsLynxUIScroll
    public void setBlockDescendantFocusability(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((C2288171Eaa) t2).setBlockDescendantFocusability(z);
        }
    }

    @Override // com.relax.relaxui.behaviors.scroll.AbsLynxUIScroll
    public void setEnableScroll(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((C2288171Eaa) t2).setEnableScroll(z);
        }
        this.mEnableScroll = z;
    }

    @Override // com.relax.relaxui.behaviors.scroll.AbsLynxUIScroll
    public void setForbidFlingFocusChange(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((C2288171Eaa) t2).x = true;
        }
    }

    @LynxProp(defaultBoolean = false, name = "force-can-scroll")
    public void setForceCanScroll(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((C2288171Eaa) t2).setForceCanScroll(z);
        }
    }

    @LynxProp(name = "android-touch-slop")
    public void setTouchSlop(String str) {
        this.mUsePagingTouchSlop = TextUtils.equals(str, "paging");
    }

    public UIScrollView(LynxContext lynxContext) {
        super(lynxContext);
        this.mPreviousStatus = 1;
        this.mPendingScrollToIndex = -1;
        this.mPendingInitialScrollToIndex = -1;
        this.mEnableScroll = true;
        this.mPropMap = new HashMap<>();
    }

    public void recognizeGestureInternal(int i) {
        if (!this.mEnableScrollTap) {
            if (i != 0 && i != 3) {
                recognizeGesturere();
                return;
            }
            return;
        }
        if (i != 1 && i != 4) {
            return;
        }
        recognizeGesturere();
    }

    @LynxProp(defaultBoolean = false, name = "enable-nested-scroll")
    public void setEnableNestedScroll(boolean z) {
        T t2 = this.mView;
        if (t2 == 0) {
            return;
        }
        ((NestedScrollView) t2).setNestedScrollingEnabled(z);
        if (((C2288171Eaa) this.mView).getHScrollView() != null) {
            ((C2288171Eaa) this.mView).getHScrollView().setNestedScrollingEnabled(z);
        }
    }

    @Override // com.relax.relaxui.behaviors.scroll.AbsLynxUIScroll
    public void setEnableNewNested(boolean z) {
        T t2 = this.mView;
        if (t2 != 0 && ((C2288171Eaa) t2).getHScrollView() != null) {
            ((C2288171Eaa) this.mView).getHScrollView().setEnableNewNested(z);
        }
    }

    @LynxProp(name = "fading-edge-length")
    public void setFadingEdgeLength(String str) {
        T t2;
        int pxWithDisplayMetrics = (int) UnitUtils.toPxWithDisplayMetrics(str, 0.0f, 0.0f, this.mContext.getScreenMetrics());
        this.mFadingEdgeLength = pxWithDisplayMetrics;
        if (pxWithDisplayMetrics <= 0 && (t2 = this.mView) != 0) {
            t2.setHorizontalFadingEdgeEnabled(false);
            this.mView.setVerticalFadingEdgeEnabled(false);
        }
    }

    @LynxProp(name = "initial-scroll-to-index")
    public void setInitialScrollToIndex(Integer num) {
        if (num == null) {
            this.mPropMap.remove("initialScrollIndex");
        } else {
            this.mPropMap.put("initialScrollIndex", num);
            scrollToIndexInner(num.intValue(), true);
        }
    }

    @Override // com.relax.relaxui.behaviors.scroll.AbsLynxUIScroll
    public void setScrollBarEnable(boolean z) {
        try {
            ((C2288171Eaa) this.mView).setScrollBarEnable(Boolean.valueOf(z).booleanValue());
        } catch (Exception e) {
            LLog.e("UIScrollView", e.getMessage());
        }
    }

    @LynxProp(customType = "vertical", name = "scroll-orientation")
    public void setScrollOrientation(String str) {
        if (!TextUtils.equals(str, "vertical") && TextUtils.equals(str, "horizontal")) {
            this.mEnableScrollY = false;
        } else {
            this.mEnableScrollY = true;
        }
        handleScrollDirection();
    }

    private void setPendingInitialScrollOffset(int i) {
        if (i == 0) {
            this.mPendingInitialScrollOffset = 0;
        } else {
            if (getParentList() != null) {
                if (getParentList().initialPropsFlushed("initialScrollOffset", constructListStateCacheKey())) {
                    i = 0;
                }
                this.mPendingInitialScrollOffset = i;
                return;
            }
            this.mPendingInitialScrollOffset = i;
        }
    }

    private void setPendingInitialScrollToIndex(int i) {
        if (i == -1) {
            this.mPendingInitialScrollToIndex = -1;
        } else {
            if (getParentList() != null) {
                if (getParentList().initialPropsFlushed("initialScrollIndex", constructListStateCacheKey())) {
                    i = -1;
                }
                this.mPendingInitialScrollToIndex = i;
                return;
            }
            this.mPendingInitialScrollToIndex = i;
        }
    }

    public boolean canScroll(int i) {
        T t2 = this.mView;
        if (t2 == 0) {
            return false;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return false;
                    }
                    return ((C2288171Eaa) t2).getHScrollView().canScrollHorizontally(1);
                }
                return ((C2288171Eaa) t2).getHScrollView().canScrollHorizontally(-1);
            }
            return ((C2288171Eaa) t2).canScrollVertically(1);
        }
        return ((C2288171Eaa) t2).canScrollVertically(-1);
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean isAtBorder(boolean z) {
        T t2;
        if (!isEnableNewGesture() || (t2 = this.mView) == 0) {
            return false;
        }
        if (z) {
            if (((C2288171Eaa) t2).i) {
                return !canScroll(2);
            }
            return !canScroll(0);
        }
        if (((C2288171Eaa) t2).i) {
            return !canScroll(3);
        }
        return !canScroll(1);
    }

    @LynxProp(name = "initial-scroll-offset")
    public void setInitialScrollOffset(Integer num) {
        if (num == null) {
            this.mPropMap.remove("initialScrollOffset");
            return;
        }
        this.mPropMap.put("initialScrollOffset", Integer.valueOf((int) PixelUtils.dipToPx(num.intValue())));
        if (this.mEnableScrollY) {
            setScrollTopInner(num.intValue(), true, true);
        } else {
            setScrollLeftInner(num.intValue(), true, true);
        }
    }

    @LynxUIMethod
    public void autoScroll(ReadableMap readableMap) {
        final C2288171Eaa c2288171Eaa = (C2288171Eaa) this.mView;
        c2288171Eaa.getClass();
        double d = readableMap.getDouble("rate", 0.0d);
        if (readableMap.getBoolean("start", true)) {
            int iDipToPx = (int) PixelUtils.dipToPx(d / 60.0d);
            if (d == 0.0d) {
                LLog.e("LynxUIScrollView", "the rate of speed  is not right, current value is 0");
                return;
            } else {
                if (c2288171Eaa.s) {
                    return;
                }
                c2288171Eaa.s = true;
                c2288171Eaa.u = iDipToPx;
                TimonTransmit.android_view_View_post(c2288171Eaa, new Runnable(c2288171Eaa) { // from class: X.1Eae
                    public CallbackRunnable _d_p;
                    public final WeakReference<C2288171Eaa> a;

                    /* JADX WARN: Code restructure failed: missing block: B:33:0x006d, code lost:
                    
                        r5.s = false;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:34:0x006f, code lost:
                    
                        return;
                     */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r10 = this;
                            java.lang.ref.WeakReference<X.1Eaa> r0 = r10.a
                            if (r0 == 0) goto L40
                            java.lang.Object r0 = r0.get()
                            if (r0 == 0) goto L40
                            java.lang.ref.WeakReference<X.1Eaa> r0 = r10.a
                            java.lang.Object r0 = r0.get()
                            X.1Eaa r0 = (X.C2288171Eaa) r0
                            X.1EaL r0 = r0.d
                            if (r0 == 0) goto L40
                            java.lang.ref.WeakReference<X.1Eaa> r0 = r10.a
                            java.lang.Object r5 = r0.get()
                            X.1Eaa r5 = (X.C2288171Eaa) r5
                            boolean r0 = r5.s
                            if (r0 == 0) goto L40
                            int r9 = r5.getRealScrollX()
                            int r8 = r5.getRealScrollY()
                            int r7 = r5.u
                            X.1EaL r6 = r5.d
                            boolean r0 = r5.i
                            r1 = 16
                            r4 = 0
                            if (r0 != 0) goto L57
                            int r3 = r8 + r7
                            r5.LJII(r9, r3, r4)
                            if (r7 >= 0) goto L45
                            if (r8 > 0) goto L41
                            r5.s = r4
                        L40:
                            return
                        L41:
                            t.TimonTransmit.android_view_View_postDelayed(r5, r10, r1)
                            return
                        L45:
                            int r0 = r5.getMeasuredHeight()
                            int r3 = r3 + r0
                            int r0 = r6.getMeasuredHeight()
                            if (r3 >= r0) goto L54
                            t.TimonTransmit.android_view_View_postDelayed(r5, r10, r1)
                            return
                        L54:
                            r5.s = r4
                            return
                        L57:
                            int r3 = androidx.core.view.ViewCompat.getLayoutDirection(r5)
                            r0 = 1
                            if (r3 != r0) goto L7c
                            int r3 = r9 - r7
                        L60:
                            r5.LJII(r3, r8, r4)
                            if (r7 >= 0) goto L83
                            int r0 = androidx.core.view.ViewCompat.getLayoutDirection(r5)
                            if (r0 != 0) goto L70
                            if (r9 > 0) goto L7f
                        L6d:
                            r5.s = r4
                            return
                        L70:
                            int r0 = r5.getMeasuredWidth()
                            int r3 = r3 + r0
                            int r0 = r6.getMeasuredWidth()
                            if (r3 < r0) goto L7f
                            goto L6d
                        L7c:
                            int r3 = r9 + r7
                            goto L60
                        L7f:
                            t.TimonTransmit.android_view_View_postDelayed(r5, r10, r1)
                            return
                        L83:
                            if (r3 <= 0) goto L94
                            int r0 = r5.getMeasuredWidth()
                            int r3 = r3 + r0
                            int r0 = r6.getMeasuredWidth()
                            if (r3 >= r0) goto L94
                            t.TimonTransmit.android_view_View_postDelayed(r5, r10, r1)
                            return
                        L94:
                            r5.s = r4
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2288211Eae.run():void");
                    }

                    {
                        this.a = new WeakReference<>(c2288171Eaa);
                    }
                });
                return;
            }
        }
        c2288171Eaa.s = false;
        c2288171Eaa.u = 0;
    }

    @LynxUIMethod
    public void getScrollInfo(Callback callback) {
        int memberScrollX = getMemberScrollX();
        int memberScrollY = getMemberScrollY();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putInt("scrollX", LynxUIHelper.px2dip(this.mContext, memberScrollX));
        javaOnlyMap.putInt("scrollY", LynxUIHelper.px2dip(this.mContext, memberScrollY));
        javaOnlyMap.putInt("scrollRange", LynxUIHelper.px2dip(this.mContext, getScrollRange()));
        callback.invoke(0, javaOnlyMap);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map == null) {
            return;
        }
        this.mEnableScrollToUpperEvent = false;
        this.mEnableScrollToLowerEvent = false;
        this.mEnableScrollEvent = false;
        this.mEnableScrollEndEvent = false;
        if (map.containsKey("scrolltolower")) {
            this.mEnableScrollToLowerEvent = true;
        }
        if (map.containsKey("scrolltoloweredge")) {
            this.mEnableScrollToLowerEdgeEvent = true;
        }
        if (map.containsKey("scrolltoupper")) {
            this.mEnableScrollToUpperEvent = true;
        }
        if (map.containsKey("scrolltoupperedge")) {
            this.mEnableScrollToUpperEdgeEvent = true;
        }
        if (map.containsKey("scrolltonormalstate")) {
            this.mEnableScrollToNormalStateEvent = true;
        }
        if (map.containsKey("scroll")) {
            this.mEnableScrollEvent = true;
        }
        if (map.containsKey("scrollstart")) {
            this.mEnableScrollStartEvent = true;
        }
        if (map.containsKey("scrollend")) {
            this.mEnableScrollEndEvent = true;
        }
        if (map.containsKey("contentsizechanged")) {
            this.mEnableContentSizeChangedEvent = true;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setGestureDetectors(Map<Integer, GestureDetector> map) {
        GestureArenaManager gestureArenaManager;
        Map<Integer, BaseGestureHandler> map2;
        super.setGestureDetectors(map);
        if (map == null || map.isEmpty() || (gestureArenaManager = getGestureArenaManager()) == null) {
            return;
        }
        if (gestureArenaManager.isMemberExist(getGestureArenaMemberId()) && (map2 = this.mGestureHandlers) != null) {
            map2.clear();
            this.mGestureHandlers = null;
        }
        if (this.mGestureHandlers == null && getSign() > 0) {
            this.mGestureHandlers = BaseGestureHandler.convertToGestureHandler(getSign(), getLynxContext(), this, getGestureDetectorMap());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLynxDirection(int i) {
        boolean z;
        T t2 = this.mView;
        C2288171Eaa c2288171Eaa = (C2288171Eaa) t2;
        if (i != this.mLynxDirection) {
            z = true;
        } else {
            z = false;
        }
        c2288171Eaa.w = z;
        this.mLynxDirection = i;
        if (i == 2) {
            ViewCompat.setLayoutDirection(t2, 1);
            ViewCompat.setLayoutDirection(((C2288171Eaa) this.mView).getHScrollView(), 1);
            ViewCompat.setLayoutDirection(((C2288171Eaa) this.mView).getLinearLayout(), 1);
        } else {
            ViewCompat.setLayoutDirection(t2, 0);
            ViewCompat.setLayoutDirection(((C2288171Eaa) this.mView).getHScrollView(), 0);
            ViewCompat.setLayoutDirection(((C2288171Eaa) this.mView).getLinearLayout(), 0);
        }
    }

    public void scrollToBounce(boolean z) {
        UIBounceView uIBounceView;
        int width;
        int height;
        if (!this.mEnableNewBounce && (uIBounceView = this.mBounceView) != null) {
            if (this.mEnableScrollY) {
                if (uIBounceView.mDirection == 3 && uIBounceView.getTop() < getScrollY() + getHeight()) {
                    height = this.mBounceView.getTop() - getHeight();
                } else {
                    UIBounceView uIBounceView2 = this.mBounceView;
                    if (uIBounceView2.mDirection != 2 || uIBounceView2.getHeight() <= getScrollY()) {
                        return;
                    } else {
                        height = this.mBounceView.getHeight();
                    }
                }
                if (height > 0) {
                    flingY(0.0d);
                    ((C2288171Eaa) this.mView).LJII(0, height, z);
                    return;
                }
                return;
            }
            if (uIBounceView.mDirection == 0 && uIBounceView.getLeft() < getScrollX() + getWidth()) {
                width = this.mBounceView.getLeft() - getWidth();
            } else {
                UIBounceView uIBounceView3 = this.mBounceView;
                if (uIBounceView3.mDirection != 1 || uIBounceView3.getWidth() <= getScrollX()) {
                    return;
                } else {
                    width = this.mBounceView.getWidth();
                }
            }
            if (width <= 0) {
                return;
            }
            flingX(0.0d);
            ((C2288171Eaa) this.mView).LJII(width, 0, z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void drawChild(LynxFlattenUI lynxFlattenUI, Canvas canvas) {
        super.drawChild(lynxFlattenUI, canvas);
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public void onGestureScrollBy(final float f, final float f2) {
        if (!isEnableNewGesture()) {
            return;
        }
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.1Eaj
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onGestureScrollBy$1(f, f2);
            }
        });
    }

    public int updateBorderStatus(int i, int i2) {
        return updateBorderStatus(i, i2, this.mUpperThreshold, this.mLowerThreshold);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onListCellPrepareForReuse(String str, LynxBaseUI lynxBaseUI) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mListSign = lynxBaseUI.getSign();
        this.mCurrentItemKey = str;
        resetOffset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onGestureScrollBy$1(float f, float f2) {
        T t2 = this.mView;
        if (t2 == 0) {
            return;
        }
        if (((C2288171Eaa) t2).i && ((C2288171Eaa) t2).getHScrollView() != null) {
            ((C2288171Eaa) this.mView).getHScrollView().scrollBy((int) f, 0);
        } else {
            this.mView.scrollBy(0, (int) f2);
        }
    }

    private void onContentSizeChanged(float f, float f2) {
        if (this.mEnableContentSizeChangedEvent) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "contentsizechanged");
            lynxDetailEvent.addDetail("scrollWidth", Float.valueOf(PixelUtils.pxToDip(f)));
            lynxDetailEvent.addDetail("scrollHeight", Float.valueOf(PixelUtils.pxToDip(f2)));
            if (getLynxContext() != null) {
                getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
            }
        }
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean canConsumeGesture(float f, float f2) {
        T t2;
        if (!isEnableNewGesture() || (t2 = this.mView) == 0) {
            return false;
        }
        if (((C2288171Eaa) t2).i) {
            if (isAtBorder(true) && f < 0.0f) {
                return false;
            }
            if (isAtBorder(false) && f > 0.0f) {
                return false;
            }
            return true;
        }
        if (isAtBorder(true) && f2 < 0.0f) {
            return false;
        }
        if (isAtBorder(false) && f2 > 0.0f) {
            return false;
        }
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        super.insertChild(lynxBaseUI, i);
        if (lynxBaseUI instanceof UIBounceView) {
            UIBounceView uIBounceView = (UIBounceView) lynxBaseUI;
            if (this.mEnableNewBounce) {
                int i2 = uIBounceView.mDirection;
                if (i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                    } else {
                        this.mStartUIBounce = uIBounceView;
                        return;
                    }
                }
                this.mEndUIBounce = uIBounceView;
                return;
            }
            this.mBounceView = uIBounceView;
        }
    }

    @LynxUIMethod
    public void scrollBy(ReadableMap readableMap, Callback callback) {
        if (callback == null) {
            return;
        }
        if (readableMap != null && readableMap.hasKey("offset")) {
            UIThreadUtils.runOnUiThreadImmediately(new ARunnableS0S0200010_49(this, PixelUtils.dipToPx(readableMap.getDouble("offset", 0.0d)), callback, 1));
        } else {
            callback.invoke(4, "Invoke scrollBy failed due to param is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scrollBy$0(double d, Callback callback) {
        float f = (float) d;
        float[] fArrScrollBy = scrollBy(f, f);
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putDouble("consumedX", (int) PixelUtils.pxToDip(fArrScrollBy[0]));
        javaOnlyMap.putDouble("consumedY", (int) PixelUtils.pxToDip(fArrScrollBy[1]));
        javaOnlyMap.putDouble("unconsumedX", (int) PixelUtils.pxToDip(fArrScrollBy[2]));
        javaOnlyMap.putDouble("unconsumedY", (int) PixelUtils.pxToDip(fArrScrollBy[3]));
        callback.invoke(0, javaOnlyMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onListCellAppear(String str, LynxBaseUI lynxBaseUI) {
        super.onListCellAppear(str, lynxBaseUI);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mCurrentItemKey = str;
        this.mListSign = lynxBaseUI.getSign();
        String strConstructListStateCacheKey = constructListStateCacheKey(getTagName(), str, getIdSelector());
        Object valueFromNativeStorage = lynxBaseUI.getValueFromNativeStorage(strConstructListStateCacheKey);
        if (valueFromNativeStorage != null) {
            int iIntValue = ((Integer) valueFromNativeStorage).intValue();
            if (((C2288171Eaa) getView()).i) {
                setScrollLeftInner(iIntValue, false, false);
                return;
            } else {
                setScrollTopInner(iIntValue, false, false);
                return;
            }
        }
        if (this.mPropMap.containsKey("initialScrollIndex") && !lynxBaseUI.initialPropsFlushed("initialScrollIndex", strConstructListStateCacheKey)) {
            setPendingInitialScrollToIndex(this.mPropMap.get("initialScrollIndex").intValue());
        }
        if (!this.mPropMap.containsKey("initialScrollOffset") || lynxBaseUI.initialPropsFlushed("initialScrollOffset", strConstructListStateCacheKey)) {
            return;
        }
        setPendingInitialScrollOffset(this.mPropMap.get("initialScrollOffset").intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.gesture.LynxNewGestureDelegate
    public float[] scrollBy(float f, float f2) {
        float[] fArr = new float[4];
        if (this.mView == 0) {
            return fArr;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        T t2 = this.mView;
        if (((C2288171Eaa) t2).i) {
            ((C2288171Eaa) t2).getHScrollView().scrollBy((int) f, 0);
        } else {
            t2.scrollBy(0, (int) f2);
        }
        if (Math.abs(f) > Float.MIN_VALUE || Math.abs(f2) > Float.MIN_VALUE) {
            recognizeGesturere();
        }
        if (((C2288171Eaa) getView()).i) {
            float scrollX2 = getScrollX() - scrollX;
            fArr[0] = scrollX2;
            fArr[1] = 0.0f;
            fArr[2] = f - scrollX2;
            fArr[3] = f2;
            return fArr;
        }
        fArr[0] = 0.0f;
        float scrollY2 = getScrollY() - scrollY;
        fArr[1] = scrollY2;
        fArr[2] = f;
        fArr[3] = f2 - scrollY2;
        return fArr;
    }

    public void scrollToIndexInner(int i, boolean z) {
        T t2 = this.mView;
        if (t2 != 0 && ((C2288171Eaa) t2).getLinearLayout() != null) {
            if (z) {
                setPendingInitialScrollToIndex(-1);
            } else {
                this.mPendingScrollToIndex = -1;
            }
            if (i < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid scroll-to-index with index < 0: ");
                sb.append(i);
                LLog.e("LynxUIScrollView", StringBuilderCache.release(sb));
                return;
            }
            if (this.mChildren.size() == 0) {
                if (z) {
                    setPendingInitialScrollToIndex(i);
                    return;
                } else {
                    this.mPendingScrollToIndex = i;
                    return;
                }
            }
            if (i >= this.mChildren.size()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Invalid scroll-to-index with index out of boundary: ");
                sb2.append(i);
                LLog.e("LynxUIScrollView", StringBuilderCache.release(sb2));
                return;
            }
            if (canInvokeScrollImmediately()) {
                if (!z) {
                    ((C2288171Eaa) this.mView).setScrollToIndex(i);
                    return;
                }
            } else if (!z) {
                this.mPendingScrollToIndex = i;
                return;
            }
            setPendingInitialScrollToIndex(i);
        }
    }

    @LynxUIMethod
    public void scrollTo(ReadableMap readableMap, Callback callback) {
        int i;
        boolean z;
        int i2;
        Callback callback2 = this.mScrollToCallback;
        if (callback2 != null) {
            this.mScrollToCallback = null;
            callback2.invoke(0, "Due to the start of a new scrollTo operation, the previous scrollTo has stopped.");
        }
        if (this.mChildren.isEmpty()) {
            callback.invoke(4, "Invoke scrollTo failed due to empty children.");
            return;
        }
        this.mScrollToCallbackInfo = "";
        double dDipToPx = PixelUtils.dipToPx(readableMap.getDouble("offset", 0.0d));
        boolean z2 = readableMap.getBoolean("smooth", false);
        if (readableMap.hasKey("index")) {
            i = readableMap.getInt("index");
            if (i < 0 || i >= this.mChildren.size()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scrollTo index ");
                sb.append(i);
                sb.append(" is out of range [0, ");
                sb.append(this.mChildren.size());
                sb.append("]");
                callback.invoke(4, StringBuilderCache.release(sb));
                return;
            }
        } else {
            i = -1;
        }
        if (this.mEnableScrollY) {
            if (i >= 0 && i < this.mChildren.size()) {
                dDipToPx += this.mChildren.get(i).getTop();
            }
            if (dDipToPx < 0.0d || dDipToPx > getScrollRange()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Target scroll position = ");
                sb2.append(dDipToPx);
                sb2.append(" is beyond threshold. ");
                this.mScrollToCallbackInfo = StringBuilderCache.release(sb2);
                dDipToPx = MathUtils.clamp(dDipToPx, 0.0d, getScrollRange());
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.mScrollToCallbackInfo);
                sb3.append("Clamped to position = ");
                sb3.append(dDipToPx);
                this.mScrollToCallbackInfo = StringBuilderCache.release(sb3);
            }
            if (dDipToPx != getScrollY()) {
                z = true;
            } else {
                z = false;
            }
            ((C2288171Eaa) this.mView).LJII(0, (int) dDipToPx, z2);
        } else {
            if (i >= 0 && i < this.mChildren.size()) {
                dDipToPx = this.mLynxDirection == 2 ? Math.max(0.0d, ((this.mChildren.get(i).getLeft() + this.mChildren.get(i).getWidth()) - getWidth()) - dDipToPx) : dDipToPx + this.mChildren.get(i).getLeft();
            }
            if (dDipToPx < 0.0d || dDipToPx > getScrollRange()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Target scroll position = ");
                sb4.append(dDipToPx);
                sb4.append(" is beyond threshold. ");
                this.mScrollToCallbackInfo = StringBuilderCache.release(sb4);
                dDipToPx = MathUtils.clamp(dDipToPx, 0.0d, getScrollRange());
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.mScrollToCallbackInfo);
                sb5.append("Clamped to position = ");
                sb5.append(dDipToPx);
                this.mScrollToCallbackInfo = StringBuilderCache.release(sb5);
            }
            if (dDipToPx != getScrollX()) {
                z = true;
            } else {
                z = false;
            }
            ((C2288171Eaa) this.mView).LJII((int) dDipToPx, 0, z2);
        }
        if (z2 && z) {
            this.mScrollToCallback = callback;
            return;
        }
        Object[] objArr = new Object[2];
        if (this.mScrollToCallbackInfo.isEmpty()) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        objArr[0] = Integer.valueOf(i2);
        objArr[1] = this.mScrollToCallbackInfo;
        callback.invoke(objArr);
        this.mScrollToCallback = null;
        this.mScrollToCallbackInfo = "";
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onListCellDisAppear(String str, LynxBaseUI lynxBaseUI, boolean z) {
        super.onListCellDisAppear(str, lynxBaseUI, z);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strConstructListStateCacheKey = constructListStateCacheKey(getTagName(), str, getIdSelector());
        this.mListSign = lynxBaseUI.getSign();
        this.mCurrentItemKey = str;
        if (z) {
            lynxBaseUI.storeKeyToNativeStorage(strConstructListStateCacheKey, Integer.valueOf(((C2288171Eaa) this.mView).getRealScrollX()));
        } else {
            lynxBaseUI.removeKeyFromNativeStorage(strConstructListStateCacheKey);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setScrollLeftInner(int i, boolean z, boolean z2) {
        int realScrollY = ((C2288171Eaa) getView()).getRealScrollY();
        if (z) {
            i = (int) PixelUtils.dipToPx(i);
        }
        if (!z2) {
            if (getWidth() + i <= ((C2288171Eaa) getView()).getContentWidth()) {
                ((C2288171Eaa) getView()).LJII(i, realScrollY, false);
                this.mPendingScrollOffset = 0;
                return;
            } else {
                this.mPendingScrollOffset = i;
                return;
            }
        }
        setPendingInitialScrollOffset(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setScrollTopInner(int i, boolean z, boolean z2) {
        int realScrollX = ((C2288171Eaa) getView()).getRealScrollX();
        if (z) {
            i = (int) PixelUtils.dipToPx(i);
        }
        if (!z2) {
            if (getHeight() + i <= ((C2288171Eaa) getView()).getContentHeight()) {
                ((C2288171Eaa) getView()).LJII(realScrollX, i, false);
                this.mPendingScrollOffset = 0;
                return;
            } else {
                this.mPendingScrollOffset = i;
                return;
            }
        }
        setPendingInitialScrollOffset(i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean requestChildUIRectangleOnScreen(LynxBaseUI lynxBaseUI, Rect rect, boolean z) {
        if (!this.mEnableScroll || lynxBaseUI == null) {
            return false;
        }
        rect.offset(lynxBaseUI.getLeft() - lynxBaseUI.getScrollX(), lynxBaseUI.getTop() - lynxBaseUI.getScrollY());
        if (this.mEnableScrollY) {
            int iComputeScrollDeltaToGetChildRectOnScreen = ((NestedScrollView) this.mView).computeScrollDeltaToGetChildRectOnScreen(rect);
            if (iComputeScrollDeltaToGetChildRectOnScreen == 0) {
                return false;
            }
            T t2 = this.mView;
            ((C2288171Eaa) t2).LJII(((C2288171Eaa) t2).getRealScrollX(), ((C2288171Eaa) this.mView).getRealScrollY() + iComputeScrollDeltaToGetChildRectOnScreen, z);
        } else {
            int iComputeScrollDeltaToGetChildRectOnScreen2 = ((C2288171Eaa) this.mView).getHScrollView().computeScrollDeltaToGetChildRectOnScreen(rect);
            if (iComputeScrollDeltaToGetChildRectOnScreen2 == 0) {
                return false;
            }
            T t3 = this.mView;
            ((C2288171Eaa) t3).LJII(((C2288171Eaa) t3).getRealScrollX() + iComputeScrollDeltaToGetChildRectOnScreen2, ((C2288171Eaa) this.mView).getRealScrollY(), z);
        }
        return true;
    }

    public int updateBorderStatus(int i, int i2, int i3, int i4) {
        if (this.mEnableScrollY) {
            return computeStatus(i2, i3, i4, 1, 2);
        }
        if (this.mLynxDirection == 2) {
            return computeStatus(i, i4, i3, 2, 1);
        }
        return computeStatus(i, i3, i4, 1, 2);
    }

    private int computeStatus(int i, int i2, int i3, int i4, int i5) {
        int measuredWidth;
        int measuredWidth2;
        if (i > i2) {
            i4 = 0;
        }
        if (((C2288171Eaa) this.mView).getHScrollView() != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(((C2288171Eaa) this.mView).getHScrollView(), 0);
            if (this.mEnableScrollY) {
                measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                measuredWidth2 = this.mView.getMeasuredHeight();
            } else {
                measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                measuredWidth2 = this.mView.getMeasuredWidth();
            }
            if (i >= (measuredWidth - measuredWidth2) - i3) {
                return i4 | i5;
            }
            return i4;
        }
        return i4;
    }

    public void sendCustomEvent(int i, int i2, int i3, int i4, String str) {
        LynxScrollEvent lynxScrollEventCreateScrollEvent = LynxScrollEvent.createScrollEvent(getSign(), str);
        lynxScrollEventCreateScrollEvent.setScrollParams(i, i2, ((C2288171Eaa) this.mView).getContentHeight(), ((C2288171Eaa) this.mView).getContentWidth(), i - i3, i2 - i4);
        if (getLynxContext() != null) {
            getLynxContext().getEventEmitter().sendCustomEvent(lynxScrollEventCreateScrollEvent);
        }
    }
}
