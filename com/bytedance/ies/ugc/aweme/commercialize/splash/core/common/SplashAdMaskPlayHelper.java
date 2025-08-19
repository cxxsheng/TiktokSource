package com.bytedance.ies.ugc.aweme.commercialize.splash.core.common;

import X.C18NE;
import X.C18UY;
import X.C18VJ;
import X.C19893412ll;
import X.C19ED;
import X.C21382018fH;
import X.C997103oM;
import X.RunnableC21382218fJ;
import Y.AConsumerS131S0100000_44;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableAddLoadMaskOnResumeOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableSplashMaskHideOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdBlockMaskDurationExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdPlayInterceptController;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.SplashBgInflate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class SplashAdMaskPlayHelper implements C18VJ {
    public Disposable LIZ;
    public C21382018fH LIZIZ;
    public SplashAdPlayInterceptController LIZJ;
    public WeakReference<Activity> LIZLLL;
    public final RunnableC21382218fJ LJ = new Runnable() { // from class: X.18fJ
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            EnsureManager.ensureNotReachHere("splash_apm_no_remove_load_mask");
            SplashAdLogger.COMMON.i("SplashAdMaskPlayHelper", "兜底逻辑，移除黑色抖音logo并恢复播放");
            this.a.LIZLLL();
            this.a.resumePlay();
        }
    };

    @Override // X.C18VJ
    public final boolean LIZJ() {
        LJFF();
        LIZLLL();
        resumePlay();
        return true;
    }

    @Override // X.C18VJ
    public final void LIZLLL() {
        LJFF();
        C21382018fH c21382018fH = this.LIZIZ;
        if (c21382018fH != null) {
            c21382018fH.LIZ();
        }
        this.LIZIZ = null;
    }

    public final void LJFF() {
        Disposable disposable = this.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        ThreadUtils.LIZ(this.LJ);
    }

    @Override // X.C18VJ
    public final void resumePlay() {
        LJFF();
        SplashAdPlayInterceptController splashAdPlayInterceptController = this.LIZJ;
        if (splashAdPlayInterceptController != null) {
            splashAdPlayInterceptController.LIZIZ(false);
        }
        this.LIZJ = null;
    }

    @Override // X.C18VJ
    public final boolean LIZ() {
        if (((Boolean) EnableAddLoadMaskOnResumeOpt.LIZIZ.getValue()).booleanValue()) {
            SplashAdLogger.COMMON.i("SplashAdMaskPlayHelper", "addLoadMaskAndInterceptPlay: 开启了在resume时添加load mask");
            Disposable disposable = this.LIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LIZ = AppMonitor.INSTANCE.getActivityResumedOb().subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 3), 7));
            return true;
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Activity currentActivity = appMonitor.getCurrentActivity();
        if (currentActivity == null) {
            Disposable disposable2 = this.LIZ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.LIZ = appMonitor.getActivityResumedOb().subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 4), 7));
            return false;
        }
        LJ(currentActivity);
        return true;
    }

    @Override // X.C18VJ
    public final void LIZIZ() {
        C21382018fH c21382018fH = this.LIZIZ;
        if (c21382018fH != null) {
            SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
            splashAdLogger.i("SplashAdLogoMaskController", "hide splash load mask");
            if (!c21382018fH.LIZJ) {
                splashAdLogger.i("SplashAdLogoMaskController", "mask already removed");
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c21382018fH.LIZ.getWindow());
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.ys7);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                if (!EnableSplashMaskHideOpt.LIZ()) {
                    return;
                }
                C997103oM.LIZ.LJI("cold_boot_splash_mask_duration", false);
                C18NE.LIZ(new C19893412ll("mask_cost"));
                C18UY.LJIIIIZZ(System.currentTimeMillis() - c21382018fH.LIZLLL);
                c21382018fH.LIZIZ = -1L;
                return;
            }
            splashAdLogger.i("SplashAdLogoMaskController", "decorView is null");
        }
    }

    public final void LJ(Activity activity) {
        Activity activity2;
        Activity activity3;
        final ViewGroup viewGroup;
        ViewTreeObserver viewTreeObserver;
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addLoadMaskAndInterceptPlay: ");
        WeakReference<Activity> weakReference = this.LIZLLL;
        Drawable drawableLIZ = null;
        if (weakReference != null) {
            activity2 = weakReference.get();
        } else {
            activity2 = null;
        }
        sb.append(activity2);
        sb.append(' ');
        sb.append(activity);
        splashAdLogger.i("SplashAdMaskPlayHelper", StringBuilderCache.release(sb));
        LJFF();
        WeakReference<Activity> weakReference2 = this.LIZLLL;
        if (weakReference2 != null) {
            activity3 = weakReference2.get();
        } else {
            activity3 = null;
        }
        if (!Intrinsics.areEqual(activity, activity3)) {
            this.LIZLLL = new WeakReference<>(activity);
            final C21382018fH c21382018fH = this.LIZIZ;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.18fK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C21382018fH c21382018fH2 = c21382018fH;
                    if (c21382018fH2 != null) {
                        c21382018fH2.LIZ();
                    }
                }
            });
            SplashAdPlayInterceptController splashAdPlayInterceptController = this.LIZJ;
            if (splashAdPlayInterceptController != null) {
                splashAdPlayInterceptController.LIZIZ(false);
            }
            this.LIZIZ = new C21382018fH(activity);
            this.LIZJ = new SplashAdPlayInterceptController(activity);
        }
        final C21382018fH c21382018fH2 = this.LIZIZ;
        if (c21382018fH2 != null) {
            splashAdLogger.i("SplashAdLogoMaskController", "add splash load mask");
            if (c21382018fH2.LIZJ) {
                splashAdLogger.i("SplashAdLogoMaskController", "mask already added");
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c21382018fH2.LIZ.getWindow());
                if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                    c21382018fH2.LIZLLL = System.currentTimeMillis();
                    final View view = new View(c21382018fH2.LIZ);
                    view.setId(R.id.ys7);
                    SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogoMaskController.addSplashLoadMask()");
                    SplashBgInflate splashBgInflate = (SplashBgInflate) Lego.INSTANCE.getInflate(SplashBgInflate.class);
                    if (splashBgInflate != null) {
                        Activity activity4 = c21382018fH2.LIZ;
                        Drawable drawable = splashBgInflate.a;
                        if (drawable != null) {
                            splashBgInflate.a = null;
                            drawableLIZ = drawable;
                        } else {
                            try {
                                drawableLIZ = C19ED.LIZ(activity4);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.inf4.spl34", "gspbgdra1", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    } else {
                        drawableLIZ = C19ED.LIZ(c21382018fH2.LIZ);
                    }
                    view.setBackground(drawableLIZ);
                    if (viewGroup instanceof FrameLayout) {
                        splashAdLogger.i("SplashAdLogoMaskController", "addSplashLoadMask logo，real exe add douyin logo ");
                        viewGroup.addView(view);
                        if (!SplashAdBlockMaskDurationExperiment.LIZ() && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, new ViewTreeObserver.OnDrawListener() { // from class: X.0lAr
                                @Override // android.view.ViewTreeObserver.OnDrawListener
                                public final void onDraw() {
                                    c21382018fH2.LIZIZ = System.currentTimeMillis();
                                    final View view2 = view;
                                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0lAq
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(view2.getViewTreeObserver(), this);
                                        }
                                    });
                                }
                            });
                        }
                        viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.18fN
                            @Override // android.view.View.OnAttachStateChangeListener
                            public final void onViewDetachedFromWindow(View v) {
                                Intrinsics.checkNotNullParameter(v, "v");
                            }

                            @Override // android.view.View.OnAttachStateChangeListener
                            public final void onViewAttachedToWindow(View v) {
                                int iLJIILIIL;
                                WindowInsets rootWindowInsets;
                                DisplayCutout displayCutout;
                                Intrinsics.checkNotNullParameter(v, "v");
                                final ViewGroup viewGroup2 = viewGroup;
                                TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.18fO
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        viewGroup2.removeOnAttachStateChangeListener(this);
                                    }
                                });
                                C21382018fH c21382018fH3 = c21382018fH2;
                                Activity activity5 = c21382018fH3.LIZ;
                                View view2 = view;
                                c21382018fH3.getClass();
                                SplashAdLogger splashAdLogger2 = SplashAdLogger.COMMON;
                                splashAdLogger2.d("SplashAdLogoMaskController", "splash load mask helper real add black bg");
                                if (C1546660qF3.LIZJ(activity5) && !C215288197b.LIZIZ.LIZIZ(activity5)) {
                                    if (C1546660qF3.LIZIZ(activity5) && Build.VERSION.SDK_INT >= 28) {
                                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity5.getWindow());
                                        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 instanceof ViewGroup) && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 != null && (rootWindowInsets = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.getRootWindowInsets()) != null && (displayCutout = rootWindowInsets.getDisplayCutout()) != null) {
                                            iLJIILIIL = displayCutout.getSafeInsetTop();
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("getNotchHeightForAndroidP notch height = ");
                                            sb2.append(iLJIILIIL);
                                            splashAdLogger2.d("SplashAdLogoMaskController", StringBuilderCache.release(sb2));
                                        } else {
                                            iLJIILIIL = 0;
                                        }
                                    } else {
                                        iLJIILIIL = C14HE.LJIILIIL(activity5);
                                    }
                                    view2.setPadding(0, iLJIILIIL, 0, 0);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("topMargin = ");
                                    sb3.append(iLJIILIIL);
                                    splashAdLogger2.d("SplashAdLogoMaskController", StringBuilderCache.release(sb3));
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new FrameLayout.LayoutParams(-1, -1));
                            }
                        });
                    } else {
                        viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.08MN
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, C08MN.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(C08MN c08mn, View view2) {
                            String simpleName;
                            c08mn.getClass();
                            SplashAdLogger.COMMON.d("SplashAdLogoMaskController", "on fake splash clicked");
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",2,");
                                    sb2.append(c08mn.toString());
                                    sb2.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb2.append(simpleName);
                                    sb2.append(',');
                                    sb2.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.com1.spl.uti.SplashAdLogoMaskController$interceptTouchEvent$1", "com_bytedance_ies_ugc_aweme_commercialize_splash_util_SplashAdLogoMaskController$interceptTouchEvent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    c21382018fH2.LIZJ = true;
                    C997103oM.LIZ.LIZLLL("cold_boot_splash_mask_duration", false);
                    C18NE.LIZ(new C19893412ll("pick_to_mask"));
                    C18NE.LIZ(new C19893412ll("mask_cost"));
                } else {
                    splashAdLogger.i("SplashAdLogoMaskController", "decorView is null");
                }
            }
        }
        SplashAdPlayInterceptController splashAdPlayInterceptController2 = this.LIZJ;
        if (splashAdPlayInterceptController2 != null) {
            splashAdPlayInterceptController2.LIZIZ(true);
        }
        ThreadUtils.LIZJ(9000, this.LJ);
    }
}
