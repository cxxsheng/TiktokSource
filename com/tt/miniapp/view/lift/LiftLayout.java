package com.tt.miniapp.view.lift;

import X.C0J15;
import X.C0J7P;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.lynx.BulletLocation;
import com.tt.miniapp.lynx.VerticalPosition;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.view.refresh.SwipeSizeDetectLayout;
import com.tt.miniapp.view.refresh.SwipeToLoadLayout;
import defpackage.v2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class LiftLayout extends RelativeLayout {
    public static boolean disableNewXscreenGesture = SettingsDAO.getBoolean(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), false, Settings.BDP_STABILITY_CONFIG, Settings.BdpStabilityConfig.DISABLE_NEW_XSCREEN_GESTURE);
    public BdpTitleBar bdpTitleBar;
    public boolean doSomethingFortransparentMode;
    public float dp30;
    public float dp32;
    public int dp4;
    public AtomicInteger isLightBackground;
    public Boolean isLightBackgroundPre;
    public int mActivePointerId;
    public AutoScroller mAutoScroller;
    public ConcurrentHashMap<View, BulletLocation> mBulletContainers;
    public ImageView mCapsuleButton;
    public AtomicInteger mCapsuleButtonType;
    public StateChangeListener mChangeListener;
    public float mCloseScreenTriggerOffset;
    public boolean mDragDownWhenHalfState;
    public boolean mDragUpWhenHalState;
    public boolean mEnableLift;
    public float mHalfScreenOffset;
    public float mHalfScreenRate;
    public float mHalfScreenTriggerOffset;
    public int mHeaderHeight;
    public float mHeaderStatusBarHeight;
    public ViewGroup mHeaderView;
    public boolean mHideStatusBarWhenHalf;
    public float mInitDownX;
    public float mInitDownY;
    public boolean mInterceptedMoveEvent;
    public boolean mIsCustomBarStyle;
    public float mLastX;
    public float mLastY;
    public float mRoundRadius;
    public boolean mSetStateToDragOnMove;
    public int mState;
    public int mTargetOffset;
    public View mTargetView;
    public int mTouchSlop;
    public boolean mUserDragging;
    public int moveFormState;
    public int oldHeightMeasureSpec;

    public interface StateChangeListener {
        void onClose();

        void onDraggingEnd();

        void onDraggingStart();

        void onFullScreen(int i);

        void onHalDragging(int i, int i2);

        void onHalfScreen(int i);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        return (i2 == 0 || i2 == 1) ? 1 - i2 : i2;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_lift_LiftLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_lift_LiftLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public boolean stopLossForceFullHalfScreen(Boolean bool) {
        return false;
    }

    public class AutoScroller implements Runnable {
        public CallbackRunnable _d_p;
        public boolean mAbort;
        public boolean mRunning;
        public Scroller mScroller;
        public int mmLastY;

        public boolean isRunning() {
            return this.mRunning;
        }

        private void finish() {
            this.mmLastY = 0;
            this.mRunning = false;
            TimonTransmit.android_view_View_removeCallbacks(LiftLayout.this, this);
            if (!this.mAbort) {
                autoScrollFinished();
            }
        }

        public void abortIfRunning() {
            if (this.mRunning) {
                if (!this.mScroller.isFinished()) {
                    this.mAbort = true;
                    this.mScroller.forceFinished(true);
                }
                finish();
                this.mAbort = false;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            if (this.mScroller.computeScrollOffset() && !this.mScroller.isFinished()) {
                z = false;
            } else {
                z = true;
            }
            int currY = this.mScroller.getCurrY();
            int i = currY - this.mmLastY;
            if (z) {
                finish();
                return;
            }
            this.mmLastY = currY;
            LiftLayout.this.updateScroll(i);
            TimonTransmit.android_view_View_post(LiftLayout.this, this);
        }

        private void autoScrollFinished() {
            if (STATE.isReleaseToHalf(LiftLayout.this.mState)) {
                LiftLayout.this.setStateInternal(-4);
                LiftLayout.this.fixCurrentStatusLayout();
                LiftLayout liftLayout = LiftLayout.this;
                StateChangeListener stateChangeListener = liftLayout.mChangeListener;
                if (stateChangeListener != null) {
                    stateChangeListener.onHalfScreen(liftLayout.mTargetOffset);
                    return;
                }
                return;
            }
            if (!STATE.isReleaseToExpanded(LiftLayout.this.mState) && !STATE.isDragging(LiftLayout.this.mState)) {
                if (STATE.isReleaseToHide(LiftLayout.this.mState)) {
                    LiftLayout.this.setStateInternal(-6);
                    LiftLayout.this.fixCurrentStatusLayout();
                    StateChangeListener stateChangeListener2 = LiftLayout.this.mChangeListener;
                    if (stateChangeListener2 == null) {
                        return;
                    }
                    stateChangeListener2.onClose();
                    return;
                }
                if (!DebugUtil.DEBUGLOG) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("illegal state: ");
                sb.append(STATE.getStatus(LiftLayout.this.mState));
                BdpLogger.d("LiftLayout", StringBuilderCache.release(sb));
                return;
            }
            LiftLayout.this.setStateInternal(0);
            LiftLayout.this.fixCurrentStatusLayout();
            LiftLayout liftLayout2 = LiftLayout.this;
            StateChangeListener stateChangeListener3 = liftLayout2.mChangeListener;
            if (stateChangeListener3 != null) {
                stateChangeListener3.onFullScreen(liftLayout2.mTargetOffset);
            }
            LiftLayout.this.unRoundView();
        }

        public AutoScroller() {
            this.mScroller = new Scroller(LiftLayout.this.getContext());
        }

        public void autoScroll(int i, int i2) {
            TimonTransmit.android_view_View_removeCallbacks(LiftLayout.this, this);
            this.mmLastY = 0;
            if (!this.mScroller.isFinished()) {
                this.mScroller.forceFinished(true);
            }
            this.mScroller.startScroll(0, 0, 0, i, i2);
            TimonTransmit.android_view_View_post(LiftLayout.this, this);
            this.mRunning = true;
        }
    }

    private boolean isCustomBarStyle() {
        return this.mIsCustomBarStyle;
    }

    public ImageView getCapsuleButton() {
        return this.mCapsuleButton;
    }

    public float getHalfScreenOffset() {
        return this.mHalfScreenOffset;
    }

    public float getHalfScreenRate() {
        return this.mHalfScreenRate;
    }

    public int getState() {
        return this.mState;
    }

    public int getTargetOffset() {
        return this.mTargetOffset;
    }

    public boolean isEnableLift() {
        return this.mEnableLift;
    }

    public boolean isHideStatusBarWhenHalf() {
        return this.mHideStatusBarWhenHalf;
    }

    public void doSomethingFortransparentMode() {
        this.doSomethingFortransparentMode = true;
        setChildrenDrawingOrderEnabled(true);
    }

    public int getCapsuleButtonType() {
        return this.mCapsuleButtonType.get();
    }

    private void scrollReleaseToFull() {
        this.mAutoScroller.autoScroll(-this.mTargetOffset, 350);
    }

    private void scrollReleaseToHalf() {
        this.mAutoScroller.autoScroll((int) (this.mHalfScreenOffset - this.mTargetOffset), 350);
    }

    private void scrollReleaseToHide() {
        this.mAutoScroller.autoScroll(getMeasuredHeight() - this.mTargetOffset, 350);
    }

    private void layoutChildren() {
        layoutTargetView(getMeasuredHeight());
        layoutHeaderView();
        layoutCapsuleAndCompanyButton();
        layoutBulletContainers();
    }

    public float getCurrentScreenRation() {
        int height = getHeight();
        if (this.mTargetOffset <= 0 || height <= 0) {
            return 1.0f;
        }
        return ((height - r0) * 1.0f) / height;
    }

    public int getShadowHeight() {
        float f;
        if (this.mTargetOffset <= 0) {
            return getHeight();
        }
        if (this.mHideStatusBarWhenHalf) {
            f = this.mHeaderStatusBarHeight;
        } else {
            f = 0.0f;
        }
        return (int) ((getHeight() - this.mTargetOffset) - f);
    }

    public boolean isInteractive() {
        AutoScroller autoScroller = this.mAutoScroller;
        if (autoScroller != null && autoScroller.isRunning()) {
            return false;
        }
        return STATE.isInteractive(this.mState);
    }

    public void unRoundView() {
        if (!isCustomBarStyle()) {
            RoundUtils.roundReset(this.mHeaderView);
        } else {
            RoundUtils.roundReset(this.mTargetView);
        }
    }

    /* renamed from: com.tt.miniapp.view.lift.LiftLayout$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] $SwitchMap$com$tt$miniapp$lynx$VerticalPosition;

        static {
            int[] iArr = new int[VerticalPosition.values().length];
            $SwitchMap$com$tt$miniapp$lynx$VerticalPosition = iArr;
            try {
                iArr[VerticalPosition.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.lift.LiftLayout$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$lynx$VerticalPosition[VerticalPosition.TOP_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.v.lift.LiftLayout$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    private void layoutHeaderView() {
        ViewGroup viewGroup = this.mHeaderView;
        if (viewGroup == null) {
            return;
        }
        showView(viewGroup);
        if (this.mHeaderView.getAlpha() != 1.0f) {
            this.mHeaderView.setAlpha(1.0f);
        }
        this.mHeaderView.setTranslationY(getSpecialOffset(this.mTargetOffset));
    }

    private void onActivePointerUp() {
        if (!STATE.isDragging(this.mState) && !STATE.isReleaseToExpanded(this.mState)) {
            if (STATE.isReleaseToHalf(this.mState)) {
                scrollReleaseToHalf();
                return;
            } else {
                if (!STATE.isReleaseToHide(this.mState)) {
                    return;
                }
                scrollReleaseToHide();
                return;
            }
        }
        scrollReleaseToFull();
    }

    private void roundView() {
        float f;
        if (this.mHideStatusBarWhenHalf) {
            f = this.mHeaderStatusBarHeight;
        } else {
            f = 0.0f;
        }
        if (stopLossForceFullHalfScreen(Boolean.TRUE)) {
            RoundUtils.round(this.mHeaderView, this.mRoundRadius, f);
            RoundUtils.round(this.mTargetView, this.mRoundRadius, f);
        } else if (!isCustomBarStyle()) {
            RoundUtils.round(this.mHeaderView, this.mRoundRadius, f);
        } else {
            RoundUtils.round(this.mTargetView, this.mRoundRadius, f);
        }
    }

    public void doSomethingForCustom() {
        BdpTitleBar bdpTitleBar;
        this.mIsCustomBarStyle = true;
        if (this.mHeaderView != null && (bdpTitleBar = this.bdpTitleBar) != null) {
            bdpTitleBar.setTransparentMode(BdpTitleBar.TransparentMode.ALWAYS);
        }
        this.mHideStatusBarWhenHalf = false;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("LiftLayout", "doSomething for custom");
        }
        if (getMeasuredHeight() > 0) {
            updateOffset();
            fixCurrentStatusLayout();
        }
    }

    public void fixCurrentStatusLayout() {
        if (STATE.isHalfExpand(this.mState)) {
            this.mTargetOffset = (int) (this.mHalfScreenOffset + 0.5f);
            layoutChildren();
        } else if (STATE.isExpand(this.mState)) {
            this.mTargetOffset = 0;
            layoutChildren();
        } else {
            if (!STATE.isHidden(this.mState)) {
                return;
            }
            this.mTargetOffset = getMeasuredHeight();
            layoutChildren();
        }
    }

    public float getGlobalVisibleRectTopOffset() {
        float halfScreenOffset;
        float f;
        float f2 = this.mTargetOffset;
        if (this.mHideStatusBarWhenHalf && !this.doSomethingFortransparentMode && !stopLossForceFullHalfScreen(Boolean.FALSE)) {
            if (STATE.isHalfExpand(this.mState)) {
                halfScreenOffset = getHalfScreenOffset();
                f = this.mHeaderStatusBarHeight;
            } else {
                if (STATE.isExpand(this.mState)) {
                    return 0.0f;
                }
                halfScreenOffset = this.mTargetOffset;
                f = this.mHeaderStatusBarHeight;
            }
            return halfScreenOffset + f;
        }
        return f2;
    }

    public float getTitleBarBottomOffset() {
        float targetOffset = getTargetOffset();
        if (targetOffset == 0.0f) {
            return UIUtils.getTitleBarHeight(getContext());
        }
        float originTitleBarHeight = targetOffset + UIUtils.getOriginTitleBarHeight(getContext());
        if (this.doSomethingFortransparentMode) {
            return originTitleBarHeight;
        }
        return originTitleBarHeight + this.mHeaderStatusBarHeight;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mAutoScroller = new AutoScroller();
        Context context = getContext();
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        if (this.mRoundRadius == 0.0f) {
            this.mRoundRadius = UIUtils.dip2Px(context, 8.0f);
        }
        this.mHeaderStatusBarHeight = UIUtils.getStatusBarHeight(context);
        this.mHeaderHeight = UIUtils.getTitleBarHeight(context);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        if (childCount != 0) {
            if (childCount > 0 && childCount < 4) {
                this.mHeaderView = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q81);
                this.mTargetView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q80);
                this.mCapsuleButton = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q8z);
                return;
            }
            throw new IllegalStateException("Children num must equal or less than 4");
        }
    }

    private void layoutBulletContainers() {
        BulletLocation bulletLocation;
        ConcurrentHashMap<View, BulletLocation> concurrentHashMap = this.mBulletContainers;
        if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
            for (View view : this.mBulletContainers.keySet()) {
                if (view != null && (bulletLocation = this.mBulletContainers.get(view)) != null) {
                    int i = AnonymousClass3.$SwitchMap$com$tt$miniapp$lynx$VerticalPosition[bulletLocation.getVerticalPosition().ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            if (bulletLocation.getTop() != null) {
                                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = bulletLocation.getTop().intValue() + this.mTargetOffset;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                        }
                    } else {
                        view.setTranslationY(this.mTargetOffset);
                    }
                }
            }
        }
    }

    public void setCloseCapsuleForLiveInteract() {
        if (this.mCapsuleButtonType.get() != 1) {
            BdpLogger.e("LiftLayout", "only can config close type capsule");
            return;
        }
        ImageView imageView = this.mCapsuleButton;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = DensityUtil.dip2px(getContext(), 32.0f);
            layoutParams.height = DensityUtil.dip2px(getContext(), 32.0f);
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                int iDip2px = DensityUtil.dip2px(getContext(), 12.0f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = iDip2px;
                marginLayoutParams.setMarginEnd(iDip2px);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mCapsuleButton, layoutParams);
            this.mCapsuleButton.setBackground(getContext().getDrawable(R.drawable.__res_0x7f0846ed).mutate());
            this.mCapsuleButton.setColorFilter(ViewCompat.MEASURED_STATE_MASK);
            this.mCapsuleButton.setImageDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f0846fd));
            this.mCapsuleButton.setVisibility(0);
        }
    }

    private void layoutCapsuleAndCompanyButton() {
        boolean z;
        boolean z2;
        ImageView dragIcon;
        float f;
        boolean z3 = false;
        if (this.bdpTitleBar == null) {
            BdpLogger.e("LiftLayout", "bdpTitleBar == null");
            return;
        }
        int i = this.mCapsuleButtonType.get();
        if (i == 4) {
            z = true;
        } else {
            z = false;
        }
        if (this.mIsCustomBarStyle && this.bdpTitleBar.getLeftViewState() != BdpTitleBar.LeftViewState.NONE) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i != 0 && !z && this.mCapsuleButton != null) {
            z3 = true;
        }
        FrameLayout leftContainer = this.bdpTitleBar.getLeftContainer();
        LinearLayout capsuleContainer = this.bdpTitleBar.getCapsuleContainer();
        if (this.mHalfScreenRate != 1.0d && this.mEnableLift && (this.mDragDownWhenHalfState || this.mDragUpWhenHalState)) {
            dragIcon = this.bdpTitleBar.getDragIcon();
        } else {
            dragIcon = null;
        }
        if (isCustomBarStyle() && this.mHideStatusBarWhenHalf) {
            f = this.mHeaderStatusBarHeight;
        } else {
            f = 0.0f;
        }
        float f2 = this.mHeaderStatusBarHeight;
        float f3 = (f - this.mHeaderHeight) + f2;
        if (this.doSomethingFortransparentMode) {
            f3 -= f2;
        }
        if (stopLossForceFullHalfScreen(Boolean.TRUE)) {
            f3 = 0.0f;
        }
        float f4 = this.mTargetOffset + f3;
        if (f4 <= 0.0f) {
            if (z3) {
                goneView(this.mCapsuleButton);
            }
            if (this.mTargetOffset != 0) {
                capsuleContainer.setAlpha(0.0f);
                if (z2) {
                    leftContainer.setAlpha(0.0f);
                }
            }
            if (dragIcon != null) {
                dragIcon.setAlpha(0.0f);
            }
            BdpTitleBar bdpTitleBar = this.bdpTitleBar;
            bdpTitleBar.getClass();
            TimonTransmit.android_view_View_post(bdpTitleBar, new C0J7P(bdpTitleBar));
            return;
        }
        float fMin = Math.min(f4 / (this.mHalfScreenOffset + f3), 1.0f);
        if (z3) {
            this.mCapsuleButton.setTranslationY(this.mTargetOffset + f3);
            this.mCapsuleButton.setAlpha(fMin);
            showView(this.mCapsuleButton);
        }
        if (dragIcon != null) {
            dragIcon.setAlpha(fMin);
        }
        if (z2) {
            leftContainer.setAlpha(fMin);
        }
        if (z) {
            capsuleContainer.setAlpha(fMin);
        } else {
            capsuleContainer.setAlpha(0.0f);
        }
        this.bdpTitleBar.LIZJ();
    }

    public void invalidateConfig() {
        float f;
        float f2;
        float f3;
        BdpLogger.i("LiftLayout", "invalidateConfig", "mCapsuleButtonType", this.mCapsuleButtonType, "mHideStatusBarWhenHalf", Boolean.valueOf(this.mHideStatusBarWhenHalf), "mRoundRadius", Float.valueOf(this.mRoundRadius));
        if (getMeasuredHeight() == 0) {
            return;
        }
        if (STATE.isExpand(this.mState)) {
            RoundUtils.roundReset(this.mHeaderView);
            RoundUtils.roundReset(this.mTargetView);
        } else if (stopLossForceFullHalfScreen(Boolean.TRUE)) {
            if (this.mHideStatusBarWhenHalf) {
                f3 = this.mHeaderStatusBarHeight;
            } else {
                f3 = 0.0f;
            }
            RoundUtils.round(this.mHeaderView, this.mRoundRadius, f3);
            RoundUtils.round(this.mTargetView, this.mRoundRadius, f3);
        } else if (!isCustomBarStyle()) {
            if (this.mHideStatusBarWhenHalf) {
                f2 = this.mHeaderStatusBarHeight;
            } else {
                f2 = 0.0f;
            }
            RoundUtils.round(this.mHeaderView, this.mRoundRadius, f2);
            RoundUtils.roundReset(this.mTargetView);
        } else {
            if (isCustomBarStyle() && this.mHideStatusBarWhenHalf) {
                f = this.mHeaderStatusBarHeight;
            } else {
                f = 0.0f;
            }
            RoundUtils.round(this.mTargetView, this.mRoundRadius, f);
            RoundUtils.roundReset(this.mHeaderView);
        }
        if (this.mHeaderView != null) {
            if (!isCustomBarStyle()) {
                if (this.mHeaderView.getAlpha() != 1.0f) {
                    this.mHeaderView.setAlpha(1.0f);
                }
            } else if (this.mHeaderView.getTranslationY() != 0.0f) {
                this.mHeaderView.setTranslationY(0.0f);
            }
        }
        updateOffset();
        fixCurrentStatusLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void backgroundOrCapsuleTypeChange() {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.lift.LiftLayout.backgroundOrCapsuleTypeChange():void");
    }

    public void updateOffset() {
        int measuredHeight = getMeasuredHeight();
        if (measuredHeight <= 0) {
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("LiftLayout", "updateOffset");
        }
        float paddingBottom = (getPaddingBottom() + measuredHeight) * this.mHalfScreenRate;
        float f = measuredHeight - paddingBottom;
        float f2 = this.mHeaderStatusBarHeight;
        if (!this.mHideStatusBarWhenHalf || this.doSomethingFortransparentMode || stopLossForceFullHalfScreen(Boolean.FALSE)) {
            f2 = 0.0f;
        }
        this.mHalfScreenOffset = f - f2;
        this.mHalfScreenTriggerOffset = Math.max(f / 4.0f, this.mHeaderHeight);
        this.mCloseScreenTriggerOffset = Math.max(this.mHalfScreenOffset / 4.0f, this.mHeaderHeight) + f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("totalHeight = ");
        sb.append(measuredHeight);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("statusBarHeight = ");
        sb2.append(this.mHeaderStatusBarHeight);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("hideStatusBarWhenHalf = ");
        sb3.append(this.mHideStatusBarWhenHalf);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("headerHeight = ");
        sb4.append(this.mHeaderHeight);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("halfScreenHeight = ");
        sb5.append(paddingBottom);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("restScreenHeight = ");
        sb6.append(f);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("halfScreenOffset = ");
        sb7.append(this.mHalfScreenOffset);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("halfScreenTriggerOffset = ");
        sb8.append(this.mHalfScreenTriggerOffset);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("closeScreenTriggerOffset = ");
        sb9.append(this.mCloseScreenTriggerOffset);
        BdpLogger.i("LiftLayout", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3), StringBuilderCache.release(sb4), StringBuilderCache.release(sb5), StringBuilderCache.release(sb6), StringBuilderCache.release(sb7), StringBuilderCache.release(sb8), StringBuilderCache.release(sb9));
    }

    public void setDragDownWhenHalfState(boolean z) {
        this.mDragDownWhenHalfState = z;
    }

    public void setDragUpWhenHalState(boolean z) {
        this.mDragUpWhenHalState = z;
    }

    public void setRoundRadius(float f) {
        this.mRoundRadius = f;
    }

    public void setStateChangeListener(StateChangeListener stateChangeListener) {
        this.mChangeListener = stateChangeListener;
    }

    public class LiftLayoutIsLightBackgroundListener implements C0J15 {
        public LiftLayoutIsLightBackgroundListener() {
        }

        @Override // X.C0J15
        public void isLightBackgroundDataChange(boolean z) {
            Boolean bool = LiftLayout.this.isLightBackgroundPre;
            if (bool != null && bool.booleanValue() == z) {
                return;
            }
            LiftLayout.this.isLightBackgroundPre = Boolean.valueOf(z);
            LiftLayout.this.isLightBackgroundOrCapsuleTypeChange(z);
        }
    }

    public LiftLayout(Context context) {
        this(context, null);
    }

    public void setCapsuleButtonClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.mCapsuleButton;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, onClickListener);
        }
    }

    public void setStateInternal(int i) {
        this.mState = i;
        STATE.printStatus(i);
    }

    public static class STATE {
        public static boolean isDragging(int i) {
            return i == -1;
        }

        public static boolean isExpand(int i) {
            return i == 0;
        }

        public static boolean isHalfExpand(int i) {
            return i == -4;
        }

        public static boolean isHidden(int i) {
            return i == -6;
        }

        public static boolean isRefreshStatus(int i) {
            return i < 0;
        }

        public static boolean isReleaseToExpanded(int i) {
            return i == -2;
        }

        public static boolean isReleaseToHalf(int i) {
            return i == -3;
        }

        public static boolean isReleaseToHide(int i) {
            return i == -5;
        }

        public static boolean isInteractive(int i) {
            if (!isReleaseToState(i) && !isDragging(i)) {
                return false;
            }
            return true;
        }

        public static boolean isReleaseToState(int i) {
            if (!isReleaseToExpanded(i) && !isReleaseToHalf(i) && !isReleaseToHide(i)) {
                return false;
            }
            return true;
        }

        public static boolean isStateModeState(int i) {
            if (!isHidden(i) && !isExpand(i) && !isHalfExpand(i)) {
                return false;
            }
            return true;
        }

        public static void printStatus(int i) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("LiftLayout", "printStates:", getStatus(i));
            }
        }

        public static String getStatus(int i) {
            switch (i) {
                case DownloadStatus.FIRST_SUCCESS /* -6 */:
                    return "state_hidden";
                case DownloadStatus.PAUSED_BY_DB_INIT /* -5 */:
                    return "state_release_to_hide";
                case DownloadStatus.CANCELED /* -4 */:
                    return "state_half_expand";
                case -3:
                    return "state_release_to_half";
                case -2:
                    return "state_release_to_expanded";
                case -1:
                    return "state_dragging";
                case 0:
                    return "state_expand";
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append("state_illegal!");
                    return StringBuilderCache.release(sb);
            }
        }
    }

    private void goneView(View view) {
        if (view.getVisibility() != 8) {
            view.setVisibility(8);
        }
    }

    private void hideView(View view) {
        if (view.getVisibility() != 4) {
            view.setVisibility(4);
        }
    }

    private void setHeightOfState(int i) {
        fixCurrentStatusLayout();
        if (i == 0) {
            unRoundView();
        } else {
            if (i != -4) {
                return;
            }
            roundView();
        }
    }

    private void showView(View view) {
        if (view.getVisibility() != 0) {
            view.setVisibility(0);
        }
    }

    public void setHideStatusBarWhenHalf(boolean z) {
        if (isCustomBarStyle()) {
            this.mHideStatusBarWhenHalf = false;
        } else {
            this.mHideStatusBarWhenHalf = z;
        }
    }

    private boolean clickOnOutSideArea(float f) {
        float f2;
        int i = this.mTargetOffset;
        if (i <= 0) {
            return false;
        }
        if (!this.mIsCustomBarStyle && !this.doSomethingFortransparentMode) {
            f2 = i + this.mHeaderStatusBarHeight;
        } else {
            f2 = i;
        }
        if (f > f2 || f < 0.0f) {
            return false;
        }
        return true;
    }

    private void onSecondaryPointerUp(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.mActivePointerId = motionEvent.getPointerId(i);
        }
    }

    public void isLightBackgroundOrCapsuleTypeChange(boolean z) {
        this.isLightBackground = new AtomicInteger(z ? 1 : 0);
        if (this.mCapsuleButtonType.get() != -1) {
            backgroundOrCapsuleTypeChange();
        }
    }

    public void setCapsuleButtonType(int i) {
        this.mCapsuleButtonType.set(i);
        if (this.isLightBackground.get() != -1) {
            backgroundOrCapsuleTypeChange();
        }
    }

    public void setEnableLift(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableLift = ");
        sb.append(z);
        BdpLogger.i("LiftLayout", StringBuilderCache.release(sb));
        this.mEnableLift = z;
    }

    public void setHalfScreenRate(float f) {
        if (f <= 0.0f) {
            this.mHalfScreenRate = 0.2f;
        } else {
            this.mHalfScreenRate = Math.min(f, 1.0f);
        }
    }

    private void fingerScroll(float f) {
        int i = this.mTargetOffset;
        float f2 = i + f;
        if ((f2 > 0.0f && i < 0) || (f2 < 0.0f && i > 0)) {
            f = -i;
        }
        if (!this.mUserDragging) {
            this.mUserDragging = true;
            StateChangeListener stateChangeListener = this.mChangeListener;
            if (stateChangeListener != null) {
                stateChangeListener.onDraggingStart();
            }
        }
        updateScroll(f);
    }

    private boolean onCheckCanMoveVertical(boolean z) {
        boolean z2 = !canChildScroll(!z);
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("LiftLayout", "onCheckCanMoveVertical: ", Boolean.valueOf(z2));
        }
        return z2;
    }

    public void addHeader(View view) {
        ViewGroup viewGroup;
        if (view != null && (viewGroup = this.mHeaderView) != null) {
            viewGroup.addView(view);
            if (this.mHeaderView.getChildCount() >= 1 && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mHeaderView, 0) instanceof BdpTitleBar)) {
                this.bdpTitleBar = (BdpTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mHeaderView, 0);
            }
        }
    }

    public float getSpecialOffset(float f) {
        if (this.doSomethingFortransparentMode) {
            float fAbs = Math.abs(f);
            float f2 = this.mHeaderStatusBarHeight;
            if (fAbs < f2 * 2.0f) {
                return f / 2.0f;
            }
            return f - f2;
        }
        if (!stopLossForceFullHalfScreen(Boolean.TRUE)) {
            return f;
        }
        return f - this.mHeaderStatusBarHeight;
    }

    private boolean handleInterceptDownEvent(MotionEvent motionEvent) {
        this.mInterceptedMoveEvent = false;
        this.moveFormState = this.mState;
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("touch from state=");
            sb.append(STATE.getStatus(this.moveFormState));
            BdpLogger.d("LiftLayout", StringBuilderCache.release(sb));
        }
        int pointerId = motionEvent.getPointerId(0);
        this.mActivePointerId = pointerId;
        float motionEventY = getMotionEventY(motionEvent, pointerId);
        this.mLastY = motionEventY;
        this.mInitDownY = motionEventY;
        float motionEventX = getMotionEventX(motionEvent, this.mActivePointerId);
        this.mLastX = motionEventX;
        this.mInitDownX = motionEventX;
        if (!STATE.isDragging(this.mState)) {
            return false;
        }
        BdpLogger.i("LiftLayout", "intercept in down isDragging");
        return true;
    }

    private void layoutTargetView(int i) {
        View view = this.mTargetView;
        if (view == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("LiftLayout", "layoutTargetView mTargetView == null");
                return;
            }
            return;
        }
        if (this.mTargetOffset <= this.mHalfScreenOffset + 0.5f) {
            if (i <= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("didn't finish onMeasure，the height is 0,wait to measure already, state = ");
                sb.append(STATE.getStatus(this.mState));
                BdpLogger.i("LiftLayout", StringBuilderCache.release(sb));
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.view.lift.LiftLayout.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LiftLayout liftLayout = LiftLayout.this;
                        liftLayout.setTargetViewHeight(liftLayout.mTargetView, liftLayout.getMeasuredHeight());
                    }
                });
            } else {
                setTargetViewHeight(view, i);
            }
        }
        this.mTargetView.setTranslationY(this.mTargetOffset);
        showView(this.mTargetView);
    }

    public boolean canChildScroll(boolean z) {
        View view = this.mTargetView;
        if (view == null) {
            return false;
        }
        if (view instanceof SwipeSizeDetectLayout) {
            if (((SwipeToLoadLayout) view).hasMask()) {
                return false;
            }
            boolean zIsScrollTop = ((SwipeToLoadLayout) this.mTargetView).isScrollTop();
            if (!z) {
                if (!this.mTargetView.canScrollVertically(-1) && zIsScrollTop && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mTargetView) <= 0) {
                    return false;
                }
                return true;
            }
            if (!this.mTargetView.canScrollVertically(1) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mTargetView) >= 0) {
                return false;
            }
            return true;
        }
        if (!z) {
            if (!view.canScrollVertically(-1) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mTargetView) <= 0) {
                return false;
            }
            return true;
        }
        if (!view.canScrollVertically(1) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mTargetView) >= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean com_tt_miniapp_view_lift_LiftLayout__onInterceptTouchEvent$___twin___(android.view.MotionEvent r6) {
        /*
            r5 = this;
            boolean r0 = r5.mEnableLift
            if (r0 != 0) goto L9
            boolean r0 = super.onInterceptTouchEvent(r6)
            return r0
        L9:
            boolean r0 = r5.mDragUpWhenHalState
            if (r0 != 0) goto L16
            boolean r0 = r5.mDragDownWhenHalfState
            if (r0 != 0) goto L16
            boolean r0 = super.onInterceptTouchEvent(r6)
            return r0
        L16:
            int r2 = r6.getActionMasked()
            r4 = 1
            if (r2 == 0) goto L6b
            r1 = -1
            if (r2 == r4) goto L68
            r0 = 2
            if (r2 == r0) goto L45
            r0 = 3
            if (r2 == r0) goto L68
            r0 = 6
            if (r2 != r0) goto L40
            r5.onSecondaryPointerUp(r6)
            int r0 = r5.mActivePointerId
            float r0 = r5.getMotionEventY(r6, r0)
            r5.mLastY = r0
            r5.mInitDownY = r0
            int r0 = r5.mActivePointerId
            float r0 = r5.getMotionEventX(r6, r0)
            r5.mLastX = r0
            r5.mInitDownX = r0
        L40:
            boolean r0 = super.onInterceptTouchEvent(r6)
            return r0
        L45:
            int r0 = r5.mActivePointerId
            if (r0 != r1) goto L4b
            r0 = 0
            return r0
        L4b:
            float r3 = r5.getMotionEventY(r6, r0)
            int r0 = r5.mActivePointerId
            float r2 = r5.getMotionEventX(r6, r0)
            float r0 = r5.mInitDownY
            float r1 = r3 - r0
            float r0 = r5.mInitDownX
            float r0 = r2 - r0
            r5.mLastY = r3
            r5.mLastX = r2
            boolean r0 = r5.handleInterceptMoveEvent(r1, r0)
            if (r0 == 0) goto L40
            return r4
        L68:
            r5.mActivePointerId = r1
            goto L40
        L6b:
            boolean r0 = r5.handleInterceptDownEvent(r6)
            if (r0 == 0) goto L40
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.lift.LiftLayout.com_tt_miniapp_view_lift_LiftLayout__onInterceptTouchEvent$___twin___(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.mEnableLift) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.mDragUpWhenHalState && !this.mDragDownWhenHalfState) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                onActivePointerUp();
            }
        } else {
            float y = motionEvent.getY();
            this.mLastY = y;
            this.mInitDownY = y;
            float x = motionEvent.getX();
            this.mLastX = x;
            this.mInitDownX = x;
            if (clickOnOutSideArea(this.mInitDownY)) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("LiftLayout", "click out side area");
                }
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setState(int i) {
        boolean z;
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setState ");
            sb.append(STATE.getStatus(i));
            BdpLogger.d("LiftLayout", StringBuilderCache.release(sb));
        }
        if (this.mState != i) {
            z = true;
            if (STATE.isStateModeState(i)) {
                setStateInternal(i);
                if (this.mHalfScreenOffset != 0.0f) {
                    setHeightOfState(i);
                    return;
                }
                return;
            }
        } else {
            z = false;
        }
        if (!DebugUtil.DEBUGLOG) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setState nochange ");
        sb2.append(STATE.getStatus(i));
        sb2.append(" state equals old = ");
        sb2.append(z);
        BdpLogger.d("LiftLayout", StringBuilderCache.release(sb2));
    }

    public void updateScroll(float f) {
        if (f == 0.0f) {
            return;
        }
        this.mTargetOffset = (int) (this.mTargetOffset + f);
        layoutChildren();
        if (this.mChangeListener != null) {
            float f2 = this.mTargetOffset - this.mHalfScreenOffset;
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lift onHalDragging =");
                sb.append(f2);
                BdpLogger.d("LiftLayout", StringBuilderCache.release(sb));
            }
            this.mChangeListener.onHalDragging((int) f2, this.mTargetOffset);
            this.mSetStateToDragOnMove = true;
        }
        invalidate();
    }

    public boolean com_tt_miniapp_view_lift_LiftLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        boolean z;
        if (!this.mDragUpWhenHalState && !this.mDragDownWhenHalfState) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                onSecondaryPointerUp(motionEvent);
                                float motionEventY = getMotionEventY(motionEvent, this.mActivePointerId);
                                this.mLastY = motionEventY;
                                this.mInitDownY = motionEventY;
                                float motionEventX = getMotionEventX(motionEvent, this.mActivePointerId);
                                this.mLastX = motionEventX;
                                this.mInitDownX = motionEventX;
                            }
                        } else {
                            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                            if (pointerId != -1) {
                                this.mActivePointerId = pointerId;
                            }
                            float motionEventY2 = getMotionEventY(motionEvent, this.mActivePointerId);
                            this.mLastY = motionEventY2;
                            this.mInitDownY = motionEventY2;
                            float motionEventX2 = getMotionEventX(motionEvent, this.mActivePointerId);
                            this.mLastX = motionEventX2;
                            this.mInitDownX = motionEventX2;
                        }
                    }
                    return super.onTouchEvent(motionEvent);
                }
                return handleMoveTouchEvent(motionEvent);
            }
            if (this.mInterceptedMoveEvent) {
                View view = this.mTargetView;
                if (view != null) {
                    view.onTouchEvent(motionEvent);
                }
                this.mInterceptedMoveEvent = false;
            }
            if (this.mEnableLift || this.mDragUpWhenHalState || this.mDragDownWhenHalfState) {
                this.mUserDragging = false;
                StateChangeListener stateChangeListener = this.mChangeListener;
                if (stateChangeListener != null) {
                    stateChangeListener.onDraggingEnd();
                }
            }
            if (this.mTargetOffset <= 0) {
                this.mTargetOffset = 0;
                if (this.mState != 0) {
                    z = true;
                } else {
                    z = false;
                }
                setStateInternal(0);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("LiftLayout", "finish touchEvent mSetStateToDragOnMove:", Boolean.valueOf(this.mSetStateToDragOnMove), "changeStateToExpanded:", Boolean.valueOf(z), "mEnableLift:", Boolean.valueOf(this.mEnableLift));
                }
                if (this.mChangeListener != null && ((this.mSetStateToDragOnMove || z) && this.mEnableLift)) {
                    BdpLogger.i("LiftLayout", "finish touchEvent onFullScreen");
                    this.mChangeListener.onFullScreen(this.mTargetOffset);
                }
                unRoundView();
            }
            if (this.mActivePointerId == -1) {
                return super.onTouchEvent(motionEvent);
            }
            this.mActivePointerId = -1;
            this.mSetStateToDragOnMove = false;
            return super.onTouchEvent(motionEvent);
        }
        this.mSetStateToDragOnMove = false;
        this.mActivePointerId = motionEvent.getPointerId(0);
        return true;
    }

    private boolean handleMoveTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.mEnableLift && motionEvent.getAction() == 2) {
            return true;
        }
        float motionEventY = getMotionEventY(motionEvent, this.mActivePointerId);
        float motionEventX = getMotionEventX(motionEvent, this.mActivePointerId);
        float f = motionEventY - this.mLastY;
        float f2 = motionEventX - this.mLastX;
        this.mLastY = motionEventY;
        this.mLastX = motionEventX;
        if (Math.abs(f2) > Math.abs(f) && Math.abs(f2) > this.mTouchSlop) {
            return super.onTouchEvent(motionEvent);
        }
        if (STATE.isExpand(this.mState)) {
            if (!onCheckCanMoveVertical(true) && !dragInHeader(this.mInitDownY, this.mHeaderHeight)) {
                z = false;
            } else {
                z = true;
            }
            if (f > 0.0f && z) {
                setStateInternal(-1);
            }
        } else if (STATE.isRefreshStatus(this.mState)) {
            if (STATE.isHalfExpand(this.mState)) {
                setStateInternal(-1);
            }
            if (this.mTargetOffset <= 0) {
                setStateInternal(0);
                fixCurrentStatusLayout();
                return false;
            }
        }
        if (STATE.isRefreshStatus(this.mState)) {
            boolean z2 = this.mDragDownWhenHalfState;
            if (!z2 && !this.mDragUpWhenHalState) {
                setStateInternal(-3);
                roundView();
                return false;
            }
            if (f < 0.0f && this.mTargetOffset <= this.mHalfScreenOffset && !this.mDragUpWhenHalState) {
                setStateInternal(-3);
                roundView();
                return false;
            }
            if (f > 0.0f && this.mTargetOffset >= this.mHalfScreenOffset && !z2) {
                setStateInternal(-3);
                roundView();
                return false;
            }
            if (STATE.isDragging(this.mState) || STATE.isReleaseToState(this.mState)) {
                roundView();
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fingerScroll ");
                    sb.append(STATE.getStatus(this.mState));
                    sb.append(" yDiff=");
                    sb.append(f);
                    BdpLogger.d("LiftLayout", StringBuilderCache.release(sb));
                }
                int i = this.mTargetOffset;
                if (i >= this.mCloseScreenTriggerOffset) {
                    setStateInternal(-5);
                    fingerScroll(f);
                } else {
                    float f3 = i;
                    float f4 = this.mHalfScreenOffset;
                    float f5 = this.mHalfScreenTriggerOffset;
                    if (f3 >= Math.max(f4 - f5, f5)) {
                        if (STATE.isExpand(this.moveFormState) && this.mTargetOffset >= this.mHalfScreenOffset) {
                            setStateInternal(-3);
                            return true;
                        }
                        setStateInternal(-3);
                        fingerScroll(f);
                        return true;
                    }
                    if (this.mTargetOffset >= this.mHalfScreenTriggerOffset) {
                        if (STATE.isHalfExpand(this.moveFormState)) {
                            setStateInternal(-2);
                        } else {
                            setStateInternal(-3);
                        }
                        fingerScroll(f);
                        return true;
                    }
                    setStateInternal(-2);
                    fingerScroll(f);
                    return true;
                }
            }
        }
        return true;
    }

    public LiftLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private float getMotionEventX(MotionEvent motionEvent, int i) {
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex < 0) {
            return -1.0f;
        }
        return motionEvent.getX(iFindPointerIndex);
    }

    private float getMotionEventY(MotionEvent motionEvent, int i) {
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex < 0) {
            return -1.0f;
        }
        return motionEvent.getY(iFindPointerIndex);
    }

    private boolean dragInHeader(float f, float f2) {
        int i = this.mTargetOffset;
        if (f >= i && f <= i + f2) {
            return true;
        }
        return false;
    }

    public static boolean com_tt_miniapp_view_lift_LiftLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(LiftLayout liftLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(liftLayout.com_tt_miniapp_view_lift_LiftLayout__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, liftLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.lift.LiftLayout", "com_tt_miniapp_view_lift_LiftLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_tt_miniapp_view_lift_LiftLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LiftLayout liftLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(liftLayout.com_tt_miniapp_view_lift_LiftLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, liftLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.lift.LiftLayout", "com_tt_miniapp_view_lift_LiftLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setTargetViewHeight(final View view, int i) {
        boolean z;
        int i2;
        if (!isCustomBarStyle() && !this.doSomethingFortransparentMode && !stopLossForceFullHalfScreen(Boolean.FALSE)) {
            z = false;
            i2 = this.mHeaderHeight;
        } else {
            z = true;
            i2 = 0;
        }
        int i3 = (i - i2) - this.mTargetOffset;
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mTargetOffset = ");
            sb.append(this.mTargetOffset);
            sb.append("isCustomTitleBar");
            sb.append(z);
            sb.append(" totalHeight = ");
            sb.append(i);
            sb.append("new Height =");
            sb.append(i3);
            BdpLogger.d("LiftLayout", StringBuilderCache.release(sb));
        }
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i4 = marginLayoutParams.height;
        if (i3 > 0 && i3 != i4) {
            marginLayoutParams.height = i3;
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("LiftLayout", "update targetView height");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.tt.miniapp.view.lift.LiftLayout.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    LiftLayout.this.invalidate();
                }
            });
        }
    }

    private boolean handleInterceptMoveEvent(float f, float f2) {
        boolean z;
        if (Math.abs(f) > Math.abs(f2) && Math.abs(f) > this.mTouchSlop) {
            z = true;
        } else {
            z = false;
        }
        if (f < 0.0f && z && STATE.isHalfExpand(this.moveFormState) && !this.mDragUpWhenHalState) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("LiftLayout", "intercept in up vertical DragUpWhenHalState false");
            }
            return false;
        }
        if (dragInHeader(this.mInitDownY, this.mHeaderHeight) && z) {
            BdpLogger.i("LiftLayout", "intercept in down dragInHeader");
            return true;
        }
        if (f > 0.0f && z && onCheckCanMoveVertical(true) && this.mDragDownWhenHalfState) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Intercepted triggerDown yInitDiff");
            sb.append(f);
            BdpLogger.i("LiftLayout", StringBuilderCache.release(sb));
            return true;
        }
        if (f < 0.0f && z) {
            if (!onCheckCanMoveVertical(false)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Intercepted triggerUp yInitDiff");
                sb2.append(f);
                BdpLogger.i("LiftLayout", StringBuilderCache.release(sb2));
                return false;
            }
            if (STATE.isRefreshStatus(this.mState)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("intercept in move  isReleaseToHalf ");
                sb3.append(STATE.getStatus(this.mState));
                BdpLogger.i("LiftLayout", StringBuilderCache.release(sb3));
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int measuredHeight;
        super.onMeasure(i, i2);
        ViewGroup viewGroup = this.mHeaderView;
        if (viewGroup != null && viewGroup.getVisibility() != 8 && this.mHeaderView.getTag(R.id.q82) == null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mHeaderView.getLayoutParams();
            if (marginLayoutParams != null) {
                measuredHeight = this.mHeaderView.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            } else {
                measuredHeight = this.mHeaderView.getMeasuredHeight();
            }
            if (measuredHeight != 0 && this.mHeaderHeight != measuredHeight) {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("update mHeaderHeight = ");
                    sb.append(this.mHeaderHeight);
                    BdpLogger.d("LiftLayout", StringBuilderCache.release(sb));
                }
                this.mHeaderHeight = measuredHeight;
                this.mHeaderView.setTag(R.id.q82, Boolean.TRUE);
            }
        }
        if (this.mHalfScreenOffset == 0.0f || this.oldHeightMeasureSpec != i2) {
            updateOffset();
            fixCurrentStatusLayout();
            this.oldHeightMeasureSpec = i2;
        }
        int i3 = this.mState;
        if (i3 != 0) {
            setHeightOfState(i3);
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onMeasure state= ");
            sb2.append(STATE.getStatus(this.mState));
            sb2.append(" targetOffset = ");
            sb2.append(this.mTargetOffset);
            BdpLogger.d("LiftLayout", StringBuilderCache.release(sb2));
        }
    }

    public LiftLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mHalfScreenRate = 0.7f;
        this.mDragUpWhenHalState = true;
        this.mDragDownWhenHalfState = true;
        this.mCapsuleButtonType = new AtomicInteger(-1);
        this.isLightBackground = new AtomicInteger(-1);
        this.mBulletContainers = new ConcurrentHashMap<>();
        this.dp32 = ResUtils.getDimension(R.dimen.__res_0x7f0707cf);
        this.dp30 = ResUtils.getDimension(R.dimen.__res_0x7f0707ce);
        this.dp4 = (int) UIUtils.dip2Px(getContext(), 4.0f);
        this.mHideStatusBarWhenHalf = true;
        this.mSetStateToDragOnMove = false;
        this.mUserDragging = false;
    }
}
