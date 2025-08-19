package com.tt.miniapp.view;

import X.C0XNL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.business.ui.BdpTitleBarService;
import com.tt.miniapp.container.ActivityExitHelper;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.view.IMiniAppContainerView;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class MiniAppContainerView extends FrameLayout implements IMiniAppContainerView {
    public BdpTitleBarService bdpTitleBarService;
    public boolean isClickOutside;
    public BdpAppContext mAppContext;
    public boolean mBlockTouchEvent;
    public IMiniAppContainerView.ICallback mCallback;
    public int mContainerHeight;
    public ContainerSizeListener mContainerSizeListener;
    public int mCurrentState;
    public float mDownRawY;
    public int mDragOffset;
    public boolean mEnableScrollInContainer;
    public boolean mFirstSizeChanged;
    public int mInitHeight;
    public boolean mInterceptTouchHandle;
    public boolean mIsContainerViewMaxHeight;
    public boolean mIsTouchDownOnTitleBar;
    public int mMaxHeight;
    public MiniAppLaunchConfig mMiniAppLaunchConfig;
    public int mOutsideColorBlue;
    public int mOutsideColorGreen;
    public int mOutsideColorRed;
    public int mTouchSlop;

    public boolean com_tt_miniapp_view_MiniAppContainerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_MiniAppContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public boolean isContainerViewMaxHeight() {
        return this.mIsContainerViewMaxHeight;
    }

    public class ContainerSizeListener implements View.OnLayoutChangeListener {
        public final ViewGroup mContainer;
        public final float mContainerInitHeightRate;
        public final float mContainerMaxHeightRate;

        public void startListenContainerChange() {
            this.mContainer.addOnLayoutChangeListener(this);
        }

        public void stopListenContainerChange() {
            this.mContainer.removeOnLayoutChangeListener(this);
        }

        private void refreshHeight(int i) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("MiniAppContainerView", "before refreshHeight mContainerHeight:", Integer.valueOf(MiniAppContainerView.this.mContainerHeight), "containerHeight:", Integer.valueOf(i), "mInitHeight:", Integer.valueOf(MiniAppContainerView.this.mInitHeight), "mMaxHeight:", Integer.valueOf(MiniAppContainerView.this.mMaxHeight));
            }
            MiniAppContainerView miniAppContainerView = MiniAppContainerView.this;
            miniAppContainerView.mContainerHeight = i;
            if (!miniAppContainerView.mMiniAppLaunchConfig.isContainerViewEnableFullScreen()) {
                MiniAppContainerView.this.mMaxHeight = (int) (r3.mContainerHeight * this.mContainerMaxHeightRate);
            } else {
                MiniAppContainerView miniAppContainerView2 = MiniAppContainerView.this;
                miniAppContainerView2.mMaxHeight = miniAppContainerView2.mContainerHeight;
            }
            MiniAppContainerView miniAppContainerView3 = MiniAppContainerView.this;
            int i2 = miniAppContainerView3.mContainerHeight;
            miniAppContainerView3.mInitHeight = (int) (i2 * this.mContainerInitHeightRate);
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("MiniAppContainerView", "after refreshHeight mContainerHeight:", Integer.valueOf(i2), "mInitHeight:", Integer.valueOf(MiniAppContainerView.this.mInitHeight), "mMaxHeight:", Integer.valueOf(MiniAppContainerView.this.mMaxHeight));
            }
        }

        public ContainerSizeListener(ViewGroup viewGroup, float f, float f2) {
            this.mContainer = viewGroup;
            this.mContainerInitHeightRate = f;
            this.mContainerMaxHeightRate = f2;
            int i = MiniAppContainerView.this.mContainerHeight;
            if (i != 0) {
                refreshHeight(i);
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i4 - i2;
            if (MiniAppContainerView.this.mContainerHeight != i9) {
                refreshHeight(i9);
                MiniAppContainerView.this.changeToInitFloatState(false);
            }
        }
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public int getViewHeight() {
        return getMeasuredHeight();
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public int getViewWidth() {
        return getMeasuredWidth();
    }

    private void init() {
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private void changeToDragState() {
        int i = this.mCurrentState;
        if (i == 2) {
            return;
        }
        BdpLogger.i("MiniAppContainerView", "changeToDragState lastState:", Integer.valueOf(i));
        this.mCurrentState = 2;
        onViewStateChange(true, false);
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public void resetState() {
        if (!this.mMiniAppLaunchConfig.isLaunchWithFloatStyle()) {
            return;
        }
        if (isContainerViewMaxHeight()) {
            changeToMaxHeightState(true);
        } else {
            changeToInitFloatState(true);
        }
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public void showEnterAnimation() {
        this.mBlockTouchEvent = true;
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, (Property<MiniAppContainerView, Float>) View.Y, this.mContainerHeight, r2 - this.mInitHeight).setDuration(350L);
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: com.tt.miniapp.view.MiniAppContainerView.7
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                MiniAppContainerView.this.mBlockTouchEvent = false;
            }
        });
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: com.tt.miniapp.view.MiniAppContainerView.8
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                MiniAppContainerView miniAppContainerView = MiniAppContainerView.this;
                miniAppContainerView.updateCloseWhenClickOutside(miniAppContainerView.mMiniAppLaunchConfig.getCloseOnTouchOutside());
            }
        });
        duration.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void adjustVisibleSizeAfterDrag() {
        /*
            r10 = this;
            int r0 = r10.mDragOffset
            if (r0 != 0) goto L8
            r10.resetState()
            return
        L8:
            android.view.ViewGroup$LayoutParams r7 = r10.getLayoutParams()
            int r4 = r7.height
            int r0 = r10.mMaxHeight
            if (r4 != r0) goto L13
            return
        L13:
            boolean r6 = r10.isContainerViewMaxHeight()
            int r3 = r10.mInitHeight
            int r0 = r4 - r3
            r2 = -200(0xffffffffffffff38, float:NaN)
            r9 = 0
            r5 = 1
            if (r0 < r2) goto Lbc
            r1 = 200(0xc8, float:2.8E-43)
            if (r6 == 0) goto Lb5
            int r0 = r4 - r3
            if (r0 < r2) goto Lbc
            int r0 = r10.mMaxHeight
            int r0 = r0 - r4
            if (r0 <= r1) goto Lb8
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r10.mMiniAppLaunchConfig
            boolean r0 = r0.isFullScreenScrollDismiss()
            if (r0 != 0) goto Lbc
        L36:
            r3 = 0
            r4 = 1
        L38:
            r1 = 300(0x12c, double:1.48E-321)
            r0 = 2
            if (r3 == 0) goto L6e
            android.util.Property r8 = android.view.View.Y
            float[] r4 = new float[r0]
            int r3 = r10.mContainerHeight
            int r0 = r7.height
            int r0 = r3 - r0
            float r0 = (float) r0
            r4[r9] = r0
            int r0 = r10.mMaxHeight
            int r3 = r3 - r0
            float r0 = (float) r3
            r4[r5] = r0
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r10, r8, r4)
            android.animation.ObjectAnimator r1 = r0.setDuration(r1)
            com.tt.miniapp.view.MiniAppContainerView$1 r0 = new com.tt.miniapp.view.MiniAppContainerView$1
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r1, r0)
        L60:
            r10.mBlockTouchEvent = r5
            com.tt.miniapp.view.MiniAppContainerView$4 r0 = new com.tt.miniapp.view.MiniAppContainerView$4
            r0.<init>()
            r1.addUpdateListener(r0)
            r1.start()
            return
        L6e:
            if (r4 == 0) goto L94
            android.util.Property r8 = android.view.View.Y
            float[] r4 = new float[r0]
            int r3 = r10.mContainerHeight
            int r0 = r7.height
            int r0 = r3 - r0
            float r0 = (float) r0
            r4[r9] = r0
            int r0 = r10.mInitHeight
            int r3 = r3 - r0
            float r0 = (float) r3
            r4[r5] = r0
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r10, r8, r4)
            android.animation.ObjectAnimator r1 = r0.setDuration(r1)
            com.tt.miniapp.view.MiniAppContainerView$2 r0 = new com.tt.miniapp.view.MiniAppContainerView$2
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r1, r0)
            goto L60
        L94:
            android.util.Property r8 = android.view.View.Y
            float[] r4 = new float[r0]
            int r3 = r10.mContainerHeight
            int r0 = r7.height
            int r0 = r3 - r0
            float r0 = (float) r0
            r4[r9] = r0
            float r0 = (float) r3
            r4[r5] = r0
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r10, r8, r4)
            android.animation.ObjectAnimator r1 = r0.setDuration(r1)
            com.tt.miniapp.view.MiniAppContainerView$3 r0 = new com.tt.miniapp.view.MiniAppContainerView$3
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r1, r0)
            goto L60
        Lb5:
            int r4 = r4 - r3
            if (r4 < r1) goto L36
        Lb8:
            r4 = 0
            r3 = 1
            goto L38
        Lbc:
            r3 = 0
            r4 = 0
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.MiniAppContainerView.adjustVisibleSizeAfterDrag():void");
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public void setCallback(IMiniAppContainerView.ICallback iCallback) {
        this.mCallback = iCallback;
    }

    public MiniAppContainerView(Context context) {
        super(context);
        this.mFirstSizeChanged = true;
        this.mCurrentState = 3;
        this.mIsContainerViewMaxHeight = true;
        init();
    }

    private void updateContainerViewHeight(int i) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        setY(this.mContainerHeight - i);
    }

    private void updateVisibleSize(float f) {
        float f2;
        int i;
        int i2;
        boolean z = !isContainerViewMaxHeight();
        if (f == 0.0f) {
            i = 0;
        } else {
            if (f > 0.0f) {
                f2 = f - this.mTouchSlop;
            } else {
                f2 = f + this.mTouchSlop;
            }
            i = (int) f2;
        }
        this.mDragOffset = i;
        if (z) {
            i2 = this.mInitHeight;
        } else {
            i2 = this.mMaxHeight;
        }
        int i3 = i + i2;
        int i4 = this.mMaxHeight;
        if (i3 >= i4) {
            i3 = i4;
        }
        if (i3 == i4) {
            changeToMaxHeightState(false);
        } else {
            updateContainerViewHeight(i3);
            changeToDragState();
        }
        adaptOutsideColorAlpha(!z);
    }

    public void updateCloseWhenClickOutside(boolean z) {
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) getParent(), new View.OnClickListener() { // from class: com.tt.miniapp.view.MiniAppContainerView.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_view_MiniAppContainerView$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_tt_miniapp_view_MiniAppContainerView$5__onClick$___twin___(View view) {
                    MiniAppContainerView miniAppContainerView = MiniAppContainerView.this;
                    miniAppContainerView.isClickOutside = true;
                    miniAppContainerView.showExitAnimation(true, 101);
                }

                public static void com_tt_miniapp_view_MiniAppContainerView$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass5 anonymousClass5, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_view_MiniAppContainerView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass5.getClass().getName());
                        com_tt_miniapp_view_MiniAppContainerView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view);
                    }
                }

                public static void com_tt_miniapp_view_MiniAppContainerView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass5 anonymousClass5, View view) {
                    String simpleName;
                    anonymousClass5.com_tt_miniapp_view_MiniAppContainerView$5__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass5.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.v.MiniAppContainerView$5", "com_tt_miniapp_view_MiniAppContainerView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: com.tt.miniapp.view.MiniAppContainerView.6
                public void com_tt_miniapp_view_MiniAppContainerView$6__onClick$___twin___(View view) {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_view_MiniAppContainerView$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public static void com_tt_miniapp_view_MiniAppContainerView$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass6 anonymousClass6, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_view_MiniAppContainerView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass6, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass6.getClass().getName());
                        com_tt_miniapp_view_MiniAppContainerView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass6, view);
                    }
                }

                public static void com_tt_miniapp_view_MiniAppContainerView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass6 anonymousClass6, View view) {
                    String simpleName;
                    anonymousClass6.com_tt_miniapp_view_MiniAppContainerView$6__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass6.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.v.MiniAppContainerView$6", "com_tt_miniapp_view_MiniAppContainerView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) getParent(), null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
        }
    }

    public void adaptOutsideColorAlpha(boolean z) {
        if (this.mMiniAppLaunchConfig.isOutsideColorAlphaGradient() && this.mMaxHeight != 0 && this.mInitHeight != 0) {
            int outsideColorInitAlpha = this.mMiniAppLaunchConfig.getOutsideColorInitAlpha();
            if (z) {
                outsideColorInitAlpha = (outsideColorInitAlpha * getLayoutParams().height) / this.mMaxHeight;
            } else if (getLayoutParams().height < this.mInitHeight) {
                outsideColorInitAlpha = (outsideColorInitAlpha * getLayoutParams().height) / this.mInitHeight;
            }
            ((View) getParent()).setBackgroundColor(Color.argb(outsideColorInitAlpha, this.mOutsideColorRed, this.mOutsideColorGreen, this.mOutsideColorBlue));
        }
    }

    public void changeToInitFloatState(boolean z) {
        String schema;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (!z && this.mCurrentState == 1 && layoutParams.height == this.mInitHeight) {
            return;
        }
        BdpLogger.i("MiniAppContainerView", "changeToInitFloatState lastState:", Integer.valueOf(this.mCurrentState), "layoutParams.height", Integer.valueOf(layoutParams.height), "mInitHeight:", Integer.valueOf(this.mInitHeight));
        this.mCurrentState = 1;
        this.mIsContainerViewMaxHeight = false;
        updateContainerViewHeight(this.mInitHeight);
        onViewStateChange(true, true);
        updateCloseWhenClickOutside(this.mMiniAppLaunchConfig.getCloseOnTouchOutside());
        BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
        ((View) getParent()).setBackgroundColor(Color.argb(this.mMiniAppLaunchConfig.getOutsideColorInitAlpha(), this.mOutsideColorRed, this.mOutsideColorGreen, this.mOutsideColorBlue));
        Activity currentActivity = this.mAppContext.getCurrentActivity();
        if (currentActivity == null) {
            DebugUtil.logOrThrow("MiniAppContainerView", "activity is null when dismissLiveWindowView");
            return;
        }
        if (bdpMiniAppService == null) {
            return;
        }
        SchemaInfo schemeInfo = this.mAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            schema = schemeInfo.toSchema();
        } else {
            schema = "";
        }
        bdpMiniAppService.dismissLiveWindowView(currentActivity, schema, false);
    }

    public void changeToMaxHeightState(boolean z) {
        String schema;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (!z && this.mCurrentState == 3 && layoutParams.height == this.mMaxHeight) {
            return;
        }
        BdpLogger.i("MiniAppContainerView", "changeToMaxHeightState lastState:", Integer.valueOf(this.mCurrentState), "layoutParams.height", Integer.valueOf(layoutParams.height), "mMaxHeight:", Integer.valueOf(this.mMaxHeight));
        this.mCurrentState = 3;
        this.mIsContainerViewMaxHeight = true;
        updateContainerViewHeight(this.mMaxHeight);
        onViewStateChange(false, true);
        BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
        Activity currentActivity = this.mAppContext.getCurrentActivity();
        if (currentActivity == null) {
            DebugUtil.logOrThrow("MiniAppContainerView", "activity is null when showLiveWindowView");
            return;
        }
        if (bdpMiniAppService == null) {
            return;
        }
        SchemaInfo schemeInfo = this.mAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            schema = schemeInfo.toSchema();
        } else {
            schema = "";
        }
        bdpMiniAppService.showLiveWindowView(currentActivity, schema);
        bdpMiniAppService.pauseFeedPlayerAndCancelPlayTiming();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.mEnableScrollInContainer
            if (r0 == 0) goto Lc8
            int r0 = r7.getHeight()
            if (r0 == 0) goto Lc8
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.mAppContext
            if (r0 == 0) goto Lc8
            boolean r0 = r7.mBlockTouchEvent
            r6 = 1
            if (r0 == 0) goto L14
            return r6
        L14:
            int r0 = r8.getAction()
            r3 = 2
            r2 = 0
            if (r0 == 0) goto L59
            if (r0 == r6) goto L4f
            r5 = 3
            if (r0 == r3) goto L28
            if (r0 == r5) goto L4f
        L23:
            boolean r0 = super.dispatchTouchEvent(r8)
            return r0
        L28:
            float r4 = r7.mDownRawY
            float r0 = r8.getRawY()
            float r4 = r4 - r0
            float r1 = java.lang.Math.abs(r4)
            int r0 = r7.mTouchSlop
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L3e
            boolean r0 = r7.mInterceptTouchHandle
            if (r0 == 0) goto L23
        L3e:
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L48
            boolean r0 = r7.mIsTouchDownOnTitleBar
            if (r0 != 0) goto La7
            goto L23
        L48:
            boolean r0 = r7.isContainerViewMaxHeight()
            if (r0 == 0) goto La7
            goto L23
        L4f:
            boolean r0 = r7.mInterceptTouchHandle
            if (r0 == 0) goto L23
            r7.adjustVisibleSizeAfterDrag()
            r7.mInterceptTouchHandle = r2
            return r6
        L59:
            float r0 = r8.getRawY()
            r7.mDownRawY = r0
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.mAppContext
            java.lang.Class<com.tt.miniapp.business.ui.BdpTitleBarService> r0 = com.tt.miniapp.business.ui.BdpTitleBarService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.business.ui.BdpTitleBarService r0 = (com.tt.miniapp.business.ui.BdpTitleBarService) r0
            com.bytedance.bdp.appbase.titlebar.BdpTitleBar r1 = r0.getTopTitleBar()
            if (r1 == 0) goto La3
            com.bytedance.bdp.appbase.titlebar.BdpTitleBarHelper r0 = com.bytedance.bdp.appbase.titlebar.BdpTitleBarHelper.INSTANCE
            com.bytedance.bdp.appbase.titlebar.BdpTitleBar r1 = r1.h
            r0.getClass()
            if (r1 == 0) goto L9e
            int[] r0 = new int[r3]
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r1, r0)
            r5 = r0[r2]
            r4 = r0[r6]
            int r3 = r1.getMeasuredWidth()
            int r3 = r3 + r5
            int r2 = r1.getMeasuredHeight()
            int r2 = r2 + r4
            float r0 = r8.getRawX()
            int r1 = (int) r0
            float r0 = r8.getRawY()
            int r0 = (int) r0
            if (r4 > r0) goto La1
            if (r0 > r2) goto La1
            if (r1 < r5) goto La1
            if (r1 > r3) goto La1
        L9d:
            r2 = r6
        L9e:
            r7.mIsTouchDownOnTitleBar = r2
            goto L23
        La1:
            r6 = 0
            goto L9d
        La3:
            r7.mIsTouchDownOnTitleBar = r2
            goto L23
        La7:
            boolean r0 = r7.mInterceptTouchHandle
            if (r0 != 0) goto Lc4
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "interceptTouchHandle touchOffset:"
            r1[r2] = r0
            java.lang.Float r0 = java.lang.Float.valueOf(r4)
            r1[r6] = r0
            java.lang.String r0 = "MiniAppContainerView"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r1)
            r7.mInterceptTouchHandle = r6
            r8.setAction(r5)
            super.dispatchTouchEvent(r8)
        Lc4:
            r7.updateVisibleSize(r4)
            return r6
        Lc8:
            boolean r0 = super.dispatchTouchEvent(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.MiniAppContainerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public MiniAppContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mFirstSizeChanged = true;
        this.mCurrentState = 3;
        this.mIsContainerViewMaxHeight = true;
        init();
    }

    public static boolean com_tt_miniapp_view_MiniAppContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MiniAppContainerView miniAppContainerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(miniAppContainerView.com_tt_miniapp_view_MiniAppContainerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, miniAppContainerView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.MiniAppContainerView", "com_tt_miniapp_view_MiniAppContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public void showExitAnimation(final boolean z, final int i) {
        this.mBlockTouchEvent = true;
        final ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, (Property<MiniAppContainerView, Float>) View.Y, r2 - layoutParams.height, this.mContainerHeight).setDuration(350L);
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: com.tt.miniapp.view.MiniAppContainerView.9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                IMiniAppContainerView.ICallback iCallback;
                MiniAppContainerView miniAppContainerView = MiniAppContainerView.this;
                miniAppContainerView.mBlockTouchEvent = false;
                if (z && (iCallback = miniAppContainerView.mCallback) != null) {
                    iCallback.finish(ActivityExitHelper.INSTANCE.getSilentExitType(i), i);
                }
            }
        });
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tt.miniapp.view.MiniAppContainerView.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                layoutParams.height = (int) (MiniAppContainerView.this.mContainerHeight - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(MiniAppContainerView.this, layoutParams);
                MiniAppContainerView miniAppContainerView = MiniAppContainerView.this;
                miniAppContainerView.adaptOutsideColorAlpha(miniAppContainerView.isContainerViewMaxHeight());
            }
        });
        duration.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void onViewStateChange(boolean r10, boolean r11) {
        /*
            r9 = this;
            r8 = 1
            r2 = 0
            r7 = r10
            if (r7 == 0) goto L3b
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r9.mMiniAppLaunchConfig
            boolean r0 = r0.getCloseOnTouchOutside()
            r9.updateCloseWhenClickOutside(r0)
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r9.mMiniAppLaunchConfig
            int r0 = r0.getOutsideColorInitAlpha()
            if (r0 == 0) goto L55
        L16:
            r6 = 1
        L17:
            com.tt.miniapp.business.ui.BdpTitleBarService r1 = r9.bdpTitleBarService
            com.tt.miniapp.business.ui.BdpTitleBarState r3 = new com.tt.miniapp.business.ui.BdpTitleBarState
            if (r7 == 0) goto L39
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r9.mMiniAppLaunchConfig
            boolean r0 = r0.getHideStatusBarWhenFloat()
            if (r0 == 0) goto L39
            r4 = 0
        L26:
            r5 = r7 ^ 1
            r3.<init>(r4, r5, r6, r7, r8)
            r1.setState(r3)
            if (r11 == 0) goto L38
            r9.mDragOffset = r2
            r9.mBlockTouchEvent = r2
            r9.mInterceptTouchHandle = r2
            r9.mIsTouchDownOnTitleBar = r2
        L38:
            return
        L39:
            r4 = 1
            goto L26
        L3b:
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r9.mMiniAppLaunchConfig
            boolean r0 = r0.isContainerViewEnableFullScreen()
            if (r0 == 0) goto L46
            r9.updateCloseWhenClickOutside(r2)
        L46:
            int r1 = r9.mMaxHeight
            int r0 = r9.mContainerHeight
            if (r1 == r0) goto L55
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r9.mMiniAppLaunchConfig
            int r0 = r0.getOutsideColorInitAlpha()
            if (r0 == 0) goto L55
            goto L16
        L55:
            r6 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.MiniAppContainerView.onViewStateChange(boolean, boolean):void");
    }

    @Override // com.tt.miniapp.view.IMiniAppContainerView
    public void configStyle(BdpAppContext bdpAppContext, MiniAppLaunchConfig miniAppLaunchConfig) {
        this.mAppContext = bdpAppContext;
        this.bdpTitleBarService = (BdpTitleBarService) bdpAppContext.getService(BdpTitleBarService.class);
        MiniAppLaunchConfig miniAppLaunchConfig2 = this.mMiniAppLaunchConfig;
        this.mMiniAppLaunchConfig = miniAppLaunchConfig;
        ContainerSizeListener containerSizeListener = this.mContainerSizeListener;
        if (containerSizeListener != null) {
            containerSizeListener.stopListenContainerChange();
            this.mContainerSizeListener = null;
        }
        if (!miniAppLaunchConfig.isLaunchWithFloatStyle()) {
            int i = this.mContainerHeight;
            this.mInitHeight = i;
            this.mMaxHeight = i;
            this.mEnableScrollInContainer = false;
            if (miniAppLaunchConfig2 != null && miniAppLaunchConfig2.isLaunchWithFloatStyle()) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
                setY(0.0f);
                onViewStateChange(false, true);
                return;
            }
            return;
        }
        this.mEnableScrollInContainer = miniAppLaunchConfig.getEnableContainerViewScrollInContainer();
        int outsideColor = miniAppLaunchConfig.getOutsideColor();
        this.mOutsideColorRed = Color.red(outsideColor);
        this.mOutsideColorGreen = Color.green(outsideColor);
        this.mOutsideColorBlue = Color.blue(outsideColor);
        if (this.mContainerSizeListener == null) {
            ContainerSizeListener containerSizeListener2 = new ContainerSizeListener((ViewGroup) getParent(), miniAppLaunchConfig.getContainerViewInitHeightRate(), miniAppLaunchConfig.getContainerViewMaxHeightRate());
            this.mContainerSizeListener = containerSizeListener2;
            containerSizeListener2.startListenContainerChange();
        }
        changeToInitFloatState(true);
    }

    public MiniAppContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mFirstSizeChanged = true;
        this.mCurrentState = 3;
        this.mIsContainerViewMaxHeight = true;
        init();
    }

    public MiniAppContainerView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mFirstSizeChanged = true;
        this.mCurrentState = 3;
        this.mIsContainerViewMaxHeight = true;
        init();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.mMiniAppLaunchConfig.isLaunchWithFloatStyle() && this.mMaxHeight != 0 && this.mFirstSizeChanged) {
            this.mFirstSizeChanged = false;
            BdpLogger.i("MiniAppContainerView", "onSizeChanged mContainerHeight:", Integer.valueOf(this.mContainerHeight), "mInitHeight:", Integer.valueOf(this.mInitHeight), "mMaxHeight:", Integer.valueOf(this.mMaxHeight));
            Activity currentActivity = this.mAppContext.getCurrentActivity();
            if (currentActivity != null) {
                currentActivity.getWindow().setWindowAnimations(0);
            }
            showEnterAnimation();
        }
    }
}
