package com.tt.miniapp.base.ui.viewwindow;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.language.LanguageChangeListener;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.util.UIUtils;
import defpackage.v2;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class ViewWindowSlideLayout extends FrameLayout implements LanguageChangeListener {
    public static final Companion Companion = new Companion();
    public OnDragListener dragListener;
    public volatile boolean forceClose;
    public volatile boolean isBeingClosed;
    public volatile boolean isBeingDragged;
    public volatile boolean isBeingFlung;
    public boolean isInterceptSlide;
    public boolean isInterceptedWhenStart;
    public boolean isUserDragEnable;
    public boolean isUserFlingEnable;
    public long lastDownTime;
    public ViewGroup mContainer;
    public int mDownAreaMaxX;
    public volatile int mDragCloseMinDest;
    public final Scroller mFlingScroller;
    public boolean mHasTriggeredDrag;
    public float mInitialMotionX;
    public float mInitialMotionY;
    public float mLastMotionX;
    public float mLastMotionY;
    public int mMinFlingVelocity;
    public int mMinSlideXDest;
    public int mMinXSlop;
    public int mMinYSlop;
    public final Lazy mShadowView$delegate;
    public int mShadowViewWidth;
    public VelocityTracker mVelocityTracker;
    public boolean needSendInterceptEvent;
    public int scrollDirection;
    public int scrollRule;
    public boolean shouldPerformDrag;
    public boolean shouldPerformFling;
    public int swipeMode;

    public static final class Companion {
    }

    public interface OnDragListener {

        /* loaded from: classes4.dex */
        public static final class DefaultImpls {
            public static void onFirstTriggerDrag(OnDragListener onDragListener) {
            }
        }

        void onFirstTriggerDrag();

        void onScrollFinish(boolean z);

        void onScrollStart();
    }

    public void dispatchSwipeBackEvent() {
    }

    public boolean isInterceptClose() {
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_base_ui_viewwindow_ViewWindowSlideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    public boolean onSlideInterceptEvent() {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_base_ui_viewwindow_ViewWindowSlideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public boolean shouldCloseWithoutMoveUp() {
        return false;
    }

    public boolean shouldHandleFirstTrigger() {
        return false;
    }

    public void updateCurrX(int i) {
    }

    public void updateCurrY(float f) {
    }

    public final OnDragListener getDragListener() {
        return this.dragListener;
    }

    public final boolean getMHasTriggeredDrag() {
        return this.mHasTriggeredDrag;
    }

    public boolean isDragEnabled() {
        return this.isUserDragEnable;
    }

    public boolean isFlingEnabled() {
        return this.isUserFlingEnable;
    }

    private final int getEndYBound() {
        return getBottom();
    }

    private final int getStartXBound() {
        return getLeft();
    }

    private final int getStartYBound() {
        return getTop();
    }

    public int getShadowHeight() {
        return getHeight();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        config();
    }

    private final void attachEdgeEffect() {
        if (this.scrollDirection == 0) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.attachEdgeEffect.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewWindowSlideLayout viewWindowSlideLayout;
                    ViewGroup viewGroup;
                    if (ViewWindowSlideLayout.this.getMShadowView().getParent() == null && (viewGroup = (viewWindowSlideLayout = ViewWindowSlideLayout.this).mContainer) != null) {
                        View mShadowView = viewWindowSlideLayout.getMShadowView();
                        ViewWindowSlideLayout viewWindowSlideLayout2 = ViewWindowSlideLayout.this;
                        viewGroup.addView(mShadowView, new ViewGroup.LayoutParams(viewWindowSlideLayout2.mShadowViewWidth, viewWindowSlideLayout2.getHeight()));
                    }
                }
            });
        }
    }

    private final void releaseEdgeEffect() {
        if (this.scrollDirection == 0) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.releaseEdgeEffect.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewWindowSlideLayout viewWindowSlideLayout;
                    ViewGroup viewGroup;
                    if (ViewWindowSlideLayout.this.getMShadowView().getParent() != null && (viewGroup = (viewWindowSlideLayout = ViewWindowSlideLayout.this).mContainer) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewWindowSlideLayout.getMShadowView());
                    }
                }
            });
        }
    }

    public final View getMShadowView() {
        return (View) this.mShadowView$delegate.getValue();
    }

    public final boolean isNormalDirection() {
        return !LocaleManager.getInst().isRTL();
    }

    public void onLanguageChange() {
        BdpPool.runOnMain(new ALambdaS878S0100000_47(this, 288));
    }

    private final int getEndXBound() {
        if (isNormalDirection()) {
            return getRight();
        }
        return -getRight();
    }

    private final void initVelocityTracker() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
    }

    private final void recycleVelocityTracker() {
        BdpLogger.i("ViewWindowSlideLayout", "recycleVelocityTracker");
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.mVelocityTracker = null;
    }

    public final void close() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ViewWindowSlideLayout", "close");
        }
        endDrag();
    }

    private final void updateDragCloseMinDest() {
        double d;
        if (this.scrollDirection == 0) {
            d = 0.25d;
        } else {
            d = 0.55d;
        }
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update drag close min dest, ratio:");
            sb.append(d);
            BdpLogger.d("ViewWindowSlideLayout", StringBuilderCache.release(sb));
        }
        this.mDragCloseMinDest = (int) (d * WindowAdapterUtil.getScreenAvailableWidth(getContext()));
    }

    public final GradientDrawable genBackgroundMaskDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{0, 1291845632});
        gradientDrawable.setShape(0);
        if (isNormalDirection()) {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            return gradientDrawable;
        }
        gradientDrawable.setOrientation(GradientDrawable.Orientation.RIGHT_LEFT);
        return gradientDrawable;
    }

    public final void releaseDragStatus() {
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseDragStatus, isBeingDragged=");
            sb.append(this.isBeingDragged);
            BdpLogger.d("ViewWindowSlideLayout", StringBuilderCache.release(sb));
        }
        if (this.isBeingDragged) {
            endDrag();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mFlingScroller.computeScrollOffset()) {
            if (this.scrollDirection == 0) {
                int x = (int) getX();
                int currX = this.mFlingScroller.getCurrX();
                if (x != currX) {
                    updateCurrX(currX);
                    horizontallyScrollDragTo(currX);
                }
            } else {
                int y = (int) getY();
                int currY = this.mFlingScroller.getCurrY();
                if (y != currY) {
                    updateCurrY(currY);
                    verticallyScrollDragTo(currY);
                }
            }
            postInvalidate();
            if ((this.isBeingDragged || this.isBeingFlung || this.forceClose) && this.mFlingScroller.isFinished()) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("ViewWindowSlideLayout", "computeScroll finish");
                }
                endDrag();
            }
        }
    }

    public final void config() {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinXSlop = scaledTouchSlop;
        this.mMinYSlop = scaledTouchSlop * 4;
        this.mShadowViewWidth = DensityUtil.dip2px(getContext(), 11.0f);
        this.mDownAreaMaxX = DensityUtil.dip2px(getContext(), 80.0f);
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        updateDragCloseMinDest();
        this.mMinSlideXDest = (int) (WindowAdapterUtil.getScreenAvailableWidth(getContext()) * 0.25d);
    }

    public void reset() {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reset, isBeingDragged:");
            sb.append(this.isBeingDragged);
            sb.append(", isBeingFlung:");
            sb.append(this.isBeingFlung);
            sb.append(", forceClose:");
            sb.append(this.forceClose);
            sb.append(", isBeingClosed:");
            sb.append(this.isBeingClosed);
            BdpLogger.d("ViewWindowSlideLayout", StringBuilderCache.release(sb));
        }
        if (!this.isBeingDragged && !this.isBeingFlung) {
            setX(getLeft());
            setY(getTop());
            updateCurrY(getY());
            updateCurrY(getX());
            endDrag();
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ViewWindowSlideLayout", "drag or fling, do not reset");
        }
    }

    public final void resetByScroll() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetByScroll, this=");
        sb.append(this);
        sb.append(", isBeingDragged=");
        sb.append(this.isBeingDragged);
        BdpLogger.i("ViewWindowSlideLayout", StringBuilderCache.release(sb));
        if (this.isBeingDragged) {
            endDrag();
            if (this.scrollDirection == 0) {
                this.mFlingScroller.startScroll((int) getX(), 0, (int) (getLeft() - getX()), 0, 300);
            } else {
                this.mFlingScroller.startScroll(0, (int) getY(), 0, (int) (getTop() - getY()), 300);
            }
            postInvalidate();
        }
    }

    public final void scrollToEnd() {
        if (DebugUtil.DEBUG) {
            BdpLogger.d("ViewWindowSlideLayout", "scroll to end");
        }
        this.forceClose = true;
        this.shouldPerformDrag = false;
        this.shouldPerformFling = false;
        if (this.scrollDirection == 0) {
            this.mFlingScroller.startScroll((int) getX(), 0, getEndXBound() - ((int) getX()), 0, 300);
        } else {
            this.mFlingScroller.startScroll(0, (int) getY(), 0, getEndYBound() - ((int) getY()), 300);
        }
        postInvalidate();
    }

    private final void endDrag() {
        final boolean z;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ViewWindowSlideLayout", "endDrag");
        }
        if (!this.mFlingScroller.isFinished()) {
            this.mFlingScroller.abortAnimation();
        }
        if (this.isBeingDragged || this.isBeingFlung || this.forceClose) {
            if (!this.isBeingClosed && !this.forceClose) {
                z = false;
            } else {
                z = true;
            }
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on scroll finish, isBeingDragged:");
                sb.append(this.isBeingDragged);
                sb.append(", isBeingFlung:");
                sb.append(this.isBeingFlung);
                sb.append(", forceClose:");
                sb.append(this.forceClose);
                sb.append(", isBeingClosed:");
                sb.append(this.isBeingClosed);
                sb.append(", isClosed:");
                sb.append(z);
                BdpLogger.d("ViewWindowSlideLayout", StringBuilderCache.release(sb));
            }
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.endDrag.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    OnDragListener dragListener = ViewWindowSlideLayout.this.getDragListener();
                    if (dragListener != null) {
                        dragListener.onScrollFinish(z);
                    }
                }
            });
        }
        this.isBeingDragged = false;
        this.isBeingFlung = false;
        this.isBeingClosed = false;
        this.forceClose = false;
        this.mInitialMotionX = 0.0f;
        this.mInitialMotionY = 0.0f;
        this.mLastMotionX = 0.0f;
        this.mLastMotionY = 0.0f;
        releaseEdgeEffect();
    }

    public final void setDragListener(OnDragListener onDragListener) {
        this.dragListener = onDragListener;
    }

    public final void setMHasTriggeredDrag(boolean z) {
        this.mHasTriggeredDrag = z;
    }

    public final void setScrollRuleWhenSlide(int i) {
        int i2 = 1;
        if (i != 1) {
            i2 = 0;
        }
        this.scrollRule = i2;
    }

    private final void horizontallyScrollDragTo(final int i) {
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.horizontallyScrollDragTo.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float fMin;
                float f = i;
                if (this.isNormalDirection()) {
                    fMin = Math.min(Math.max(f, this.getLeft()), this.getRight());
                } else {
                    fMin = Math.min(Math.max(f, -this.getRight()), this.getLeft());
                }
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("horizontallyScrollDragTo ");
                    sb.append(fMin);
                    BdpLogger.d("ViewWindowSlideLayout", StringBuilderCache.release(sb));
                }
                this.setX(fMin);
                if (this.getShadowHeight() < this.getHeight()) {
                    this.getMShadowView().setTranslationY(this.getHeight() - r3);
                } else {
                    this.getMShadowView().setTranslationY(0.0f);
                }
                if (this.isNormalDirection()) {
                    this.getMShadowView().setX(fMin - this.mShadowViewWidth);
                } else {
                    this.getMShadowView().setX(fMin + this.getWidth());
                }
            }
        });
    }

    private final float transXtoRatioY(float f) {
        return getEndYBound() * (f / getEndXBound());
    }

    private final void verticallyScrollDragTo(final int i) {
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.verticallyScrollDragTo.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float fMin = Math.min(Math.max(i, this.getTop()), this.getBottom());
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("verticallyScrollDragTo ");
                    sb.append(fMin);
                    BdpLogger.d("ViewWindowSlideLayout", StringBuilderCache.release(sb));
                }
                this.setY(fMin);
            }
        });
    }

    public final void setIsInterceptSlide(boolean z) {
        if (this.swipeMode != 0 && z) {
            return;
        }
        this.isInterceptSlide = z;
    }

    public final void setSwipeBackMode(int i) {
        this.swipeMode = i;
        boolean z = false;
        if (i != 0) {
            this.isInterceptSlide = false;
            z = true;
        }
        setDragEnable(z);
    }

    public void setDragEnable(boolean z) {
        BdpLogger.i("ViewWindowSlideLayout", "setDragEnable", Boolean.valueOf(z));
        this.isUserDragEnable = z;
        this.isUserFlingEnable = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewWindowSlideLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mFlingScroller = new Scroller(context, new DecelerateInterpolator());
        this.isUserDragEnable = true;
        this.isUserFlingEnable = true;
        UIUtils.setProperLayoutDirection(this);
        LocaleManager.getInst().registerLangChangeListener(this);
        this.mShadowView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 287));
    }

    public boolean com_tt_miniapp_base_ui_viewwindow_ViewWindowSlideLayout__onInterceptTouchEvent$___twin___(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return super.onInterceptTouchEvent(event);
                    }
                } else {
                    return isTriggerSliding(event.getRawX(), event.getRawY(), this.mInitialMotionX, this.mInitialMotionY);
                }
            }
            endDrag();
            return false;
        }
        return processDown(event);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean com_tt_miniapp_base_ui_viewwindow_ViewWindowSlideLayout__onTouchEvent$___twin___(android.view.MotionEvent r3) {
        /*
            r2 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r1 = r3.getAction()
            r0 = 1
            if (r1 == r0) goto L1e
            r0 = 2
            if (r1 == r0) goto L1a
            r0 = 3
            if (r1 == r0) goto L1e
            r0 = 4
            if (r1 == r0) goto L1e
        L15:
            boolean r0 = super.onTouchEvent(r3)
            return r0
        L1a:
            r2.processMove(r3)
            goto L15
        L1e:
            r2.processUp(r3)
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.com_tt_miniapp_base_ui_viewwindow_ViewWindowSlideLayout__onTouchEvent$___twin___(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void draw(final Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append(" draw");
        BdpPool.directRun(StringBuilderCache.release(sb), new Callable() { // from class: com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.draw.1
            @Override // java.util.concurrent.Callable
            public final void call() {
                ViewWindowSlideLayout.super.draw(canvas);
            }

            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }
        });
    }

    public final void setScrollDirection(boolean z) {
        String str;
        if (DebugUtil.DEBUGLOG) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scroll direction:");
            if (z) {
                str = "vertical";
            } else {
                str = "horizontal";
            }
            sb.append(str);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.d("ViewWindowSlideLayout", objArr);
        }
        this.scrollDirection = z ? 1 : 0;
        updateDragCloseMinDest();
    }

    private final boolean isPrepareClosing(MotionEvent motionEvent) {
        boolean z;
        if (Math.abs(motionEvent.getRawX() - this.mInitialMotionX) > this.mDragCloseMinDest) {
            z = true;
        } else {
            z = false;
        }
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isPrepareClosing=");
            sb.append(z);
            sb.append(":x=");
            sb.append(motionEvent.getRawX());
            sb.append(", diff=");
            sb.append(Math.abs(motionEvent.getRawX() - this.mInitialMotionX));
            sb.append(", minDest=");
            sb.append(this.mDragCloseMinDest);
            BdpLogger.i("ViewWindowSlideLayout", StringBuilderCache.release(sb));
        }
        return z;
    }

    private final boolean isVelocityExceedThreesHold(boolean z) {
        float xVelocity;
        boolean z2;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
        }
        VelocityTracker velocityTracker2 = this.mVelocityTracker;
        if (velocityTracker2 != null) {
            xVelocity = velocityTracker2.getXVelocity();
        } else {
            xVelocity = 0.0f;
        }
        boolean z3 = true;
        if (xVelocity > this.mMinFlingVelocity) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            this.isBeingFlung = z2;
            if (z2) {
                this.isBeingDragged = false;
            }
        }
        if (DebugUtil.DEBUG) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" isVelocityExceedThreesHold=");
            sb.append(z2);
            sb.append("  ");
            if (this.mVelocityTracker == null) {
                z3 = false;
            }
            sb.append(z3);
            sb.append(" velocityX=");
            sb.append(xVelocity);
            sb.append(", mMinFlingVelocity=");
            sb.append(this.mMinFlingVelocity);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.i("ViewWindowSlideLayout", objArr);
        }
        return z2;
    }

    private final boolean needTriggerSlide(MotionEvent motionEvent) {
        boolean z;
        if (Math.abs(motionEvent.getRawX() - this.mInitialMotionX) > this.mMinSlideXDest) {
            z = true;
        } else {
            z = false;
        }
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needTriggerSlide=");
            sb.append(z);
            sb.append(":x=");
            sb.append(motionEvent.getRawX());
            sb.append(", diff=");
            sb.append(Math.abs(motionEvent.getRawX() - this.mInitialMotionX));
            sb.append(", minDest=");
            sb.append(this.mMinSlideXDest);
            BdpLogger.i("ViewWindowSlideLayout", StringBuilderCache.release(sb));
        }
        return z;
    }

    private final void performDrag(MotionEvent motionEvent) {
        float f = this.mLastMotionX;
        if (f == 0.0f) {
            f = this.mInitialMotionX + this.mMinXSlop;
        }
        float rawX = motionEvent.getRawX() - f;
        this.mLastMotionX = motionEvent.getRawX();
        this.mLastMotionY = motionEvent.getRawY();
        if (this.scrollDirection == 0) {
            int x = (int) (getX() + rawX);
            updateCurrX(x);
            horizontallyScrollDragTo(x);
            return;
        }
        float y = getY();
        if (this.scrollRule != 0) {
            rawX = transXtoRatioY(rawX);
        }
        float f2 = y + rawX;
        updateCurrY(f2);
        verticallyScrollDragTo((int) f2);
        if (!shouldCloseWithoutMoveUp()) {
            return;
        }
        this.isBeingClosed = isPrepareClosing(motionEvent);
        if (!this.isBeingClosed || isInterceptClose()) {
            return;
        }
        scrollToEnd();
    }

    private final boolean processDown(MotionEvent motionEvent) {
        this.isInterceptedWhenStart = false;
        if (this.isBeingDragged || this.isBeingFlung || this.forceClose || !this.mFlingScroller.isFinished()) {
            return true;
        }
        this.mInitialMotionX = motionEvent.getRawX();
        this.mInitialMotionY = motionEvent.getRawY();
        this.shouldPerformDrag = isDragEnabled();
        this.shouldPerformFling = isFlingEnabled();
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processDown, shouldPerformDrag:");
            sb.append(this.shouldPerformDrag);
            sb.append(", shouldPerformFling:");
            sb.append(this.shouldPerformFling);
            BdpLogger.i("ViewWindowSlideLayout", StringBuilderCache.release(sb));
        }
        if (this.shouldPerformFling || this.isInterceptSlide) {
            initVelocityTracker();
        }
        if (!this.shouldPerformDrag && !this.shouldPerformFling) {
            return false;
        }
        ViewParent parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        this.mContainer = (ViewGroup) parent;
        return false;
    }

    public final void updateDragCloseMinDest(double d) {
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update drag close min dest, ratio:");
            sb.append(d);
            BdpLogger.d("ViewWindowSlideLayout", StringBuilderCache.release(sb));
        }
        this.mDragCloseMinDest = (int) (d * WindowAdapterUtil.getScreenAvailableWidth(getContext()));
    }

    private final boolean processMove(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (this.isInterceptedWhenStart) {
            return true;
        }
        if ((this.shouldPerformFling || this.isInterceptSlide) && (velocityTracker = this.mVelocityTracker) != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (this.isInterceptSlide && !this.shouldPerformFling && !this.shouldPerformDrag) {
            if (motionEvent.getDownTime() != this.lastDownTime) {
                this.lastDownTime = motionEvent.getDownTime();
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                this.needSendInterceptEvent = true;
            }
            if (this.needSendInterceptEvent && needTriggerSlide(motionEvent)) {
                this.needSendInterceptEvent = false;
                dispatchSwipeBackEvent();
            }
            return true;
        }
        if (!this.shouldPerformDrag) {
            return false;
        }
        if (onSlideInterceptEvent()) {
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(true);
            }
            this.isInterceptedWhenStart = true;
            recycleVelocityTracker();
            return true;
        }
        if (!this.isBeingDragged) {
            this.isBeingDragged = true;
            ViewParent parent3 = getParent();
            if (parent3 != null) {
                parent3.requestDisallowInterceptTouchEvent(true);
            }
            attachEdgeEffect();
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.processMove.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    OnDragListener dragListener = ViewWindowSlideLayout.this.getDragListener();
                    if (dragListener != null) {
                        dragListener.onScrollStart();
                    }
                }
            });
        }
        if (this.isBeingDragged && this.mFlingScroller.isFinished()) {
            performDrag(motionEvent);
        }
        return true;
    }

    private final void processUp(MotionEvent motionEvent) {
        boolean z;
        int startYBound;
        int startXBound;
        boolean z2;
        if (this.isBeingDragged) {
            this.shouldPerformDrag = false;
            this.isBeingClosed = isPrepareClosing(motionEvent);
            z = true;
        } else {
            z = false;
        }
        if (this.shouldPerformFling) {
            this.shouldPerformFling = false;
            if (!this.isBeingClosed && !isVelocityExceedThreesHold$default(this, false, 1, null)) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.isBeingClosed = z2;
            z = true;
        }
        if (this.isInterceptSlide && this.needSendInterceptEvent && isVelocityExceedThreesHold(false)) {
            this.needSendInterceptEvent = false;
            dispatchSwipeBackEvent();
        }
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processUp, shouldHandle:");
            sb.append(z);
            sb.append(", isBeingClosed:");
            sb.append(this.isBeingClosed);
            BdpLogger.d("ViewWindowSlideLayout", StringBuilderCache.release(sb));
        }
        if (z) {
            if (this.isBeingClosed && isInterceptClose()) {
                this.isBeingClosed = false;
                resetByScroll();
                recycleVelocityTracker();
                return;
            }
            if (this.scrollDirection == 0) {
                int x = (int) getX();
                if (this.isBeingClosed) {
                    startXBound = getEndXBound();
                } else {
                    startXBound = getStartXBound();
                }
                this.mFlingScroller.startScroll(x, 0, startXBound - x, 0, 300);
            } else {
                int y = (int) getY();
                if (this.isBeingClosed) {
                    startYBound = getEndYBound();
                } else {
                    startYBound = getStartYBound();
                }
                this.mFlingScroller.startScroll(0, y, 0, startYBound - y, 300);
            }
            postInvalidate();
        }
        recycleVelocityTracker();
    }

    private final boolean isGestureTriggerSlide(float f, float f2) {
        if (Math.abs(f - f2) >= this.mMinXSlop) {
            return true;
        }
        return false;
    }

    public static boolean com_tt_miniapp_base_ui_viewwindow_ViewWindowSlideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(ViewWindowSlideLayout viewWindowSlideLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(viewWindowSlideLayout.com_tt_miniapp_base_ui_viewwindow_ViewWindowSlideLayout__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, viewWindowSlideLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.ui.vie24.ViewWindowSlideLayout", "com_tt_miniapp_base_ui_viewwindow_ViewWindowSlideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_tt_miniapp_base_ui_viewwindow_ViewWindowSlideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ViewWindowSlideLayout viewWindowSlideLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(viewWindowSlideLayout.com_tt_miniapp_base_ui_viewwindow_ViewWindowSlideLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, viewWindowSlideLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.ui.vie24.ViewWindowSlideLayout", "com_tt_miniapp_base_ui_viewwindow_ViewWindowSlideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final boolean isInDownArea(float f, float f2) {
        if (isNormalDirection()) {
            if (f < this.mDownAreaMaxX + getLeft()) {
                return true;
            }
            return false;
        }
        if (f2 > getRight() - this.mDownAreaMaxX) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean isVelocityExceedThreesHold$default(ViewWindowSlideLayout viewWindowSlideLayout, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = true;
            }
            return viewWindowSlideLayout.isVelocityExceedThreesHold(z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isVelocityExceedThreesHold");
    }

    private final boolean isTriggerSliding(float f, float f2, float f3, float f4) {
        if (this.isBeingDragged || this.isInterceptedWhenStart) {
            return true;
        }
        boolean zIsInDownArea = isInDownArea(f3, f4);
        if (!this.mHasTriggeredDrag && shouldHandleFirstTrigger() && zIsInDownArea && isGestureTriggerSlide(f, f3)) {
            this.mHasTriggeredDrag = true;
            OnDragListener onDragListener = this.dragListener;
            if (onDragListener != null) {
                onDragListener.onFirstTriggerDrag();
            }
        }
        if (!this.shouldPerformDrag && !this.shouldPerformFling && !this.isInterceptSlide) {
            return false;
        }
        if ((!zIsInDownArea && !this.isInterceptSlide) || getParent() == null) {
            return false;
        }
        float f5 = f - f3;
        float f6 = f2 - f4;
        if (isNormalDirection()) {
            if (f5 < 0.0f) {
                return false;
            }
        } else if (f5 > 0.0f) {
            return false;
        }
        if (Math.abs(f5) >= this.mMinXSlop && Math.abs(f6) <= this.mMinYSlop) {
            return true;
        }
        return false;
    }
}
