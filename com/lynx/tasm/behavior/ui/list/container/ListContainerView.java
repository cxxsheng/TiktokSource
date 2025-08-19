package com.lynx.tasm.behavior.ui.list.container;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.ListNodeInfoFetcher;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ui.IDrawChildHook;
import com.lynx.tasm.gesture.arena.GestureArenaManager;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import defpackage.v2;

/* loaded from: classes46.dex */
public class ListContainerView extends NestedScrollContainerView implements IDrawChildHook.IDrawChildHookBinding {
    public Boolean mConsumeGesture;
    public CustomLinearLayout mCustomLinearLayout;
    public IDrawChildHook mDrawChildHook;
    public boolean mForceCanScroll;
    public Boolean mInterceptGesture;
    public boolean mIsDownEventHandled;
    public boolean mIsVertical;
    public int mMeasuredHeight;
    public int mMeasuredWidth;
    public int mPreviousOffsetX;
    public int mPreviousOffsetY;
    public boolean mShouldBlockScrollByListContainer;
    public UIListContainer mUiListContainer;

    @Override // com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_list_container_ListContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_list_container_ListContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public LinearLayout getLinearLayout() {
        return this.mCustomLinearLayout;
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        CustomLinearLayout customLinearLayout = this.mCustomLinearLayout;
        if (customLinearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(customLinearLayout);
        }
    }

    private boolean isInterceptGestureNotNull() {
        if (this.mUiListContainer.isEnableNewGesture() && this.mInterceptGesture != null) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView
    public boolean isRtl() {
        UIListContainer uIListContainer = this.mUiListContainer;
        if (uIListContainer == null) {
            return false;
        }
        return uIListContainer.isRtl();
    }

    private boolean isNeedInterceptGesture() {
        if (isInterceptGestureNotNull() && this.mInterceptGesture.booleanValue()) {
            return true;
        }
        return false;
    }

    private boolean isNotIncludeNativeGesture() {
        if (this.mUiListContainer.isEnableNewGesture() && !this.mUiListContainer.getIncludeNativeGesture()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        GestureArenaManager gestureArenaManager;
        super.computeScroll();
        UIListContainer uIListContainer = this.mUiListContainer;
        if (uIListContainer != null && uIListContainer.isEnableNewGesture() && (gestureArenaManager = this.mUiListContainer.getGestureArenaManager()) != null) {
            gestureArenaManager.computeScroll();
        }
    }

    public void destroy() {
        TraceEvent.beginSection("ListContainerView.destroy");
        this.mDrawChildHook = null;
        this.mUiListContainer = null;
        this.mCustomLinearLayout = null;
        setOnScrollStateChangeListener(null);
        TraceEvent.endSection("ListContainerView.destroy");
    }

    private void createCustomLinearLayoutIfNeeded() {
        if (this.mCustomLinearLayout == null) {
            this.mCustomLinearLayout = new CustomLinearLayout(getContext());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Create CustomLinearLayout: ");
            sb.append(this.mCustomLinearLayout);
            sb.append(", ");
            sb.append(this);
            LLog.i("ListContainerView", StringBuilderCache.release(sb));
        }
        this.mCustomLinearLayout.setOrientation(1);
        this.mCustomLinearLayout.setWillNotDraw(true);
        this.mCustomLinearLayout.setFocusableInTouchMode(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDetachedFromWindow: ");
        sb.append(this);
        sb.append(", ui = ");
        sb.append(this.mUiListContainer);
        LLog.e("ListContainerView", StringBuilderCache.release(sb));
        super.onDetachedFromWindow();
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook.IDrawChildHookBinding
    public void bindDrawChildHook(IDrawChildHook iDrawChildHook) {
        this.mDrawChildHook = iDrawChildHook;
    }

    public void setForceCanScroll(boolean z) {
        this.mForceCanScroll = z;
    }

    public void interceptGesture(boolean z) {
        this.mInterceptGesture = Boolean.valueOf(z);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        CustomLinearLayout customLinearLayout = this.mCustomLinearLayout;
        if (customLinearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(customLinearLayout, i);
        }
    }

    public void consumeGesture(boolean z) {
        this.mConsumeGesture = Boolean.valueOf(z);
        if (z) {
            this.mIsDownEventHandled = false;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView
    public void onGestureRecognizedDuringNestedScroll(boolean z) {
        super.onGestureRecognizedDuringNestedScroll(z);
        UIListContainer uIListContainer = this.mUiListContainer;
        if (uIListContainer != null && z) {
            uIListContainer.recognizeGesturere();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        CustomLinearLayout customLinearLayout = this.mCustomLinearLayout;
        if (customLinearLayout != null) {
            if (customLinearLayout == view) {
                INVOKESPECIAL_com_lynx_tasm_behavior_ui_list_container_ListContainerView_com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, customLinearLayout);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(customLinearLayout, view);
            }
        }
    }

    public class CustomLinearLayout extends LinearLayout {
        public boolean com_lynx_tasm_behavior_ui_list_container_ListContainerView$CustomLinearLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_lynx_tasm_behavior_ui_list_container_ListContainerView$CustomLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            IDrawChildHook iDrawChildHook = ListContainerView.this.mDrawChildHook;
            if (iDrawChildHook != null) {
                iDrawChildHook.beforeDispatchDraw(canvas);
            }
            super.dispatchDraw(canvas);
            IDrawChildHook iDrawChildHook2 = ListContainerView.this.mDrawChildHook;
            if (iDrawChildHook2 != null) {
                iDrawChildHook2.afterDispatchDraw(canvas);
            }
        }

        public CustomLinearLayout(Context context) {
            super(context);
        }

        public static boolean com_lynx_tasm_behavior_ui_list_container_ListContainerView$CustomLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CustomLinearLayout customLinearLayout, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(customLinearLayout.com_lynx_tasm_behavior_ui_list_container_ListContainerView$CustomLinearLayout__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, customLinearLayout);
                    }
                } catch (Exception unused) {
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            ListContainerView listContainerView = ListContainerView.this;
            UIListContainer uIListContainer = listContainerView.mUiListContainer;
            if (uIListContainer == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CustomLinearLayout$$onMeasure: mUiListContainer is null: ");
                sb.append(this);
                sb.append(", ");
                sb.append(ListContainerView.this);
                LLog.e("ListContainerView", StringBuilderCache.release(sb));
                setMeasuredDimension(0, 0);
                return;
            }
            int width = listContainerView.mMeasuredWidth;
            if (width <= 0) {
                width = uIListContainer.getWidth();
            }
            ListContainerView listContainerView2 = ListContainerView.this;
            int height = listContainerView2.mMeasuredHeight;
            if (height <= 0) {
                height = listContainerView2.mUiListContainer.getHeight();
            }
            setMeasuredDimension(width, height);
        }

        @Override // android.view.ViewGroup
        public boolean drawChild(Canvas canvas, View view, long j) {
            boolean zDrawChild;
            Rect rectBeforeDrawChild;
            IDrawChildHook iDrawChildHook = ListContainerView.this.mDrawChildHook;
            if (iDrawChildHook != null && (rectBeforeDrawChild = iDrawChildHook.beforeDrawChild(canvas, view, j)) != null) {
                canvas.save();
                canvas.clipRect(rectBeforeDrawChild);
                zDrawChild = super.drawChild(canvas, view, j);
                canvas.restore();
            } else {
                zDrawChild = super.drawChild(canvas, view, j);
            }
            IDrawChildHook iDrawChildHook2 = ListContainerView.this.mDrawChildHook;
            if (iDrawChildHook2 != null) {
                iDrawChildHook2.afterDrawChild(canvas, view, j);
            }
            return zDrawChild;
        }
    }

    private int contentOffsetXRTL(float f) {
        return (int) Math.max((this.mMeasuredWidth - f) - this.mUiListContainer.getWidth(), 0.0f);
    }

    private boolean isConsumeGesture(MotionEvent motionEvent) {
        Boolean bool;
        if (this.mUiListContainer.isEnableNewGesture() && (bool = this.mConsumeGesture) != null && !bool.booleanValue() && motionEvent.getActionMasked() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView, android.view.View
    public boolean canScrollHorizontally(int i) {
        if ((!this.mForceCanScroll || this.mIsVertical) && !super.canScrollHorizontally(i)) {
            return false;
        }
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView, android.view.View
    public boolean canScrollVertically(int i) {
        if ((!this.mForceCanScroll || !this.mIsVertical) && !super.canScrollVertically(i)) {
            return false;
        }
        return true;
    }

    public void setOrientation(int i) {
        boolean z;
        int i2 = 0;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.mIsVertical = z;
        setIsVertical(z);
        CustomLinearLayout customLinearLayout = this.mCustomLinearLayout;
        if (customLinearLayout != null) {
            if (i == 1) {
                i2 = 1;
            }
            customLinearLayout.setOrientation(i2);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        CustomLinearLayout customLinearLayout = this.mCustomLinearLayout;
        if (customLinearLayout != null) {
            if (customLinearLayout == view) {
                super.addView(customLinearLayout);
            } else {
                customLinearLayout.addView(view);
            }
        }
    }

    public boolean com_lynx_tasm_behavior_ui_list_container_ListContainerView__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        if (this.mUiListContainer == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (isNotIncludeNativeGesture() || isConsumeGesture(motionEvent)) {
            return false;
        }
        if (isNeedInterceptGesture()) {
            return this.mInterceptGesture.booleanValue();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        UIListContainer uIListContainer = this.mUiListContainer;
        if (uIListContainer == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (uIListContainer.isEnableNewGesture()) {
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

    public boolean com_lynx_tasm_behavior_ui_list_container_ListContainerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        if (this.mUiListContainer == null) {
            return super.onTouchEvent(motionEvent);
        }
        if (isNotIncludeNativeGesture() || isConsumeGesture(motionEvent)) {
            return false;
        }
        if (isInterceptGestureNotNull()) {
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
        return super.onTouchEvent(motionEvent);
    }

    public static void INVOKESPECIAL_com_lynx_tasm_behavior_ui_list_container_ListContainerView_com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(NestedScrollContainerView nestedScrollContainerView, View view) {
        RemoveViewLancet.addHookInfoIfEnabled(nestedScrollContainerView, view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        CustomLinearLayout customLinearLayout = this.mCustomLinearLayout;
        if (customLinearLayout != null) {
            if (customLinearLayout == view) {
                super.addView(customLinearLayout, layoutParams);
            } else {
                customLinearLayout.addView(view, layoutParams);
            }
        }
    }

    public ListContainerView(Context context, UIListContainer uIListContainer) {
        super(context);
        this.mIsDownEventHandled = true;
        this.mIsVertical = true;
        this.mUiListContainer = uIListContainer;
        createCustomLinearLayoutIfNeeded();
        addView(this.mCustomLinearLayout, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        CustomLinearLayout customLinearLayout = this.mCustomLinearLayout;
        if (customLinearLayout != null) {
            if (customLinearLayout == view) {
                super.addView(customLinearLayout, i);
            } else {
                customLinearLayout.addView(view, i);
            }
        }
    }

    public void setMeasuredSize(int i, int i2) {
        if (this.mMeasuredWidth != i || this.mMeasuredHeight != i2) {
            this.mMeasuredHeight = i2;
            this.mMeasuredWidth = i;
            CustomLinearLayout customLinearLayout = this.mCustomLinearLayout;
            if (customLinearLayout != null) {
                customLinearLayout.requestLayout();
            }
        }
    }

    public static boolean com_lynx_tasm_behavior_ui_list_container_ListContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(ListContainerView listContainerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(listContainerView.com_lynx_tasm_behavior_ui_list_container_ListContainerView__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, listContainerView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_lynx_tasm_behavior_ui_list_container_ListContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ListContainerView listContainerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(listContainerView.com_lynx_tasm_behavior_ui_list_container_ListContainerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, listContainerView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        CustomLinearLayout customLinearLayout = this.mCustomLinearLayout;
        if (customLinearLayout != null) {
            if (customLinearLayout == view) {
                super.addView(customLinearLayout, i, i2);
            } else {
                customLinearLayout.addView(view, i, i2);
            }
        }
    }

    public void updateContentSizeAndOffset(int i, int i2, int i3) {
        int iContentOffsetXRTL;
        if (this.mIsVertical) {
            if (i != this.mMeasuredHeight) {
                setMeasuredSize(this.mMeasuredWidth, Math.max(i, this.mUiListContainer.getHeight()));
            }
        } else if (i != this.mMeasuredWidth) {
            setMeasuredSize(Math.max(i, this.mUiListContainer.getWidth()), this.mMeasuredHeight);
        }
        this.mShouldBlockScrollByListContainer = true;
        if (this.mIsVertical) {
            int i4 = this.mPreviousOffsetY + i3;
            this.mPreviousOffsetY = i4;
            setScrollY(i4);
        } else {
            this.mPreviousOffsetX += i2;
            if (this.mUiListContainer.isRtl()) {
                iContentOffsetXRTL = contentOffsetXRTL(this.mPreviousOffsetX);
            } else {
                iContentOffsetXRTL = this.mPreviousOffsetX;
            }
            setScrollX(iContentOffsetXRTL);
        }
        this.mShouldBlockScrollByListContainer = false;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        CustomLinearLayout customLinearLayout = this.mCustomLinearLayout;
        if (customLinearLayout != null) {
            if (customLinearLayout == view) {
                super.addView(customLinearLayout, i, layoutParams);
            } else {
                customLinearLayout.addView(view, i, layoutParams);
            }
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        UIListContainer uIListContainer;
        int iContentOffsetXRTL;
        super.onScrollChanged(i, i2, i3, i4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollChanged: ");
        sb.append(i4);
        sb.append(" -> ");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(" -> ");
        sb.append(i);
        LLog.i("ListContainerView", StringBuilderCache.release(sb));
        if (!this.mShouldBlockScrollByListContainer && (uIListContainer = this.mUiListContainer) != null && uIListContainer.getLynxContext() != null) {
            ListNodeInfoFetcher listNodeInfoFetcher = this.mUiListContainer.getLynxContext().getListNodeInfoFetcher();
            if (listNodeInfoFetcher == null) {
                LLog.e("ListContainerView", "onScrollChanged: listNodeInfoFetcher is nullptr");
                return;
            }
            this.mPreviousOffsetY = i2;
            if (this.mUiListContainer.isRtl()) {
                iContentOffsetXRTL = contentOffsetXRTL(i);
            } else {
                iContentOffsetXRTL = i;
            }
            this.mPreviousOffsetX = iContentOffsetXRTL;
            float f = i2;
            listNodeInfoFetcher.scrollByListContainer(this.mUiListContainer.getSign(), this.mPreviousOffsetX, f, i, f);
            this.mUiListContainer.updateStickyTops(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            this.mUiListContainer.updateStickyBottoms(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        }
    }
}
