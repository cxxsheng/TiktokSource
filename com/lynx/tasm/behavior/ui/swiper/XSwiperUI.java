package com.lynx.tasm.behavior.ui.swiper;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityWrapper;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.swiper.ViewPager;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.utils.ColorUtils;
import com.lynx.tasm.utils.PixelUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes46.dex */
public class XSwiperUI extends UISimpleView<SwiperView> {
    public static final int SELECTED_COLOR = Color.argb(255, 255, 255, 255);
    public static final int UNSELECTED_COLOR = Color.argb(89, 255, 255, 255);
    public boolean mAttachedToWindow;
    public boolean mAutoPlay;
    public ModeCarryTransformer mCarryTransformer;
    public final List<View> mChildrenList;
    public boolean mCircular;
    public boolean mCompatible;
    public int mContentHeight;
    public int mContentWidth;
    public ModeCoverFlowTransformer mCoverFlowTransformer;
    public CustomSwiperAccessibilityDelegate mDelegate;
    public int mDuration;
    public boolean mEnableChangeEvent;
    public boolean mEnableContentSizeChanged;
    public boolean mEnableScrollEnd;
    public boolean mEnableScrollStart;
    public boolean mEnableScrollToBounce;
    public boolean mEnableTransitionEvent;
    public boolean mFinishReset;
    public final Handler mHandler;
    public int mInterval;
    public boolean mIsVertical;
    public long mLastTransitionTime;
    public boolean mLayoutPropsChanged;
    public String mMode;
    public int mNextMargin;
    public int mPageMargin;
    public int mPreviousMargin;
    public Runnable mRunnable;
    public boolean mScrollBeforeDetached;
    public boolean mSmoothScroll;
    public boolean mTouchable;
    public int mTransitionThrottle;

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public boolean enableAutoClipRadius() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isAccessibilityHostUI() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isScrollContainer() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public boolean isScrollable() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public boolean needCustomLayout() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onListCellPrepareForReuse(String str, LynxBaseUI lynxBaseUI) {
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isAccessibilityDirectionVertical() {
        return this.mIsVertical;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReload() {
        super.onNodeReload();
        setCurrentIndexInner(0, false);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public View getAccessibilityHostView() {
        return ((SwiperView) this.mView).getViewPager();
    }

    public class CustomSwiperAccessibilityDelegate extends AccessibilityDelegateCompat {
        private boolean canScroll() {
            List<View> list;
            XSwiperUI xSwiperUI = XSwiperUI.this;
            if (xSwiperUI.mTouchable && ((SwiperView) xSwiperUI.mView).getViewPager() != null && (list = XSwiperUI.this.mChildrenList) != null && list.size() > 1) {
                return true;
            }
            return false;
        }

        private int getColumnCountForAccessibility() {
            List<View> list;
            if (((SwiperView) XSwiperUI.this.mView).getViewPager() == null || (list = XSwiperUI.this.mChildrenList) == null || list.isEmpty()) {
                return 1;
            }
            XSwiperUI xSwiperUI = XSwiperUI.this;
            if (xSwiperUI.mIsVertical) {
                return 1;
            }
            return xSwiperUI.mChildrenList.size();
        }

        private int getRowCountForAccessibility() {
            List<View> list;
            if (((SwiperView) XSwiperUI.this.mView).getViewPager() == null || (list = XSwiperUI.this.mChildrenList) == null || list.isEmpty()) {
                return 1;
            }
            XSwiperUI xSwiperUI = XSwiperUI.this;
            if (!xSwiperUI.mIsVertical) {
                return 1;
            }
            return xSwiperUI.mChildrenList.size();
        }

        public CustomSwiperAccessibilityDelegate() {
        }

        private boolean canScrollViewPager(ViewPager viewPager, int i) {
            if (viewPager != null) {
                if (!XSwiperUI.this.mIsVertical || !viewPager.canScrollVertically(i)) {
                    if (!XSwiperUI.this.mIsVertical && viewPager.canScrollHorizontally(i)) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            if (((SwiperView) XSwiperUI.this.mView).getViewPager() != null) {
                accessibilityEvent.setClassName(ViewPager.class.getName());
                boolean zCanScroll = canScroll();
                accessibilityEvent.setScrollable(zCanScroll);
                if (zCanScroll && accessibilityEvent.getEventType() == 4096) {
                    accessibilityEvent.setItemCount(XSwiperUI.this.mChildrenList.size());
                }
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setClassName(ViewPager.class.getName());
            boolean zCanScroll = canScroll();
            accessibilityNodeInfoCompat.setScrollable(zCanScroll);
            accessibilityNodeInfoCompat.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(getRowCountForAccessibility(), getColumnCountForAccessibility(), false, 0));
            ViewPager viewPager = ((SwiperView) XSwiperUI.this.mView).getViewPager();
            if (zCanScroll && viewPager != null) {
                if (XSwiperUI.this.mIsVertical) {
                    if (viewPager.canScrollVertically(1)) {
                        accessibilityNodeInfoCompat.addAction(4096);
                    }
                    if (viewPager.canScrollVertically(-1)) {
                        accessibilityNodeInfoCompat.addAction(8192);
                        return;
                    }
                    return;
                }
                if (viewPager.canScrollHorizontally(1)) {
                    accessibilityNodeInfoCompat.addAction(4096);
                }
                if (!viewPager.canScrollHorizontally(-1)) {
                    return;
                }
                accessibilityNodeInfoCompat.addAction(8192);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            ViewPager viewPager = ((SwiperView) XSwiperUI.this.mView).getViewPager();
            if (viewPager != null && viewPager.getCurrentIndex() != -1) {
                int currentIndex = viewPager.getCurrentIndex();
                if (i != 4096) {
                    if (i != 8192 || !canScrollViewPager(viewPager, -1)) {
                        return false;
                    }
                    XSwiperUI.this.setCurrentIndex(currentIndex - 1);
                    return true;
                }
                if (canScrollViewPager(viewPager, 1)) {
                    XSwiperUI.this.setCurrentIndex(currentIndex + 1);
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setAdapter() {
        ((SwiperView) getView()).getViewPager().setAdapter(new ViewPager.Adapter() { // from class: com.lynx.tasm.behavior.ui.swiper.XSwiperUI.3
            @Override // com.lynx.tasm.behavior.ui.swiper.ViewPager.Adapter
            public void recycle(ViewGroup viewGroup, int i, View view) {
            }

            @Override // com.lynx.tasm.behavior.ui.swiper.ViewPager.Adapter
            public int getCount() {
                return XSwiperUI.this.mChildrenList.size();
            }

            @Override // com.lynx.tasm.behavior.ui.swiper.ViewPager.Adapter
            public View get(ViewGroup viewGroup, int i) {
                return XSwiperUI.this.mChildrenList.get(i);
            }
        });
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (this.mLayoutPropsChanged) {
            applyModeInternal(false, false, true);
            this.mLayoutPropsChanged = false;
        }
        createAccessibilityDelegateIfNeeded();
    }

    private void createAccessibilityDelegateIfNeeded() {
        LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mContext.getLynxAccessibilityWrapper();
        if (lynxAccessibilityWrapper != null) {
            if (lynxAccessibilityWrapper.enableDelegate() || lynxAccessibilityWrapper.enableHelper()) {
                if (this.mDelegate == null) {
                    this.mDelegate = new CustomSwiperAccessibilityDelegate();
                }
                ViewPager viewPager = ((SwiperView) this.mView).getViewPager();
                if (viewPager != null) {
                    ViewCompat.setAccessibilityDelegate(viewPager, this.mDelegate);
                    ViewCompat.setImportantForAccessibility(viewPager, 1);
                    ViewCompat.setImportantForAccessibility(this.mView, 2);
                }
            }
        }
    }

    public static class AutoScrollTask implements Runnable {
        public CallbackRunnable _d_p;
        public WeakReference<XSwiperUI> mWeakUI;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            XSwiperUI xSwiperUI = this.mWeakUI.get();
            if (xSwiperUI != null && xSwiperUI.mAttachedToWindow && xSwiperUI.mAutoPlay) {
                ViewPager viewPager = ((SwiperView) xSwiperUI.getView()).getViewPager();
                boolean z = true;
                int currentIndex = viewPager.getCurrentIndex() + 1;
                if (currentIndex == viewPager.getTotalCount() && (xSwiperUI.mFinishReset || xSwiperUI.mCircular)) {
                    currentIndex = 0;
                } else {
                    z = false;
                }
                xSwiperUI.setIndex(viewPager, currentIndex, xSwiperUI.mSmoothScroll, z);
                xSwiperUI.mHandler.postDelayed(this, xSwiperUI.mInterval);
            }
        }

        public AutoScrollTask(XSwiperUI xSwiperUI) {
            this.mWeakUI = new WeakReference<>(xSwiperUI);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        boolean z;
        int width = getWidth();
        int height = getHeight();
        super.onLayoutUpdated();
        this.mView.setPadding(this.mPaddingLeft + this.mBorderLeftWidth, this.mPaddingTop + this.mBorderTopWidth, this.mPaddingRight + this.mBorderRightWidth, this.mPaddingBottom + this.mBorderBottomWidth);
        this.mChildrenList.clear();
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            this.mChildrenList.add(((LynxUI) it.next()).getView());
        }
        setAdapter();
        ((SwiperView) this.mView).setIsRtl(isRtl());
        if (getOverflow() != 0) {
            ((ViewGroup) this.mView).setClipChildren(false);
        }
        boolean z2 = true;
        if (this.mContentWidth != width) {
            z = true;
        } else {
            z = false;
        }
        if (this.mContentHeight == height) {
            z2 = false;
        }
        applyModeInternal(z, z2, false);
        if (this.mContentWidth != width || this.mContentHeight != height) {
            onContentSizeChanged(width, height);
            this.mContentWidth = width;
            this.mContentHeight = height;
        }
    }

    @LynxProp(defaultBoolean = false, name = "finish-reset")
    public void setFinishReset(boolean z) {
        this.mFinishReset = z;
    }

    @LynxProp(defaultInt = 5000, name = "interval")
    public void setInterval(int i) {
        this.mInterval = i;
    }

    @LynxProp(defaultBoolean = false, name = "scroll-before-detached")
    public void setScrollBeforeDetached(boolean z) {
        this.mScrollBeforeDetached = z;
    }

    @LynxProp(defaultInt = 0, name = "transition-throttle")
    public void setTransitionThrottle(int i) {
        this.mTransitionThrottle = i;
    }

    @LynxProp(defaultBoolean = true, name = "compatible")
    public void setCompatible(boolean z) {
        this.mCompatible = z;
        this.mLayoutPropsChanged = true;
    }

    @LynxProp(defaultInt = 0, name = "current")
    public void setCurrentIndex(int i) {
        setCurrentIndexInner(i, this.mSmoothScroll);
    }

    @LynxProp(name = "max-x-scale")
    public void setMaxXScale(double d) {
        this.mCarryTransformer.setMaxScaleX((float) d);
    }

    @LynxProp(name = "max-y-scale")
    public void setMaxYScale(double d) {
        this.mCarryTransformer.setMaxScaleY((float) d);
    }

    @LynxProp(name = "min-x-scale")
    public void setMinXScale(double d) {
        this.mCarryTransformer.setMinScaleX((float) d);
    }

    @LynxProp(name = "min-y-scale")
    public void setMinYScale(double d) {
        this.mCarryTransformer.setMinScaleY((float) d);
    }

    @LynxProp(name = "mode")
    public void setMode(String str) {
        this.mMode = str;
        this.mLayoutPropsChanged = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(defaultFloat = 0.3f, name = "bounce-begin-threshold")
    public void setBounceBeginThreshold(float f) {
        ((SwiperView) getView()).getViewPager().setBounceBeginThreshold(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(defaultInt = LivePhotoEditExperiments.DEFAULT, name = "bounce-duration")
    public void setBounceDuration(int i) {
        ((SwiperView) getView()).getViewPager().setBounceDuration(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(defaultFloat = 0.3f, name = "bounce-end-threshold")
    public void setBounceEndThreshold(float f) {
        ((SwiperView) getView()).getViewPager().setBounceEndThreshold(f);
    }

    @LynxProp(defaultBoolean = false, name = "circular")
    public void setCircular(boolean z) {
        this.mCircular = z;
        ((SwiperView) this.mView).getViewPager().setLoop(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(defaultBoolean = false, name = "enable-bounce")
    public void setEnableBounce(boolean z) {
        ((SwiperView) getView()).getViewPager().setEnableBounce(z);
    }

    @LynxProp(defaultBoolean = false, name = "enable-nested-child")
    public void setEnableNestedChild(boolean z) {
        ViewPager viewPager = ((SwiperView) this.mView).getViewPager();
        if (viewPager != null) {
            viewPager.setEnableNestedChild(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(defaultBoolean = true, name = "enable-vice-loop")
    public void setEnableViceLoop(boolean z) {
        ((SwiperView) getView()).getViewPager().setEnableViceLoop(z);
    }

    @LynxProp(defaultBoolean = false, name = "force-can-scroll")
    public void setForceCanScroll(boolean z) {
        ((SwiperView) this.mView).getViewPager().setForceCanScroll(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(defaultBoolean = true, name = "handle-gesture")
    public void setHandleGesture(boolean z) {
        ((SwiperView) getView()).getViewPager().setHandleGesture(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(defaultBoolean = false, name = "ignore-layout-update")
    public void setIgnoreLayoutUpdate(boolean z) {
        ((SwiperView) getView()).getViewPager().setIgnoreLayoutUpdate(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(defaultBoolean = false, name = "indicator-dots")
    public void setIndicator(boolean z) {
        ((SwiperView) getView()).enableIndicator(z);
    }

    @LynxProp(defaultBoolean = false, name = "keep-item-view")
    public void setKeepItemView(boolean z) {
        ((SwiperView) this.mView).getViewPager().setKeepItemView(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(defaultBoolean = false, name = "touchable")
    public void setTouchable(boolean z) {
        this.mTouchable = z;
        ((SwiperView) getView()).getViewPager().setTouchable(z);
    }

    @LynxProp(defaultBoolean = false, name = "autoplay")
    public void setAutoPlay(boolean z) {
        this.mAutoPlay = z;
        QmiHandler.removeCallbacks2(this.mHandler, this.mRunnable);
        if (this.mAutoPlay) {
            this.mHandler.postDelayed(this.mRunnable, this.mInterval);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "indicator-active-color")
    public void setIndicatorActiveColor(String str) {
        int i;
        try {
            i = ColorUtils.parse(str);
        } catch (Exception unused) {
            i = SELECTED_COLOR;
        }
        ((SwiperView) getView()).setSelectedColor(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "indicator-color")
    public void setIndicatorColor(String str) {
        int i;
        try {
            i = ColorUtils.parse(str);
        } catch (Exception unused) {
            i = UNSELECTED_COLOR;
        }
        ((SwiperView) getView()).setUnSelectedColor(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLynxDirection(int i) {
        super.setLynxDirection(i);
        if (i != 2 && i != 2) {
            ((SwiperView) getView()).setIsRtl(false);
        } else {
            ((SwiperView) getView()).setIsRtl(true);
        }
        this.mLayoutPropsChanged = true;
    }

    @LynxProp(defaultFloat = 0.0f, name = "norm-translation-factor")
    public void setNormalTranslationFactor(double d) {
        if (d <= 1.0d && d >= -1.0d) {
            this.mCarryTransformer.setNormTranslationFactor((float) d);
            this.mLayoutPropsChanged = true;
        }
    }

    @LynxProp(defaultBoolean = false, name = "vertical")
    public void setVertical(boolean z) {
        if (z) {
            ((SwiperView) this.mView).setOrientation(1);
        } else {
            ((SwiperView) this.mView).setOrientation(0);
        }
        this.mIsVertical = z;
        this.mLayoutPropsChanged = true;
    }

    private int getContentSize(boolean z) {
        int width;
        int borderRightWidth;
        if (z) {
            width = ((getHeight() - getPaddingTop()) - getPaddingBottom()) - getBorderTopWidth();
            borderRightWidth = getBorderBottomWidth();
        } else {
            width = ((getWidth() - getPaddingLeft()) - getPaddingRight()) - getBorderLeftWidth();
            borderRightWidth = getBorderRightWidth();
        }
        return width - borderRightWidth;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public SwiperView createView(Context context) {
        final SwiperView swiperView = new SwiperView(context);
        swiperView.getViewPager().addPageScrollListener(new ViewPager.OnPageScrollListener() { // from class: com.lynx.tasm.behavior.ui.swiper.XSwiperUI.1
            public boolean mNeedRestartAutoPlay;

            @Override // com.lynx.tasm.behavior.ui.swiper.ViewPager.OnPageScrollListener
            public void onPageScrollEnd(int i) {
                XSwiperUI xSwiperUI = XSwiperUI.this;
                if (xSwiperUI.mEnableScrollEnd) {
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(xSwiperUI.getSign(), "scrollend");
                    lynxDetailEvent.addDetail("current", Integer.valueOf(i));
                    if (XSwiperUI.this.getLynxContext() != null) {
                        XSwiperUI.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                    }
                }
            }

            @Override // com.lynx.tasm.behavior.ui.swiper.ViewPager.OnPageScrollListener
            public void onPageScrollStart(int i, boolean z) {
                XSwiperUI xSwiperUI = XSwiperUI.this;
                if (xSwiperUI.mEnableScrollStart) {
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(xSwiperUI.getSign(), "scrollstart");
                    lynxDetailEvent.addDetail("current", Integer.valueOf(i));
                    lynxDetailEvent.addDetail("isDragged", Boolean.valueOf(z));
                    if (XSwiperUI.this.getLynxContext() != null) {
                        XSwiperUI.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                    }
                }
            }

            @Override // com.lynx.tasm.behavior.ui.swiper.ViewPager.OnPageScrollListener
            public void onPageScrollStateChanged(int i, int i2) {
                XSwiperUI xSwiperUI = XSwiperUI.this;
                if (xSwiperUI.mAutoPlay) {
                    if (i2 == 1) {
                        this.mNeedRestartAutoPlay = true;
                        QmiHandler.removeCallbacks2(xSwiperUI.mHandler, xSwiperUI.mRunnable);
                    } else {
                        if (!this.mNeedRestartAutoPlay) {
                            return;
                        }
                        this.mNeedRestartAutoPlay = false;
                        QmiHandler.removeCallbacks2(xSwiperUI.mHandler, xSwiperUI.mRunnable);
                        XSwiperUI xSwiperUI2 = XSwiperUI.this;
                        xSwiperUI2.mHandler.postDelayed(xSwiperUI2.mRunnable, xSwiperUI2.mInterval);
                    }
                }
            }

            @Override // com.lynx.tasm.behavior.ui.swiper.ViewPager.OnPageScrollListener
            public void onScrollToBounce(boolean z, boolean z2) {
                XSwiperUI xSwiperUI = XSwiperUI.this;
                if (xSwiperUI.mEnableScrollToBounce) {
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(xSwiperUI.getSign(), "scrolltobounce");
                    lynxDetailEvent.addDetail("isToBegin", Boolean.valueOf(z));
                    lynxDetailEvent.addDetail("isToEnd", Boolean.valueOf(z2));
                    if (XSwiperUI.this.getLynxContext() != null) {
                        XSwiperUI.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                    }
                }
            }

            @Override // com.lynx.tasm.behavior.ui.swiper.ViewPager.OnPageScrollListener
            public void onPageChange(int i, int i2, boolean z) {
                ((SwiperView) XSwiperUI.this.mView).setSelected(i2);
                XSwiperUI xSwiperUI = XSwiperUI.this;
                if (xSwiperUI.mEnableChangeEvent && !z) {
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(xSwiperUI.getSign(), "change");
                    lynxDetailEvent.addDetail("current", Integer.valueOf(i2));
                    if (XSwiperUI.this.getLynxContext() != null) {
                        XSwiperUI.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                    }
                }
            }

            @Override // com.lynx.tasm.behavior.ui.swiper.ViewPager.OnPageScrollListener
            public void onPageScrolling(int i, boolean z, float f, float f2) {
                XSwiperUI.this.recognizeGesturere();
                if (XSwiperUI.this.mEnableTransitionEvent) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    XSwiperUI xSwiperUI = XSwiperUI.this;
                    long j = jCurrentTimeMillis - xSwiperUI.mLastTransitionTime;
                    int i2 = xSwiperUI.mTransitionThrottle;
                    if (i2 > 0 && j <= i2) {
                        return;
                    }
                    xSwiperUI.mLastTransitionTime = jCurrentTimeMillis;
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(xSwiperUI.getSign(), "transition");
                    lynxDetailEvent.addDetail("current", Integer.valueOf(swiperView.getViewPager().getCurrentIndex()));
                    lynxDetailEvent.addDetail("isDragged", Boolean.valueOf(z));
                    lynxDetailEvent.addDetail("dx", Float.valueOf(PixelUtils.pxToDip(f)));
                    lynxDetailEvent.addDetail("dy", Float.valueOf(PixelUtils.pxToDip(f2)));
                    if (XSwiperUI.this.getLynxContext() != null) {
                        XSwiperUI.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                    }
                }
            }
        });
        swiperView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.lynx.tasm.behavior.ui.swiper.XSwiperUI.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                XSwiperUI xSwiperUI = XSwiperUI.this;
                xSwiperUI.mAttachedToWindow = true;
                if (xSwiperUI.mAutoPlay) {
                    QmiHandler.removeCallbacks2(xSwiperUI.mHandler, xSwiperUI.mRunnable);
                    XSwiperUI xSwiperUI2 = XSwiperUI.this;
                    xSwiperUI2.mHandler.postDelayed(xSwiperUI2.mRunnable, xSwiperUI2.mInterval);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                XSwiperUI xSwiperUI = XSwiperUI.this;
                if (xSwiperUI.mScrollBeforeDetached && ((SwiperView) xSwiperUI.mView).getViewPager().mTriggerEvent) {
                    ((SwiperView) XSwiperUI.this.mView).getViewPager().scrollToFinalPositionDirectly();
                }
                XSwiperUI xSwiperUI2 = XSwiperUI.this;
                xSwiperUI2.mAttachedToWindow = false;
                QmiHandler.removeCallbacks2(xSwiperUI2.mHandler, xSwiperUI2.mRunnable);
            }
        });
        LLog.i("LynxSwiperUI", "create Android NewSwiperView");
        return swiperView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI instanceof LynxUI) {
            this.mChildren.remove(lynxBaseUI);
            this.mChildrenList.remove(((LynxUI) lynxBaseUI).getView());
            setAdapter();
            ((SwiperView) getView()).removeIndicator();
            applyModeInternal(false, false, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(defaultInt = LivePhotoEditExperiments.DEFAULT, name = "duration")
    public void setDuration(int i) {
        this.mDuration = i;
        if (this.mSmoothScroll) {
            ((SwiperView) getView()).getViewPager().setAnimDuration(i);
        } else {
            ((SwiperView) getView()).getViewPager().setAnimDuration(0);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.mEnableChangeEvent = map.containsKey("change");
            this.mEnableScrollStart = map.containsKey("scrollstart");
            this.mEnableScrollEnd = map.containsKey("scrollend");
            this.mEnableTransitionEvent = map.containsKey("transition");
            this.mEnableScrollToBounce = map.containsKey("scrolltobounce");
            this.mEnableContentSizeChanged = map.containsKey("contentsizechanged");
        }
    }

    @LynxProp(name = "next-margin")
    public void setNextMargin(Dynamic dynamic) {
        if (dynamic.getType() != ReadableType.String) {
            return;
        }
        String strAsString = dynamic.asString();
        if (strAsString.endsWith("px") || strAsString.endsWith("rpx")) {
            int pxWithDisplayMetrics = (int) UnitUtils.toPxWithDisplayMetrics(strAsString, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, getLynxContext().getScreenMetrics());
            if (pxWithDisplayMetrics < 0) {
                pxWithDisplayMetrics = -1;
            }
            this.mNextMargin = pxWithDisplayMetrics;
            this.mLayoutPropsChanged = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "orientation")
    public void setOrientation(String str) {
        if ("vertical".equals(str)) {
            this.mIsVertical = true;
            ((SwiperView) getView()).setOrientation(1);
        } else if ("horizontal".equals(str)) {
            this.mIsVertical = false;
            ((SwiperView) getView()).setOrientation(0);
        }
        this.mLayoutPropsChanged = true;
    }

    @LynxProp(name = "page-margin")
    public void setPageMargin(Dynamic dynamic) {
        if (dynamic.getType() == ReadableType.String) {
            String strAsString = dynamic.asString();
            if (strAsString.endsWith("px") || strAsString.endsWith("rpx")) {
                int pxWithDisplayMetrics = (int) UnitUtils.toPxWithDisplayMetrics(strAsString, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, getLynxContext().getScreenMetrics());
                if (pxWithDisplayMetrics <= 0) {
                    pxWithDisplayMetrics = 0;
                }
                this.mPageMargin = pxWithDisplayMetrics;
                this.mLayoutPropsChanged = true;
            }
        }
    }

    @LynxProp(name = "previous-margin")
    public void setPreviousMargin(Dynamic dynamic) {
        if (dynamic.getType() != ReadableType.String) {
            return;
        }
        String strAsString = dynamic.asString();
        if (strAsString.endsWith("px") || strAsString.endsWith("rpx")) {
            int pxWithDisplayMetrics = (int) UnitUtils.toPxWithDisplayMetrics(strAsString, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, getLynxContext().getScreenMetrics());
            if (pxWithDisplayMetrics < 0) {
                pxWithDisplayMetrics = -1;
            }
            this.mPreviousMargin = pxWithDisplayMetrics;
            this.mLayoutPropsChanged = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(defaultBoolean = true, name = "smooth-scroll")
    public void setSmoothScroll(boolean z) {
        this.mSmoothScroll = z;
        if (z) {
            ((SwiperView) getView()).getViewPager().setAnimDuration(this.mDuration);
        } else {
            ((SwiperView) getView()).getViewPager().setAnimDuration(0);
        }
    }

    public XSwiperUI(Context context) {
        super(context);
        this.mMode = LiveAudienceAvatarConfig.DEFAULT;
        this.mContentWidth = -1;
        this.mContentHeight = -1;
        this.mPageMargin = -1;
        this.mNextMargin = -1;
        this.mPreviousMargin = -1;
        this.mSmoothScroll = true;
        this.mInterval = 5000;
        this.mDuration = LivePhotoEditExperiments.DEFAULT;
        this.mCompatible = true;
        this.mTouchable = true;
        this.mCoverFlowTransformer = new ModeCoverFlowTransformer();
        this.mCarryTransformer = new ModeCarryTransformer();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "XSwiperUI_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mChildrenList = new ArrayList();
        this.mRunnable = new AutoScrollTask(this);
        this.mDelegate = null;
    }

    public XSwiperUI(LynxContext lynxContext) {
        super(lynxContext);
        this.mMode = LiveAudienceAvatarConfig.DEFAULT;
        this.mContentWidth = -1;
        this.mContentHeight = -1;
        this.mPageMargin = -1;
        this.mNextMargin = -1;
        this.mPreviousMargin = -1;
        this.mSmoothScroll = true;
        this.mInterval = 5000;
        this.mDuration = LivePhotoEditExperiments.DEFAULT;
        this.mCompatible = true;
        this.mTouchable = true;
        this.mCoverFlowTransformer = new ModeCoverFlowTransformer();
        this.mCarryTransformer = new ModeCarryTransformer();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "XSwiperUI_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mChildrenList = new ArrayList();
        this.mRunnable = new AutoScrollTask(this);
        this.mDelegate = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCurrentIndexInner(int i, boolean z) {
        ViewPager viewPager = ((SwiperView) getView()).getViewPager();
        if (viewPager.getChildCount() > 0) {
            viewPager.setPendingCurrentIndex(i, z);
            setIndex(viewPager, i, z, false);
        } else {
            viewPager.setPendingCurrentIndex(i, false);
        }
    }

    private boolean setOffsetIfNeeded(ViewPager viewPager, int i) {
        int i2 = this.mPreviousMargin;
        int i3 = this.mNextMargin;
        int i4 = this.mPageMargin;
        int i5 = (((i - i2) - i3) - i4) - i4;
        if (!this.mCompatible) {
            i5 = (i - i2) - i3;
        }
        if (i2 >= 0 && i3 >= 0 && i5 > 0) {
            viewPager.setPageSize(i5);
            int i6 = this.mPreviousMargin;
            int i7 = this.mPageMargin + i6;
            if (this.mCompatible) {
                i6 = i7;
            }
            if (isRtl() && !this.mIsVertical) {
                viewPager.setOffset(-i6, false);
                return false;
            }
            viewPager.setOffset(i6, false);
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        if (lynxBaseUI instanceof LynxUI) {
            this.mChildren.add(i, lynxBaseUI);
            lynxBaseUI.setParent(this);
            this.mChildrenList.add(i, ((LynxUI) lynxBaseUI).getView());
            setAdapter();
            ((SwiperView) getView()).addIndicator();
            applyModeInternal(false, false, true);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public void onListCellAppear(String str, UIList uIList) {
        int iIntValue;
        super.onListCellPrepareForReuse(str, uIList);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strConstructListStateCacheKey = constructListStateCacheKey(getTagName(), str, getIdSelector());
        if (uIList.nativeListStateCache.containsKey(strConstructListStateCacheKey)) {
            iIntValue = ((Integer) uIList.nativeListStateCache.get(strConstructListStateCacheKey)).intValue();
        } else {
            iIntValue = -1;
        }
        setCurrentIndexInner(iIntValue, false);
    }

    private void onContentSizeChanged(float f, float f2) {
        if (this.mEnableContentSizeChanged && this.mContext.getScreenMetrics() != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "contentsizechanged");
            lynxDetailEvent.addDetail("contentWidth", Float.valueOf(PixelUtils.pxToDip(f)));
            lynxDetailEvent.addDetail("contentHeight", Float.valueOf(PixelUtils.pxToDip(f2)));
            if (getLynxContext() != null) {
                getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public void scrollTo(ReadableMap readableMap, Callback callback) {
        ViewPager viewPager = ((SwiperView) getView()).getViewPager();
        if (viewPager != null && viewPager.getAdapter() != null) {
            int i = readableMap.getInt("index", -1);
            boolean z = readableMap.getBoolean("smooth", this.mSmoothScroll);
            int i2 = !readableMap.getString("direction", "end").equals("begin") ? 1 : 0;
            if (viewPager.getChildCount() == 0) {
                callback.invoke(1, "Check failed when invoking scrollTo method: no swiper item added to viewpager");
                return;
            } else if (i >= 0 && i < viewPager.getTotalCount()) {
                setIndexImpl(viewPager, i, z, i2);
                callback.invoke(0);
                return;
            } else {
                callback.invoke(4, "Check failed when invoking scrollTo method: index < 0 or index >= data count");
                return;
            }
        }
        callback.invoke(1, "Check failed when invoking scrollTo method: viewPager == null || adapter == null");
    }

    public XSwiperUI(LynxContext lynxContext, Object obj) {
        super(lynxContext, obj);
        this.mMode = LiveAudienceAvatarConfig.DEFAULT;
        this.mContentWidth = -1;
        this.mContentHeight = -1;
        this.mPageMargin = -1;
        this.mNextMargin = -1;
        this.mPreviousMargin = -1;
        this.mSmoothScroll = true;
        this.mInterval = 5000;
        this.mDuration = LivePhotoEditExperiments.DEFAULT;
        this.mCompatible = true;
        this.mTouchable = true;
        this.mCoverFlowTransformer = new ModeCoverFlowTransformer();
        this.mCarryTransformer = new ModeCarryTransformer();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "XSwiperUI_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mChildrenList = new ArrayList();
        this.mRunnable = new AutoScrollTask(this);
        this.mDelegate = null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onListCellDisAppear(String str, LynxBaseUI lynxBaseUI, boolean z) {
        super.onListCellDisAppear(str, lynxBaseUI, z);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strConstructListStateCacheKey = constructListStateCacheKey(getTagName(), str, getIdSelector());
        if (z) {
            lynxBaseUI.storeKeyToNativeStorage(strConstructListStateCacheKey, Integer.valueOf(((SwiperView) this.mView).getViewPager().getCurrentIndex()));
        } else {
            lynxBaseUI.removeKeyFromNativeStorage(strConstructListStateCacheKey);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void applyModeInternal(boolean r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.swiper.XSwiperUI.applyModeInternal(boolean, boolean, boolean):void");
    }

    private void setIndexImpl(ViewPager viewPager, int i, boolean z, int i2) {
        int totalCount = viewPager.getTotalCount();
        if (i >= 0 && i < totalCount) {
            viewPager.setCurrentIndex(i, z, i2);
        }
    }

    public void setIndex(ViewPager viewPager, int i, boolean z, boolean z2) {
        int totalCount = viewPager.getTotalCount();
        int currentIndex = viewPager.getCurrentIndex();
        int i2 = 0;
        if (this.mCircular) {
            if (i == 0 && currentIndex == totalCount - 1) {
                if (totalCount > 2 || z2) {
                    i2 = 1;
                }
                setIndexImpl(viewPager, i, z, i2);
                return;
            }
            if (i == totalCount - 1 && currentIndex == 0) {
                if (totalCount <= 2) {
                    i2 = 1;
                }
                setIndexImpl(viewPager, i, z, i2);
                return;
            }
        }
        if (i >= currentIndex) {
            i2 = 1;
        }
        setIndexImpl(viewPager, i, z, i2);
    }
}
