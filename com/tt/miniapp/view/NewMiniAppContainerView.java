package com.tt.miniapp.view;

import X.C0XNL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.tt.miniapp.ISizeDetect;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.container.ActivityExitHelper;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppView;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapp.view.IMiniAppContainerView;
import com.tt.miniapp.view.lift.LiftLayout;
import defpackage.v2;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class NewMiniAppContainerView extends FrameLayout implements IMiniAppContainerView, ISizeDetect {
    public boolean isHalf;
    public BdpAppContext mAppContext;
    public View mBackgroundView;
    public IMiniAppContainerView.ICallback mCallback;
    public boolean mFirstSizeChanged;
    public MiniAppLaunchConfig mMiniAppLaunchConfig;
    public ISizeDetect.WindowSizeChangeListener mSizeChangeListener;
    public int oldHeightMeasureSpec;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.tt.miniapp.view.NewMiniAppContainerView.showLargeScreenAdapterBGViewIfNeed()");
    }

    public boolean com_tt_miniapp_view_NewMiniAppContainerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_NewMiniAppContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public int getViewHeight() {
        return getMeasuredHeight();
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public int getViewWidth() {
        return getMeasuredWidth();
    }

    private MiniAppView getMiniAppView() {
        return ((MiniAppViewService) this.mAppContext.getService(MiniAppViewService.class)).getMiniAppView();
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public void resetState() {
        getMiniAppView().setTranslationY(0.0f);
        getMiniAppView().setVisibility(0);
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public boolean isContainerViewMaxHeight() {
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) this.mAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow == null || topNormalViewWindow.getCurrentPage() == null || topNormalViewWindow.getCurrentState() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public void showEnterAnimation() {
        final AppbrandViewWindowBase topViewInAllStacks = ((MiniAppViewService) this.mAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopViewInAllStacks();
        if (topViewInAllStacks == null) {
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MockMiniAppContainerView", "showEnterAnimation");
        }
        topViewInAllStacks.setCurrentState(-4);
        final boolean zEnableLift = topViewInAllStacks.enableLift();
        if (zEnableLift) {
            topViewInAllStacks.setEnableLift(false);
        }
        int measuredHeight = getMeasuredHeight();
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCurrentState height = ");
            sb.append(measuredHeight);
            BdpLogger.d("MockMiniAppContainerView", StringBuilderCache.release(sb));
        }
        if (measuredHeight <= 0) {
            return;
        }
        float containerViewInitHeightRate = measuredHeight * (1.0f - this.mMiniAppLaunchConfig.getContainerViewInitHeightRate());
        final MiniAppView miniAppView = getMiniAppView();
        if (miniAppView == null) {
            return;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(miniAppView, (Property<MiniAppView, Float>) View.TRANSLATION_Y, containerViewInitHeightRate, 0.0f).setDuration(350L);
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: com.tt.miniapp.view.NewMiniAppContainerView.4
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                miniAppView.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                miniAppView.setTranslationY(0.0f);
                if (zEnableLift) {
                    topViewInAllStacks.setEnableLift(true);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                miniAppView.setTranslationY(0.0f);
                if (zEnableLift) {
                    topViewInAllStacks.setEnableLift(true);
                }
            }
        });
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MockMiniAppContainerView", "enterAnim start");
        }
        duration.start();
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public void setCallback(IMiniAppContainerView.ICallback iCallback) {
        this.mCallback = iCallback;
    }

    @Override // com.tt.miniapp.ISizeDetect
    public void setWindowSizeListener(ISizeDetect.WindowSizeChangeListener windowSizeChangeListener) {
        this.mSizeChangeListener = windowSizeChangeListener;
    }

    public void closeMiniApp(int i) {
        IMiniAppContainerView.ICallback iCallback = this.mCallback;
        if (iCallback != null) {
            iCallback.finish(ActivityExitHelper.INSTANCE.getSilentExitType(i), i);
        }
    }

    public NewMiniAppContainerView(MiniAppContext miniAppContext) {
        super(miniAppContext.getApplicationContext());
        this.mBackgroundView = null;
        this.oldHeightMeasureSpec = -1;
        this.isHalf = true;
        this.mFirstSizeChanged = true;
        this.mAppContext = miniAppContext;
    }

    private void setStateListener(LiftLayout.StateChangeListener stateChangeListener) {
        ((MiniAppViewService) this.mAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage().addStateChangeListener(stateChangeListener);
    }

    public void showLargeScreenAdapterBGViewIfNeed(final boolean z) {
        if (WindowAdapterUtil.isAdaptLargeScreen(this.mAppContext.getCurrentActivity()) && this.mMiniAppLaunchConfig.isLaunchWithFloatStyle()) {
            if (this.mBackgroundView == null) {
                View view = new View(getContext());
                this.mBackgroundView = view;
                android_view_View_fork_by_sceneContext_setId(view, R.id.q5q);
                this.mBackgroundView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f06042f));
            }
            final FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            final float containerViewInitHeightRate = this.mMiniAppLaunchConfig.getContainerViewInitHeightRate();
            if (getViewHeight() == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tt.miniapp.view.NewMiniAppContainerView.1
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.view.NewMiniAppContainerView.1.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                if (z || NewMiniAppContainerView.this.isHalf) {
                                    NewMiniAppContainerView.this.mBackgroundView.setTranslationY(r0.getViewHeight() * (1.0f - containerViewInitHeightRate));
                                }
                                View view2 = NewMiniAppContainerView.this.mBackgroundView;
                                if (view2 != null && view2.getParent() == null) {
                                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                    NewMiniAppContainerView newMiniAppContainerView = NewMiniAppContainerView.this;
                                    newMiniAppContainerView.addView(newMiniAppContainerView.mBackgroundView, 0, layoutParams);
                                }
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(NewMiniAppContainerView.this.getViewTreeObserver(), this);
                    }
                });
            } else {
                BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.view.NewMiniAppContainerView.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (z || NewMiniAppContainerView.this.isHalf) {
                            NewMiniAppContainerView.this.mBackgroundView.setTranslationY(r0.getViewHeight() * (1.0f - containerViewInitHeightRate));
                        }
                        View view2 = NewMiniAppContainerView.this.mBackgroundView;
                        if (view2 != null && view2.getParent() == null) {
                            NewMiniAppContainerView newMiniAppContainerView = NewMiniAppContainerView.this;
                            newMiniAppContainerView.addView(newMiniAppContainerView.mBackgroundView, 0, layoutParams);
                        }
                    }
                });
            }
            setStateListener(new LiftLayout.StateChangeListener() { // from class: com.tt.miniapp.view.NewMiniAppContainerView.3
                @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
                public void onClose() {
                }

                @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
                public void onDraggingEnd() {
                }

                @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
                public void onDraggingStart() {
                }

                @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
                public void onFullScreen(int i) {
                }

                @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
                public void onHalfScreen(int i) {
                }

                @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
                public void onHalDragging(int i, int i2) {
                    boolean z2;
                    NewMiniAppContainerView.this.mBackgroundView.setTranslationY(i);
                    NewMiniAppContainerView newMiniAppContainerView = NewMiniAppContainerView.this;
                    if (i != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    newMiniAppContainerView.isHalf = z2;
                }
            });
        }
    }

    public static boolean com_tt_miniapp_view_NewMiniAppContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NewMiniAppContainerView newMiniAppContainerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(newMiniAppContainerView.com_tt_miniapp_view_NewMiniAppContainerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, newMiniAppContainerView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.NewMiniAppContainerView", "com_tt_miniapp_view_NewMiniAppContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setWindowDim(Activity activity, boolean z) {
        float f;
        if (activity != null) {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            if (z) {
                f = 0.6f;
            } else {
                f = 1.0f;
            }
            attributes.dimAmount = f;
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(activity.getWindow(), 2);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(activity.getWindow(), 2);
            }
            activity.getWindow().setAttributes(attributes);
        }
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public void configStyle(BdpAppContext bdpAppContext, MiniAppLaunchConfig miniAppLaunchConfig) {
        MiniAppLaunchConfig miniAppLaunchConfig2 = this.mMiniAppLaunchConfig;
        this.mMiniAppLaunchConfig = miniAppLaunchConfig;
        showLargeScreenAdapterBGViewIfNeed(true);
        List<AppbrandViewWindowBase> allStacksViewList = ((MiniAppViewService) this.mAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getAllStacksViewList();
        for (int i = 0; i < allStacksViewList.size(); i++) {
            AppbrandViewWindowBase appbrandViewWindowBase = allStacksViewList.get(i);
            if (appbrandViewWindowBase != null) {
                BdpLogger.i("LiftLayout", "set TopView config");
                appbrandViewWindowBase.setLiftConfig(miniAppLaunchConfig);
                if (miniAppLaunchConfig.isLaunchWithFloatStyle()) {
                    if (miniAppLaunchConfig2 == null) {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("LiftLayout", "set TopView CurrentState ");
                        }
                        appbrandViewWindowBase.setCurrentState(-4);
                        appbrandViewWindowBase.setEnableLift(true);
                    }
                } else {
                    appbrandViewWindowBase.setCurrentState(0);
                    appbrandViewWindowBase.setEnableLift(false);
                    MiniAppView miniAppView = getMiniAppView();
                    miniAppView.setVisibility(0);
                    miniAppView.setY(0.0f);
                }
            }
        }
        if (miniAppLaunchConfig.getOutsideColor() != 0) {
            setWindowDim(bdpAppContext.getCurrentActivity(), true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int viewHeight = getViewHeight();
        int i3 = this.oldHeightMeasureSpec;
        if (i3 != i2) {
            if (i3 != -1) {
                showLargeScreenAdapterBGViewIfNeed(false);
            }
            this.oldHeightMeasureSpec = i2;
        }
        if (this.mMiniAppLaunchConfig.isLaunchWithFloatStyle() && viewHeight != 0 && this.mFirstSizeChanged) {
            this.mFirstSizeChanged = false;
            BdpLogger.i("MockMiniAppContainerView", "onSizeChanged mContainerHeight:", Integer.valueOf(viewHeight), "mInitHeight:", Float.valueOf(viewHeight * this.mMiniAppLaunchConfig.getContainerViewInitHeightRate()));
            Activity currentActivity = this.mAppContext.getCurrentActivity();
            if (currentActivity != null) {
                currentActivity.getWindow().setWindowAnimations(0);
            }
        }
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public void showExitAnimation(final boolean z, final int i) {
        final MiniAppView miniAppView;
        boolean z2;
        AppbrandSinglePage currentPage;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof MiniAppView) {
            miniAppView = (MiniAppView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        } else {
            miniAppView = null;
        }
        if (miniAppView == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showExitAnimation error miniAppView is null exitType =");
            sb.append(i);
            sb.append(" childCount=");
            sb.append(getChildCount());
            BdpLogger.e("MockMiniAppContainerView", StringBuilderCache.release(sb));
            closeMiniApp(i);
            return;
        }
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) this.mAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null && currentPage.getState() != -6) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean zIsStopLossByTriggerType = ((StopLossService) this.mAppContext.getService(StopLossService.class)).isStopLossByTriggerType(null);
        if (z2 && !zIsStopLossByTriggerType) {
            closeMiniApp(i);
            return;
        }
        final int height = miniAppView.getHeight();
        ObjectAnimator duration = ObjectAnimator.ofFloat(miniAppView, (Property<MiniAppView, Float>) View.TRANSLATION_Y, 0.0f, height).setDuration(350L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tt.miniapp.view.NewMiniAppContainerView.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Activity currentActivity;
                if (((MiniAppStatusService) NewMiniAppContainerView.this.mAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().getOutsideColor() == 0 || (currentActivity = NewMiniAppContainerView.this.mAppContext.getCurrentActivity()) == null) {
                    return;
                }
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f;
                if (fFloatValue > 0.0f) {
                    f = 1.0f - ((fFloatValue / height) * 1.0f);
                }
                WindowManager.LayoutParams attributes = currentActivity.getWindow().getAttributes();
                attributes.dimAmount = f * 0.6f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(currentActivity.getWindow(), 2);
                currentActivity.getWindow().setAttributes(attributes);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: com.tt.miniapp.view.NewMiniAppContainerView.6
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                NewMiniAppContainerView newMiniAppContainerView;
                BdpAppContext bdpAppContext;
                miniAppView.setVisibility(8);
                MiniAppLaunchConfig miniAppLaunchConfig = NewMiniAppContainerView.this.mMiniAppLaunchConfig;
                if (miniAppLaunchConfig != null && miniAppLaunchConfig.getOutsideColor() != 0 && (bdpAppContext = (newMiniAppContainerView = NewMiniAppContainerView.this).mAppContext) != null) {
                    newMiniAppContainerView.setWindowDim(bdpAppContext.getCurrentActivity(), false);
                }
                if (z) {
                    NewMiniAppContainerView.this.closeMiniApp(i);
                }
            }
        });
        duration.start();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        ISizeDetect.WindowSizeChangeListener windowSizeChangeListener;
        super.onSizeChanged(i, i2, i3, i4);
        if ((i4 == 0 && i3 == 0) || (windowSizeChangeListener = this.mSizeChangeListener) == null) {
            return;
        }
        windowSizeChangeListener.onWindowSizeChange(i, i2);
    }
}
