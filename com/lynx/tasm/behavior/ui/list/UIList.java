package com.lynx.tasm.behavior.ui.list;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityWrapper;
import com.lynx.tasm.behavior.ui.accessibility.LynxNodeProvider;
import com.lynx.tasm.behavior.ui.list.FactoredPagerSnapHelper;
import com.lynx.tasm.behavior.ui.list.ListLayoutManager;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.lynx.tasm.behavior.ui.utils.LynxUIHelper;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.featurecount.LynxFeatureCounter;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.arena.GestureArenaManager;
import com.lynx.tasm.gesture.detector.GestureDetector;
import com.lynx.tasm.gesture.handler.BaseGestureHandler;
import com.lynx.tasm.utils.DeviceUtils;
import com.lynx.tasm.utils.PixelUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class UIList extends AbsLynxList<RecyclerView> implements GestureArenaMember {
    public static boolean DEBUG = false;
    public static int ITEM_HOLDER_TYPE_CLEAR = 1;
    public static int ITEM_HOLDER_TYPE_DEFAULT = 0;
    public static int ITEM_HOLDER_TYPE_KEEP = 2;
    public Map<String, HashSet<String>> initialFlushPropCache;
    public UIListAdapter mAdapter;
    public AppearEventCourier mAppearEventCourier;
    public boolean mAutoMeasure;
    public int mAutoRatePerFrame;
    public boolean mAutoStopOnBounds;
    public int mColumnCount;
    public ArrayList<String> mComponentAccessibilityOrder;
    public ViewGroup mContainerView;
    public int mCrossAxisGap;
    public HashMap<String, ArrayList<LynxNodeProvider.LynxCustomNodeInfo>> mCustomNodeMap;
    public boolean mEnableAsyncList;
    public boolean mEnableFocusSearch;
    public boolean mEnableGapItemDecoration;
    public boolean mEnableItemPrefetch;
    public boolean mEnableOverflow;
    public boolean mEnableRTL;
    public boolean mEnableScroll;
    public boolean mEnableSizeCache;
    public boolean mEnableStrictScrollable;
    public FactoredPagerSnapHelper mFactorSnapHelper;
    public boolean mFiberArch;
    public Choreographer.FrameCallback mFrameCallback;
    public GapItemDecoration mGapItemDecoration;
    public boolean mIgnoreAttachForBinding;
    public int mInitialScrollIndex;
    public int mItemHolderType;
    public ListEventManager mListEventManager;
    public ReadableMap mListNoDiffInfo;
    public ReadableMap mListPlatformInfo;
    public ListScroller mListScroller;
    public ListStickyManager mListStickyManager;
    public String mListType;
    public int mMainAxisGap;
    public float mMaxFlingVelocityPercent;
    public boolean mNeedLayoutComplete;
    public boolean mNeedUpdateLayoutManager;
    public boolean mNewArch;
    public boolean mNewScrollTop;
    public boolean mPendingOldStickCategory;
    public int mPendingStickyOffset;
    public int mPreloadBufferCount;
    public ListPreloadCache mPreloadCache;
    public RecyclerView.OnScrollListener mPreloadListener;
    public int mScrollIndex;
    public SnapHelper mSnapHelper;
    public boolean mStackFromEnd;
    public boolean mStart;
    public boolean mTriggerStickyLayout;
    public boolean mUpperLowerSwitch;
    public boolean mVerticalOrientation;
    public Map<String, Object> nativeListStateCache;
    public boolean noInvalidate;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isAccessibilityHostUI() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isScrollContainer() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void sendCustomEvent(int i, int i2, int i3, int i4, String str) {
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setCacheQueueRatio(Dynamic dynamic) {
    }

    public void setInitialRows(Dynamic dynamic) {
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setScrollStateChangeEventThrottle(String str) {
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setScrollX(Dynamic dynamic) {
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setScrollY(Dynamic dynamic) {
    }

    public UIListAdapter getAdapter() {
        return this.mAdapter;
    }

    public ArrayList<String> getComponentAccessibilityOrder() {
        return this.mComponentAccessibilityOrder;
    }

    public View getContainer() {
        return this.mContainerView;
    }

    public HashMap<String, ArrayList<LynxNodeProvider.LynxCustomNodeInfo>> getCustomNodeMap() {
        return this.mCustomNodeMap;
    }

    public boolean getUpperLowerSwitch() {
        return this.mUpperLowerSwitch;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isAccessibilityDirectionVertical() {
        return this.mVerticalOrientation;
    }

    public boolean isVertical() {
        return this.mVerticalOrientation;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.gesture.GestureArenaMember
    public Map<Integer, BaseGestureHandler> getGestureHandlers() {
        return super.getGestureHandlers();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerView getRecyclerView() {
        return (RecyclerView) getView();
    }

    @LynxUIMethod
    public void removeStickyView() {
        ListStickyManager listStickyManager = this.mListStickyManager;
        if (listStickyManager != null) {
            listStickyManager.resetStickyView();
        }
    }

    public static class PrivateRecyclerView extends RecyclerView {
        public Boolean mConsumeGesture;
        public ScrollContainerDrawHelper mDrawHelper;
        public boolean mEnableOverflow;
        public Boolean mInterceptGesture;
        public boolean mIsDownEventHandled;
        public boolean mPreferenceConsumeGesture;
        public boolean mTouchScroll;
        public WeakReference<LynxContext> mWeakContext;
        public WeakReference<UIList> mWeakUIList;

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return com_lynx_tasm_behavior_ui_list_UIList$PrivateRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_lynx_tasm_behavior_ui_list_UIList$PrivateRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            LLog.i("UIList", "PrivateRecyclerView onAttachedToWindow");
            super.onAttachedToWindow();
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            LLog.i("UIList", "PrivateRecyclerView onDetachedFromWindow");
            super.onDetachedFromWindow();
        }

        @Override // android.view.View
        public void computeScroll() {
            GestureArenaManager gestureArenaManager;
            super.computeScroll();
            UIList uIList = this.mWeakUIList.get();
            if (uIList != null && uIList.isEnableNewGesture() && (gestureArenaManager = uIList.getGestureArenaManager()) != null) {
                gestureArenaManager.computeScroll();
            }
        }

        public void setEnableOverflow(boolean z) {
            this.mEnableOverflow = z;
        }

        public void setTouchScroll(boolean z) {
            this.mTouchScroll = z;
        }

        public void interceptGesture(boolean z) {
            this.mInterceptGesture = Boolean.valueOf(z);
        }

        private boolean isInterceptGestureNotNull(UIList uIList) {
            if (uIList.isEnableNewGesture() && this.mInterceptGesture != null) {
                return true;
            }
            return false;
        }

        private boolean isNotIncludeNativeGesture(UIList uIList) {
            if (uIList.isEnableNewGesture() && !uIList.getIncludeNativeGesture()) {
                return true;
            }
            return false;
        }

        public void consumeGesture(boolean z) {
            this.mConsumeGesture = Boolean.valueOf(z);
            if (z) {
                this.mIsDownEventHandled = false;
            }
        }

        @Override // android.view.View
        public void setClipBounds(Rect rect) {
            if (!this.mEnableOverflow) {
                super.setClipBounds(rect);
            } else {
                this.mDrawHelper.setUiBound(rect);
            }
        }

        private void detectNestedScroll(boolean z) {
            WeakReference<LynxContext> weakReference = this.mWeakContext;
            if (weakReference != null && this.mWeakUIList != null) {
                LynxContext lynxContext = weakReference.get();
                UIList uIList = this.mWeakUIList.get();
                if (z && lynxContext != null && uIList != null) {
                    lynxContext.onGestureRecognized(uIList);
                }
            }
        }

        private boolean isNeedInterceptGesture(UIList uIList) {
            if (isInterceptGestureNotNull(uIList) && this.mInterceptGesture.booleanValue()) {
                return true;
            }
            return false;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            if (!this.mEnableOverflow) {
                super.dispatchDraw(canvas);
                return;
            }
            Path clipPath = this.mDrawHelper.getClipPath(this);
            int iSave = canvas.save();
            if (clipPath != null) {
                canvas.clipPath(clipPath);
            }
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }

        @Override // android.view.View
        public boolean canScrollHorizontally(int i) {
            UIList uIList = this.mWeakUIList.get();
            if (uIList != null && uIList.mEnableStrictScrollable) {
                if (i < 0) {
                    if (uIList.findFirstCompleteLyListItem() == 0) {
                        return false;
                    }
                    return super.canScrollHorizontally(i);
                }
                if (i > 0) {
                    if (uIList.findLastCompleteLyListItem() >= getAdapter().getItemCount() - 1) {
                        return false;
                    }
                    return super.canScrollHorizontally(i);
                }
            }
            return super.canScrollHorizontally(i);
        }

        @Override // android.view.View
        public boolean canScrollVertically(int i) {
            UIList uIList = this.mWeakUIList.get();
            if (uIList != null && uIList.mEnableStrictScrollable) {
                if (i < 0) {
                    if (uIList.findFirstCompleteLyListItem() == 0) {
                        return false;
                    }
                    return super.canScrollVertically(i);
                }
                if (i > 0) {
                    int iFindLastCompleteLyListItem = uIList.findLastCompleteLyListItem();
                    if (getAdapter() != null) {
                        if (iFindLastCompleteLyListItem >= getAdapter().getItemCount() - 1) {
                            return false;
                        }
                        return super.canScrollVertically(i);
                    }
                }
            }
            return super.canScrollVertically(i);
        }

        public boolean com_lynx_tasm_behavior_ui_list_UIList$PrivateRecyclerView__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
            if (this.mPreferenceConsumeGesture) {
                requestDisallowInterceptTouchEvent(true);
            }
            UIList uIList = this.mWeakUIList.get();
            if (uIList == null) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            if (isNotIncludeNativeGesture(uIList) || isConsumeGesture(uIList, motionEvent)) {
                return false;
            }
            if (isNeedInterceptGesture(uIList)) {
                return this.mInterceptGesture.booleanValue();
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            UIList uIList = this.mWeakUIList.get();
            if (uIList == null) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (uIList.isEnableNewGesture()) {
                if (Boolean.FALSE.equals(this.mConsumeGesture)) {
                    return true;
                }
                if (motionEvent.getActionMasked() == 2 && this.mConsumeGesture != null && !this.mIsDownEventHandled) {
                    motionEvent.setAction(0);
                    this.mIsDownEventHandled = true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }

        public boolean com_lynx_tasm_behavior_ui_list_UIList$PrivateRecyclerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
            UIList uIList = this.mWeakUIList.get();
            if (uIList == null) {
                return super.onTouchEvent(motionEvent);
            }
            if (isNotIncludeNativeGesture(uIList) || isConsumeGesture(uIList, motionEvent)) {
                return false;
            }
            if (isInterceptGestureNotNull(uIList)) {
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else {
                    if (motionEvent.getAction() == 2) {
                        getParent().requestDisallowInterceptTouchEvent(this.mInterceptGesture.booleanValue());
                        boolean zBooleanValue = this.mInterceptGesture.booleanValue();
                        if (!this.mInterceptGesture.booleanValue()) {
                            return super.onTouchEvent(motionEvent);
                        }
                        return zBooleanValue;
                    }
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.mInterceptGesture = null;
                    }
                }
            }
            if (!this.mTouchScroll) {
                return true;
            }
            return super.onTouchEvent(motionEvent);
        }

        private boolean isConsumeGesture(UIList uIList, MotionEvent motionEvent) {
            Boolean bool;
            if (uIList.isEnableNewGesture() && (bool = this.mConsumeGesture) != null && !bool.booleanValue() && motionEvent.getActionMasked() != 0) {
                return true;
            }
            return false;
        }

        public PrivateRecyclerView(Context context, UIList uIList) {
            super(context);
            this.mTouchScroll = true;
            this.mDrawHelper = new ScrollContainerDrawHelper();
            this.mConsumeGesture = null;
            this.mInterceptGesture = null;
            this.mIsDownEventHandled = true;
            if (context != null && (context instanceof LynxContext)) {
                this.mWeakContext = new WeakReference<>(context);
                this.mWeakUIList = new WeakReference<>(uIList);
            }
        }

        public static boolean com_lynx_tasm_behavior_ui_list_UIList$PrivateRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(PrivateRecyclerView privateRecyclerView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(privateRecyclerView.com_lynx_tasm_behavior_ui_list_UIList$PrivateRecyclerView__onInterceptTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZIZ(zBooleanValue, motionEvent, privateRecyclerView);
                    }
                } catch (Exception unused) {
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        public static boolean com_lynx_tasm_behavior_ui_list_UIList$PrivateRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PrivateRecyclerView privateRecyclerView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(privateRecyclerView.com_lynx_tasm_behavior_ui_list_UIList$PrivateRecyclerView__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, privateRecyclerView);
                    }
                } catch (Exception unused) {
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
        public View focusSearch(View view, int i) {
            WeakReference<UIList> weakReference = this.mWeakUIList;
            if (weakReference != null && weakReference.get() != null && !this.mWeakUIList.get().mEnableFocusSearch && (i == 130 || i == 33)) {
                return view;
            }
            return super.focusSearch(view, i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView
        public boolean fling(int i, int i2) {
            UIList uIList = this.mWeakUIList.get();
            if (uIList == null) {
                super.fling(i, i2);
            }
            float f = uIList.mMaxFlingVelocityPercent;
            if (f > 0.0f && f < 1.0f) {
                if (uIList.mVerticalOrientation) {
                    i2 = (int) MathUtils.clamp(i2, (-getMaxFlingVelocity()) * uIList.mMaxFlingVelocityPercent, getMaxFlingVelocity() * uIList.mMaxFlingVelocityPercent);
                } else {
                    i = (int) MathUtils.clamp(i, (-getMaxFlingVelocity()) * uIList.mMaxFlingVelocityPercent, getMaxFlingVelocity() * uIList.mMaxFlingVelocityPercent);
                }
            }
            return super.fling(i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
        public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
            LynxAccessibilityWrapper lynxAccessibilityWrapper;
            WeakReference<LynxContext> weakReference = this.mWeakContext;
            if (weakReference != null && weakReference.get() != null && (lynxAccessibilityWrapper = this.mWeakContext.get().getLynxAccessibilityWrapper()) != null && lynxAccessibilityWrapper.enableDelegate()) {
                return super.requestChildRectangleOnScreen(view, rect, false);
            }
            return super.requestChildRectangleOnScreen(view, rect, z);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, androidx.core.view.NestedScrollingChild
        public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
            boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2);
            detectNestedScroll(zDispatchNestedPreScroll);
            return zDispatchNestedPreScroll;
        }

        @Override // androidx.recyclerview.widget.RecyclerView, androidx.core.view.NestedScrollingChild2
        public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
            boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
            detectNestedScroll(zDispatchNestedPreScroll);
            return zDispatchNestedPreScroll;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Rect getBoundRectForOverflow() {
        if (!this.mEnableOverflow) {
            return super.getBoundRectForOverflow();
        }
        return super.getClipBounds();
    }

    public int getCrossAxisGap() {
        if (this.mEnableGapItemDecoration) {
            return 0;
        }
        return this.mCrossAxisGap;
    }

    public int getMainAxisGap() {
        if (this.mEnableGapItemDecoration) {
            return 0;
        }
        return this.mMainAxisGap;
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public int getMemberScrollX() {
        if (isVertical()) {
            return 0;
        }
        return this.mListEventManager.getScrollOffset();
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public int getMemberScrollY() {
        if (isVertical()) {
            return this.mListEventManager.getScrollOffset();
        }
        return 0;
    }

    @LynxUIMethod
    public void initCache() {
        ListPreloadCache listPreloadCache = this.mPreloadCache;
        if (listPreloadCache != null) {
            listPreloadCache.clear();
            this.mPreloadCache.initCache();
        }
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public void onInvalidate() {
        T t2;
        if (isEnableNewGesture() && (t2 = this.mView) != 0) {
            ViewCompat.postInvalidateOnAnimation(t2);
        }
    }

    private boolean isNeedRenderComponents() {
        if (isAsyncThreadStrategy()) {
            if (this.mNewArch) {
                return this.mEnableAsyncList;
            }
            return false;
        }
        return true;
    }

    private void reportException() {
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null && lynxContext.getLynxView() != null) {
            this.mContext.handleLynxError(new LynxError(220207, "Multi thread strategy can not be used by default.", "Please set the attribute of enable-async-list to true at LynxSDK 2.10+ .", "error"));
        }
    }

    public void autoScroll() {
        this.mFrameCallback = new Choreographer.FrameCallback() { // from class: com.lynx.tasm.behavior.ui.list.UIList.5
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
            @Override // android.view.Choreographer.FrameCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void doFrame(long r5) {
                /*
                    r4 = this;
                    com.lynx.tasm.behavior.ui.list.UIList r1 = com.lynx.tasm.behavior.ui.list.UIList.this
                    int r0 = r1.mAutoRatePerFrame
                    r2 = 1
                    r3 = 0
                    if (r0 <= 0) goto Le
                    boolean r0 = r1.canScroll(r2)
                    if (r0 != 0) goto L1b
                Le:
                    com.lynx.tasm.behavior.ui.list.UIList r1 = com.lynx.tasm.behavior.ui.list.UIList.this
                    int r0 = r1.mAutoRatePerFrame
                    if (r0 >= 0) goto L58
                    r0 = -1
                    boolean r0 = r1.canScroll(r0)
                    if (r0 == 0) goto L58
                L1b:
                    com.lynx.tasm.behavior.ui.list.UIList r1 = com.lynx.tasm.behavior.ui.list.UIList.this
                    boolean r0 = r1.mVerticalOrientation
                    if (r0 == 0) goto L4a
                    android.view.View r1 = r1.getView()
                    androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
                    com.lynx.tasm.behavior.ui.list.UIList r0 = com.lynx.tasm.behavior.ui.list.UIList.this
                    int r0 = r0.mAutoRatePerFrame
                    r1.scrollBy(r3, r0)
                L2e:
                    com.lynx.tasm.behavior.ui.list.UIList r1 = com.lynx.tasm.behavior.ui.list.UIList.this
                    boolean r0 = r1.mStart
                    if (r0 == 0) goto L5a
                    if (r2 != 0) goto L3a
                    boolean r0 = r1.mAutoStopOnBounds
                    if (r0 != 0) goto L5a
                L3a:
                    android.view.Choreographer$FrameCallback r0 = r1.mFrameCallback
                    if (r0 == 0) goto L49
                    android.view.Choreographer r1 = android.view.Choreographer.getInstance()
                    com.lynx.tasm.behavior.ui.list.UIList r0 = com.lynx.tasm.behavior.ui.list.UIList.this
                    android.view.Choreographer$FrameCallback r0 = r0.mFrameCallback
                    r1.postFrameCallback(r0)
                L49:
                    return
                L4a:
                    android.view.View r1 = r1.getView()
                    androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
                    com.lynx.tasm.behavior.ui.list.UIList r0 = com.lynx.tasm.behavior.ui.list.UIList.this
                    int r0 = r0.mAutoRatePerFrame
                    r1.scrollBy(r0, r3)
                    goto L2e
                L58:
                    r2 = 0
                    goto L2e
                L5a:
                    r1.removeFrameCallback()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.list.UIList.AnonymousClass5.doFrame(long):void");
            }
        };
        Choreographer.getInstance().postFrameCallback(this.mFrameCallback);
    }

    public boolean isPartOnLayoutThreadStrategy() {
        LynxContext lynxContext = this.mContext;
        if (lynxContext == null || lynxContext.getLynxView() == null || this.mContext.getLynxView().getThreadStrategyForRendering() != ThreadStrategyForRendering.PART_ON_LAYOUT) {
            return false;
        }
        return true;
    }

    public void removeFrameCallback() {
        if (this.mFrameCallback != null) {
            Choreographer.getInstance().removeFrameCallback(this.mFrameCallback);
            this.mFrameCallback = null;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public void requestLayout() {
        ((RecyclerView) this.mView).requestLayout();
        if (!this.mView.isLayoutRequested()) {
            final T t2 = this.mView;
            TimonTransmit.android_view_View_post(t2, new Runnable() { // from class: com.lynx.tasm.behavior.ui.list.UIList.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    t2.requestLayout();
                }
            });
        }
    }

    private void setClipChildrenInternal() {
        if (!this.mEnableOverflow) {
            return;
        }
        ViewGroup viewGroup = this.mContainerView;
        if (viewGroup == null) {
            viewGroup = (ViewGroup) this.mView;
        }
        ViewParent parent = viewGroup.getParent();
        if (getOverflow() != 0) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).setClipChildren(false);
            }
            ViewGroup viewGroup2 = this.mContainerView;
            if (viewGroup2 != null) {
                viewGroup2.setClipChildren(false);
            }
        }
        if (this.mOverflow != 0) {
            this.mView.setOverScrollMode(2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        if (this.mPreloadListener != null) {
            ((RecyclerView) getView()).removeOnScrollListener(this.mPreloadListener);
        }
        ListPreloadCache listPreloadCache = this.mPreloadCache;
        if (listPreloadCache != null) {
            listPreloadCache.destroy();
        }
        super.destroy();
        removeFrameCallback();
        this.nativeListStateCache.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int findFirstCompleteLyListItem() {
        int i;
        if (getView() != 0) {
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) getView()).getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                return ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition();
            }
            if (!(layoutManager instanceof StaggeredGridLayoutManager) || (i = this.mColumnCount) <= 0) {
                return -1;
            }
            int[] iArr = new int[i];
            ((StaggeredGridLayoutManager) layoutManager).findFirstCompletelyVisibleItemPositions(iArr);
            int iMin = iArr[0];
            for (int i2 = 1; i2 < this.mColumnCount; i2++) {
                iMin = Math.min(iMin, iArr[i2]);
            }
            return iMin;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int findFirstListItem() {
        int i;
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) getView()).getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        }
        if ((layoutManager instanceof StaggeredGridLayoutManager) && (i = this.mColumnCount) > 0) {
            int[] iArr = new int[i];
            ((StaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPositions(iArr);
            int iMin = iArr[0];
            for (int i2 = 1; i2 < this.mColumnCount; i2++) {
                iMin = Math.min(iMin, iArr[i2]);
            }
            return iMin;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int findLastCompleteLyListItem() {
        int iMax = -1;
        if (getView() != 0) {
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) getView()).getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                return ((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
            }
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                int i = this.mColumnCount;
                if (i <= 0) {
                    return -1;
                }
                int[] iArr = new int[i];
                ((StaggeredGridLayoutManager) layoutManager).findLastCompletelyVisibleItemPositions(iArr);
                for (int i2 = 0; i2 < this.mColumnCount; i2++) {
                    iMax = Math.max(iMax, iArr[i2]);
                }
            }
        }
        return iMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int findLastListItem() {
        int i;
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) getView()).getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        }
        int iMax = -1;
        if (!(layoutManager instanceof StaggeredGridLayoutManager) || (i = this.mColumnCount) <= 0) {
            return -1;
        }
        int[] iArr = new int[i];
        ((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(iArr);
        for (int i2 = 0; i2 < this.mColumnCount; i2++) {
            iMax = Math.max(iMax, iArr[i2]);
        }
        return iMax;
    }

    public void initNodeInfo() {
        Iterator<ArrayList<LynxNodeProvider.LynxCustomNodeInfo>> it = this.mCustomNodeMap.values().iterator();
        while (it.hasNext()) {
            Iterator<LynxNodeProvider.LynxCustomNodeInfo> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().invalid();
            }
        }
    }

    public boolean isAsyncThreadStrategy() {
        LynxContext lynxContext = this.mContext;
        if (lynxContext == null || lynxContext.getLynxView() == null) {
            return false;
        }
        if (this.mContext.getEnableAutoConcurrency()) {
            return this.mEnableAsyncList;
        }
        ThreadStrategyForRendering threadStrategyForRendering = this.mContext.getLynxView().getThreadStrategyForRendering();
        if (threadStrategyForRendering != ThreadStrategyForRendering.MOST_ON_TASM && threadStrategyForRendering != ThreadStrategyForRendering.MULTI_THREADS) {
            return false;
        }
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void layoutChildren() {
        if (this.mTriggerStickyLayout && this.mContainerView != null) {
            UIComponent stickyTopComponent = this.mListStickyManager.getStickyTopComponent();
            if (stickyTopComponent != null) {
                stickyTopComponent.performLayoutChildrenUI();
            }
            UIComponent stickyBottomComponent = this.mListStickyManager.getStickyBottomComponent();
            if (stickyBottomComponent != null) {
                stickyBottomComponent.performLayoutChildrenUI();
            }
        }
        super.layoutChildren();
    }

    public void onLayoutCompleted() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLayoutCompleted ");
        sb.append(this.mAdapter.mViewNames.size());
        LLog.i("UIList", StringBuilderCache.release(sb));
        if (this.mNeedLayoutComplete && ((ViewGroup) this.mView).getChildCount() > 0) {
            this.mListEventManager.sendLayoutCompleteEvent(this.mAdapter.mViewNames);
            this.mNeedLayoutComplete = false;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingTop + this.mBorderTopWidth;
        int i2 = this.mPaddingBottom + this.mBorderBottomWidth;
        int i3 = this.mPaddingLeft + this.mBorderLeftWidth;
        int i4 = this.mPaddingRight + this.mBorderRightWidth;
        if (1 == this.mView.getLayoutDirection()) {
            this.mView.setPadding(i4, i, i3, i2);
        } else {
            this.mView.setPadding(i3, i, i4, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPreBufferListener() {
        if (this.mPreloadBufferCount > 0) {
            if (this.mPreloadListener == null) {
                this.mPreloadListener = new RecyclerView.OnScrollListener() { // from class: com.lynx.tasm.behavior.ui.list.UIList.8
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                        super.onScrolled(recyclerView, i, i2);
                        if (UIList.this.getAdapter() != null && UIList.this.getAdapter().shouldInitCache) {
                            ListPreloadCache listPreloadCache = UIList.this.mPreloadCache;
                            if (listPreloadCache != null) {
                                listPreloadCache.initCache();
                            }
                            UIList.this.getAdapter().shouldInitCache = false;
                        }
                    }
                };
                ((RecyclerView) getView()).addOnScrollListener(this.mPreloadListener);
                return;
            }
            return;
        }
        ListPreloadCache listPreloadCache = this.mPreloadCache;
        if (listPreloadCache == null) {
            return;
        }
        listPreloadCache.clear();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        TraceEvent.beginSection("UIList.layout");
        ViewGroup viewGroup = this.mContainerView;
        if (viewGroup == null) {
            viewGroup = (ViewGroup) this.mView;
        }
        if (!viewGroup.isLayoutRequested()) {
            TraceEvent.endSection("UIList.layout");
            return;
        }
        layoutChildren();
        ViewGroup viewGroup2 = this.mContainerView;
        if (viewGroup2 != null) {
            viewGroup2.layout(getLeft(), getTop(), getLeft() + getWidth(), getTop() + getHeight());
        } else {
            ((ViewGroup) this.mView).layout(getLeft(), getTop(), getLeft() + getWidth(), getTop() + getHeight());
        }
        setClipChildrenInternal();
        ViewCompat.setClipBounds(this.mView, getBoundRectForOverflow());
        this.mAppearEventCourier.onListLayout();
        TraceEvent.endSection("UIList.layout");
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        int iMakeMeasureSpec;
        TraceEvent.beginSection("UIList.measure");
        ViewGroup viewGroup = this.mContainerView;
        if (viewGroup == null) {
            viewGroup = (ViewGroup) this.mView;
        }
        if (!viewGroup.isLayoutRequested()) {
            TraceEvent.endSection("UIList.measure");
            return;
        }
        measureChildren();
        setLayoutParamsInternal();
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824);
        if (this.mAutoMeasure) {
            if (DEBUG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UIList autoMeasure maxHeight ");
                sb.append(this.mMaxHeight);
                LLog.i("UIList", StringBuilderCache.release(sb));
            }
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) this.mMaxHeight, Integer.MIN_VALUE);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824);
        }
        ViewGroup viewGroup2 = this.mContainerView;
        if (viewGroup2 != null) {
            viewGroup2.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        }
        this.mView.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        this.mAdapter.mDiffResultConsumed = true;
        TraceEvent.endSection("UIList.measure");
    }

    public void updateGapItemDecorationIfNeed() {
        boolean z;
        T t2 = this.mView;
        if (t2 != 0 && ((RecyclerView) t2).getLayoutManager() != null) {
            if (this.mEnableGapItemDecoration) {
                if (this.mGapItemDecoration == null) {
                    GapItemDecoration gapItemDecoration = new GapItemDecoration();
                    this.mGapItemDecoration = gapItemDecoration;
                    ((RecyclerView) this.mView).addItemDecoration(gapItemDecoration);
                }
                this.mGapItemDecoration.setIsVertical(isVertical());
                GapItemDecoration gapItemDecoration2 = this.mGapItemDecoration;
                if (this.mEnableRTL && isRtl()) {
                    z = true;
                } else {
                    z = false;
                }
                gapItemDecoration2.setIsRTL(z);
                this.mGapItemDecoration.setColumnCount(this.mColumnCount);
                this.mGapItemDecoration.setMainAxisGap(this.mMainAxisGap);
                this.mGapItemDecoration.setCrossAxisGap(this.mCrossAxisGap);
                ((RecyclerView) this.mView).invalidateItemDecorations();
                return;
            }
            GapItemDecoration gapItemDecoration3 = this.mGapItemDecoration;
            if (gapItemDecoration3 == null) {
                return;
            }
            ((RecyclerView) this.mView).removeItemDecoration(gapItemDecoration3);
            return;
        }
        LLog.e("UIList", "Fail to update gap item decoration because mView == null or LayoutManager == null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.recyclerview.widget.LinearLayoutManager, com.lynx.tasm.behavior.ui.list.ListLayoutManager$ListGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.recyclerview.widget.LinearLayoutManager, com.lynx.tasm.behavior.ui.list.ListLayoutManager$ListLinearLayoutManager] */
    private void updateLayoutMangerIfNeeded() {
        ListLayoutManager.ListStaggeredGridLayoutManager listStaggeredGridLayoutManager;
        if (this.mNeedUpdateLayoutManager) {
            getAdapter().initItemHeightData();
            new WeakReference(this);
            if (TextUtils.equals(this.mListType, "single")) {
                ?? listLinearLayoutManager = new ListLayoutManager.ListLinearLayoutManager(this.mContext, this);
                listLinearLayoutManager.setOrientation(this.mVerticalOrientation ? 1 : 0);
                listStaggeredGridLayoutManager = listLinearLayoutManager;
                if (!this.mEnableItemPrefetch) {
                    listLinearLayoutManager.setInitialPrefetchItemCount(0);
                    listStaggeredGridLayoutManager = listLinearLayoutManager;
                }
            } else if (TextUtils.equals(this.mListType, "flow")) {
                ?? listGridLayoutManager = new ListLayoutManager.ListGridLayoutManager(this.mContext, this.mColumnCount, getCrossAxisGap(), this);
                listGridLayoutManager.setOrientation(this.mVerticalOrientation ? 1 : 0);
                listStaggeredGridLayoutManager = listGridLayoutManager;
                if (!this.mEnableItemPrefetch) {
                    listGridLayoutManager.setInitialPrefetchItemCount(0);
                    listStaggeredGridLayoutManager = listGridLayoutManager;
                }
            } else if (TextUtils.equals(this.mListType, "waterfall")) {
                ListLayoutManager.ListStaggeredGridLayoutManager listStaggeredGridLayoutManager2 = new ListLayoutManager.ListStaggeredGridLayoutManager(this.mColumnCount, getCrossAxisGap(), 1, this);
                listStaggeredGridLayoutManager2.setOrientation(this.mVerticalOrientation ? 1 : 0);
                listStaggeredGridLayoutManager = listStaggeredGridLayoutManager2;
            } else {
                listStaggeredGridLayoutManager = null;
            }
            ListStickyManager listStickyManager = this.mListStickyManager;
            if (listStickyManager != null) {
                listStickyManager.clear();
            }
            if (!this.mEnableItemPrefetch && listStaggeredGridLayoutManager != null) {
                listStaggeredGridLayoutManager.setItemPrefetchEnabled(false);
            }
            if (this.mPreloadCache != null) {
                ((RecyclerView) this.mView).setItemViewCacheSize(0);
            }
            ((RecyclerView) this.mView).setLayoutManager(listStaggeredGridLayoutManager);
        }
        this.mNeedUpdateLayoutManager = false;
        if (((RecyclerView) this.mView).getLayoutManager() instanceof ListLayoutManager.ListLinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ((RecyclerView) this.mView).getLayoutManager();
            boolean stackFromEnd = linearLayoutManager.getStackFromEnd();
            boolean z = this.mStackFromEnd;
            if (stackFromEnd != z) {
                linearLayoutManager.setStackFromEnd(z);
            }
        }
        if (((RecyclerView) this.mView).getLayoutManager() instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) ((RecyclerView) this.mView).getLayoutManager();
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.lynx.tasm.behavior.ui.list.UIList.4
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    if (!UIList.this.mAdapter.isFullSpan(i) || UIList.this.mColumnCount <= 1) {
                        return 1;
                    }
                    return gridLayoutManager.getSpanCount();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        boolean z;
        int size;
        ListEventManager listEventManager;
        super.onPropsUpdated();
        boolean z2 = false;
        if (this.noInvalidate) {
            this.noInvalidate = false;
            return;
        }
        if (((RecyclerView) this.mView).getAdapter() == null) {
            ((RecyclerView) this.mView).setAdapter(this.mAdapter);
        }
        if (!isNeedRenderComponents()) {
            reportException();
            return;
        }
        if (this.mNewArch) {
            this.mAdapter.isAsync = isAsyncThreadStrategy();
            int i = this.mScrollIndex;
            if (i >= 0 && i < this.mAdapter.getItemCount()) {
                ((RecyclerView) getView()).scrollToPosition(this.mScrollIndex);
                this.mScrollIndex = -1;
            }
            ReadableMap readableMap = this.mListNoDiffInfo;
            if (readableMap != null) {
                this.mAdapter.updateListActionInfo(readableMap);
                this.mListNoDiffInfo = null;
            } else if (this.mListPlatformInfo instanceof ReadableMap) {
                if (this.mPreloadBufferCount > 0 && isAsyncThreadStrategy()) {
                    if (this.mPreloadCache == null) {
                        this.mPreloadCache = new ListPreloadCache(this, this.mPreloadBufferCount);
                    }
                    setPreBufferListener();
                }
                this.mAdapter.updateChildrenInfo((JavaOnlyMap) this.mListPlatformInfo);
                this.mListPlatformInfo = null;
            }
        } else {
            this.mAdapter.updateChildrenInfo(getPlatformInfo());
        }
        updateLayoutMangerIfNeeded();
        if (this.mEnableRTL && isRtl()) {
            z = true;
        } else {
            z = false;
        }
        setReverseLayout(z);
        JavaOnlyArray javaOnlyArray = this.mAdapter.mViewNames;
        if (javaOnlyArray == null) {
            size = 0;
        } else {
            size = javaOnlyArray.size();
        }
        int i2 = this.mInitialScrollIndex;
        if (size > i2 && i2 > -1) {
            this.mListScroller.scrollToPositionInner(i2);
            this.mInitialScrollIndex = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPropsUpdated viewNames ");
        sb.append(size);
        LLog.i("UIList", StringBuilderCache.release(sb));
        if (this.mListEventManager.isLayoutCompleteEnable()) {
            if (!this.mFiberArch || this.mView.isLayoutRequested()) {
                z2 = true;
            }
            this.mNeedLayoutComplete = z2;
        }
        ListStickyManager listStickyManager = this.mListStickyManager;
        if (listStickyManager != null) {
            listStickyManager.flushStickyComponent();
            this.mListStickyManager.setUseOldStickCategory(this.mPendingOldStickCategory);
        }
        this.mListScroller.setVerticalOrientation(isVertical());
        if (this.mUpperLowerSwitch && (listEventManager = this.mListEventManager) != null) {
            listEventManager.resetScrollBorderStatus();
        }
        updateGapItemDecorationIfNeed();
    }

    @LynxProp(defaultBoolean = false, name = "enable-rtl")
    public void enableRtl(boolean z) {
        this.mEnableRTL = z;
    }

    public void setAdapter(UIListAdapter uIListAdapter) {
        this.mAdapter = uIListAdapter;
    }

    @LynxProp(defaultBoolean = false, name = "android-ignore-attach-for-binding")
    public void setAndroidIgnoreAttachForBinding(boolean z) {
        this.mIgnoreAttachForBinding = z;
    }

    public void setAppearEventCourier(AppearEventCourier appearEventCourier) {
        this.mAppearEventCourier = appearEventCourier;
    }

    @LynxProp(defaultBoolean = false, name = "enable-async-list")
    public void setEnableAsyncList(boolean z) {
        this.mEnableAsyncList = z;
    }

    @LynxProp(defaultBoolean = true, name = "android-enable-focus-search")
    public void setEnableFocusSearch(boolean z) {
        this.mEnableFocusSearch = z;
    }

    @LynxProp(defaultBoolean = false, name = "android-enable-gap-item-decoration")
    public void setEnableGapItemDecoration(boolean z) {
        this.mEnableGapItemDecoration = z;
    }

    @LynxProp(defaultBoolean = true, name = "android-enable-item-prefetch")
    public void setEnableItemPrefetch(boolean z) {
        this.mEnableItemPrefetch = z;
    }

    @LynxProp(defaultBoolean = false, name = "enable-size-cache")
    public void setEnableSizeCache(boolean z) {
        this.mEnableSizeCache = z;
    }

    @LynxProp(defaultBoolean = false, name = "android-enable-strict-scrollable")
    public void setEnableStrictScrollable(boolean z) {
        this.mEnableStrictScrollable = z;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setGestureDetectors(Map<Integer, GestureDetector> map) {
        super.setGestureDetectors(map);
    }

    @LynxProp(defaultBoolean = false, name = "android-new-scroll-top")
    public void setListNewScrollTopSwitch(boolean z) {
        this.mNewScrollTop = z;
    }

    @LynxProp(defaultBoolean = true, name = "use-old-sticky")
    public void setListOldStickySwitch(boolean z) {
        this.mPendingOldStickCategory = z;
    }

    @LynxProp(defaultDouble = 1.0d, name = "max-fling-velocity-percent")
    public void setMaxFlingVelocityPercent(float f) {
        this.mMaxFlingVelocityPercent = f;
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setNoInvalidate(boolean z) {
        this.noInvalidate = z;
    }

    @LynxProp(defaultInt = -1, name = "scroll-index")
    public void setScrollIndex(int i) {
        this.mScrollIndex = i;
    }

    @LynxProp(defaultBoolean = false, name = "android-stack-from-end")
    public void setStackFromEnd(boolean z) {
        this.mStackFromEnd = z;
    }

    @LynxProp(defaultBoolean = false, name = "android-trigger-sticky-layout")
    public void setTriggerStickyLayout(boolean z) {
        this.mTriggerStickyLayout = z;
    }

    @LynxProp(defaultBoolean = false, name = "scroll-upper-lower-switch")
    public void setUpperLowerSwitch(boolean z) {
        this.mUpperLowerSwitch = z;
    }

    @LynxProp(defaultBoolean = true, name = "vertical-orientation")
    public void setVerticalOrientation(boolean z) {
        this.mVerticalOrientation = z;
    }

    private void setReverseLayout(boolean z) {
        this.mView.setLayoutDirection(z ? 1 : 0);
    }

    public RecyclerView createRecyclerView(Context context) {
        return new PrivateRecyclerView(context, this);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeKeyFromNativeStorage(String str) {
        Map<String, Object> map = this.nativeListStateCache;
        if (map != null) {
            map.remove(str);
        }
    }

    @LynxProp(customType = "false", name = "auto-measure")
    public void setAutoMeasure(Dynamic dynamic) {
        this.mAutoMeasure = ListEventManager.dynamicToBoolean(dynamic, false);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setComponentInitMeasure(boolean z) {
        UIListAdapter uIListAdapter = this.mAdapter;
        if (uIListAdapter != null) {
            uIListAdapter.mComponentInitMeasure = z;
        }
    }

    @LynxProp(defaultBoolean = false, name = "enable-disappear")
    public void setEnableDisappear(boolean z) {
        this.mAppearEventCourier.setDisappear(z);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setInitialScrollIndex(Dynamic dynamic) {
        this.mInitialScrollIndex = ListEventManager.dynamicToInt(dynamic, -1);
    }

    @LynxProp(defaultInt = 0, name = "item-holder-type")
    public void setItemHolderType(Dynamic dynamic) {
        this.mItemHolderType = ListEventManager.dynamicToInt(dynamic, 0);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setLowerThreshold(Dynamic dynamic) {
        this.mListEventManager.setLowerThreshold(dynamic);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setLowerThresholdItemCount(Dynamic dynamic) {
        this.mListEventManager.setLowerThresholdItemCount(dynamic);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setMainAxisGap(float f) {
        this.mMainAxisGap = Math.round(f);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setNeedVisibleCells(boolean z) {
        this.mListEventManager.mNeedsVisibleCells = z;
    }

    @LynxProp(defaultBoolean = false, name = "enable-new-exposure-strategy")
    public void setNewAppear(boolean z) {
        this.mAppearEventCourier.setNewAppear(z);
    }

    @LynxProp(defaultInt = 0, name = "preload-buffer-count")
    public void setPreloadBufferCount(Dynamic dynamic) {
        this.mPreloadBufferCount = ListEventManager.dynamicToInt(dynamic, 0);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setScrollEnable(Dynamic dynamic) {
        this.mEnableScroll = ListEventManager.dynamicToBoolean(dynamic, true);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setScrollEventThrottle(Dynamic dynamic) {
        this.mListEventManager.setScrollEventThrottle(dynamic);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setUpperThreshold(Dynamic dynamic) {
        this.mListEventManager.setUpperThreshold(dynamic);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setUpperThresholdItemCount(Dynamic dynamic) {
        this.mListEventManager.setUpperThresholdItemCount(dynamic);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void consumeGesture(boolean z) {
        T t2 = this.mView;
        if (t2 instanceof PrivateRecyclerView) {
            ((PrivateRecyclerView) t2).consumeGesture(z);
        }
    }

    @LynxProp(defaultBoolean = true, name = "enable-nested-scroll")
    public void enableNestedScroll(boolean z) {
        T t2 = this.mView;
        if (t2 == 0) {
            return;
        }
        ((RecyclerView) t2).setNestedScrollingEnabled(z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Object getValueFromNativeStorage(String str) {
        Map<String, Object> map = this.nativeListStateCache;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void interceptGesture(boolean z) {
        T t2 = this.mView;
        if (t2 instanceof PrivateRecyclerView) {
            ((PrivateRecyclerView) t2).interceptGesture(z);
        }
    }

    public void scrollToPosition(ReadableMap readableMap) {
        scrollToPosition(readableMap, new Callback() { // from class: com.lynx.tasm.behavior.ui.list.UIList.6
            @Override // com.lynx.react.bridge.Callback
            public void invoke(Object... objArr) {
            }
        });
    }

    @LynxProp(defaultBoolean = false, name = "android-enable-overflow")
    public void setEnableOverflow(boolean z) {
        this.mEnableOverflow = z;
        T t2 = this.mView;
        if (t2 instanceof PrivateRecyclerView) {
            ((PrivateRecyclerView) t2).setEnableOverflow(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        this.mListEventManager.setEvents(map);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setInternalCellAppearNotification(boolean z) {
        super.setInternalCellAppearNotification(z);
        UIListAdapter uIListAdapter = this.mAdapter;
        if (uIListAdapter != null) {
            uIListAdapter.setInternalCellAppearNotification(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setInternalCellDisappearNotification(boolean z) {
        super.setInternalCellDisappearNotification(z);
        UIListAdapter uIListAdapter = this.mAdapter;
        if (uIListAdapter != null) {
            uIListAdapter.setInternalCellDisappearNotification(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setInternalCellPrepareForReuseNotification(boolean z) {
        super.setInternalCellPrepareForReuseNotification(z);
        UIListAdapter uIListAdapter = this.mAdapter;
        if (uIListAdapter != null) {
            uIListAdapter.setInternalCellPrepareForReuseNotification(z);
        }
    }

    @LynxProp(name = "list-platform-info")
    public void setListPlatformInfo(ReadableMap readableMap) {
        this.mNewArch = true;
        this.mListPlatformInfo = readableMap;
        this.mListNoDiffInfo = null;
        this.mFiberArch = false;
    }

    @LynxProp(defaultBoolean = false, name = "android-preference-consume-gesture")
    public void setPreferenceConsumeGesture(boolean z) {
        T t2 = this.mView;
        if (t2 instanceof PrivateRecyclerView) {
            ((PrivateRecyclerView) t2).mPreferenceConsumeGesture = z;
        }
    }

    @LynxProp(name = "update-list-info")
    public void updateListActionInfo(ReadableMap readableMap) {
        this.mNewArch = true;
        this.mListNoDiffInfo = readableMap;
        this.mListPlatformInfo = null;
        this.mFiberArch = true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
    public boolean canScroll(int i) {
        if (this.mVerticalOrientation) {
            return getView().canScrollVertically(i);
        }
        return getView().canScrollHorizontally(i);
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean isAtBorder(boolean z) {
        if (!isEnableNewGesture()) {
            return false;
        }
        if (z) {
            return !canScroll(-1);
        }
        return !canScroll(1);
    }

    @LynxProp(customType = "true", name = "android-diffable")
    public void setDiffable(Dynamic dynamic) {
        if (((RecyclerView) this.mView).getAdapter() == null) {
            this.mAdapter.setHasStableIds(!ListEventManager.dynamicToBoolean(dynamic, true));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setEnableSticky(Dynamic dynamic) {
        if (ListEventManager.dynamicToBoolean(dynamic, false) && this.mContainerView == null) {
            ListStickyManager listStickyManager = new ListStickyManager(this);
            this.mListStickyManager = listStickyManager;
            this.mContainerView = listStickyManager.getContainer();
            this.mListStickyManager.setStickyOffset(this.mPendingStickyOffset);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setListType(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "single";
        }
        if (!TextUtils.equals(str, this.mListType)) {
            this.mNeedUpdateLayoutManager = true;
            this.mListType = str;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setShouldRequestStateRestore(boolean z) {
        super.setInternalCellAppearNotification(z);
        UIListAdapter uIListAdapter = this.mAdapter;
        if (uIListAdapter != null) {
            uIListAdapter.setInternalCellAppearNotification(z);
            this.mAdapter.setInternalCellDisappearNotification(z);
            this.mAdapter.setInternalCellPrepareForReuseNotification(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setStickyOffset(Dynamic dynamic) {
        int iDipToPx = (int) PixelUtils.dipToPx(ListEventManager.dynamicToInt(dynamic, 0));
        ListStickyManager listStickyManager = this.mListStickyManager;
        if (listStickyManager == null) {
            this.mPendingStickyOffset = iDipToPx;
        } else {
            listStickyManager.setStickyOffset(iDipToPx);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setTouchScroll(Dynamic dynamic) {
        T t2 = this.mView;
        if (t2 instanceof PrivateRecyclerView) {
            ((PrivateRecyclerView) t2).setTouchScroll(ListEventManager.dynamicToBoolean(dynamic, true));
        }
    }

    @LynxUIMethod
    public void getScrollInfo(Callback callback) {
        int memberScrollX = getMemberScrollX();
        int memberScrollY = getMemberScrollY();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putInt("scrollX", LynxUIHelper.px2dip(this.mContext, memberScrollX));
        javaOnlyMap.putInt("scrollY", LynxUIHelper.px2dip(this.mContext, memberScrollY));
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public void getVisibleCells(Callback callback) {
        if (callback == null) {
            LLog.i("UIList", "getVisibleCells with null callback");
        } else {
            callback.invoke(0, this.mListEventManager.getVisibleCellsInfo());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setColumnCount(int i) {
        if (this.mColumnCount == i) {
            return;
        }
        this.mColumnCount = i;
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) this.mView).getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanCount(this.mColumnCount);
        } else {
            if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
                return;
            }
            ((StaggeredGridLayoutManager) layoutManager).setSpanCount(this.mColumnCount);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setCrossAxisGap(float f) {
        this.mCrossAxisGap = Math.round(f);
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) this.mView).getLayoutManager();
        if (layoutManager instanceof ListLayoutManager.ListGridLayoutManager) {
            ((ListLayoutManager.ListGridLayoutManager) layoutManager).setCrossAxisGap(getCrossAxisGap());
        } else {
            if (!(layoutManager instanceof ListLayoutManager.ListStaggeredGridLayoutManager)) {
                return;
            }
            ((ListLayoutManager.ListStaggeredGridLayoutManager) layoutManager).setCrossAxisGap(getCrossAxisGap());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setEnablePagerSnap(Dynamic dynamic) {
        if (ListEventManager.dynamicToBoolean(dynamic, false) && this.mFactorSnapHelper == null) {
            if (this.mSnapHelper == null) {
                this.mSnapHelper = new PagerSnapHelper();
            }
            this.mSnapHelper.attachToRecyclerView((RecyclerView) this.mView);
        } else {
            SnapHelper snapHelper = this.mSnapHelper;
            if (snapHelper == null) {
                return;
            }
            snapHelper.attachToRecyclerView(null);
            this.mSnapHelper = null;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setUpdateAnimation(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "none")) {
            ((RecyclerView) this.mView).setItemAnimator(null);
        }
        if (TextUtils.equals(str, "default")) {
            ((RecyclerView) this.mView).setItemAnimator(new DefaultItemAnimator());
        }
    }

    public UIList(LynxContext lynxContext) {
        super(lynxContext);
        this.mColumnCount = 1;
        this.mListType = "single";
        this.mNeedUpdateLayoutManager = true;
        this.mEnableScroll = true;
        this.mInitialScrollIndex = -1;
        this.mPendingOldStickCategory = true;
        this.mVerticalOrientation = true;
        this.nativeListStateCache = new HashMap();
        this.initialFlushPropCache = new HashMap();
        this.mComponentAccessibilityOrder = new ArrayList<>();
        this.mCustomNodeMap = new HashMap<>();
        this.mUpperLowerSwitch = false;
        this.mStart = false;
        this.mAutoRatePerFrame = 0;
        this.mAutoStopOnBounds = true;
        this.mTriggerStickyLayout = false;
        this.mEnableItemPrefetch = true;
        this.mIgnoreAttachForBinding = false;
        this.mEnableAsyncList = false;
        this.mEnableRTL = false;
        this.mEnableSizeCache = false;
        this.mPreloadBufferCount = 0;
        this.mEnableGapItemDecoration = false;
        this.mGapItemDecoration = null;
        this.mItemHolderType = ITEM_HOLDER_TYPE_DEFAULT;
        this.mMaxFlingVelocityPercent = 1.0f;
        this.mPreloadListener = null;
        this.mEnableStrictScrollable = false;
        this.mEnableFocusSearch = true;
        this.mStackFromEnd = false;
        this.mFiberArch = false;
        this.mFrameCallback = null;
        this.mScrollIndex = -1;
        this.mEnableOverflow = false;
        if (DEBUG) {
            LLog.i("UIList", "UIList init");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public RecyclerView createView(Context context) {
        RecyclerView recyclerViewCreateRecyclerView = createRecyclerView(context);
        recyclerViewCreateRecyclerView.setClipToPadding(false);
        recyclerViewCreateRecyclerView.setRecycledViewPool(new RecyclerView.RecycledViewPool() { // from class: com.lynx.tasm.behavior.ui.list.UIList.1
            @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
            public void putRecycledView(RecyclerView.ViewHolder viewHolder) {
                if (UIList.this.isAsyncThreadStrategy() && (viewHolder instanceof ListViewHolder)) {
                    ListViewHolder listViewHolder = (ListViewHolder) viewHolder;
                    if (listViewHolder.getUIComponent() != null) {
                        UIList uIList = UIList.this;
                        ListPreloadCache listPreloadCache = uIList.mPreloadCache;
                        if (listPreloadCache != null && uIList.mPreloadBufferCount > 0) {
                            listPreloadCache.enqueueComponentFromRecyclerPool(listViewHolder);
                        } else {
                            uIList.mAdapter.recycleHolderComponent(listViewHolder);
                        }
                    }
                }
                super.putRecycledView(viewHolder);
            }
        });
        this.mListEventManager = new ListEventManager(getLynxContext().getEventEmitter(), recyclerViewCreateRecyclerView, this);
        this.mAppearEventCourier = new AppearEventCourier(getLynxContext().getEventEmitter(), recyclerViewCreateRecyclerView);
        recyclerViewCreateRecyclerView.setItemAnimator(null);
        this.mAdapter = new UIListAdapter(this, this.mAppearEventCourier);
        this.mListScroller = new ListScroller(context, recyclerViewCreateRecyclerView);
        recyclerViewCreateRecyclerView.setOverScrollMode(2);
        if (isAsyncThreadStrategy()) {
            LynxFeatureCounter.count(75, this.mContext.getInstanceId());
        }
        return recyclerViewCreateRecyclerView;
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setPagingAlignment(ReadableMap readableMap) {
        if ((readableMap instanceof JavaOnlyMap) && ((JavaOnlyMap) readableMap).size() != 0) {
            double d = readableMap.getDouble("factor");
            if (d < 0.0d || d > 1.0d) {
                getLynxContext().handleLynxError(new LynxError(220205, "item-snap invalid!", "The factor should be constrained to the range of [0,1].", "warn"));
                d = 0.0d;
            }
            int i = readableMap.getInt("offset", 0);
            if (this.mFactorSnapHelper == null) {
                FactoredPagerSnapHelper factoredPagerSnapHelper = new FactoredPagerSnapHelper();
                this.mFactorSnapHelper = factoredPagerSnapHelper;
                factoredPagerSnapHelper.attachToRecyclerView((RecyclerView) this.mView);
                this.mFactorSnapHelper.mPagerHooks = new FactoredPagerSnapHelper.FactoredPagerHooks() { // from class: com.lynx.tasm.behavior.ui.list.UIList.3
                    @Override // com.lynx.tasm.behavior.ui.list.FactoredPagerSnapHelper.FactoredPagerHooks
                    public void willSnapTo(int i2, int i3, int i4, int i5, int i6) {
                        UIList.this.willSnapTo(i2, i3, i4, i5, i6);
                    }
                };
            }
            this.mFactorSnapHelper.setPagerAlignFactor(d);
            this.mFactorSnapHelper.setPagerAlignOffset(i);
            return;
        }
        FactoredPagerSnapHelper factoredPagerSnapHelper2 = this.mFactorSnapHelper;
        if (factoredPagerSnapHelper2 != null) {
            factoredPagerSnapHelper2.attachToRecyclerView(null);
            this.mFactorSnapHelper = null;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public EventTarget hitTest(float f, float f2) {
        return hitTest(f, f2, false);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void storeKeyToNativeStorage(String str, Object obj) {
        Map<String, Object> map = this.nativeListStateCache;
        if (map != null) {
            map.put(str, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onGestureScrollBy$0(float f, float f2) {
        T t2 = this.mView;
        if (t2 == 0) {
            return;
        }
        ((RecyclerView) t2).scrollBy((int) f, (int) f2);
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public void onGestureScrollBy(final float f, final float f2) {
        if (!isEnableNewGesture()) {
            return;
        }
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.1Ebo
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onGestureScrollBy$0(f, f2);
            }
        });
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean initialPropsFlushed(String str, String str2) {
        HashSet<String> hashSet;
        if (this.nativeListStateCache != null && (hashSet = this.initialFlushPropCache.get(str)) != null && hashSet.contains(str)) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setInitialPropsHasFlushed(String str, String str2) {
        if (this.nativeListStateCache != null) {
            HashSet<String> orDefault = this.initialFlushPropCache.getOrDefault(str2, new HashSet<>());
            orDefault.add(str);
            this.nativeListStateCache.put(str2, orDefault);
        }
    }

    public void updateNodeInfo(String str, ArrayList<LynxNodeProvider.LynxCustomNodeInfo> arrayList) {
        if (!this.mCustomNodeMap.containsKey(str)) {
            this.mComponentAccessibilityOrder.add(str);
        }
        this.mCustomNodeMap.put(str, arrayList);
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean canConsumeGesture(float f, float f2) {
        if (!isEnableNewGesture()) {
            return false;
        }
        if (isVertical()) {
            if (isAtBorder(true) && f2 < 0.0f) {
                return false;
            }
            if (isAtBorder(false) && f2 > 0.0f) {
                return false;
            }
            return true;
        }
        if (isAtBorder(true) && f < 0.0f) {
            return false;
        }
        if (isAtBorder(false) && f > 0.0f) {
            return false;
        }
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList, com.lynx.tasm.behavior.ui.UIGroup
    public void onInsertChild(LynxBaseUI lynxBaseUI, int i) {
        if (DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertChild index: ");
            sb.append(i);
            sb.append(" child: ");
            sb.append(lynxBaseUI);
            LLog.i("UIList", StringBuilderCache.release(sb));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutFinish(long j, LynxBaseUI lynxBaseUI) {
        if (isAsyncThreadStrategy()) {
            if (lynxBaseUI instanceof UIComponent) {
                this.mAdapter.onLayoutFinishAsync((UIComponent) lynxBaseUI, j);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("component is null! the operationId is ");
            sb.append(j);
            LLog.e("UIList", StringBuilderCache.release(sb));
            return;
        }
        this.mAdapter.onLayoutFinish(j);
    }

    @LynxUIMethod
    public void scrollBy(ReadableMap readableMap, final Callback callback) {
        if (callback == null) {
            return;
        }
        if (readableMap != null && readableMap.hasKey("offset")) {
            final double dDipToPx = PixelUtils.dipToPx(readableMap.getDouble("offset", 0.0d));
            UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.1Ebm
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$scrollBy$1(dDipToPx, callback);
                }
            });
        } else {
            callback.invoke(4, "Invoke scrollBy failed due to index param is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scrollBy$1(double d, Callback callback) {
        float f = (float) d;
        float[] fArrScrollBy = scrollBy(f, f);
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putDouble("consumedX", (int) PixelUtils.pxToDip(fArrScrollBy[0]));
        javaOnlyMap.putDouble("consumedY", (int) PixelUtils.pxToDip(fArrScrollBy[1]));
        javaOnlyMap.putDouble("unconsumedX", (int) PixelUtils.pxToDip(fArrScrollBy[2]));
        javaOnlyMap.putDouble("unconsumedY", (int) PixelUtils.pxToDip(fArrScrollBy[3]));
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public void autoScroll(ReadableMap readableMap, Callback callback) {
        int iMin;
        String string = readableMap.getString("rate", "");
        this.mStart = readableMap.getBoolean("start", true);
        this.mAutoStopOnBounds = readableMap.getBoolean("autoStop", true);
        if (this.mStart) {
            int pxWithDisplayMetrics = (int) UnitUtils.toPxWithDisplayMetrics(string, 0.0f, 0.0f, this.mContext.getScreenMetrics());
            if (pxWithDisplayMetrics == 0) {
                callback.invoke(1, "rate is not right");
                return;
            }
            int refreshRate = (int) DeviceUtils.getRefreshRate(getLynxContext());
            if (refreshRate <= 0) {
                refreshRate = 60;
            }
            if (pxWithDisplayMetrics > 0) {
                iMin = Math.max(pxWithDisplayMetrics / refreshRate, 1);
            } else {
                iMin = Math.min(pxWithDisplayMetrics / refreshRate, -1);
            }
            this.mAutoRatePerFrame = iMin;
            removeFrameCallback();
            autoScroll();
        } else {
            removeFrameCallback();
        }
        callback.invoke(0);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.gesture.LynxNewGestureDelegate
    public float[] scrollBy(float f, float f2) {
        float[] fArr = new float[4];
        ((RecyclerView) this.mView).scrollBy((int) f, (int) f2);
        if (Math.abs(f) > Float.MIN_VALUE || Math.abs(f2) > Float.MIN_VALUE) {
            recognizeGesturere();
        }
        if (((RecyclerView) this.mView).getLayoutManager() instanceof ListLayoutManager.ListLayoutInfo) {
            if (isVertical()) {
                fArr[0] = 0.0f;
                float consumedY = ((ListLayoutManager.ListLayoutInfo) ((RecyclerView) this.mView).getLayoutManager()).getConsumedY();
                fArr[1] = consumedY;
                fArr[2] = f;
                fArr[3] = f2 - consumedY;
                return fArr;
            }
            float consumedX = ((ListLayoutManager.ListLayoutInfo) ((RecyclerView) this.mView).getLayoutManager()).getConsumedX();
            fArr[0] = consumedX;
            fArr[1] = 0.0f;
            fArr[2] = f - consumedX;
            fArr[3] = f2;
            return fArr;
        }
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = f;
        fArr[3] = f2;
        return fArr;
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v25, types: [android.view.View] */
    @LynxUIMethod
    public void scrollToPosition(ReadableMap readableMap, Callback callback) {
        int height;
        if (this.mAdapter == null) {
            callback.invoke(1, "scrollToPosition before init");
            return;
        }
        int i = readableMap.getInt("index", readableMap.getInt("position", 0));
        int iDipToPx = (int) PixelUtils.dipToPx(readableMap.getDouble("offset", 0.0d));
        boolean z = readableMap.getBoolean("smooth", false);
        int iDipToPx2 = (int) PixelUtils.dipToPx(readableMap.getDouble("itemHeight", 0.0d));
        String string = readableMap.getString("alignTo", "none");
        if (i >= 0 && i <= this.mAdapter.getItemCount()) {
            if (z) {
                this.mListScroller.scrollToPositionSmoothly(i, string, iDipToPx, callback);
                return;
            }
            if (TextUtils.equals(string, "middle")) {
                height = (getView().getHeight() - iDipToPx2) / 2;
            } else {
                if (TextUtils.equals(string, "bottom")) {
                    height = getView().getHeight() - iDipToPx2;
                }
                this.mListScroller.scrollToPositionInner(i, iDipToPx, callback);
                TimonTransmit.android_view_View_post(this.mView, new Runnable() { // from class: com.lynx.tasm.behavior.ui.list.UIList.7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        ListStickyManager listStickyManager = UIList.this.mListStickyManager;
                        if (listStickyManager != null) {
                            listStickyManager.flushStickyComponentAfterScrolling();
                        }
                        UIList uIList = UIList.this;
                        if (uIList.mNewScrollTop) {
                            uIList.mListEventManager.mScrollTop = uIList.mAdapter.getScrollY();
                            ListEventManager listEventManager = UIList.this.mListEventManager;
                            int i2 = listEventManager.mScrollTop;
                            listEventManager.sendScrollEvent("scroll", 1, i2, i2, 0, 0);
                        }
                    }
                });
                return;
            }
            iDipToPx += height;
            this.mListScroller.scrollToPositionInner(i, iDipToPx, callback);
            TimonTransmit.android_view_View_post(this.mView, new Runnable() { // from class: com.lynx.tasm.behavior.ui.list.UIList.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ListStickyManager listStickyManager = UIList.this.mListStickyManager;
                    if (listStickyManager != null) {
                        listStickyManager.flushStickyComponentAfterScrolling();
                    }
                    UIList uIList = UIList.this;
                    if (uIList.mNewScrollTop) {
                        uIList.mListEventManager.mScrollTop = uIList.mAdapter.getScrollY();
                        ListEventManager listEventManager = UIList.this.mListEventManager;
                        int i2 = listEventManager.mScrollTop;
                        listEventManager.sendScrollEvent("scroll", 1, i2, i2, 0, 0);
                    }
                }
            });
            return;
        }
        callback.invoke(4, "position < 0 or position >= data count");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean requestChildUIRectangleOnScreen(LynxBaseUI lynxBaseUI, Rect rect, boolean z) {
        if (this.mEnableScroll && (lynxBaseUI instanceof UIComponent)) {
            LynxUI lynxUI = (LynxUI) lynxBaseUI;
            if (lynxUI.getView() != null) {
                Object parent = lynxUI.getView().getParent();
                if (!(parent instanceof ListViewHolder.WrapView)) {
                    return false;
                }
                return ((RecyclerView) this.mView).getLayoutManager().requestChildRectangleOnScreen((RecyclerView) this.mView, (View) parent, rect, false, false);
            }
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public EventTarget hitTest(float f, float f2, boolean z) {
        ListViewHolder listViewHolder;
        EventTarget eventTargetHitTest;
        if (this.mAdapter == null) {
            return this;
        }
        ListStickyManager listStickyManager = this.mListStickyManager;
        if (listStickyManager != null && (eventTargetHitTest = listStickyManager.hitTest((int) f, (int) f2, z)) != null) {
            return eventTargetHitTest;
        }
        for (int childCount = ((ViewGroup) this.mView).getChildCount() - 1; childCount >= 0; childCount--) {
            RecyclerView.ViewHolder childViewHolder = ((RecyclerView) this.mView).getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) this.mView, childCount));
            if ((childViewHolder instanceof ListViewHolder) && (listViewHolder = (ListViewHolder) childViewHolder) != null && listViewHolder.getUIComponent() != null) {
                UIComponent uIComponent = listViewHolder.getUIComponent();
                if (uIComponent.containsPoint(f - r3.getLeft(), f2 - r3.getTop(), z)) {
                    return uIComponent.hitTest(f - r3.getLeft(), f2 - r3.getTop(), z);
                }
            }
        }
        return this;
    }

    public void willSnapTo(int i, int i2, int i3, int i4, int i5) {
        if (!this.mVerticalOrientation) {
            i2 = this.mListEventManager.getScrollOffset();
        }
        if (this.mVerticalOrientation) {
            i3 = this.mListEventManager.getScrollOffset();
        }
        int i6 = i4 + i2;
        int i7 = i5 + i3;
        if (i2 != i6 || i3 != i7) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "snap");
            lynxDetailEvent.addDetail("position", Integer.valueOf(i));
            lynxDetailEvent.addDetail("currentScrollLeft", Float.valueOf(PixelUtils.pxToDip(i2)));
            lynxDetailEvent.addDetail("currentScrollTop", Float.valueOf(PixelUtils.pxToDip(i3)));
            lynxDetailEvent.addDetail("targetScrollLeft", Float.valueOf(PixelUtils.pxToDip(i6)));
            lynxDetailEvent.addDetail("targetScrollTop", Float.valueOf(PixelUtils.pxToDip(i7)));
            this.mContext.getEventEmitter().sendCustomEvent(lynxDetailEvent);
        }
    }
}
