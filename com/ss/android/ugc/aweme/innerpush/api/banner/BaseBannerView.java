package com.ss.android.ugc.aweme.innerpush.api.banner;

import X.C0XNL;
import X.C1227850hwq;
import X.C1I11;
import X.InterfaceC1297170jke;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.util.Log;
import android.view.GestureDetector;
import android.view.InflateException;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushAnimDurationSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIssueFixSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushOptLeakFixExp;
import com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushServiceHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushDismissReason;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public abstract class BaseBannerView extends FrameLayout implements View.OnTouchListener {
    public static final Companion Companion = new Companion();
    public final long animDuration;
    public BaseNormativeBanner banner;
    public IBannerWindow bannerWindow;
    public BannerWindowConfig config;
    public float curTransX;
    public Observer<C1I11> foldStatusChangeObserver;
    public boolean hasMoved;
    public String innerPushRequestId;
    public boolean isEnableSwipeRemove;
    public float lastMoveVelocity;
    public long lastTime;
    public float lastTransX;
    public float lastTransY;
    public FrameLayout.LayoutParams layoutParams;
    public final GestureDetector mGestureDetector;
    public boolean mLastIsLandscape;
    public ViewGroup rootBannerView;
    public BaseBannerRootWrapper rootBannerViewWrapper;
    public final boolean shouldUpdateOnFoldChange;

    public static final class Companion {
    }

    private final int adaptLandScapeMargin(int i, boolean z) {
        if (z) {
            return 0;
        }
        return i;
    }

    public final boolean canExeAnim() {
        return true;
    }

    public int getBannerViewStyleLayoutRes() {
        return -1;
    }

    public boolean isUsingDuxPush() {
        return false;
    }

    public void onSlidePullDown() {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public abstract void onWindowDismiss(boolean z);

    public void onWindowDismissNoConsume() {
    }

    public void onWindowDismissWithReason(InnerPushDismissReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    public abstract void onWindowShow();

    public abstract void setActionListener(Function1<? super Integer, Unit> function1);

    public abstract void showBannerContent(BannerInfo bannerInfo);

    public final BaseNormativeBanner getBanner() {
        return this.banner;
    }

    public final FrameLayout.LayoutParams getBannerLayoutParams() {
        return this.layoutParams;
    }

    @Deprecated(message = "该方法不再维护,如需新增样式,见replaceWith", replaceWith = @ReplaceWith(expression = "getBannerViewStyleLayoutRes", imports = {}))
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.NONE;
    }

    public final BannerWindowConfig getConfig() {
        return this.config;
    }

    public final String getInnerPushRequestId() {
        return this.innerPushRequestId;
    }

    public final ViewGroup getRootBannerView() {
        return this.rootBannerView;
    }

    public final BaseBannerRootWrapper getRootBannerViewWrapper() {
        return this.rootBannerViewWrapper;
    }

    public final void cancelWindowTimer() {
        IBannerWindow iBannerWindow = this.bannerWindow;
        if (iBannerWindow != null) {
            iBannerWindow.cancelTimer();
        }
    }

    public final ViewGroup getRealRootView() {
        BaseBannerRootWrapper baseBannerRootWrapper = this.rootBannerViewWrapper;
        if (baseBannerRootWrapper == null) {
            return this.rootBannerView;
        }
        return baseBannerRootWrapper;
    }

    public final void onBannerClick() {
        InnerPushServiceHandler.INSTANCE.reportBannerClickedToCenter(this.innerPushRequestId);
    }

    public final void resetWindowTimer() {
        IBannerWindow iBannerWindow = this.bannerWindow;
        if (iBannerWindow != null) {
            iBannerWindow.restartTimer();
        }
    }

    public final long getLeftShowTime() {
        IBannerWindow iBannerWindow = this.bannerWindow;
        if (iBannerWindow != null) {
            return iBannerWindow.getLeftShowTime();
        }
        return 0L;
    }

    public final boolean isShowing() {
        IBannerWindow iBannerWindow = this.bannerWindow;
        if (iBannerWindow == null || !iBannerWindow.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.shouldUpdateOnFoldChange) {
            CrashlyticsWrapper.log(6, "InnerPush BannerView", "fold status observer");
            C1227850hwq c1227850hwq = new C1227850hwq((View) null);
            c1227850hwq.LIZIZ = 3;
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView.onAttachedToWindow.1
                @Override // X.InterfaceC1297170jke
                public void onChange(C1I11 windowSizeUpdate) {
                    FrameLayout.LayoutParams layoutParams;
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    CrashlyticsWrapper.log(6, "InnerPush BannerView", "fold OnWindowSizeChangeListener");
                    try {
                        ViewGroup realRootView = BaseBannerView.this.getRealRootView();
                        ViewGroup.LayoutParams layoutParams2 = null;
                        if (realRootView != null) {
                            layoutParams2 = realRootView.getLayoutParams();
                        }
                        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                            layoutParams.width = BaseBannerView.this.adaptWidth(-1);
                            BaseBannerView baseBannerView = BaseBannerView.this;
                            layoutParams.topMargin = baseBannerView.adaptTopMargin(UIUtils.getStatusBarHeight(baseBannerView.getContext()));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.api.ban.BaseBannerView$onAttachedToWindow$1", "ocha", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log(6, "InnerPush BannerView", Log.getStackTraceString(e));
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            this.foldStatusChangeObserver = DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke);
        }
    }

    public BaseBannerView() {
        super(AppContextManager.INSTANCE.getApplicationContext());
        this.animDuration = InnerPushAnimDurationSettings.INSTANCE.getDuration();
        this.innerPushRequestId = "";
        this.shouldUpdateOnFoldChange = true;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(adaptWidth(-1), -2);
        layoutParams.gravity = 49;
        layoutParams.topMargin = adaptTopMargin(UIUtils.getStatusBarHeight(getContext()));
        this.layoutParams = layoutParams;
        this.mGestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView$mGestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                BannerWindowConfig config;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null || ((config = this.this$0.getConfig()) != null && !config.getCanSlideUp())) {
                    return super.onFling(motionEvent, e2, f, f2);
                }
                float x = motionEvent.getX() - e2.getX();
                if (motionEvent.getY() > e2.getY()) {
                    float y = motionEvent.getY() - e2.getY();
                    if (x == 0.0f) {
                        x = 1.0f;
                    }
                    if (y / Math.abs(x) > 0.65f) {
                        BaseBannerView.dismiss$default(this.this$0, true, false, AFLambdaS344S0000000_46.get$arr$(359), 2, null);
                        return true;
                    }
                }
                return super.onFling(motionEvent, e2, f, f2);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        boolean z;
        super.onDetachedFromWindow();
        if (this.shouldUpdateOnFoldChange) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fold status remove observer: ");
            if (this.foldStatusChangeObserver == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            CrashlyticsWrapper.log(6, "InnerPush BannerView", StringBuilderCache.release(sb));
            Observer<C1I11> observer = this.foldStatusChangeObserver;
            if (observer != null) {
                DuxWindowAdaptManager.INSTANCE.getClass();
                DuxWindowAdaptManager.LJIJJ(observer);
            }
        }
        if (InnerPushOptLeakFixExp.INSTANCE.isEnable()) {
            this.foldStatusChangeObserver = null;
            BaseNormativeBanner baseNormativeBanner = this.banner;
            if (baseNormativeBanner != null) {
                baseNormativeBanner.onDestroy();
            }
        }
    }

    public final void refreshLayout() {
        Activity currentActivity;
        FrameLayout.LayoutParams layoutParams;
        if (this.mLastIsLandscape && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null && currentActivity.getResources().getConfiguration().orientation == 1) {
            this.mLastIsLandscape = false;
            ViewGroup realRootView = getRealRootView();
            ViewGroup.LayoutParams layoutParams2 = null;
            if (realRootView != null) {
                layoutParams2 = realRootView.getLayoutParams();
            }
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.width = adaptWidth(-1);
                layoutParams.topMargin = adaptTopMargin(UIUtils.getStatusBarHeight(getContext()));
            }
        }
    }

    public final void setEnableSwipeRemove(boolean z) {
        this.isEnableSwipeRemove = z;
    }

    public final void injectBannerWindow(IBannerWindow bannerWindow) {
        Intrinsics.checkNotNullParameter(bannerWindow, "bannerWindow");
        this.bannerWindow = bannerWindow;
    }

    public final void injectConfig(BannerWindowConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    public void setBannerLayoutParams(FrameLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        this.layoutParams = layoutParams;
    }

    public final void setInnerPushRequestId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.innerPushRequestId = id;
    }

    public final void setRootBannerView(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.rootBannerView = view;
    }

    public final BaseBannerRootWrapper setRootBannerViewWrapper(BaseBannerRootWrapper wrapper) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        this.rootBannerViewWrapper = wrapper;
        return wrapper;
    }

    public final void setBanner(BaseNormativeBanner baseNormativeBanner) {
        if (InnerPushOptLeakFixExp.INSTANCE.isEnable()) {
            this.banner = baseNormativeBanner;
        }
    }

    private final boolean savePosition(MotionEvent motionEvent) {
        float rawX;
        this.hasMoved = false;
        float rawY = 0.0f;
        if (motionEvent != null) {
            rawX = motionEvent.getRawX();
        } else {
            rawX = 0.0f;
        }
        this.lastTransX = rawX;
        if (motionEvent != null) {
            rawY = motionEvent.getRawY();
        }
        this.lastTransY = rawY;
        return false;
    }

    public final int adaptTopMargin(int i) {
        boolean z;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            if (currentActivity.getResources().getConfiguration().orientation == 2) {
                z = true;
            } else {
                z = false;
            }
            return adaptLandScapeMargin(i, z);
        }
        return i;
    }

    public boolean com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.mGestureDetector;
        Intrinsics.checkNotNull(motionEvent);
        if (gestureDetector.onTouchEvent(motionEvent) && this.isEnableSwipeRemove) {
            return true;
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    public final void inflateRootView(int i) {
        try {
            View viewInflate = View.inflate(getContext(), i, null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            this.rootBannerView = (ViewGroup) viewInflate;
        } catch (InflateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.api.ban.bas65", "infroov", "android/view/InflateException", ProfileManager.VERSION);
        }
    }

    private final boolean moveBannerView(MotionEvent motionEvent) {
        float rawX;
        float rawX2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        float rawX3 = 0.0f;
        if (motionEvent != null) {
            rawX = motionEvent.getRawX();
        } else {
            rawX = 0.0f;
        }
        this.lastMoveVelocity = (rawX - this.curTransX) / (jCurrentTimeMillis - this.lastTime);
        if (motionEvent != null) {
            rawX2 = motionEvent.getRawX();
        } else {
            rawX2 = 0.0f;
        }
        this.curTransX = rawX2;
        this.lastTime = jCurrentTimeMillis;
        if (motionEvent != null) {
            rawX3 = motionEvent.getRawX();
        }
        if (Math.abs(rawX3 - this.lastTransX) > 50.0f) {
            this.hasMoved = true;
            return false;
        }
        return false;
    }

    public final int adaptWidth(int i) {
        boolean z;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            if (currentActivity.getResources().getConfiguration().orientation == 2) {
                z = true;
            } else {
                z = false;
            }
            this.mLastIsLandscape = z;
            i = adaptLandScapeWidth(i, z);
        }
        return PadCustomViewServiceImpl.LIZIZ().LJIIIZ(i, isUsingDuxPush());
    }

    private final boolean resetOrHide(MotionEvent motionEvent) {
        float rawX;
        float rawY = 0.0f;
        if (motionEvent != null) {
            rawX = motionEvent.getRawX();
        } else {
            rawX = 0.0f;
        }
        float f = rawX - this.lastTransX;
        if (motionEvent != null) {
            rawY = motionEvent.getRawY();
        }
        if (Math.abs(rawY - this.lastTransY) >= getHeight() * 0.5d) {
            dismiss$default(this, true, false, null, 6, null);
            return true;
        }
        if (Math.abs(f) > 500.0f || Math.abs(this.lastMoveVelocity) > 2.0f) {
            return true;
        }
        return this.hasMoved;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onConfigurationChanged(android.content.res.Configuration r7) {
        /*
            r6 = this;
            java.lang.String r0 = "onConfigurationChanged"
            r4 = 3
            java.lang.String r5 = "InnerPush BannerView"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r5, r0)
            super.onConfigurationChanged(r7)     // Catch: java.lang.Exception -> L6c
            boolean r0 = r6.shouldUpdateOnFoldChange     // Catch: java.lang.Exception -> L6c
            if (r0 == 0) goto L10
            return
        L10:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE     // Catch: java.lang.Exception -> L6c
            android.app.Activity r0 = r0.getCurrentActivity()     // Catch: java.lang.Exception -> L6c
            r3 = 0
            if (r0 == 0) goto L69
            android.view.WindowManager r0 = r0.getWindowManager()     // Catch: java.lang.Exception -> L6c
            if (r0 == 0) goto L69
            android.view.Display r0 = r0.getDefaultDisplay()     // Catch: java.lang.Exception -> L6c
            if (r0 == 0) goto L69
            int r0 = r0.getRotation()     // Catch: java.lang.Exception -> L6c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L6c
            r1 = 1
            if (r2 == 0) goto L69
            int r0 = r2.intValue()     // Catch: java.lang.Exception -> L6c
            if (r0 == r1) goto L3c
            int r0 = r2.intValue()     // Catch: java.lang.Exception -> L6c
            if (r0 != r4) goto L69
        L3c:
            boolean r0 = r6.mLastIsLandscape     // Catch: java.lang.Exception -> L6c
            if (r1 == r0) goto L80
            android.view.ViewGroup r0 = r6.getRealRootView()     // Catch: java.lang.Exception -> L6c
            if (r0 == 0) goto L4a
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()     // Catch: java.lang.Exception -> L6c
        L4a:
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)     // Catch: java.lang.Exception -> L6c
            android.widget.FrameLayout$LayoutParams r3 = (android.widget.FrameLayout.LayoutParams) r3     // Catch: java.lang.Exception -> L6c
            r0 = -1
            int r0 = r6.adaptLandScapeWidth(r0, r1)     // Catch: java.lang.Exception -> L6c
            r3.width = r0     // Catch: java.lang.Exception -> L6c
            android.content.Context r0 = r6.getContext()     // Catch: java.lang.Exception -> L6c
            int r0 = com.bytedance.common.utility.UIUtils.getStatusBarHeight(r0)     // Catch: java.lang.Exception -> L6c
            int r0 = r6.adaptLandScapeMargin(r0, r1)     // Catch: java.lang.Exception -> L6c
            r3.topMargin = r0     // Catch: java.lang.Exception -> L6c
            r6.mLastIsLandscape = r1     // Catch: java.lang.Exception -> L6c
            goto L6b
        L69:
            r1 = 0
            goto L3c
        L6b:
            return
        L6c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.inn.api.ban.bas65"
            java.lang.String r0 = "ocon22cha1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r1 = 6
            java.lang.String r0 = android.util.Log.getStackTraceString(r4)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r5, r0)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView.onConfigurationChanged(android.content.res.Configuration):void");
    }

    private final int adaptLandScapeWidth(int i, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adapt isLandscape: ");
        sb.append(z);
        CrashlyticsWrapper.log(3, "InnerPush BannerView", StringBuilderCache.release(sb));
        if (z) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            int iDip2Px = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 556.0f);
            if (InnerPushIssueFixSettings.pushWidthFix()) {
                return RangesKt___RangesKt.coerceAtMost(iDip2Px, UIUtils.getScreenWidth(appContextManager.getApplicationContext()));
            }
            return iDip2Px;
        }
        return i;
    }

    public static boolean com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BaseBannerView baseBannerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(baseBannerView.com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, baseBannerView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.api.ban.bas65", "com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (this.isEnableSwipeRemove && motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                return savePosition(motionEvent);
            }
            if (numValueOf.intValue() == 2) {
                return moveBannerView(motionEvent);
            }
            if (numValueOf.intValue() == 1) {
                return resetOrHide(motionEvent);
            }
        }
        return false;
    }

    public void hideAnimation(boolean z, final Function0<Unit> function0) {
        if (canExeAnim() && z) {
            final float statusBarHeight = (-getMeasuredHeight()) - UIUtils.getStatusBarHeight(getContext());
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getRealRootView(), "translationY", 0.0f, statusBarHeight);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(this.animDuration);
            objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView.hideAnimation.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Function0<Unit> function02;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    if (((Float) animatedValue).floatValue() == statusBarHeight && (function02 = function0) != null) {
                        function02.invoke();
                    }
                }
            });
            objectAnimatorOfFloat.start();
            return;
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    public void showAnimation(final Function0<Unit> function0, final Function0<Unit> function02) {
        if (canExeAnim()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getRealRootView(), "translationY", (-UIUtils.dip2Px(getContext(), 80.0f)) - UIUtils.getStatusBarHeight(getContext()), 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(this.animDuration);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView.showAnimation.1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function03 = function02;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }
            });
            objectAnimatorOfFloat.start();
        }
    }

    public final void dismiss(boolean z, boolean z2, Function0<Unit> function0) {
        InnerPushDismissReason innerPushDismissReason;
        IBannerWindow iBannerWindow = this.bannerWindow;
        if (iBannerWindow != null) {
            if (z) {
                innerPushDismissReason = InnerPushDismissReason.USER_DISMISS;
            } else {
                innerPushDismissReason = InnerPushDismissReason.CONSUMED;
            }
            iBannerWindow.dismiss(innerPushDismissReason, z2, function0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void hideAnimation$default(BaseBannerView baseBannerView, boolean z, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = true;
            }
            if ((i & 2) != 0) {
                function0 = null;
            }
            baseBannerView.hideAnimation(z, function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideAnimation");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showAnimation$default(BaseBannerView baseBannerView, Function0 function0, Function0 function02, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                function0 = null;
            }
            if ((i & 2) != 0) {
                function02 = null;
            }
            baseBannerView.showAnimation(function0, function02);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showAnimation");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void dismiss$default(BaseBannerView baseBannerView, boolean z, boolean z2, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            if ((i & 4) != 0) {
                function0 = null;
            }
            baseBannerView.dismiss(z, z2, function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismiss");
    }
}
