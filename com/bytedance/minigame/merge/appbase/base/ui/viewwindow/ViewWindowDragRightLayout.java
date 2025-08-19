package com.bytedance.minigame.merge.appbase.base.ui.viewwindow;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ViewWindowDragRightLayout extends FrameLayout {
    public OnDragListener draglistener;
    public View.OnClickListener emptyClickListener;
    public FlingRunnable flingR;
    public boolean inited;
    public boolean isNormalDirection;
    public View mBackgroundMaskView;
    public ViewGroup mContainer;
    public int mDownAreaMaxX;
    public float mDownX;
    public float mDownY;
    public boolean mDragEnable;
    public volatile boolean mDragEnableGlobal;
    public int mDragRightCloseMinX;
    public boolean mIsCurrentInDownArea;
    public int mMaxVelocityX;
    public int mMinimumVelocity;
    public boolean mRightMoving;
    public View mShadowView;
    public int mShadowViewWidth;
    public VelocityTracker mVelocityTracker;
    public int minXSlop;
    public int minYSlop;
    public final int units;

    public interface OnDragListener {
        void onScrollFinish(boolean z);
    }

    public boolean com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public boolean shouldInterceptDrag() {
        return false;
    }

    public class FlingRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public boolean disapper;
        public int disapperTime = 300;
        public boolean isHorizontal;
        public final Scroller mScroller;
        public int screenHeight;
        public int screenWidth;

        public void cancelFling() {
            this.mScroller.forceFinished(true);
        }

        public boolean isFinish() {
            return this.mScroller.isFinished();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (ViewWindowDragRightLayout.this != null && this.mScroller.computeScrollOffset()) {
                    if (this.isHorizontal) {
                        ViewWindowDragRightLayout.this.setDragFrameByLeft(this.mScroller.getCurrX());
                    }
                    ViewWindowDragRightLayout.this.postOnAnimationWrap(this);
                    return;
                }
                ViewWindowDragRightLayout.this.releaseBackgroundMask();
                OnDragListener onDragListener = ViewWindowDragRightLayout.this.draglistener;
                if (onDragListener != null) {
                    onDragListener.onScrollFinish(this.disapper);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ui.vie24.vie35", "ru", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        public FlingRunnable(Context context) {
            this.mScroller = new Scroller(context, new DecelerateInterpolator());
            this.screenHeight = DensityUtil.getScreenHeight(context);
            this.screenWidth = DensityUtil.getScreenWidth(context);
        }

        public void flingLeft(int i, int i2) {
            boolean z = true;
            this.isHorizontal = true;
            if (i != i2) {
                VelocityTracker velocityTracker = ViewWindowDragRightLayout.this.mVelocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.computeCurrentVelocity(1000, r0.mMaxVelocityX);
                    int xVelocity = (int) ViewWindowDragRightLayout.this.mVelocityTracker.getXVelocity();
                    int i3 = ViewWindowDragRightLayout.this.mMaxVelocityX;
                    if (xVelocity > i3) {
                        xVelocity = i3;
                    }
                    if (xVelocity < 0) {
                        this.disapperTime = 350;
                    } else {
                        this.disapperTime = 350 - ((xVelocity * 150) / i3);
                    }
                }
                int iAbs = Math.abs(i2 - i);
                ViewWindowDragRightLayout viewWindowDragRightLayout = ViewWindowDragRightLayout.this;
                if (iAbs <= viewWindowDragRightLayout.mDragRightCloseMinX) {
                    z = false;
                }
                this.disapper = z;
                if (z) {
                    if (i2 > i) {
                        this.mScroller.startScroll(i2, 0, this.screenWidth - i2, 0, this.disapperTime);
                        return;
                    } else {
                        this.mScroller.startScroll(i2, 0, (-viewWindowDragRightLayout.getWidth()) - i2, 0, this.disapperTime);
                        return;
                    }
                }
                int i4 = i - i2;
                this.mScroller.startScroll(i2, 0, i4, 0, Math.min(((Math.abs(i4) * 1800) / this.screenWidth) + 100, 400));
            }
        }
    }

    public void destroyDrag() {
        setDragEnable(false);
        setDragFinishListener(null);
        releaseBackgroundMask();
    }

    public void initIfNecessary() {
        if (this.mDragEnable && this.mDragEnableGlobal) {
            init();
        }
    }

    public boolean isDragEnabled() {
        if (this.mDragEnable && this.mDragEnableGlobal) {
            return true;
        }
        return false;
    }

    private boolean shouldDrag() {
        if (this.mDragEnable && this.mIsCurrentInDownArea && !shouldInterceptDrag() && this.mDragEnableGlobal) {
            return true;
        }
        return false;
    }

    private GradientDrawable genBackgroundMaskDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{0, 1291845632});
        gradientDrawable.setShape(0);
        if (this.isNormalDirection) {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            return gradientDrawable;
        }
        gradientDrawable.setOrientation(GradientDrawable.Orientation.RIGHT_LEFT);
        return gradientDrawable;
    }

    public void releaseBackgroundMask() {
        View view;
        if (this.mContainer != null && (view = this.mBackgroundMaskView) != null) {
            if (view.getParent() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mContainer, this.mBackgroundMaskView);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBackgroundMaskView, null);
            if (this.mShadowView.getParent() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mContainer, this.mShadowView);
            }
            this.emptyClickListener = null;
            this.mBackgroundMaskView = null;
            this.mShadowView = null;
        }
    }

    private void init() {
        if (!this.inited) {
            this.inited = true;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            int scaledMinimumFlingVelocity = (int) (viewConfiguration.getScaledMinimumFlingVelocity() * DensityUtil.getScreenDensity(getContext()));
            this.mMinimumVelocity = scaledMinimumFlingVelocity;
            this.mMinimumVelocity = Math.max(scaledMinimumFlingVelocity, 100);
            int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
            this.minXSlop = scaledTouchSlop;
            this.minYSlop = scaledTouchSlop * 4;
            this.mShadowViewWidth = DensityUtil.dip2px(getContext(), 11.0f);
            int iDip2px = DensityUtil.dip2px(getContext(), 80.0f);
            this.mDownAreaMaxX = iDip2px;
            this.mDragRightCloseMinX = iDip2px;
        }
    }

    private void setUpBackgroundMask() {
        if (this.mBackgroundMaskView == null) {
            View view = new View(getContext());
            this.mBackgroundMaskView = view;
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4f000000"));
            if (this.emptyClickListener != null) {
                this.emptyClickListener = new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowDragRightLayout.1
                    public void com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout$1__onClick$___twin___(View view2) {
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                    }

                    public static void com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view2) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view2);
                        } else {
                            OperateMonitor.onClick(view2, anonymousClass1.getClass().getName());
                            com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view2);
                        }
                    }

                    public static void com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view2) {
                        String simpleName;
                        anonymousClass1.com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout$1__onClick$___twin___(view2);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(anonymousClass1.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ui.vie24.ViewWindowDragRightLayout$1", "com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBackgroundMaskView, this.emptyClickListener);
            View view2 = new View(getContext());
            this.mShadowView = view2;
            view2.setBackground(genBackgroundMaskDrawable());
        }
        if (this.mBackgroundMaskView.getParent() == null) {
            this.mContainer.addView(this.mBackgroundMaskView, new FrameLayout.LayoutParams(-1, -1));
            this.mContainer.addView(this.mShadowView, new FrameLayout.LayoutParams(this.mShadowViewWidth, -1));
        }
    }

    public void postOnAnimationWrap(Runnable runnable) {
        TimonTransmit.android_view_View_postOnAnimation(this, runnable);
    }

    public void setDragFinishListener(OnDragListener onDragListener) {
        this.draglistener = onDragListener;
    }

    public void setDragEnable(boolean z) {
        this.mDragEnable = z;
        initIfNecessary();
    }

    public boolean com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        if (this.mRightMoving) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public ViewWindowDragRightLayout(Context context) {
        super(context);
        this.mDragEnableGlobal = true;
        this.mMaxVelocityX = 3000;
        this.mDownAreaMaxX = 100;
        this.mDragRightCloseMinX = 100;
        this.units = 1000;
        this.isNormalDirection = true;
    }

    private void processDown(MotionEvent motionEvent) {
        this.mDownX = motionEvent.getRawX();
        this.mDownY = motionEvent.getY();
        if (!shouldDrag()) {
            return;
        }
        if (getParent() != null) {
            this.mContainer = (ViewGroup) getParent();
        }
        FlingRunnable flingRunnable = this.flingR;
        if (flingRunnable != null && !flingRunnable.isFinish()) {
            this.flingR.cancelFling();
        }
        VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
        this.mVelocityTracker = velocityTrackerObtain;
        velocityTrackerObtain.addMovement(motionEvent);
    }

    private void processUp(MotionEvent motionEvent) {
        if (shouldDrag()) {
            if (this.mRightMoving) {
                FlingRunnable flingRunnable = new FlingRunnable(getContext());
                this.flingR = flingRunnable;
                flingRunnable.flingLeft(0, (int) getX());
                TimonTransmit.android_view_View_post(this, this.flingR);
                VelocityTracker velocityTracker = this.mVelocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.mVelocityTracker = null;
                }
            }
            this.mRightMoving = false;
        }
    }

    private void processMove(MotionEvent motionEvent) {
        if (shouldDrag() && this.mContainer != null) {
            float rawX = motionEvent.getRawX() - this.mDownX;
            float rawY = motionEvent.getRawY() - this.mDownY;
            if (this.isNormalDirection) {
                if (rawX < 0.0f) {
                    return;
                }
            } else if (rawX > 0.0f) {
                return;
            }
            if (!this.mRightMoving && (Math.abs(rawX) < this.minXSlop || Math.abs(rawY) > this.minYSlop)) {
                return;
            }
            setUpBackgroundMask();
            if (this.isNormalDirection) {
                if (rawX < 0.0f) {
                    setDragFrameByLeft(0.0f);
                } else {
                    setDragFrameByLeft(rawX);
                }
            } else if (rawX < (-getWidth())) {
                setDragFrameByLeft(-getWidth());
            } else {
                setDragFrameByLeft(rawX);
            }
            this.mRightMoving = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r1 = r5.getAction()
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1b
            r0 = 2
            if (r1 == r0) goto L17
            r0 = 3
            if (r1 == r0) goto L1b
            r0 = 4
            if (r1 == r0) goto L1b
        L12:
            boolean r0 = super.dispatchTouchEvent(r5)
            return r0
        L17:
            r4.processMove(r5)
            goto L12
        L1b:
            r4.processUp(r5)
            goto L12
        L1f:
            boolean r0 = r4.isNormalDirection
            if (r0 == 0) goto L35
            float r1 = r5.getRawX()
            int r0 = r4.mDownAreaMaxX
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L2f
            r3 = 0
        L2f:
            r4.mIsCurrentInDownArea = r3
        L31:
            r4.processDown(r5)
            goto L12
        L35:
            float r2 = r5.getRawX()
            int r1 = r4.getWidth()
            int r0 = r4.mDownAreaMaxX
            int r1 = r1 - r0
            float r0 = (float) r1
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 > 0) goto L46
            r3 = 0
        L46:
            r4.mIsCurrentInDownArea = r3
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowDragRightLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDragFrameByLeft(float f) {
        setX(f);
        if (this.isNormalDirection) {
            this.mShadowView.setX(f - this.mShadowViewWidth);
            this.mBackgroundMaskView.setX(f - getWidth());
            this.mBackgroundMaskView.setAlpha(1.0f - (f / getWidth()));
        } else {
            this.mShadowView.setX(getWidth() + f);
            this.mBackgroundMaskView.setX(getWidth() + f);
            this.mBackgroundMaskView.setAlpha(1.0f - (Math.abs(f) / getWidth()));
        }
    }

    public static boolean com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(ViewWindowDragRightLayout viewWindowDragRightLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(viewWindowDragRightLayout.com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, viewWindowDragRightLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ui.vie24.ViewWindowDragRightLayout", "com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ViewWindowDragRightLayout viewWindowDragRightLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(viewWindowDragRightLayout.com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, viewWindowDragRightLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ui.vie24.ViewWindowDragRightLayout", "com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindowDragRightLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
