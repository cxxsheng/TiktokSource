package com.lynx.tasm.behavior.ui.scroll;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.IDrawChildHook;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import com.lynx.tasm.behavior.ui.utils.BorderRadius;
import com.lynx.tasm.gesture.arena.GestureArenaManager;
import com.lynx.tasm.utils.PixelUtils;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class AndroidScrollView extends NestedScrollView implements IDrawChildHook.IDrawChildHookBinding {
    public int initialPositionX;
    public int initialPositionY;
    public boolean isHorizontal;
    public boolean isLinearLayoutExist;
    public boolean isUserDragging;
    public int mAutoScrollRate;
    public boolean mBlockDescendantFocusability;
    public Rect mClipRect;
    public Boolean mConsumeGesture;
    public boolean mDirectionChanged;
    public IDrawChildHook mDrawChildHook;
    public boolean mForbidFocusChangeAfterFling;
    public boolean mForceCanScroll;
    public boolean mHandleTouchMove;
    public CustomHorizontalScrollView mHorizontalScrollView;
    public Boolean mInterceptGesture;
    public boolean mIsDownEventHandled;
    public int mLastScrollState;
    public int mLastScrollX;
    public int mLastScrollY;
    public LinearLayout mLinearLayout;
    public int mMeasuredHeight;
    public int mMeasuredWidth;
    public boolean mNeedAutoScroll;
    public ArrayList<OnScrollListener> mOnScrollListenerList;
    public int mScrollRange;
    public int mScrollState;
    public Runnable mScrollerEndDetectionTask;
    public SmoothScrollRunnable mSmoothScrollRunnable;
    public UIScrollView mUIScrollView;
    public Rect mUiBound;

    public interface OnScrollListener {
        void onFling(int i);

        void onScrollChanged(int i, int i2, int i3, int i4);

        void onScrollStart();

        void onScrollStateChanged(int i);

        void onScrollStop();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_scroll_AndroidScrollView_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_dispatchScrollViewTouchEvent(this, motionEvent);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.NestedScrollView, android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_scroll_AndroidScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.NestedScrollView, android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_scroll_AndroidScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public int getContentHeight() {
        return this.mMeasuredHeight;
    }

    public int getContentWidth() {
        return this.mMeasuredWidth;
    }

    public CustomHorizontalScrollView getHScrollView() {
        return this.mHorizontalScrollView;
    }

    public LinearLayout getLinearLayout() {
        return this.mLinearLayout;
    }

    public boolean isHorizontal() {
        return this.isHorizontal;
    }

    public void clearOnScrollListener() {
        ArrayList<OnScrollListener> arrayList = this.mOnScrollListenerList;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public int getOrientation() {
        return this.mLinearLayout.getOrientation();
    }

    public int getRealScrollX() {
        if (this.isHorizontal) {
            return this.mHorizontalScrollView.getScrollX();
        }
        return getScrollX();
    }

    public int getRealScrollY() {
        if (this.isHorizontal) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mHorizontalScrollView);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
    }

    public boolean isInterceptGestureNotNull() {
        if (this.mUIScrollView.isEnableNewGesture() && this.mInterceptGesture != null) {
            return true;
        }
        return false;
    }

    private void createLinearLayout() {
        LinearLayout linearLayout = new LinearLayout(getContext()) { // from class: com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.2
            public boolean com_lynx_tasm_behavior_ui_scroll_AndroidScrollView$2__onTouchEvent$___twin___(MotionEvent motionEvent) {
                return super.onTouchEvent(motionEvent);
            }

            @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
            public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            }

            @Override // android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                return com_lynx_tasm_behavior_ui_scroll_AndroidScrollView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
            }

            @Override // android.view.ViewGroup, android.view.View
            public void dispatchDraw(Canvas canvas) {
                IDrawChildHook iDrawChildHook = AndroidScrollView.this.mDrawChildHook;
                if (iDrawChildHook != null) {
                    iDrawChildHook.beforeDispatchDraw(canvas);
                }
                super.dispatchDraw(canvas);
                IDrawChildHook iDrawChildHook2 = AndroidScrollView.this.mDrawChildHook;
                if (iDrawChildHook2 != null) {
                    iDrawChildHook2.afterDispatchDraw(canvas);
                }
            }

            @Override // android.view.View
            public boolean canScrollHorizontally(int i) {
                if (AndroidScrollView.this.mUIScrollView.isEnableNewGesture()) {
                    return super.canScrollHorizontally(i);
                }
                AndroidScrollView androidScrollView = AndroidScrollView.this;
                if ((!androidScrollView.mForceCanScroll || !androidScrollView.isHorizontal) && !super.canScrollHorizontally(i)) {
                    return false;
                }
                return true;
            }

            @Override // android.widget.LinearLayout, android.view.View
            public void onMeasure(int i, int i2) {
                AndroidScrollView androidScrollView = AndroidScrollView.this;
                setMeasuredDimension(androidScrollView.mMeasuredWidth, androidScrollView.mMeasuredHeight);
            }

            public static boolean com_lynx_tasm_behavior_ui_scroll_AndroidScrollView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AnonymousClass2 anonymousClass2, MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(anonymousClass2.com_lynx_tasm_behavior_ui_scroll_AndroidScrollView$2__onTouchEvent$___twin___(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, anonymousClass2);
                        }
                    } catch (Exception unused) {
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.ViewGroup
            public boolean drawChild(Canvas canvas, View view, long j) {
                boolean zDrawChild;
                Rect rectBeforeDrawChild;
                IDrawChildHook iDrawChildHook = AndroidScrollView.this.mDrawChildHook;
                if (iDrawChildHook != null && (rectBeforeDrawChild = iDrawChildHook.beforeDrawChild(canvas, view, j)) != null) {
                    canvas.save();
                    canvas.clipRect(rectBeforeDrawChild);
                    zDrawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                } else {
                    zDrawChild = super.drawChild(canvas, view, j);
                }
                IDrawChildHook iDrawChildHook2 = AndroidScrollView.this.mDrawChildHook;
                if (iDrawChildHook2 != null) {
                    iDrawChildHook2.afterDrawChild(canvas, view, j);
                }
                return zDrawChild;
            }
        };
        this.mLinearLayout = linearLayout;
        linearLayout.setOrientation(1);
        this.mLinearLayout.setWillNotDraw(true);
        this.mLinearLayout.setFocusableInTouchMode(true);
    }

    private void triggerOnScrollStart() {
        ArrayList<OnScrollListener> arrayList = this.mOnScrollListenerList;
        if (arrayList != null) {
            Iterator<OnScrollListener> it = arrayList.iterator();
            while (it.hasNext()) {
                OnScrollListener next = it.next();
                if (next != null) {
                    next.onScrollStart();
                }
            }
        }
    }

    public boolean isNeedInterceptGesture() {
        if (isInterceptGestureNotNull() && this.mInterceptGesture.booleanValue()) {
            return true;
        }
        return false;
    }

    public boolean isNotIncludeNativeGesture() {
        if (this.mUIScrollView.isEnableNewGesture() && !this.mUIScrollView.getIncludeNativeGesture()) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        if (this.isLinearLayoutExist) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.mLinearLayout);
        } else {
            INVOKESPECIAL_com_lynx_tasm_behavior_ui_scroll_AndroidScrollView_com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            this.isLinearLayoutExist = true;
        }
    }

    public void triggerOnScrollStop() {
        ArrayList<OnScrollListener> arrayList = this.mOnScrollListenerList;
        if (arrayList != null) {
            Iterator<OnScrollListener> it = arrayList.iterator();
            while (it.hasNext()) {
                OnScrollListener next = it.next();
                if (next != null) {
                    next.onScrollStop();
                }
            }
        }
    }

    public void transferToScroll() {
        int i;
        triggerOnScrollStart();
        if (!this.isUserDragging && !this.mHandleTouchMove) {
            i = 3;
        } else {
            i = 1;
        }
        notifyStateChange(i);
        this.initialPositionY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        this.initialPositionX = this.mHorizontalScrollView.getScrollX();
        TimonTransmit.android_view_View_postDelayed(this, this.mScrollerEndDetectionTask, 100L);
    }

    public static class ScrollerEndDetectionTask implements Runnable {
        public CallbackRunnable _d_p;
        public WeakReference<AndroidScrollView> mWeakScrollView;

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            if (this.mWeakScrollView.get() != null) {
                AndroidScrollView androidScrollView = this.mWeakScrollView.get();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(androidScrollView);
                int scrollX = androidScrollView.mHorizontalScrollView.getScrollX();
                if (!androidScrollView.isHorizontal ? androidScrollView.initialPositionY - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != 0 : androidScrollView.initialPositionX - scrollX != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!androidScrollView.isUserDragging && z) {
                    androidScrollView.notifyStateChange(0);
                    androidScrollView.triggerOnScrollStop();
                    androidScrollView.mUIScrollView.scrollToBounce(true);
                } else {
                    androidScrollView.initialPositionY = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                    androidScrollView.initialPositionX = scrollX;
                    TimonTransmit.android_view_View_postDelayed(androidScrollView, this, 100L);
                }
            }
        }

        public ScrollerEndDetectionTask(AndroidScrollView androidScrollView) {
            this.mWeakScrollView = new WeakReference<>(androidScrollView);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.NestedScrollView, android.widget.ScrollView, android.view.View
    public void computeScroll() {
        GestureArenaManager gestureArenaManager;
        super.computeScroll();
        UIScrollView uIScrollView = this.mUIScrollView;
        if (uIScrollView != null) {
            if (uIScrollView.mPendingScrollToIndex != -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("computeScroll: apply mPendingScrollToIndex when computing scroll ");
                sb.append(this.mUIScrollView.mPendingScrollToIndex);
                LLog.i("LynxUIScrollView", StringBuilderCache.release(sb));
                setScrollToIndex(this.mUIScrollView.mPendingScrollToIndex);
                this.mUIScrollView.mPendingScrollToIndex = -1;
            }
            this.mUIScrollView.handleComputeScroll();
            if (this.mUIScrollView.isEnableNewGesture() && (gestureArenaManager = this.mUIScrollView.getGestureArenaManager()) != null) {
                gestureArenaManager.computeScroll();
            }
        }
    }

    public static class SmoothScrollRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public WeakReference<AndroidScrollView> mWeakScrollView;

        /* JADX WARN: Code restructure failed: missing block: B:33:0x006d, code lost:
        
            r5.mNeedAutoScroll = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x006f, code lost:
        
            return;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r10 = this;
                java.lang.ref.WeakReference<com.lynx.tasm.behavior.ui.scroll.AndroidScrollView> r0 = r10.mWeakScrollView
                if (r0 == 0) goto L40
                java.lang.Object r0 = r0.get()
                if (r0 == 0) goto L40
                java.lang.ref.WeakReference<com.lynx.tasm.behavior.ui.scroll.AndroidScrollView> r0 = r10.mWeakScrollView
                java.lang.Object r0 = r0.get()
                com.lynx.tasm.behavior.ui.scroll.AndroidScrollView r0 = (com.lynx.tasm.behavior.ui.scroll.AndroidScrollView) r0
                android.widget.LinearLayout r0 = r0.mLinearLayout
                if (r0 == 0) goto L40
                java.lang.ref.WeakReference<com.lynx.tasm.behavior.ui.scroll.AndroidScrollView> r0 = r10.mWeakScrollView
                java.lang.Object r5 = r0.get()
                com.lynx.tasm.behavior.ui.scroll.AndroidScrollView r5 = (com.lynx.tasm.behavior.ui.scroll.AndroidScrollView) r5
                boolean r0 = r5.mNeedAutoScroll
                if (r0 == 0) goto L40
                int r9 = r5.getRealScrollX()
                int r8 = r5.getRealScrollY()
                int r7 = r5.mAutoScrollRate
                android.widget.LinearLayout r6 = r5.mLinearLayout
                boolean r0 = r5.isHorizontal
                r1 = 16
                r4 = 0
                if (r0 != 0) goto L57
                int r3 = r8 + r7
                r5.setScrollTo(r9, r3, r4)
                if (r7 >= 0) goto L45
                if (r8 > 0) goto L41
                r5.mNeedAutoScroll = r4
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
                r5.mNeedAutoScroll = r4
                return
            L57:
                int r3 = androidx.core.view.ViewCompat.getLayoutDirection(r5)
                r0 = 1
                if (r3 != r0) goto L7c
                int r3 = r9 - r7
            L60:
                r5.setScrollTo(r3, r8, r4)
                if (r7 >= 0) goto L83
                int r0 = androidx.core.view.ViewCompat.getLayoutDirection(r5)
                if (r0 != 0) goto L70
                if (r9 > 0) goto L7f
            L6d:
                r5.mNeedAutoScroll = r4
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
                r5.mNeedAutoScroll = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.SmoothScrollRunnable.run():void");
        }

        public SmoothScrollRunnable(AndroidScrollView androidScrollView) {
            this.mWeakScrollView = new WeakReference<>(androidScrollView);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook.IDrawChildHookBinding
    public void bindDrawChildHook(IDrawChildHook iDrawChildHook) {
        this.mDrawChildHook = iDrawChildHook;
    }

    public void setBlockDescendantFocusability(boolean z) {
        this.mBlockDescendantFocusability = z;
    }

    @Override // android.view.View
    public void setClipBounds(Rect rect) {
        this.mUiBound = rect;
    }

    public void setForbidFlingFocusChange(boolean z) {
        this.mForbidFocusChangeAfterFling = z;
    }

    public void setForceCanScroll(boolean z) {
        this.mForceCanScroll = z;
    }

    public void setOnScrollListener(OnScrollListener onScrollListener) {
        addOnScrollListener(onScrollListener);
    }

    public void setScrollBarEnable(boolean z) {
        setVerticalScrollBarEnabled(z);
    }

    public static void INVOKESPECIAL_com_lynx_tasm_behavior_ui_scroll_AndroidScrollView_com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(NestedScrollView nestedScrollView) {
        RemoveViewLancet.addHookInfoIfEnabled(nestedScrollView);
        super.removeAllViews();
    }

    public void interceptGesture(boolean z) {
        this.mInterceptGesture = Boolean.valueOf(z);
    }

    public class CustomHorizontalScrollView extends NestedHorizontalScrollView {
        @Override // com.lynx.tasm.behavior.ui.scroll.NestedHorizontalScrollView, android.widget.HorizontalScrollView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return com_lynx_tasm_behavior_ui_scroll_AndroidScrollView$CustomHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
        }

        @Override // com.lynx.tasm.behavior.ui.scroll.NestedHorizontalScrollView, android.widget.HorizontalScrollView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_lynx_tasm_behavior_ui_scroll_AndroidScrollView$CustomHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        @Override // android.widget.HorizontalScrollView
        public int computeScrollDeltaToGetChildRectOnScreen(Rect rect) {
            if (!AndroidScrollView.this.mBlockDescendantFocusability) {
                return super.computeScrollDeltaToGetChildRectOnScreen(rect);
            }
            return 0;
        }

        public boolean com_lynx_tasm_behavior_ui_scroll_AndroidScrollView$CustomHorizontalScrollView__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
            AndroidScrollView androidScrollView = AndroidScrollView.this;
            if (!androidScrollView.isHorizontal || androidScrollView.isConsumeGesture(motionEvent) || AndroidScrollView.this.isNotIncludeNativeGesture()) {
                return false;
            }
            if (AndroidScrollView.this.isNeedInterceptGesture()) {
                return AndroidScrollView.this.mInterceptGesture.booleanValue();
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            if (AndroidScrollView.this.mUIScrollView.isEnableNewGesture()) {
                if (Boolean.FALSE.equals(AndroidScrollView.this.mConsumeGesture)) {
                    return true;
                }
                if (motionEvent.getActionMasked() == 2) {
                    AndroidScrollView androidScrollView = AndroidScrollView.this;
                    if (androidScrollView.mConsumeGesture != null && !androidScrollView.mIsDownEventHandled) {
                        motionEvent.setAction(0);
                        AndroidScrollView.this.mIsDownEventHandled = true;
                    }
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }

        public boolean com_lynx_tasm_behavior_ui_scroll_AndroidScrollView$CustomHorizontalScrollView__onTouchEvent$___twin___(MotionEvent motionEvent) {
            boolean z;
            AndroidScrollView androidScrollView = AndroidScrollView.this;
            if (!androidScrollView.isHorizontal || androidScrollView.isNotIncludeNativeGesture() || AndroidScrollView.this.handleConsumeGesture(motionEvent)) {
                return false;
            }
            if (AndroidScrollView.this.isInterceptGestureNotNull()) {
                if (motionEvent.getActionMasked() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else {
                    if (motionEvent.getActionMasked() == 2) {
                        getParent().requestDisallowInterceptTouchEvent(AndroidScrollView.this.mInterceptGesture.booleanValue());
                        boolean zBooleanValue = AndroidScrollView.this.mInterceptGesture.booleanValue();
                        if (!AndroidScrollView.this.mInterceptGesture.booleanValue()) {
                            return super.onTouchEvent(motionEvent);
                        }
                        return zBooleanValue;
                    }
                    if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                        AndroidScrollView.this.mInterceptGesture = null;
                    }
                }
            }
            AndroidScrollView androidScrollView2 = AndroidScrollView.this;
            if (motionEvent.getAction() == 2) {
                z = true;
            } else {
                z = false;
            }
            androidScrollView2.mHandleTouchMove = z;
            if (motionEvent.getAction() == 1) {
                AndroidScrollView androidScrollView3 = AndroidScrollView.this;
                androidScrollView3.isUserDragging = false;
                androidScrollView3.mHandleTouchMove = false;
                androidScrollView3.mUIScrollView.scrollToBounce(true);
            } else if (motionEvent.getAction() == 0) {
                AndroidScrollView androidScrollView4 = AndroidScrollView.this;
                androidScrollView4.isUserDragging = true;
                androidScrollView4.mUIScrollView.recognizeGestureInternal(androidScrollView4.mScrollState);
            } else if (motionEvent.getAction() == 3) {
                AndroidScrollView.this.mHandleTouchMove = false;
            }
            try {
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (IllegalStateException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CustomHorizontalScrollView onTouchEvent: ");
                    sb.append(motionEvent.getAction());
                    sb.append(", ");
                    sb.append(e.getMessage());
                    LLog.e("LynxUIScrollView", StringBuilderCache.release(sb));
                    return false;
                }
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // com.lynx.tasm.behavior.ui.scroll.NestedHorizontalScrollView, android.widget.HorizontalScrollView
        public void fling(int i) {
            AndroidScrollView androidScrollView = AndroidScrollView.this;
            if (androidScrollView.mScrollState == 1) {
                androidScrollView.notifyStateChange(2);
            }
            AndroidScrollView.this.triggerOnFling(i);
            if (AndroidScrollView.this.mForbidFocusChangeAfterFling && !this.mEnableNewNested) {
                try {
                    Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
                    if (declaredField != null) {
                        declaredField.setAccessible(true);
                        OverScroller overScroller = (OverScroller) declaredField.get(this);
                        if (overScroller != null) {
                            if (getChildCount() > 0) {
                                int width = (getWidth() - getPaddingRight()) - getPaddingLeft();
                                overScroller.fling(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), i, 0, 0, Math.max(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).getWidth() - width), 0, 0, width / 2, 0);
                                postInvalidateOnAnimation();
                                return;
                            }
                            return;
                        }
                        throw new Exception("failed to get mScroller in HorizontalScrollView");
                    }
                    throw new Exception("can not find mScroller field in HorizontalScrollView");
                } catch (Throwable th) {
                    LLog.w("AndroidScrollView", th.getMessage());
                    super.fling(i);
                    return;
                }
            }
            super.fling(i);
        }

        @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
        }

        @Override // com.lynx.tasm.behavior.ui.scroll.NestedHorizontalScrollView, android.view.View, androidx.core.view.NestedScrollingChild
        public boolean dispatchNestedPreFling(float f, float f2) {
            boolean zDispatchNestedPreFling = super.dispatchNestedPreFling(f, f2);
            if (zDispatchNestedPreFling) {
                AndroidScrollView.this.triggerOnScrollStateChanged(4);
            }
            return zDispatchNestedPreFling;
        }

        public static boolean com_lynx_tasm_behavior_ui_scroll_AndroidScrollView$CustomHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(CustomHorizontalScrollView customHorizontalScrollView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(customHorizontalScrollView.com_lynx_tasm_behavior_ui_scroll_AndroidScrollView$CustomHorizontalScrollView__onInterceptTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZIZ(zBooleanValue, motionEvent, customHorizontalScrollView);
                    }
                } catch (Exception unused) {
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        public static boolean com_lynx_tasm_behavior_ui_scroll_AndroidScrollView$CustomHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CustomHorizontalScrollView customHorizontalScrollView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(customHorizontalScrollView.com_lynx_tasm_behavior_ui_scroll_AndroidScrollView$CustomHorizontalScrollView__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, customHorizontalScrollView);
                    }
                } catch (Exception unused) {
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        public CustomHorizontalScrollView(Context context, UIScrollView uIScrollView) {
            super(context, uIScrollView);
        }

        @Override // com.lynx.tasm.behavior.ui.scroll.NestedHorizontalScrollView, android.view.View, androidx.core.view.NestedScrollingChild
        public boolean dispatchNestedFling(float f, float f2, boolean z) {
            boolean zDispatchNestedFling = super.dispatchNestedFling(f, f2, z);
            if (zDispatchNestedFling) {
                AndroidScrollView.this.triggerOnScrollStateChanged(4);
            }
            return zDispatchNestedFling;
        }

        @Override // com.lynx.tasm.behavior.ui.scroll.NestedHorizontalScrollView, android.view.View, androidx.core.view.NestedScrollingChild
        public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
            boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2);
            if (zDispatchNestedPreScroll) {
                AndroidScrollView.this.triggerOnScrollStateChanged(4);
            }
            return zDispatchNestedPreScroll;
        }

        @Override // android.view.View
        public void onScrollChanged(int i, int i2, int i3, int i4) {
            super.onScrollChanged(i, i2, i3, i4);
            AndroidScrollView androidScrollView = AndroidScrollView.this;
            if (i == androidScrollView.mLastScrollX) {
                return;
            }
            androidScrollView.mLastScrollX = getScrollX();
            AndroidScrollView androidScrollView2 = AndroidScrollView.this;
            if (androidScrollView2.mScrollState == 0) {
                androidScrollView2.transferToScroll();
            }
            AndroidScrollView.this.triggerOnScrollChanged(i, i2, i3, i4);
            AndroidScrollView androidScrollView3 = AndroidScrollView.this;
            if (!androidScrollView3.isUserDragging && !androidScrollView3.mNeedAutoScroll) {
                androidScrollView3.mUIScrollView.scrollToBounce(true);
            }
        }

        @Override // com.lynx.tasm.behavior.ui.scroll.NestedHorizontalScrollView, android.view.View, androidx.core.view.NestedScrollingChild
        public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
            boolean zDispatchNestedScroll = super.dispatchNestedScroll(i, i2, i3, i4, iArr);
            if (zDispatchNestedScroll) {
                AndroidScrollView.this.triggerOnScrollStateChanged(4);
            }
            return zDispatchNestedScroll;
        }

        @Override // com.lynx.tasm.behavior.ui.scroll.NestedHorizontalScrollView, androidx.core.view.NestedScrollingChild2
        public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
            boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
            if (zDispatchNestedPreScroll) {
                AndroidScrollView.this.triggerOnScrollStateChanged(4);
            }
            return zDispatchNestedPreScroll;
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
        @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
            /*
                r5 = this;
                int r4 = r5.getScrollX()
                super.onLayout(r6, r7, r8, r9, r10)
                com.lynx.tasm.behavior.ui.scroll.AndroidScrollView r0 = com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.this
                boolean r0 = r0.isHorizontal
                if (r0 != 0) goto Le
                return
            Le:
                int r0 = r5.getChildCount()
                r2 = 0
                if (r0 <= 0) goto L9d
                android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r5, r2)
                int r1 = r0.getMeasuredWidth()
            L1d:
                int r9 = r9 - r7
                int r0 = r5.getPaddingLeft()
                int r9 = r9 - r0
                int r0 = r5.getPaddingRight()
                int r9 = r9 - r0
                int r1 = r1 - r9
                int r3 = java.lang.Math.max(r2, r1)
                com.lynx.tasm.behavior.ui.scroll.AndroidScrollView r0 = com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.this
                boolean r0 = r0.mDirectionChanged
                r1 = 1
                if (r0 == 0) goto L6a
                int r0 = androidx.core.view.ViewCompat.getLayoutDirection(r5)
                if (r0 != r1) goto L68
                r0 = r3
            L3b:
                r5.setScrollX(r0)
                com.lynx.tasm.behavior.ui.scroll.AndroidScrollView r1 = com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.this
                r1.mDirectionChanged = r2
                int r0 = r5.getScrollX()
                r1.mLastScrollX = r0
            L48:
                com.lynx.tasm.behavior.ui.scroll.AndroidScrollView r0 = com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.this
                r0.mScrollRange = r3
                com.lynx.tasm.behavior.ui.scroll.BounceGestureHelper r0 = r5.mBounceGestureHelper
                int r3 = r0.getBounceScrollRange()
                boolean r0 = r5.mEnableNewBounce
                if (r0 == 0) goto L67
                if (r3 <= 0) goto L67
                int r0 = r5.getScrollX()
                if (r3 == r0) goto L67
                com.lynx.tasm.behavior.ui.scroll.AndroidScrollView r1 = com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.this
                int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r5)
                r1.setScrollTo(r3, r0, r2)
            L67:
                return
            L68:
                r0 = 0
                goto L3b
            L6a:
                int r0 = androidx.core.view.ViewCompat.getLayoutDirection(r5)
                if (r0 != r1) goto L48
                boolean r0 = androidx.core.view.ViewCompat.isLaidOut(r5)
                if (r0 != 0) goto L8a
                com.lynx.tasm.behavior.ui.scroll.AndroidScrollView r1 = com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.this
                int r0 = r1.mScrollRange
                if (r0 != r3) goto L8a
                int r0 = r1.mLastScrollX
                r5.setScrollX(r0)
            L81:
                com.lynx.tasm.behavior.ui.scroll.AndroidScrollView r1 = com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.this
                int r0 = r5.getScrollX()
                r1.mLastScrollX = r0
                goto L48
            L8a:
                com.lynx.tasm.behavior.ui.scroll.AndroidScrollView r0 = com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.this
                int r0 = r0.mScrollRange
                if (r0 == r3) goto L81
                if (r0 < 0) goto L81
                int r0 = r3 - r0
                int r4 = r4 + r0
                int r0 = androidx.core.math.MathUtils.clamp(r4, r2, r3)
                r5.setScrollX(r0)
                goto L81
            L9d:
                r1 = 0
                goto L1d
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.CustomHorizontalScrollView.onLayout(boolean, int, int, int, int):void");
        }

        @Override // com.lynx.tasm.behavior.ui.scroll.NestedHorizontalScrollView, androidx.core.view.NestedScrollingChild2
        public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
            boolean zDispatchNestedScroll = super.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
            if (zDispatchNestedScroll) {
                AndroidScrollView.this.triggerOnScrollStateChanged(4);
            }
            return zDispatchNestedScroll;
        }
    }

    @Override // android.widget.ScrollView
    public int computeScrollDeltaToGetChildRectOnScreen(Rect rect) {
        if (!this.mBlockDescendantFocusability) {
            return super.computeScrollDeltaToGetChildRectOnScreen(rect);
        }
        return 0;
    }

    public void consumeGesture(boolean z) {
        this.mConsumeGesture = Boolean.valueOf(z);
        if (z) {
            this.mIsDownEventHandled = false;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.NestedScrollView, android.widget.ScrollView
    public void fling(int i) {
        super.fling(i);
        if (this.mScrollState == 1) {
            notifyStateChange(2);
        }
        triggerOnFling(i);
    }

    public void removeOnScrollListener(OnScrollListener onScrollListener) {
        ArrayList<OnScrollListener> arrayList = this.mOnScrollListenerList;
        if (arrayList != null && onScrollListener != null) {
            arrayList.remove(onScrollListener);
        }
    }

    public void setEnableScroll(final boolean z) {
        View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return !z;
            }
        };
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mHorizontalScrollView, onTouchListener);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, onTouchListener);
    }

    private void createInnerScrollView(UIScrollView uIScrollView) {
        CustomHorizontalScrollView customHorizontalScrollView = new CustomHorizontalScrollView(getContext(), uIScrollView);
        this.mHorizontalScrollView = customHorizontalScrollView;
        customHorizontalScrollView.setOverScrollMode(2);
        this.mHorizontalScrollView.setFadingEdgeLength(0);
        this.mHorizontalScrollView.setWillNotDraw(true);
    }

    public void addOnScrollListener(OnScrollListener onScrollListener) {
        if (this.mOnScrollListenerList == null) {
            this.mOnScrollListenerList = new ArrayList<>();
        }
        if (onScrollListener != null) {
            this.mOnScrollListenerList.add(onScrollListener);
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public void addView(View view) {
        if (this.isLinearLayoutExist) {
            this.mLinearLayout.addView(view);
        } else {
            super.addView(view);
            this.isLinearLayoutExist = true;
        }
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if (this.mUIScrollView.isEnableNewGesture()) {
            return super.canScrollVertically(i);
        }
        if ((!this.mForceCanScroll || this.isHorizontal) && !super.canScrollVertically(i)) {
            return false;
        }
        return true;
    }

    public boolean handleConsumeGesture(MotionEvent motionEvent) {
        if (!isConsumeGesture(motionEvent)) {
            return false;
        }
        if (motionEvent.getActionMasked() == 1) {
            this.isUserDragging = false;
        }
        return true;
    }

    public boolean isConsumeGesture(MotionEvent motionEvent) {
        Boolean bool;
        if (this.mUIScrollView.isEnableNewGesture() && (bool = this.mConsumeGesture) != null && !bool.booleanValue() && motionEvent.getActionMasked() != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.isLinearLayoutExist) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mLinearLayout, view);
        } else {
            INVOKESPECIAL_com_lynx_tasm_behavior_ui_scroll_AndroidScrollView_com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
            this.isLinearLayoutExist = true;
        }
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        if (this.isLinearLayoutExist) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.mLinearLayout, i);
        } else {
            INVOKESPECIAL_com_lynx_tasm_behavior_ui_scroll_AndroidScrollView_com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, i);
            this.isLinearLayoutExist = true;
        }
    }

    public void setOrientation(int i) {
        if (i == 0) {
            this.mLinearLayout.setOrientation(0);
            this.isHorizontal = true;
        } else {
            if (i != 1) {
                return;
            }
            this.mLinearLayout.setOrientation(1);
            this.isHorizontal = false;
        }
    }

    public void triggerOnFling(int i) {
        ArrayList<OnScrollListener> arrayList = this.mOnScrollListenerList;
        if (arrayList != null) {
            Iterator<OnScrollListener> it = arrayList.iterator();
            while (it.hasNext()) {
                OnScrollListener next = it.next();
                if (next != null) {
                    next.onFling(i);
                }
            }
        }
    }

    public void triggerOnScrollStateChanged(int i) {
        ArrayList<OnScrollListener> arrayList = this.mOnScrollListenerList;
        if (arrayList != null) {
            Iterator<OnScrollListener> it = arrayList.iterator();
            while (it.hasNext()) {
                OnScrollListener next = it.next();
                if (next != null) {
                    next.onScrollStateChanged(i);
                }
            }
        }
    }

    public void autoScroll(ReadableMap readableMap) {
        double d = readableMap.getDouble("rate", 0.0d);
        if (readableMap.getBoolean("start", true)) {
            int iDipToPx = (int) PixelUtils.dipToPx(d / 60.0d);
            if (d == 0.0d) {
                LLog.e("LynxUIScrollView", "the rate of speed  is not right, current value is 0");
                return;
            }
            if (!this.mNeedAutoScroll) {
                this.mNeedAutoScroll = true;
                this.mAutoScrollRate = iDipToPx;
                SmoothScrollRunnable smoothScrollRunnable = new SmoothScrollRunnable(this);
                this.mSmoothScrollRunnable = smoothScrollRunnable;
                TimonTransmit.android_view_View_post(this, smoothScrollRunnable);
                return;
            }
            return;
        }
        this.mNeedAutoScroll = false;
        this.mAutoScrollRate = 0;
    }

    public boolean com_lynx_tasm_behavior_ui_scroll_AndroidScrollView__dispatchTouchEvent$___twin___(MotionEvent motionEvent) {
        if (this.mUIScrollView.isEnableNewGesture()) {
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

    public boolean com_lynx_tasm_behavior_ui_scroll_AndroidScrollView__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        if (this.isHorizontal) {
            return false;
        }
        if (this.mUIScrollView.mPreferenceConsumeGesture) {
            requestDisallowInterceptTouchEvent(true);
        }
        if (isNotIncludeNativeGesture() || isConsumeGesture(motionEvent)) {
            return false;
        }
        if (isNeedInterceptGesture()) {
            return this.mInterceptGesture.booleanValue();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void notifyStateChange(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyStateChange ");
        sb.append(this.mScrollState);
        sb.append(" -> ");
        sb.append(i);
        LLog.i("LynxUIScrollView", StringBuilderCache.release(sb));
        int i2 = this.mScrollState;
        if (i2 != i) {
            this.mLastScrollState = i2;
            this.mScrollState = i;
            triggerOnScrollStateChanged(i);
        }
    }

    public void abortAnimation(View view) {
        Field declaredField;
        try {
            if (view instanceof HorizontalScrollView) {
                declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
            } else {
                if (view instanceof ScrollView) {
                    declaredField = ScrollView.class.getDeclaredField("mScroller");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("did not find mScroller in ");
                sb.append(view.getClass().getName());
                LLog.w("AndroidScrollView", StringBuilderCache.release(sb));
            }
            if (declaredField != null) {
                declaredField.setAccessible(true);
                OverScroller overScroller = (OverScroller) declaredField.get(view);
                if (!overScroller.isFinished()) {
                    overScroller.abortAnimation();
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("did not find mScroller in ");
            sb2.append(view.getClass().getName());
            LLog.w("AndroidScrollView", StringBuilderCache.release(sb2));
        } catch (Throwable th) {
            LLog.w("AndroidScrollView", th.getMessage());
        }
    }

    public void setScrollToIndex(int i) {
        int childCount;
        int left;
        UIScrollView uIScrollView = this.mUIScrollView;
        if (uIScrollView != null && (childCount = uIScrollView.getChildCount()) != 0 && i >= 0 && i < childCount && this.mUIScrollView.getChildAt(i) != null) {
            if (this.isHorizontal) {
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mHorizontalScrollView);
                this.mHorizontalScrollView.getScrollX();
                LynxBaseUI childAt = this.mUIScrollView.getChildAt(i);
                if (ViewCompat.getLayoutDirection(this) == 1) {
                    left = (childAt.getLeft() + childAt.getWidth()) - this.mUIScrollView.getWidth();
                } else {
                    left = childAt.getLeft();
                }
                setScrollTo(left, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, false);
                return;
            }
            setScrollTo(getScrollX(), this.mUIScrollView.getChildAt(i).getTop(), false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int iWidth;
        int iHeight;
        Drawable background = getBackground();
        if (background instanceof BackgroundDrawable) {
            BackgroundDrawable backgroundDrawable = (BackgroundDrawable) background;
            RectF directionAwareBorderInsets = backgroundDrawable.getDirectionAwareBorderInsets();
            BorderRadius borderRadius = backgroundDrawable.getBorderRadius();
            Rect bounds = this.mUiBound;
            if (bounds == null) {
                bounds = background.getBounds();
            }
            Path path = new Path();
            float f = bounds.left + directionAwareBorderInsets.left;
            float f2 = bounds.top + directionAwareBorderInsets.top;
            int i = this.mLastScrollY;
            RectF rectF = new RectF(f, f2 + i, bounds.right - directionAwareBorderInsets.right, (bounds.bottom - directionAwareBorderInsets.bottom) + i);
            if (borderRadius == null) {
                path.addRect(rectF, Path.Direction.CW);
            } else {
                path.addRoundRect(rectF, BackgroundDrawable.RoundRectPath.newBorderRadius(borderRadius.getArray(), directionAwareBorderInsets, 1.0f), Path.Direction.CW);
            }
            int iSave = canvas.save();
            canvas.clipPath(path);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
            return;
        }
        if (getParent() instanceof ViewGroup) {
            getParent();
            if (getClipBounds() == null) {
                Rect rect = this.mClipRect;
                int scrollX = getScrollX();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                int scrollX2 = getScrollX();
                Rect rect2 = this.mUiBound;
                if (rect2 == null) {
                    iWidth = getWidth();
                } else {
                    iWidth = rect2.width();
                }
                int i2 = scrollX2 + iWidth;
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                Rect rect3 = this.mUiBound;
                if (rect3 == null) {
                    iHeight = getHeight();
                } else {
                    iHeight = rect3.height();
                }
                rect.set(scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i2, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 + iHeight);
                canvas.clipRect(this.mClipRect);
            }
        }
        super.dispatchDraw(canvas);
    }

    public boolean com_lynx_tasm_behavior_ui_scroll_AndroidScrollView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        boolean z;
        if (this.isHorizontal || isNotIncludeNativeGesture() || handleConsumeGesture(motionEvent)) {
            return false;
        }
        if (isInterceptGestureNotNull()) {
            if (motionEvent.getActionMasked() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            } else {
                if (motionEvent.getActionMasked() == 2) {
                    getParent().requestDisallowInterceptTouchEvent(this.mInterceptGesture.booleanValue());
                    boolean zBooleanValue = this.mInterceptGesture.booleanValue();
                    if (!this.mInterceptGesture.booleanValue()) {
                        return super.onTouchEvent(motionEvent);
                    }
                    return zBooleanValue;
                }
                if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                    this.mInterceptGesture = null;
                }
            }
        }
        if (motionEvent.getAction() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.mHandleTouchMove = z;
        try {
            try {
                boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 1) {
                    this.isUserDragging = false;
                    this.mHandleTouchMove = false;
                    this.mUIScrollView.scrollToBounce(true);
                    stopNestedScroll(0);
                } else {
                    if (motionEvent.getAction() == 0) {
                        this.isUserDragging = true;
                        this.mUIScrollView.recognizeGestureInternal(this.mScrollState);
                        return zOnTouchEvent;
                    }
                    if (motionEvent.getAction() == 3) {
                        this.mHandleTouchMove = false;
                        stopNestedScroll(0);
                        return zOnTouchEvent;
                    }
                }
                return zOnTouchEvent;
            } catch (IllegalStateException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AndroidScrollView onTouchEvent: ");
                sb.append(motionEvent.getAction());
                sb.append(", ");
                sb.append(e.getMessage());
                LLog.e("LynxUIScrollView", StringBuilderCache.release(sb));
                if (motionEvent.getAction() == 1) {
                    this.isUserDragging = false;
                    this.mHandleTouchMove = false;
                    this.mUIScrollView.scrollToBounce(true);
                    stopNestedScroll(0);
                } else {
                    if (motionEvent.getAction() == 0) {
                        this.isUserDragging = true;
                        this.mUIScrollView.recognizeGestureInternal(this.mScrollState);
                        return false;
                    }
                    if (motionEvent.getAction() == 3) {
                        this.mHandleTouchMove = false;
                        stopNestedScroll(0);
                        return false;
                    }
                }
                return false;
            }
        } catch (Throwable unused) {
            if (motionEvent.getAction() == 1) {
                this.isUserDragging = false;
                this.mHandleTouchMove = false;
                this.mUIScrollView.scrollToBounce(true);
                stopNestedScroll(0);
            } else {
                if (motionEvent.getAction() == 0) {
                    this.isUserDragging = true;
                    this.mUIScrollView.recognizeGestureInternal(this.mScrollState);
                    return false;
                }
                if (motionEvent.getAction() == 3) {
                    this.mHandleTouchMove = false;
                    stopNestedScroll(0);
                    return false;
                }
            }
            return false;
        }
    }

    public static void INVOKESPECIAL_com_lynx_tasm_behavior_ui_scroll_AndroidScrollView_com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(NestedScrollView nestedScrollView, View view) {
        RemoveViewLancet.addHookInfoIfEnabled(nestedScrollView, view);
        super.removeView(view);
    }

    public static void INVOKESPECIAL_com_lynx_tasm_behavior_ui_scroll_AndroidScrollView_com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(NestedScrollView nestedScrollView, int i) {
        RemoveViewLancet.addHookInfoIfEnabled(nestedScrollView);
        super.removeViewAt(i);
    }

    public static boolean com_lynx_tasm_behavior_ui_scroll_AndroidScrollView_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_dispatchScrollViewTouchEvent(AndroidScrollView androidScrollView, MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return androidScrollView.com_lynx_tasm_behavior_ui_scroll_AndroidScrollView__dispatchTouchEvent$___twin___(motionEvent);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.NestedScrollView, android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f2) {
        boolean zDispatchNestedPreFling = super.dispatchNestedPreFling(f, f2);
        if (zDispatchNestedPreFling) {
            triggerOnScrollStateChanged(4);
        }
        return zDispatchNestedPreFling;
    }

    public void setMeasuredSize(int i, int i2) {
        this.mMeasuredHeight = i2;
        this.mMeasuredWidth = i;
        LinearLayout linearLayout = this.mLinearLayout;
        if (linearLayout != null) {
            linearLayout.requestLayout();
        }
    }

    public static boolean com_lynx_tasm_behavior_ui_scroll_AndroidScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(AndroidScrollView androidScrollView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(androidScrollView.com_lynx_tasm_behavior_ui_scroll_AndroidScrollView__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, androidScrollView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_lynx_tasm_behavior_ui_scroll_AndroidScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AndroidScrollView androidScrollView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(androidScrollView.com_lynx_tasm_behavior_ui_scroll_AndroidScrollView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, androidScrollView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.isLinearLayoutExist) {
            this.mLinearLayout.addView(view, layoutParams);
        } else {
            super.addView(view, layoutParams);
            this.isLinearLayoutExist = true;
        }
    }

    public AndroidScrollView(Context context, UIScrollView uIScrollView) {
        super(context, uIScrollView);
        this.mIsDownEventHandled = true;
        this.mUIScrollView = uIScrollView;
        setVerticalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFadingEdgeLength(0);
        setScrollContainer(false);
        this.mClipRect = new Rect();
        this.mOnScrollListenerList = new ArrayList<>();
        if (this.mLinearLayout == null) {
            createLinearLayout();
            createInnerScrollView(this.mUIScrollView);
            this.mHorizontalScrollView.addView(this.mLinearLayout, new FrameLayout.LayoutParams(-1, -1));
            addView(this.mHorizontalScrollView, new FrameLayout.LayoutParams(-2, -2));
        }
        this.mScrollerEndDetectionTask = new ScrollerEndDetectionTask(this);
    }

    public void sendScrollToEdgeEvent(int i, int i2) {
        int iUpdateBorderStatus = this.mUIScrollView.updateBorderStatus(i, i2, 0, 0);
        if (this.mUIScrollView.mEnableScrollToLowerEdgeEvent && UIScrollView.isLower(iUpdateBorderStatus)) {
            this.mUIScrollView.sendCustomEvent(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), "scrolltoloweredge");
        }
        if (this.mUIScrollView.mEnableScrollToUpperEdgeEvent && UIScrollView.isUpper(iUpdateBorderStatus)) {
            this.mUIScrollView.sendCustomEvent(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), "scrolltoupperedge");
        }
        if (this.mUIScrollView.mEnableScrollToNormalStateEvent && !UIScrollView.isUpper(iUpdateBorderStatus) && !UIScrollView.isLower(iUpdateBorderStatus)) {
            this.mUIScrollView.sendCustomEvent(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), "scrolltonormalstate");
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        if (this.isLinearLayoutExist) {
            this.mLinearLayout.addView(view, i);
        } else {
            super.addView(view, i);
            this.isLinearLayoutExist = true;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.NestedScrollView, android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        boolean zDispatchNestedFling = super.dispatchNestedFling(f, f2, z);
        if (zDispatchNestedFling) {
            triggerOnScrollStateChanged(4);
        }
        return zDispatchNestedFling;
    }

    public void setScrollTo(int i, int i2, boolean z) {
        if (this.mLastScrollX == i && this.mLastScrollY == i2) {
            return;
        }
        if (z) {
            if (this.isHorizontal) {
                this.mHorizontalScrollView.setSmoothScrollingEnabled(true);
                this.mHorizontalScrollView.smoothScrollToInternal(i, i2);
                return;
            } else {
                setSmoothScrollingEnabled(true);
                smoothScrollToInternal(i, i2);
                return;
            }
        }
        if (this.isHorizontal) {
            abortAnimation(this.mHorizontalScrollView);
            this.mHorizontalScrollView.scrollTo(i, i2);
        } else {
            abortAnimation(this);
            scrollTo(i, i2);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        if (this.isLinearLayoutExist) {
            this.mLinearLayout.addView(view, i, i2);
        } else {
            super.addView(view, i, i2);
            this.isLinearLayoutExist = true;
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.isLinearLayoutExist) {
            this.mLinearLayout.addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
            this.isLinearLayoutExist = true;
        }
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.mLinearLayout.setPadding(i, i2, i3, i4);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.NestedScrollView, android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2);
        if (zDispatchNestedPreScroll) {
            triggerOnScrollStateChanged(4);
        }
        return zDispatchNestedPreScroll;
    }

    public void triggerOnScrollChanged(int i, int i2, int i3, int i4) {
        ArrayList<OnScrollListener> arrayList = this.mOnScrollListenerList;
        if (arrayList != null) {
            Iterator<OnScrollListener> it = arrayList.iterator();
            while (it.hasNext()) {
                OnScrollListener next = it.next();
                if (next != null) {
                    next.onScrollChanged(i, i2, i3, i4);
                }
            }
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (i2 == this.mLastScrollY) {
            return;
        }
        this.mLastScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        if (this.mScrollState == 0) {
            transferToScroll();
        }
        triggerOnScrollChanged(i, i2, i3, i4);
        if (!this.isUserDragging && !this.mNeedAutoScroll) {
            this.mUIScrollView.scrollToBounce(true);
        }
        sendScrollToEdgeEvent(i, i2);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.NestedScrollView, androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
        if (zDispatchNestedPreScroll) {
            triggerOnScrollStateChanged(4);
        }
        return zDispatchNestedPreScroll;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.NestedScrollView, android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        boolean zDispatchNestedScroll = super.dispatchNestedScroll(i, i2, i3, i4, iArr);
        if (zDispatchNestedScroll) {
            triggerOnScrollStateChanged(4);
        }
        return zDispatchNestedScroll;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.isHorizontal) {
            int bounceScrollRange = this.mBounceGestureHelper.getBounceScrollRange();
            if (this.mEnableNewBounce && bounceScrollRange > 0 && bounceScrollRange != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) {
                setScrollTo(getScrollX(), bounceScrollRange, false);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.NestedScrollView, androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        boolean zDispatchNestedScroll = super.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
        if (zDispatchNestedScroll) {
            triggerOnScrollStateChanged(4);
        }
        return zDispatchNestedScroll;
    }
}
