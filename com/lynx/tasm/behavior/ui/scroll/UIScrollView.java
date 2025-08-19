package com.lynx.tasm.behavior.ui.scroll;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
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
import com.lynx.tasm.behavior.ui.scroll.AndroidScrollView;
import com.lynx.tasm.behavior.ui.utils.LynxUIHelper;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.event.LynxScrollEvent;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.detector.GestureDetector;
import com.lynx.tasm.gesture.handler.BaseGestureHandler;
import com.lynx.tasm.utils.PixelUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.lynx.tasm.utils.UnitUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public class UIScrollView extends AbsLynxUIScroll<AndroidScrollView> implements IScrollSticky, GestureArenaMember {
    public UIBounceView mBounceView;
    public String mCurrentItemKey;
    public CustomUIScrollViewAccessibilityDelegate mDelegate;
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

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.gesture.GestureArenaMember
    public Map<Integer, BaseGestureHandler> getGestureHandlers() {
        return super.getGestureHandlers();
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

    @Override // com.lynx.tasm.behavior.ui.scroll.IScrollSticky
    public void setEnableSticky() {
        this.mEnableSticky = true;
        onScrollSticky();
    }

    private String constructListStateCacheKey() {
        return constructListStateCacheKey(getTagName(), this.mCurrentItemKey, getIdSelector());
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        this.mScrollToCallback = null;
        ((AndroidScrollView) this.mView).clearOnScrollListener();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollX() {
        return ((AndroidScrollView) this.mView).getHScrollView().getScrollX();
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
            ((AndroidScrollView) this.mView).setOrientation(1);
        } else {
            ((AndroidScrollView) this.mView).setOrientation(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public View getRealParentView() {
        AndroidScrollView androidScrollView = (AndroidScrollView) getView();
        if (!this.mEnableScrollY && androidScrollView != null) {
            return androidScrollView.getHScrollView();
        }
        return androidScrollView;
    }

    public int getScrollRange() {
        int contentWidth;
        if (this.mEnableScrollY) {
            contentWidth = ((AndroidScrollView) this.mView).getContentHeight();
        } else {
            contentWidth = ((AndroidScrollView) this.mView).getContentWidth();
        }
        return contentWidth - getViewportSize();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public void invalidate() {
        ((AndroidScrollView) this.mView).getLinearLayout().invalidate();
        this.mView.invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        ((AndroidScrollView) this.mView).setPadding(i, this.mPaddingTop + this.mBorderTopWidth, i2, this.mPaddingBottom + this.mBorderBottomWidth);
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
        LinearLayout linearLayout = ((AndroidScrollView) this.mView).getLinearLayout();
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

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReady() {
        super.onNodeReady();
        int i = this.mFadingEdgeLength;
        if (i > 0) {
            this.mView.setFadingEdgeLength(i);
            this.mView.setHorizontalFadingEdgeEnabled(!this.mEnableScrollY);
            this.mView.setVerticalFadingEdgeEnabled(this.mEnableScrollY);
        }
        if (this.mUsePagingTouchSlop) {
            if (!this.mEnableScrollY) {
                ((AndroidScrollView) this.mView).getHScrollView().setPagingTouchSlopIfNeeded();
            } else {
                ((NestedScrollView) this.mView).setPagingTouchSlopIfNeeded();
            }
        }
        this.mFirstRender = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReload() {
        super.onNodeReload();
        if (this.mLynxDirection == 2) {
            ((AndroidScrollView) getView()).setScrollTo(getScrollRange(), 0, false);
        } else {
            ((AndroidScrollView) getView()).setScrollTo(0, 0, false);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (this.mEnableScrollY) {
            ((NestedScrollView) this.mView).setEnableNewBounce(this.mEnableNewBounce);
        } else {
            ((AndroidScrollView) this.mView).getHScrollView().setEnableNewBounce(this.mEnableNewBounce);
        }
        updateAccessibilityDelegate();
    }

    public void resetOffset() {
        if (this.mEnableScrollY) {
            ((AndroidScrollView) this.mView).setScrollTo(0, 0, false);
        } else if (this.mLynxDirection == 2) {
            T t2 = this.mView;
            ((AndroidScrollView) t2).setScrollTo(((AndroidScrollView) t2).getContentWidth() - this.mView.getWidth(), 0, false);
        } else {
            ((AndroidScrollView) this.mView).setScrollTo(0, 0, false);
        }
    }

    private void updateAccessibilityDelegate() {
        int i;
        LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mContext.getLynxAccessibilityWrapper();
        if (lynxAccessibilityWrapper != null) {
            if (lynxAccessibilityWrapper.enableDelegate() || lynxAccessibilityWrapper.enableHelper()) {
                if (this.mDelegate == null) {
                    this.mDelegate = new CustomUIScrollViewAccessibilityDelegate();
                }
                if (this.mEnableScrollY) {
                    ViewCompat.setAccessibilityDelegate(this.mView, this.mDelegate);
                    ViewCompat.setAccessibilityDelegate(((AndroidScrollView) this.mView).getHScrollView(), null);
                } else {
                    ViewCompat.setAccessibilityDelegate(this.mView, null);
                    ViewCompat.setAccessibilityDelegate(((AndroidScrollView) this.mView).getHScrollView(), this.mDelegate);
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
                    AndroidScrollView.CustomHorizontalScrollView hScrollView = ((AndroidScrollView) this.mView).getHScrollView();
                    if (this.mEnableScrollY) {
                        i2 = 2;
                    }
                    ViewCompat.setImportantForAccessibility(hScrollView, i2);
                    ViewCompat.setImportantForAccessibility(((AndroidScrollView) this.mView).getLinearLayout(), 2);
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
            if (this.mEnableScrollY && this.mPendingInitialScrollOffset + getHeight() <= ((AndroidScrollView) getView()).getContentHeight()) {
                ((AndroidScrollView) getView()).setScrollTo(((AndroidScrollView) getView()).getRealScrollX(), this.mPendingInitialScrollOffset, false);
                setPendingInitialScrollOffset(0);
            } else if (!this.mEnableScrollY && this.mPendingInitialScrollOffset + getWidth() <= ((AndroidScrollView) getView()).getContentWidth()) {
                ((AndroidScrollView) getView()).setScrollTo(this.mPendingInitialScrollOffset, ((AndroidScrollView) getView()).getRealScrollY(), false);
                setPendingInitialScrollOffset(0);
            }
        }
        if (this.mPendingInitialScrollToIndex != -1) {
            if (this.mFirstRender || getParentList() == null || !getParentList().initialPropsFlushed("initialScrollIndex", constructListStateCacheKey())) {
                if (getParentList() != null) {
                    getParentList().setInitialPropsHasFlushed("initialScrollIndex", constructListStateCacheKey());
                }
                ((AndroidScrollView) this.mView).setScrollToIndex(this.mPendingInitialScrollToIndex);
            }
            this.mPendingInitialScrollToIndex = -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        int height;
        int width;
        if (getOverflow() != 0) {
            ((ViewGroup) this.mView).setClipChildren(false);
            if (((AndroidScrollView) this.mView).getHScrollView() != null) {
                ((AndroidScrollView) this.mView).getHScrollView().setClipChildren(false);
            }
            if (((AndroidScrollView) this.mView).getLinearLayout() != null) {
                ((AndroidScrollView) this.mView).getLinearLayout().setClipToPadding(false);
            }
        }
        if (this.mEnableNewBounce) {
            if (!this.mEnableScrollY) {
                UIBounceView uIBounceView = this.mStartUIBounce;
                if (uIBounceView != null) {
                    width = uIBounceView.getWidth();
                } else {
                    width = 0;
                }
                ((AndroidScrollView) this.mView).getHScrollView().setBounceScrollRange(getScrollRange(), width);
            } else if (this.mEnableScrollY) {
                UIBounceView uIBounceView2 = this.mStartUIBounce;
                if (uIBounceView2 != null) {
                    height = uIBounceView2.getHeight();
                } else {
                    height = 0;
                }
                ((NestedScrollView) this.mView).setBounceScrollRange(getScrollRange(), height);
            }
        }
        super.layout();
        int i = this.mPendingScrollOffset;
        if (i > 0) {
            if (this.mEnableScrollY && i + getHeight() <= ((AndroidScrollView) getView()).getContentHeight()) {
                ((AndroidScrollView) getView()).setScrollTo(((AndroidScrollView) getView()).getRealScrollX(), this.mPendingScrollOffset, false);
                this.mPendingScrollOffset = 0;
            } else {
                if (this.mEnableScrollY || this.mPendingScrollOffset + getWidth() > ((AndroidScrollView) getView()).getContentWidth()) {
                    return;
                }
                ((AndroidScrollView) getView()).setScrollTo(this.mPendingScrollOffset, ((AndroidScrollView) getView()).getRealScrollY(), false);
                this.mPendingScrollOffset = 0;
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        boolean z;
        if (((AndroidScrollView) this.mView).getOrientation() == 0) {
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
        if (((AndroidScrollView) this.mView).getContentWidth() != width || ((AndroidScrollView) this.mView).getContentHeight() != height) {
            onContentSizeChanged(width, height);
            ((AndroidScrollView) this.mView).setMeasuredSize(width, height);
            T t2 = this.mView;
            ((AndroidScrollView) t2).sendScrollToEdgeEvent(t2.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView));
        }
        super.measure();
    }

    @LynxProp(defaultBoolean = false, name = "android-enable-new-bounce")
    public void setEnableNewBounce(boolean z) {
        this.mEnableNewBounce = z;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setGestureDetectors(Map<Integer, GestureDetector> map) {
        super.setGestureDetectors(map);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setLowerThreshole(int i) {
        this.mLowerThreshold = i;
    }

    @LynxProp(defaultBoolean = false, name = "android-preference-consume-gesture")
    public void setPreferenceConsumeGesture(boolean z) {
        this.mPreferenceConsumeGesture = z;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollTap(boolean z) {
        this.mEnableScrollTap = z;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setUpperThreshole(int i) {
        this.mUpperThreshold = i;
    }

    public class CustomUIScrollViewAccessibilityDelegate extends AccessibilityDelegateCompat {
        public CustomUIScrollViewAccessibilityDelegate() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            boolean z;
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            int scrollRange = UIScrollView.this.getScrollRange();
            if (UIScrollView.this.mEnableScroll && scrollRange > 0) {
                z = true;
            } else {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            accessibilityEvent.setScrollX(((AndroidScrollView) UIScrollView.this.mView).getRealScrollX());
            accessibilityEvent.setScrollY(((AndroidScrollView) UIScrollView.this.mView).getRealScrollY());
            UIScrollView uIScrollView = UIScrollView.this;
            if (uIScrollView.mEnableScrollY) {
                accessibilityEvent.setMaxScrollX(((AndroidScrollView) uIScrollView.mView).getRealScrollX());
                accessibilityEvent.setMaxScrollY(scrollRange);
            } else {
                accessibilityEvent.setMaxScrollX(scrollRange);
                accessibilityEvent.setMaxScrollY(((AndroidScrollView) UIScrollView.this.mView).getRealScrollY());
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            boolean z;
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            int scrollRange = UIScrollView.this.getScrollRange();
            if (UIScrollView.this.mEnableScroll && scrollRange > 0) {
                z = true;
            } else {
                z = false;
            }
            accessibilityNodeInfoCompat.setScrollable(z);
            if (z) {
                UIScrollView uIScrollView = UIScrollView.this;
                if (uIScrollView.mEnableScrollY) {
                    if (((AndroidScrollView) uIScrollView.mView).getRealScrollY() > 0) {
                        accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                        return;
                    } else {
                        if (((AndroidScrollView) UIScrollView.this.mView).getRealScrollY() >= scrollRange) {
                            return;
                        }
                        accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                        return;
                    }
                }
                if (((AndroidScrollView) uIScrollView.mView).getRealScrollX() > 0) {
                    accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                } else {
                    if (((AndroidScrollView) UIScrollView.this.mView).getRealScrollX() >= scrollRange) {
                        return;
                    }
                    accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                }
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            int viewportSize = UIScrollView.this.getViewportSize();
            int scrollRange = UIScrollView.this.getScrollRange();
            UIScrollView uIScrollView = UIScrollView.this;
            if (!uIScrollView.mEnableScroll || scrollRange <= 0) {
                return false;
            }
            int realScrollX = ((AndroidScrollView) uIScrollView.mView).getRealScrollX();
            int realScrollY = ((AndroidScrollView) UIScrollView.this.mView).getRealScrollY();
            if (i != 4096) {
                if (i != 8192) {
                    return false;
                }
                if (UIScrollView.this.mEnableScrollY) {
                    int iMax = Math.max(realScrollY - (viewportSize / 2), 0);
                    if (iMax != realScrollY) {
                        ((AndroidScrollView) UIScrollView.this.mView).setScrollTo(0, iMax, true);
                    }
                } else {
                    int iMax2 = Math.max(realScrollX - (viewportSize / 2), 0);
                    if (iMax2 != realScrollX) {
                        ((AndroidScrollView) UIScrollView.this.mView).setScrollTo(iMax2, 0, true);
                        return true;
                    }
                }
                return true;
            }
            if (UIScrollView.this.mEnableScrollY) {
                int iMin = Math.min((viewportSize / 2) + realScrollY, scrollRange);
                if (iMin != realScrollY) {
                    ((AndroidScrollView) UIScrollView.this.mView).setScrollTo(0, iMin, true);
                }
            } else {
                int iMin2 = Math.min((viewportSize / 2) + realScrollX, scrollRange);
                if (iMin2 != realScrollX) {
                    ((AndroidScrollView) UIScrollView.this.mView).setScrollTo(iMin2, 0, true);
                    return true;
                }
            }
            return true;
        }
    }

    @LynxUIMethod
    public void autoScroll(ReadableMap readableMap) {
        ((AndroidScrollView) this.mView).autoScroll(readableMap);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void consumeGesture(boolean z) {
        ((AndroidScrollView) this.mView).consumeGesture(z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void interceptGesture(boolean z) {
        ((AndroidScrollView) this.mView).interceptGesture(z);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void scrollToIndex(int i) {
        scrollToIndexInner(i, false);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollLeft(int i) {
        setScrollLeftInner(i, true, false);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollTop(int i) {
        setScrollTopInner(i, true, false);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollX(boolean z) {
        this.mEnableScrollY = !z;
        handleScrollDirection();
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollY(boolean z) {
        this.mEnableScrollY = z;
        handleScrollDirection();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidScrollView createView(Context context) {
        final AndroidScrollView androidScrollView = new AndroidScrollView(context, this);
        androidScrollView.setOnScrollListener(new AndroidScrollView.OnScrollListener() { // from class: com.lynx.tasm.behavior.ui.scroll.UIScrollView.1
            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
            public void onScrollStart() {
                UIScrollView.this.getLynxContext().getFluencyTraceHelper().start(UIScrollView.this.getSign(), "scroll", UIScrollView.this.getScrollMonitorTag());
                UIScrollView uIScrollView = UIScrollView.this;
                if (uIScrollView.mEnableSticky) {
                    uIScrollView.onScrollSticky();
                }
                UIScrollView uIScrollView2 = UIScrollView.this;
                if (uIScrollView2.mEnableScrollStartEvent) {
                    uIScrollView2.sendCustomEvent(uIScrollView2.getScrollX(), UIScrollView.this.getScrollY(), UIScrollView.this.getScrollX(), UIScrollView.this.getScrollY(), "scrollstart");
                }
                if (UIScrollView.this.isEnableScrollMonitor()) {
                    UIScrollView.this.getLynxContext().getLynxViewClient().onScrollStart(new LynxViewClient.ScrollInfo(androidScrollView, UIScrollView.this.getTagName(), UIScrollView.this.getScrollMonitorTag()));
                }
            }

            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
            public void onScrollStop() {
                UIScrollView.this.getLynxContext().getFluencyTraceHelper().stop(UIScrollView.this.getSign());
                UIScrollView uIScrollView = UIScrollView.this;
                if (uIScrollView.mEnableScrollEndEvent) {
                    uIScrollView.sendCustomEvent(uIScrollView.getScrollX(), UIScrollView.this.getScrollY(), UIScrollView.this.getScrollX(), UIScrollView.this.getScrollY(), "scrollend");
                }
                if (UIScrollView.this.isEnableScrollMonitor() && UIScrollView.this.getLynxContext().getLynxViewClient() != null) {
                    UIScrollView.this.getLynxContext().getLynxViewClient().onScrollStop(new LynxViewClient.ScrollInfo(androidScrollView, UIScrollView.this.getTagName(), UIScrollView.this.getScrollMonitorTag()));
                }
            }

            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
            public void onFling(int i) {
                UIScrollView uIScrollView = UIScrollView.this;
                T t2 = uIScrollView.mView;
                if (t2 != 0 && uIScrollView.isEnableScrollMonitor()) {
                    UIScrollView.this.getLynxContext().getLynxViewClient().onFling(new LynxViewClient.ScrollInfo(t2, UIScrollView.this.getTagName(), UIScrollView.this.getScrollMonitorTag()));
                }
            }

            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
            public void onScrollStateChanged(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onScrollStateChanged: ");
                sb.append(i);
                LLog.i("LynxUIScrollView", StringBuilderCache.release(sb));
                UIScrollView.this.recognizeGestureInternal(i);
                UIScrollView uIScrollView = UIScrollView.this;
                Callback callback = uIScrollView.mScrollToCallback;
                if (callback != null && i == 0 && ((AndroidScrollView) uIScrollView.mView).mLastScrollState == 3) {
                    String str = uIScrollView.mScrollToCallbackInfo;
                    uIScrollView.mScrollToCallback = null;
                    uIScrollView.mScrollToCallbackInfo = "";
                    callback.invoke(0, str);
                }
            }

            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
            public void onScrollChanged(int i, int i2, int i3, int i4) {
                UIScrollView uIScrollView = UIScrollView.this;
                if (uIScrollView.mEnableSticky) {
                    uIScrollView.onScrollSticky();
                }
                UIScrollView uIScrollView2 = UIScrollView.this;
                if (uIScrollView2.mEnableScrollEvent) {
                    uIScrollView2.sendCustomEvent(i, i2, i3, i4, "scroll");
                }
                UIScrollView uIScrollView3 = UIScrollView.this;
                if (uIScrollView3.mEnableScrollToLowerEvent || uIScrollView3.mEnableScrollToUpperEvent) {
                    int iUpdateBorderStatus = uIScrollView3.updateBorderStatus(i, i2);
                    if (UIScrollView.this.mEnableScrollToLowerEvent && UIScrollView.isLower(iUpdateBorderStatus) && !UIScrollView.isLower(UIScrollView.this.mPreviousStatus)) {
                        UIScrollView uIScrollView4 = UIScrollView.this;
                        uIScrollView4.sendCustomEvent(uIScrollView4.getScrollX(), UIScrollView.this.getScrollY(), UIScrollView.this.getScrollX(), UIScrollView.this.getScrollY(), "scrolltolower");
                    } else if (UIScrollView.this.mEnableScrollToUpperEvent && UIScrollView.isUpper(iUpdateBorderStatus) && !UIScrollView.isUpper(UIScrollView.this.mPreviousStatus)) {
                        UIScrollView uIScrollView5 = UIScrollView.this;
                        uIScrollView5.sendCustomEvent(uIScrollView5.getScrollX(), UIScrollView.this.getScrollY(), UIScrollView.this.getScrollX(), UIScrollView.this.getScrollY(), "scrolltoupper");
                    }
                    UIScrollView.this.mPreviousStatus = iUpdateBorderStatus;
                }
            }
        });
        return androidScrollView;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void flingX(double d) {
        T t2 = this.mView;
        if (t2 == 0) {
            return;
        }
        ((AndroidScrollView) t2).getHScrollView().fling((int) d);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void flingY(double d) {
        T t2 = this.mView;
        if (t2 == 0) {
            return;
        }
        ((AndroidScrollView) t2).fling((int) d);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setBlockDescendantFocusability(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((AndroidScrollView) t2).setBlockDescendantFocusability(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setEnableScroll(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((AndroidScrollView) t2).setEnableScroll(z);
        }
        this.mEnableScroll = z;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setForbidFlingFocusChange(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((AndroidScrollView) t2).setForbidFlingFocusChange(z);
        }
    }

    @LynxProp(defaultBoolean = false, name = "force-can-scroll")
    public void setForceCanScroll(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((AndroidScrollView) t2).setForceCanScroll(z);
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

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void scrollByX(double d) {
        if (this.mView == 0) {
            return;
        }
        int scrollX = getScrollX();
        ((AndroidScrollView) this.mView).setScrollTo(scrollX + ((int) d), getScrollY(), false);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void scrollByY(double d) {
        if (this.mView == 0) {
            return;
        }
        ((AndroidScrollView) this.mView).setScrollTo(getScrollX(), getScrollY() + ((int) d), false);
    }

    @LynxProp(defaultBoolean = false, name = "enable-nested-scroll")
    public void setEnableNestedScroll(boolean z) {
        T t2 = this.mView;
        if (t2 == 0) {
            return;
        }
        ((NestedScrollView) t2).setNestedScrollingEnabled(z);
        if (((AndroidScrollView) this.mView).getHScrollView() != null) {
            ((AndroidScrollView) this.mView).getHScrollView().setNestedScrollingEnabled(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setEnableNewNested(boolean z) {
        T t2 = this.mView;
        if (t2 == 0) {
            return;
        }
        ((NestedScrollView) t2).setEnableNewNested(z);
        if (((AndroidScrollView) this.mView).getHScrollView() != null) {
            ((AndroidScrollView) this.mView).getHScrollView().setEnableNewNested(z);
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

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollBarEnable(boolean z) {
        try {
            ((AndroidScrollView) this.mView).setScrollBarEnable(Boolean.valueOf(z).booleanValue());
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

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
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
                    return ((AndroidScrollView) t2).getHScrollView().canScrollHorizontally(1);
                }
                return ((AndroidScrollView) t2).getHScrollView().canScrollHorizontally(-1);
            }
            return ((AndroidScrollView) t2).canScrollVertically(1);
        }
        return ((AndroidScrollView) t2).canScrollVertically(-1);
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean isAtBorder(boolean z) {
        T t2;
        if (!isEnableNewGesture() || (t2 = this.mView) == 0) {
            return false;
        }
        if (z) {
            if (((AndroidScrollView) t2).isHorizontal()) {
                return !canScroll(2);
            }
            return !canScroll(0);
        }
        if (((AndroidScrollView) t2).isHorizontal()) {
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
    public void setLynxDirection(int i) {
        boolean z;
        T t2 = this.mView;
        AndroidScrollView androidScrollView = (AndroidScrollView) t2;
        if (i != this.mLynxDirection) {
            z = true;
        } else {
            z = false;
        }
        androidScrollView.mDirectionChanged = z;
        this.mLynxDirection = i;
        if (i == 2) {
            ViewCompat.setLayoutDirection(t2, 1);
            ViewCompat.setLayoutDirection(((AndroidScrollView) this.mView).getHScrollView(), 1);
            ViewCompat.setLayoutDirection(((AndroidScrollView) this.mView).getLinearLayout(), 1);
        } else {
            ViewCompat.setLayoutDirection(t2, 0);
            ViewCompat.setLayoutDirection(((AndroidScrollView) this.mView).getHScrollView(), 0);
            ViewCompat.setLayoutDirection(((AndroidScrollView) this.mView).getLinearLayout(), 0);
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
                    ((AndroidScrollView) this.mView).setScrollTo(0, height, z);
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
            ((AndroidScrollView) this.mView).setScrollTo(width, 0, z);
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
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.1Eal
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
        if (((AndroidScrollView) t2).isHorizontal && ((AndroidScrollView) t2).getHScrollView() != null) {
            ((AndroidScrollView) this.mView).getHScrollView().scrollBy((int) f, 0);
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
    public void scrollBy(ReadableMap readableMap, final Callback callback) {
        if (callback == null) {
            return;
        }
        if (readableMap != null && readableMap.hasKey("offset")) {
            final double dDipToPx = PixelUtils.dipToPx(readableMap.getDouble("offset", 0.0d));
            UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.1Eak
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$scrollBy$0(dDipToPx, callback);
                }
            });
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

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean canConsumeGesture(float f, float f2) {
        T t2;
        if (!isEnableNewGesture() || (t2 = this.mView) == 0) {
            return false;
        }
        if (((AndroidScrollView) t2).isHorizontal()) {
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
            if (((AndroidScrollView) getView()).isHorizontal) {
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
        if (((AndroidScrollView) t2).isHorizontal) {
            ((AndroidScrollView) t2).getHScrollView().scrollBy((int) f, 0);
        } else {
            t2.scrollBy(0, (int) f2);
        }
        if (Math.abs(f) > Float.MIN_VALUE || Math.abs(f2) > Float.MIN_VALUE) {
            recognizeGesturere();
        }
        if (((AndroidScrollView) getView()).isHorizontal) {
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
        if (t2 != 0 && ((AndroidScrollView) t2).getLinearLayout() != null) {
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
                    ((AndroidScrollView) this.mView).setScrollToIndex(i);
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
            ((AndroidScrollView) this.mView).setScrollTo(0, (int) dDipToPx, z2);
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
            ((AndroidScrollView) this.mView).setScrollTo((int) dDipToPx, 0, z2);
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
            lynxBaseUI.storeKeyToNativeStorage(strConstructListStateCacheKey, Integer.valueOf(((AndroidScrollView) this.mView).getRealScrollX()));
        } else {
            lynxBaseUI.removeKeyFromNativeStorage(strConstructListStateCacheKey);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setScrollLeftInner(int i, boolean z, boolean z2) {
        int realScrollY = ((AndroidScrollView) getView()).getRealScrollY();
        if (z) {
            i = (int) PixelUtils.dipToPx(i);
        }
        if (!z2) {
            if (getWidth() + i <= ((AndroidScrollView) getView()).getContentWidth()) {
                ((AndroidScrollView) getView()).setScrollTo(i, realScrollY, false);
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
        int realScrollX = ((AndroidScrollView) getView()).getRealScrollX();
        if (z) {
            i = (int) PixelUtils.dipToPx(i);
        }
        if (!z2) {
            if (getHeight() + i <= ((AndroidScrollView) getView()).getContentHeight()) {
                ((AndroidScrollView) getView()).setScrollTo(realScrollX, i, false);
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
            int iComputeScrollDeltaToGetChildRectOnScreen = ((AndroidScrollView) this.mView).computeScrollDeltaToGetChildRectOnScreen(rect);
            if (iComputeScrollDeltaToGetChildRectOnScreen == 0) {
                return false;
            }
            T t2 = this.mView;
            ((AndroidScrollView) t2).setScrollTo(((AndroidScrollView) t2).getRealScrollX(), ((AndroidScrollView) this.mView).getRealScrollY() + iComputeScrollDeltaToGetChildRectOnScreen, z);
        } else {
            int iComputeScrollDeltaToGetChildRectOnScreen2 = ((AndroidScrollView) this.mView).getHScrollView().computeScrollDeltaToGetChildRectOnScreen(rect);
            if (iComputeScrollDeltaToGetChildRectOnScreen2 == 0) {
                return false;
            }
            T t3 = this.mView;
            ((AndroidScrollView) t3).setScrollTo(((AndroidScrollView) t3).getRealScrollX() + iComputeScrollDeltaToGetChildRectOnScreen2, ((AndroidScrollView) this.mView).getRealScrollY(), z);
        }
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void scrollInto(LynxBaseUI lynxBaseUI, boolean z, String str, String str2) {
        scrollInto(lynxBaseUI, z, str, str2, 0);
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
        if (((AndroidScrollView) this.mView).getHScrollView() != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(((AndroidScrollView) this.mView).getHScrollView(), 0);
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

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void sendCustomEvent(int i, int i2, int i3, int i4, String str) {
        LynxScrollEvent lynxScrollEventCreateScrollEvent = LynxScrollEvent.createScrollEvent(getSign(), str);
        lynxScrollEventCreateScrollEvent.setScrollParams(i, i2, ((AndroidScrollView) this.mView).getContentHeight(), ((AndroidScrollView) this.mView).getContentWidth(), i - i3, i2 - i4);
        if (getLynxContext() != null) {
            getLynxContext().getEventEmitter().sendCustomEvent(lynxScrollEventCreateScrollEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
    /* JADX WARN: Type inference failed for: r0v15, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v20, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v31, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.view.View] */
    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void scrollInto(com.lynx.tasm.behavior.ui.LynxBaseUI r6, boolean r7, java.lang.String r8, java.lang.String r9, int r10) {
        /*
            r5 = this;
            boolean r4 = r5.mEnableScrollY
            java.lang.String r3 = "end"
            java.lang.String r1 = "center"
            java.lang.String r0 = "nearest"
            r2 = 0
            if (r4 == 0) goto L79
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L12
            return
        L12:
            boolean r0 = r1.equals(r8)
            if (r0 == 0) goto L3e
            android.view.View r0 = r5.getView()
            int r1 = r0.getHeight()
            int r0 = r6.getHeight()
            int r1 = r1 - r0
            int r0 = r1 / 2
            int r3 = -r0
        L28:
            if (r6 == r5) goto L56
            int r0 = r6.getTop()
            int r3 = r3 + r0
            com.lynx.tasm.behavior.ui.LynxBaseUI r6 = r6.getParentBaseUI()
        L33:
            boolean r0 = r6 instanceof com.lynx.tasm.behavior.ui.LynxFlattenUI
            if (r0 == 0) goto L28
            com.lynx.tasm.behavior.ui.UIParent r6 = r6.getParent()
            com.lynx.tasm.behavior.ui.LynxBaseUI r6 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r6
            goto L33
        L3e:
            boolean r0 = r3.equals(r8)
            if (r0 == 0) goto L54
            android.view.View r0 = r5.getView()
            int r1 = r0.getHeight()
            int r0 = r6.getHeight()
            int r1 = r1 - r0
            int r3 = -r1
            int r3 = r3 + r10
            goto L28
        L54:
            r3 = 0
            goto L28
        L56:
            android.view.View r0 = r5.getView()
            com.lynx.tasm.behavior.ui.scroll.AndroidScrollView r0 = (com.lynx.tasm.behavior.ui.scroll.AndroidScrollView) r0
            int r1 = r0.getContentHeight()
            android.view.View r0 = r5.getView()
            int r0 = r0.getHeight()
            int r1 = r1 - r0
            int r0 = java.lang.Math.min(r3, r1)
            int r1 = java.lang.Math.max(r2, r0)
            T extends android.view.View r0 = r5.mView
            com.lynx.tasm.behavior.ui.scroll.AndroidScrollView r0 = (com.lynx.tasm.behavior.ui.scroll.AndroidScrollView) r0
            r0.setScrollTo(r2, r1, r7)
            return
        L79:
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto L80
            return
        L80:
            boolean r0 = r1.equals(r9)
            if (r0 == 0) goto Lac
            android.view.View r0 = r5.getView()
            int r1 = r0.getWidth()
            int r0 = r6.getWidth()
            int r1 = r1 - r0
            int r1 = r1 / 2
        L95:
            int r3 = -r1
        L96:
            if (r6 == r5) goto Lc2
            int r0 = r6.getLeft()
            int r3 = r3 + r0
            com.lynx.tasm.behavior.ui.LynxBaseUI r6 = r6.getParentBaseUI()
        La1:
            boolean r0 = r6 instanceof com.lynx.tasm.behavior.ui.LynxFlattenUI
            if (r0 == 0) goto L96
            com.lynx.tasm.behavior.ui.UIParent r6 = r6.getParent()
            com.lynx.tasm.behavior.ui.LynxBaseUI r6 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r6
            goto La1
        Lac:
            boolean r0 = r3.equals(r9)
            if (r0 == 0) goto Lc0
            android.view.View r0 = r5.getView()
            int r1 = r0.getWidth()
            int r0 = r6.getWidth()
            int r1 = r1 - r0
            goto L95
        Lc0:
            r3 = 0
            goto L96
        Lc2:
            android.view.View r0 = r5.getView()
            com.lynx.tasm.behavior.ui.scroll.AndroidScrollView r0 = (com.lynx.tasm.behavior.ui.scroll.AndroidScrollView) r0
            int r1 = r0.getContentWidth()
            android.view.View r0 = r5.getView()
            int r0 = r0.getWidth()
            int r1 = r1 - r0
            int r0 = java.lang.Math.min(r3, r1)
            int r1 = java.lang.Math.max(r2, r0)
            T extends android.view.View r0 = r5.mView
            com.lynx.tasm.behavior.ui.scroll.AndroidScrollView r0 = (com.lynx.tasm.behavior.ui.scroll.AndroidScrollView) r0
            r0.setScrollTo(r1, r2, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.scroll.UIScrollView.scrollInto(com.lynx.tasm.behavior.ui.LynxBaseUI, boolean, java.lang.String, java.lang.String, int):void");
    }
}
