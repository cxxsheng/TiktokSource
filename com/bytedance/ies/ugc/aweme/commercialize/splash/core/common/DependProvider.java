package com.bytedance.ies.ugc.aweme.commercialize.splash.core.common;

import X.C18VJ;
import X.C21381718fE;
import Y.ACListenerS260S0000000_4;
import Y.AObjectS333S0100000_44;
import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableSplashMaskHideOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdPlayInterceptController;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdRealtimeHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.SplashBgInflate;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DependProvider {
    public C21381718fE LIZ;
    public SplashAdMaskPlayHelper LIZIZ;
    public FragmentActivity LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(52));

    /* JADX WARN: Type inference failed for: r1v0, types: [X.18fE] */
    public final C18VJ LIZ() {
        final FragmentActivity fragmentActivity;
        if (SplashAdRealtimeHelper.LIZJ()) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new SplashAdMaskPlayHelper();
            }
            return this.LIZIZ;
        }
        if (this.LIZ == null && (fragmentActivity = this.LIZJ) != null) {
            final SplashAdPlayInterceptController splashAdPlayInterceptController = new SplashAdPlayInterceptController(fragmentActivity);
            this.LIZ = new C18VJ(fragmentActivity, splashAdPlayInterceptController) { // from class: X.18fE
                public final SplashAdPlayInterceptController LIZ;
                public boolean LIZIZ;
                public final C21381818fF LIZJ;

                @Override // X.C18VJ
                public final void resumePlay() {
                    this.LIZ.LIZIZ(false);
                }

                @Override // X.C18VJ
                public final boolean LIZJ() {
                    SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                    splashAdLogger.i("LogoLoadMaskController", "removeSplashLoadMask");
                    if (!this.LIZIZ) {
                        splashAdLogger.i("LogoLoadMaskController", "not added");
                        return false;
                    }
                    LIZLLL();
                    resumePlay();
                    return true;
                }

                @Override // X.C18VJ
                public final void LIZLLL() {
                    if (!this.LIZIZ) {
                        SplashAdLogger.COMMON.i("LogoLoadMaskController", "added");
                        return;
                    }
                    this.LIZIZ = false;
                    SplashAdLogger.COMMON.i("LogoLoadMaskController", "removeLoadMaskAndResetWindow and resume player");
                    this.LIZJ.LIZ();
                }

                @Override // X.C18VJ
                public final void LIZIZ() {
                    View view;
                    if (!this.LIZIZ) {
                        SplashAdLogger.COMMON.i("LogoLoadMaskController", "removed");
                        return;
                    }
                    C21381818fF c21381818fF = this.LIZJ;
                    if (c21381818fF != null && (view = c21381818fF.LIZIZ) != null && view.getVisibility() != 8) {
                        SplashAdLogger.COMMON.i("SplashLoadMaskHelper", "hide splash load mask");
                        c21381818fF.LIZIZ.setVisibility(8);
                        if (EnableSplashMaskHideOpt.LIZ()) {
                            C997103oM.LIZ.LJI("cold_boot_splash_mask_duration", false);
                            C18NE.LIZ(new C19893412ll("mask_cost"));
                            C18UY.LJIIIIZZ(System.currentTimeMillis() - c21381818fF.LIZLLL);
                            c21381818fF.LIZLLL = -1L;
                        }
                    }
                }

                @Override // X.C18VJ
                public final boolean LIZ() {
                    Drawable drawableLIZ;
                    SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                    splashAdLogger.i("LogoLoadMaskController", "addSplashLoadMask");
                    if (!this.LIZIZ) {
                        System.currentTimeMillis();
                        C18UY.LIZ = System.currentTimeMillis();
                        C21381818fF c21381818fF = this.LIZJ;
                        Intent intent = c21381818fF.LIZJ.getIntent();
                        if (intent != null && TextUtils.equals(intent.getAction(), "android.intent.action.MAIN") && intent.hasCategory("android.intent.category.LAUNCHER")) {
                            View view = c21381818fF.LIZIZ;
                            if (view == null || view.getParent() == null) {
                                c21381818fF.LIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c21381818fF.LIZJ.getWindow());
                                Boolean bool = (Boolean) AwemePaasTargetUtilsKt.call(new AObjectS333S0100000_44(c21381818fF, 0));
                                if (bool != null) {
                                    bool.booleanValue();
                                } else {
                                    SplashBgInflate splashBgInflate = (SplashBgInflate) Lego.INSTANCE.getInflate(SplashBgInflate.class);
                                    if (splashBgInflate != null) {
                                        Activity activity = c21381818fF.LIZJ;
                                        drawableLIZ = splashBgInflate.a;
                                        if (drawableLIZ != null) {
                                            splashBgInflate.a = null;
                                        } else {
                                            try {
                                                drawableLIZ = C19ED.LIZ(activity);
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.inf4.spl34", "gspbgdra1", "java/lang/Exception", ProfileManager.VERSION);
                                                drawableLIZ = null;
                                            }
                                        }
                                    } else {
                                        drawableLIZ = C19ED.LIZ(c21381818fF.LIZJ);
                                    }
                                    c21381818fF.LIZIZ.setBackground(drawableLIZ);
                                    if (c21381818fF.LIZ instanceof FrameLayout) {
                                        View view2 = c21381818fF.LIZIZ;
                                        view2.setId(R.id.ys7);
                                        SceneContextHookUtil.setViewInvokePoint(view2, "com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashLoadMaskHelper.addSplashLoadMask()");
                                        splashAdLogger.i("addSplashLoadMask", "开始添加抖音logo，real exe add douyin logo ");
                                        if (c21381818fF.LIZIZ.getParent() != null) {
                                            splashAdLogger.i("addSplashLoadMask", "有父view,先执行remove操作");
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) c21381818fF.LIZIZ.getParent(), c21381818fF.LIZIZ);
                                        }
                                        c21381818fF.LIZ.addView(c21381818fF.LIZIZ);
                                        AwemePaasTargetUtilsKt.call(new AObjectS333S0100000_44(c21381818fF, 1));
                                        ThreadUtils.LIZJ(9000, c21381818fF.LJFF);
                                        c21381818fF.LIZ.addOnAttachStateChangeListener(c21381818fF.LJI);
                                    } else {
                                        c21381818fF.LIZ.addView(c21381818fF.LIZIZ, new ViewGroup.LayoutParams(-1, -1));
                                    }
                                    View view3 = c21381818fF.LIZIZ;
                                    if (view3 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS260S0000000_4(0));
                                    }
                                    C997103oM.LIZ.LIZLLL("cold_boot_splash_mask_duration", false);
                                    C18NE.LIZ(new C19893412ll("mask_cost"));
                                }
                            }
                        } else {
                            splashAdLogger.i("addSplashLoadMask", "isFromLauncher = false return");
                        }
                        this.LIZ.LIZIZ(true);
                        this.LIZIZ = true;
                        return true;
                    }
                    splashAdLogger.i("LogoLoadMaskController", "added");
                    return false;
                }

                {
                    Intrinsics.checkNotNullParameter(fragmentActivity, "mainActivity");
                    Intrinsics.checkNotNullParameter(splashAdPlayInterceptController, "splashAdInterceptPlayController");
                    this.LIZ = splashAdPlayInterceptController;
                    this.LIZJ = new C21381818fF(fragmentActivity);
                }
            };
        }
        return this.LIZ;
    }
}
