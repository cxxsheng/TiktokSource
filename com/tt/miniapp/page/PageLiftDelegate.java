package com.tt.miniapp.page;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.container.IMiniAppContainer;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.tt.miniapp.ISizeDetect;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import com.tt.miniapp.view.lift.LiftLayout;
import com.tt.miniapp.view.refresh.SwipeSizeDetectLayout;
import java.math.BigDecimal;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class PageLiftDelegate implements IMiniAppContainer {
    public AppbrandHomePageViewWindow homePageViewWindow;
    public MiniAppContext mAppContext;
    public ViewGroup mBottomBarContainer;
    public LiftLayout mLiftLayout;
    public OnWindowReSizeListener mOnWindowReSizeListener;
    public PerformanceService mPerformanceService;
    public StateChangeListenerProxy mProxyStateListener = new StateChangeListenerProxy();
    public ViewGroup mRenderViewContainer;
    public int mTabHeight;
    public BdpTitleBar mTitleBar;

    public interface OnWindowReSizeListener {
        void onWindowReSize(boolean z, int i);
    }

    public int getTabHeight() {
        return this.mTabHeight;
    }

    public void destroy() {
        this.mProxyStateListener = null;
        this.mTitleBar = null;
        this.mOnWindowReSizeListener = null;
        this.mRenderViewContainer = null;
        this.mBottomBarContainer = null;
        this.mLiftLayout = null;
        this.mAppContext = null;
    }

    @Override // com.bytedance.bdp.app.miniapp.container.IMiniAppContainer
    public IMiniAppContainer.DisplayState getDisplayState() {
        if (getState() == 0) {
            return IMiniAppContainer.DisplayState.FULL_SCREEN;
        }
        return IMiniAppContainer.DisplayState.SPLIT_SCREEN;
    }

    public int getState() {
        LiftLayout liftLayout = this.mLiftLayout;
        if (liftLayout != null) {
            return liftLayout.getState();
        }
        return 0;
    }

    public class StateChangeListenerProxy implements LiftLayout.StateChangeListener {
        public LiftLayout.StateChangeListener mListenerProxy;

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onClose() {
            LiftLayout.StateChangeListener stateChangeListener = this.mListenerProxy;
            if (stateChangeListener != null) {
                stateChangeListener.onClose();
            }
            MiniAppContext miniAppContext = PageLiftDelegate.this.mAppContext;
            if (miniAppContext != null) {
                ((LaunchScheduler) miniAppContext.getService(LaunchScheduler.class)).tryFinishApp(101, ExitReason.X_SCREEN_SLIDE, "");
            }
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onDraggingEnd() {
            int iHashCode;
            if (PageLiftDelegate.this.mPerformanceService.isHitPerformanceCollectSample(PerfMonitor.MonitorType.FPS)) {
                PageLiftDelegate pageLiftDelegate = PageLiftDelegate.this;
                ViewGroup viewGroup = pageLiftDelegate.mRenderViewContainer;
                PerformanceService performanceService = pageLiftDelegate.mPerformanceService;
                if (viewGroup != null) {
                    iHashCode = viewGroup.hashCode();
                } else {
                    iHashCode = -1;
                }
                performanceService.stopMonitorFps(iHashCode);
            }
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onDraggingStart() {
            if (PageLiftDelegate.this.mPerformanceService.isHitPerformanceCollectSample(PerfMonitor.MonitorType.FPS)) {
                PageLiftDelegate pageLiftDelegate = PageLiftDelegate.this;
                pageLiftDelegate.mPerformanceService.startMonitorFps(pageLiftDelegate.mRenderViewContainer.hashCode(), PerfMonitor.MonitorScene.SCROLL_X_SCREEN);
            }
        }

        private void resetBottomBar() {
            ViewGroup viewGroup = PageLiftDelegate.this.mBottomBarContainer;
            if (viewGroup != null && viewGroup.getVisibility() == 0 && BigDecimal.valueOf(PageLiftDelegate.this.mBottomBarContainer.getTranslationY()).compareTo(BigDecimal.ZERO) != 0) {
                PageLiftDelegate.this.mBottomBarContainer.setTranslationY(0.0f);
            }
        }

        public void setListenerProxy(LiftLayout.StateChangeListener stateChangeListener) {
            this.mListenerProxy = stateChangeListener;
        }

        public StateChangeListenerProxy() {
        }

        private void handleHalfDragging(int i) {
            if (i <= 0) {
                resetBottomBar();
                return;
            }
            ViewGroup viewGroup = PageLiftDelegate.this.mBottomBarContainer;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                PageLiftDelegate.this.mBottomBarContainer.setTranslationY(i);
            }
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onFullScreen(int i) {
            final BdpTitleBar bdpTitleBar;
            LiftLayout.StateChangeListener stateChangeListener = this.mListenerProxy;
            if (stateChangeListener != null) {
                stateChangeListener.onFullScreen(i);
            }
            resetBottomBar();
            PageLiftDelegate pageLiftDelegate = PageLiftDelegate.this;
            LiftLayout liftLayout = pageLiftDelegate.mLiftLayout;
            if (liftLayout != null) {
                pageLiftDelegate.moveCustomViews(liftLayout.getGlobalVisibleRectTopOffset(), 0.0f);
            }
            LiftLayout liftLayout2 = PageLiftDelegate.this.mLiftLayout;
            if (liftLayout2 != null && liftLayout2.isHideStatusBarWhenHalf() && (bdpTitleBar = PageLiftDelegate.this.mTitleBar) != null) {
                bdpTitleBar.j.setAlpha(0.0f);
                ObjectAnimator duration = ObjectAnimator.ofFloat(bdpTitleBar.j, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(350L);
                Intrinsics.checkNotNullExpressionValue(duration, "ofFloat(statusBarContain…ldAlpha).setDuration(350)");
                TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0J1T
                    public DelegateAnimatorListener _d_p;
                    public final /* synthetic */ float b = 1.0f;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationCancel(animation);
                        bdpTitleBar.getStatusBarContainer().setAlpha(this.b);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        bdpTitleBar.getStatusBarContainer().setAlpha(this.b);
                    }
                });
                duration.start();
            }
            PageLiftDelegate.this.handleTitleBaronStateChange(true);
            OnWindowReSizeListener onWindowReSizeListener = PageLiftDelegate.this.mOnWindowReSizeListener;
            if (onWindowReSizeListener != null) {
                onWindowReSizeListener.onWindowReSize(false, 0);
            }
            MiniAppContext miniAppContext = PageLiftDelegate.this.mAppContext;
            if (miniAppContext != null) {
                ((LaunchScheduler) miniAppContext.getService(LaunchScheduler.class)).screenStateChange(2);
            }
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onHalfScreen(int i) {
            LiftLayout.StateChangeListener stateChangeListener = this.mListenerProxy;
            if (stateChangeListener != null) {
                stateChangeListener.onHalfScreen(i);
            }
            resetBottomBar();
            PageLiftDelegate pageLiftDelegate = PageLiftDelegate.this;
            LiftLayout liftLayout = pageLiftDelegate.mLiftLayout;
            if (liftLayout != null) {
                float globalVisibleRectTopOffset = liftLayout.getGlobalVisibleRectTopOffset();
                LiftLayout liftLayout2 = PageLiftDelegate.this.mLiftLayout;
                pageLiftDelegate.moveCustomViews(globalVisibleRectTopOffset, liftLayout2.getSpecialOffset(liftLayout2.getHalfScreenOffset()));
            }
            PageLiftDelegate.this.handleTitleBaronStateChange(false);
            OnWindowReSizeListener onWindowReSizeListener = PageLiftDelegate.this.mOnWindowReSizeListener;
            if (onWindowReSizeListener != null) {
                onWindowReSizeListener.onWindowReSize(false, -4);
            }
            MiniAppContext miniAppContext = PageLiftDelegate.this.mAppContext;
            if (miniAppContext != null) {
                ((LaunchScheduler) miniAppContext.getService(LaunchScheduler.class)).screenStateChange(3);
            }
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onHalDragging(int i, int i2) {
            FragmentActivity currentActivity;
            LiftLayout.StateChangeListener stateChangeListener = this.mListenerProxy;
            if (stateChangeListener != null) {
                stateChangeListener.onHalDragging(i, i2);
            }
            handleHalfDragging(i);
            PageLiftDelegate pageLiftDelegate = PageLiftDelegate.this;
            LiftLayout liftLayout = pageLiftDelegate.mLiftLayout;
            if (liftLayout != null) {
                pageLiftDelegate.moveCustomViews(liftLayout.getGlobalVisibleRectTopOffset(), PageLiftDelegate.this.mLiftLayout.getSpecialOffset(i2));
            }
            PageLiftDelegate pageLiftDelegate2 = PageLiftDelegate.this;
            if (pageLiftDelegate2.mAppContext != null) {
                BdpTitleBar bdpTitleBar = pageLiftDelegate2.mTitleBar;
                if (bdpTitleBar != null && bdpTitleBar.getFeedbackIconVisibility()) {
                    PageLiftDelegate.this.mTitleBar.setLeftViewRightViewVisibilityWithAnim(false);
                }
                if (i > 0 && ((MiniAppStatusService) PageLiftDelegate.this.mAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().getOutsideColor() != 0 && (currentActivity = PageLiftDelegate.this.mAppContext.getCurrentActivity()) != null && PageLiftDelegate.this.mLiftLayout != null) {
                    WindowManager.LayoutParams attributes = currentActivity.getWindow().getAttributes();
                    float height = (1.0f - ((i / (PageLiftDelegate.this.mLiftLayout.getHeight() * PageLiftDelegate.this.mLiftLayout.getHalfScreenRate())) * 1.0f)) * 0.6f;
                    if (attributes.dimAmount != height) {
                        attributes.dimAmount = height;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(currentActivity.getWindow(), 2);
                        currentActivity.getWindow().setAttributes(attributes);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.container.IMiniAppContainer
    public void offsetContainerView(float f) {
        this.mLiftLayout.setY(f);
    }

    public void setState(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        handleTitleBaronStateChange(z);
        LiftLayout liftLayout = this.mLiftLayout;
        if (liftLayout != null) {
            liftLayout.setState(i);
        }
    }

    public void setMarginTabHeight(int i) {
        this.mTabHeight = i;
        setRenderContainerPaddingBottom(i);
        ViewGroup viewGroup = this.mBottomBarContainer;
        if (viewGroup != null && i != viewGroup.getPaddingBottom()) {
            viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), i);
        }
    }

    public void setRenderContainerPaddingBottom(int i) {
        ViewGroup viewGroup = this.mRenderViewContainer;
        if (viewGroup == null || i == viewGroup.getPaddingBottom()) {
            return;
        }
        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), i);
    }

    public void setStateChangeListener(LiftLayout.StateChangeListener stateChangeListener) {
        if (stateChangeListener == null) {
            LiftLayout liftLayout = this.mLiftLayout;
            if (liftLayout != null) {
                liftLayout.setStateChangeListener(null);
                return;
            }
            return;
        }
        StateChangeListenerProxy stateChangeListenerProxy = this.mProxyStateListener;
        if (stateChangeListenerProxy != null) {
            stateChangeListenerProxy.setListenerProxy(stateChangeListener);
        }
        LiftLayout liftLayout2 = this.mLiftLayout;
        if (liftLayout2 == null) {
            return;
        }
        liftLayout2.setStateChangeListener(this.mProxyStateListener);
    }

    public void handleTitleBaronStateChange(boolean z) {
        MiniAppContext miniAppContext = this.mAppContext;
        if (miniAppContext == null) {
            return;
        }
        MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) miniAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
        BdpTitleBar bdpTitleBar = this.mTitleBar;
        if (bdpTitleBar != null) {
            bdpTitleBar.setLeftViewRightViewVisibilityWithAnim(z);
        }
        if (!miniAppLaunchConfig.getHideStatusBarWhenFloat() && miniAppLaunchConfig.getOutsideColor() != 0) {
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setForceWhiteResourceStatusBar enable = ");
                sb.append(z);
                BdpLogger.d("PageLiftDelegate", StringBuilderCache.release(sb));
            }
            BdpTitleBar bdpTitleBar2 = this.mTitleBar;
            if (bdpTitleBar2 != null) {
                bdpTitleBar2.setForceWhiteResStatusBar(!z);
            }
        }
    }

    public void moveCustomViews(float f, float f2) {
        AppbrandHomePageViewWindow appbrandHomePageViewWindow = this.homePageViewWindow;
        if (appbrandHomePageViewWindow != null) {
            appbrandHomePageViewWindow.moveCustomViews(f, f2);
        }
    }

    public static void setupConfig(MiniAppLaunchConfig miniAppLaunchConfig, LiftLayout liftLayout) {
        if (liftLayout == null) {
            return;
        }
        liftLayout.setRoundRadius(miniAppLaunchConfig.getTopRadiusWhenFloat());
        liftLayout.setHalfScreenRate(miniAppLaunchConfig.getContainerViewInitHeightRate());
        liftLayout.setCapsuleButtonType(miniAppLaunchConfig.getCapsuleButtonTypeWhenFloat());
        liftLayout.setHideStatusBarWhenHalf(miniAppLaunchConfig.getHideStatusBarWhenFloat());
        liftLayout.setDragDownWhenHalfState(miniAppLaunchConfig.isDragDownWhenHalfState());
        liftLayout.setDragUpWhenHalState(miniAppLaunchConfig.isDragUpWhenHalState());
        liftLayout.invalidateConfig();
    }

    public PageLiftDelegate(SwipeSizeDetectLayout swipeSizeDetectLayout, ViewGroup viewGroup, LiftLayout liftLayout, MiniAppContext miniAppContext, BdpTitleBar bdpTitleBar, OnWindowReSizeListener onWindowReSizeListener) {
        this.mRenderViewContainer = swipeSizeDetectLayout;
        this.mBottomBarContainer = viewGroup;
        this.mLiftLayout = liftLayout;
        this.mOnWindowReSizeListener = onWindowReSizeListener;
        swipeSizeDetectLayout.setWindowSizeListener(new ISizeDetect.WindowSizeChangeListener() { // from class: com.tt.miniapp.page.PageLiftDelegate.1
            @Override // com.tt.miniapp.ISizeDetect.WindowSizeChangeListener
            public void onWindowSizeChange(int i, int i2) {
                if (PageLiftDelegate.this.mOnWindowReSizeListener != null) {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("state = ");
                        sb.append(LiftLayout.STATE.getStatus(PageLiftDelegate.this.mLiftLayout.getState()));
                        BdpLogger.d("PageLiftDelegate", "PageLiftDelegate#onPageSizeChange", Integer.valueOf(i), Integer.valueOf(i2), StringBuilderCache.release(sb));
                    }
                    PageLiftDelegate pageLiftDelegate = PageLiftDelegate.this;
                    pageLiftDelegate.mOnWindowReSizeListener.onWindowReSize(pageLiftDelegate.mLiftLayout.isInteractive(), PageLiftDelegate.this.mLiftLayout.getState());
                }
            }
        });
        this.mAppContext = miniAppContext;
        this.mTitleBar = bdpTitleBar;
        if (miniAppContext != null) {
            this.mPerformanceService = (PerformanceService) miniAppContext.getService(PerformanceService.class);
            this.homePageViewWindow = ((MiniAppViewService) miniAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage();
        }
    }
}
