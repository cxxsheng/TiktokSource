package com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl;

import X.C04CJ;
import X.C0XNL;
import X.C1084620eDp;
import X.C1104030ej8;
import X.C1108170epo;
import X.C1108180epp;
import X.C1130450fPk;
import X.C1139810feq;
import X.C14HE;
import X.C553640Lgl;
import X.C920003bv;
import X.InterfaceC1104120ejH;
import X.InterfaceC1104140ejJ;
import X.InterfaceC1104150ejK;
import X.InterfaceC1107760ep9;
import Y.ACListenerS62S0100000_25;
import Y.AObjectS163S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import defpackage.v2;
import java.util.Arrays;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes19.dex */
public final class CountDownTimerFloatView extends FloatViewLayout implements InterfaceC1104120ejH {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f12889J = 0;
    public int A;
    public boolean B;
    public InterfaceC1107760ep9 C;
    public boolean D;
    public boolean E;
    public InterfaceC1104150ejK F;
    public InterfaceC1104150ejK G;
    public InterfaceC1104140ejJ H;
    public Function1<? super String, Boolean> I;
    public C1104030ej8 q;
    public int r;
    public DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public LottieAnimationView f12890t;
    public RemoteImageView u;
    public RemoteImageView v;
    public ConstraintLayout w;
    public boolean x;
    public long y;
    public ScheduledFuture<?> z;

    static {
        new C04CJ();
    }

    @Override // X.InterfaceC1104120ejH
    public View getView() {
        return this;
    }

    public final void setActivityId(String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
    }

    public InterfaceC1104140ejJ getFoldListener() {
        return this.H;
    }

    public final Function1<String, Boolean> getMFinishClickCallback() {
        return this.I;
    }

    public InterfaceC1104150ejK getViewPullStateChangeListener() {
        return this.G;
    }

    public InterfaceC1104150ejK getViewStateChangeListener() {
        return this.F;
    }

    public final void LJJIIJZLJL() {
        setFoldListener(null);
        setViewStateChangeListener(null);
        setViewPullStateChangeListener(null);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0ept
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewParent parent = this.a.getParent();
                if (parent instanceof ViewGroup) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.a);
                }
            }
        });
    }

    public final void LJIJJ() {
        int iLIZLLL;
        C1108180epp c1108180eppLJFF;
        if (this.r != 1) {
            C1104030ej8 c1104030ej8 = this.q;
            if (c1104030ej8 != null && (c1108180eppLJFF = c1104030ej8.LJFF()) != null) {
                iLIZLLL = c1108180eppLJFF.LIZLLL();
                if (iLIZLLL <= 0) {
                    return;
                }
            } else {
                iLIZLLL = 10;
            }
            ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
            ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 333);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            threadPoolUtils.getClass();
            this.z = ThreadPoolUtils.LIZ(iLIZLLL * 1000, timeUnit, aLambdaS856S0100000_25);
        }
    }

    public final void LJIL() {
        C1108180epp c1108180eppLJFF;
        String strLJ;
        C1108180epp c1108180eppLJFF2;
        setMIsFold(false);
        LJIJJLI(LJJIJIIJI(77), LJJIJIIJI(60));
        LJJIIZ();
        if (this.r != 1) {
            C1104030ej8 c1104030ej8 = this.q;
            String strLJ2 = null;
            if (c1104030ej8 != null && (c1108180eppLJFF = c1104030ej8.LJFF()) != null && (strLJ = c1108180eppLJFF.LJ()) != null && strLJ.length() != 0) {
                RemoteImageView remoteImageView = this.v;
                C1104030ej8 c1104030ej82 = this.q;
                if (c1104030ej82 != null && (c1108180eppLJFF2 = c1104030ej82.LJFF()) != null) {
                    strLJ2 = c1108180eppLJFF2.LJ();
                }
                FrescoHelper.bindImage(remoteImageView, strLJ2);
            } else {
                RemoteImageView remoteImageView2 = this.v;
                if (remoteImageView2 != null) {
                    remoteImageView2.setImageResource(R.drawable.__res_0x7f0827c4);
                }
            }
        }
        LJJIJIIJIL();
        LJJIIJ();
        ScheduledFuture<?> scheduledFuture = this.z;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        LJIJJ();
    }

    public final void LJJ() {
        C1108180epp c1108180eppLJFF;
        String strLIZJ;
        C1108180epp c1108180eppLJFF2;
        setMIsFold(true);
        LJIJJLI(LJJIJIIJI(50), LJJIJIIJI(30));
        LJJIIZ();
        if (this.r != 1) {
            C1104030ej8 c1104030ej8 = this.q;
            String strLIZJ2 = null;
            if (c1104030ej8 != null && (c1108180eppLJFF = c1104030ej8.LJFF()) != null && (strLIZJ = c1108180eppLJFF.LIZJ()) != null && strLIZJ.length() != 0) {
                RemoteImageView remoteImageView = this.v;
                C1104030ej8 c1104030ej82 = this.q;
                if (c1104030ej82 != null && (c1108180eppLJFF2 = c1104030ej82.LJFF()) != null) {
                    strLIZJ2 = c1108180eppLJFF2.LIZJ();
                }
                FrescoHelper.bindImage(remoteImageView, strLIZJ2);
            } else {
                RemoteImageView remoteImageView2 = this.v;
                if (remoteImageView2 != null) {
                    remoteImageView2.setImageResource(R.drawable.__res_0x7f0827a7);
                }
            }
        }
        LJJIJIIJIL();
        LJJIIJ();
        ScheduledFuture<?> scheduledFuture = this.z;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    public final void LJJIFFI() {
        if (this.A != 0) {
            this.D = true;
            CampaignLogger.INSTANCE.d("CountDownTimerFloatView", "current is pulling, set need expand true, return");
        } else {
            AnimatorSet animatorSet = new AnimatorSet();
            float fLJJIJIIJI = LJJIJIIJI(77);
            animatorSet.playSequentially(C04CJ.LIZ(this, 0.0f, LJJIJIIJI(60), 300L, 0, new AnimatorListenerAdapter() { // from class: X.0epx
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.LJIL();
                }
            }, false), C04CJ.LIZ(this, -fLJJIJIIJI, fLJJIJIIJI, 300L, 1, new AnimatorListenerAdapter() { // from class: X.04XO
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                }
            }, false));
            animatorSet.start();
        }
    }

    public final void LJJII() {
        if (this.A != 0) {
            this.B = true;
            CampaignLogger.INSTANCE.d("CountDownTimerFloatView", "current is pulling, set need fold true, return");
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        float fLJJIJIIJI = LJJIJIIJI(77);
        float fLJJIJIIJI2 = LJJIJIIJI(60);
        animatorSet.playSequentially(C04CJ.LIZ(this, 0.0f, fLJJIJIIJI, 300L, 0, new AnimatorListenerAdapter() { // from class: X.0epw
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.LJJ();
            }
        }, false), C04CJ.LIZ(this, -fLJJIJIIJI2, fLJJIJIIJI2, 300L, 1, new AnimatorListenerAdapter() { // from class: X.04XN
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
            }
        }, false));
        setMIsFold(true);
        animatorSet.start();
    }

    public final void LJJIJIIJIL() {
        String string;
        C1108170epo c1108170epoLIZJ;
        C1108170epo c1108170epoLIZJ2;
        if (this.r == 1) {
            DmtTextView dmtTextView = this.s;
            if (dmtTextView != null) {
                if (this.x) {
                    C1104030ej8 c1104030ej8 = this.q;
                    if (c1104030ej8 == null || (c1108170epoLIZJ2 = c1104030ej8.LIZJ()) == null || (string = c1108170epoLIZJ2.LJI()) == null) {
                        string = getContext().getString(R.string.__res_0x7f1122f1);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                } else {
                    C1104030ej8 c1104030ej82 = this.q;
                    if (c1104030ej82 == null || (c1108170epoLIZJ = c1104030ej82.LIZJ()) == null || (string = c1108170epoLIZJ.LJ()) == null) {
                        string = getContext().getString(R.string.__res_0x7f1122f0);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                }
                dmtTextView.setText(string);
                return;
            }
            return;
        }
        long j = this.y;
        if (j == 0) {
            return;
        }
        LJIIIIZZ(j);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        boolean z;
        super.onFinishInflate();
        this.w = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        this.f12890t = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kkq);
        this.u = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kkd);
        this.s = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text);
        this.v = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cy4);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = LJJIJIIJI(77);
            layoutParams2.height = LJJIJIIJI(86);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        }
        RemoteImageView remoteImageView = this.v;
        if (remoteImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS62S0100000_25(this, 30));
        }
        int iLJJIJIIJI = LJJIJIIJI(471);
        Context context = getContext();
        if (context != null && (context instanceof Activity) && C1084620eDp.LIZ((Activity) context)) {
            z = false;
        } else {
            z = true;
        }
        int iLIZ = C553640Lgl.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        Context context2 = getContext();
        c14he.getClass();
        setFloatViewConfig(new C1130450fPk(iLIZ - iLJJIJIIJI, LJJIJIIJI(70) + C14HE.LJFF(context2), 0.0f, 0.0f, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0L, z, true, 0, -671088689));
    }

    public final void LJJIIJ() {
        C1108170epo c1108170epoLIZJ;
        C1108170epo c1108170epoLIZJ2;
        String strLJIIJJI;
        String strLJIIJ;
        String strLJIIIIZZ;
        C1108170epo c1108170epoLIZJ3;
        C1108170epo c1108170epoLIZJ4;
        C1108170epo c1108170epoLIZJ5;
        C1108180epp c1108180eppLJFF;
        C1108180epp c1108180eppLJFF2;
        String strLJIIIZ;
        String strLJIIIIZZ2;
        String strLJI;
        C1108180epp c1108180eppLJFF3;
        C1108180epp c1108180eppLJFF4;
        C1108180epp c1108180eppLJFF5;
        if (!this.x) {
            Integer numValueOf = null;
            if (this.r == 0) {
                C1104030ej8 c1104030ej8 = this.q;
                if (c1104030ej8 != null && (c1108180eppLJFF = c1104030ej8.LJFF()) != null) {
                    if (c1108180eppLJFF.LJIIJ() == 0) {
                        CampaignLogger.INSTANCE.d("CountDownTimerFloatView", "show lottie");
                        LottieAnimationView lottieAnimationView = this.f12890t;
                        if (lottieAnimationView != null) {
                            lottieAnimationView.setVisibility(0);
                        }
                        RemoteImageView remoteImageView = this.u;
                        if (remoteImageView != null) {
                            remoteImageView.setVisibility(8);
                        }
                        C1104030ej8 c1104030ej82 = this.q;
                        if (c1104030ej82 != null && (c1108180eppLJFF5 = c1104030ej82.LJFF()) != null) {
                            strLJIIIIZZ2 = c1108180eppLJFF5.LJIIIIZZ();
                        } else {
                            strLJIIIIZZ2 = null;
                        }
                        C1104030ej8 c1104030ej83 = this.q;
                        if (c1104030ej83 != null && (c1108180eppLJFF4 = c1104030ej83.LJFF()) != null) {
                            strLJI = c1108180eppLJFF4.LJI();
                        } else {
                            strLJI = null;
                        }
                        C1104030ej8 c1104030ej84 = this.q;
                        if (c1104030ej84 != null && (c1108180eppLJFF3 = c1104030ej84.LJFF()) != null) {
                            numValueOf = Integer.valueOf(c1108180eppLJFF3.LJII());
                        }
                        LJJIIZI(numValueOf, strLJIIIIZZ2, strLJI);
                        return;
                    }
                    CampaignLogger.INSTANCE.d("CountDownTimerFloatView", "show image");
                    RemoteImageView remoteImageView2 = this.u;
                    if (remoteImageView2 != null) {
                        remoteImageView2.setVisibility(0);
                    }
                    LottieAnimationView lottieAnimationView2 = this.f12890t;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setVisibility(8);
                    }
                    RemoteImageView remoteImageView3 = this.u;
                    C1104030ej8 c1104030ej85 = this.q;
                    if (c1104030ej85 == null || (c1108180eppLJFF2 = c1104030ej85.LJFF()) == null || (strLJIIIZ = c1108180eppLJFF2.LJIIIZ()) == null || remoteImageView3 == null) {
                        return;
                    }
                    FrescoHelper.bindImage(remoteImageView3, strLJIIIZ);
                    return;
                }
                return;
            }
            C1104030ej8 c1104030ej86 = this.q;
            if (c1104030ej86 == null || (c1108170epoLIZJ = c1104030ej86.LIZJ()) == null) {
                return;
            }
            if (c1108170epoLIZJ.LJIIL() == 0) {
                CampaignLogger.INSTANCE.d("CountDownTimerFloatView", "show lottie");
                LottieAnimationView lottieAnimationView3 = this.f12890t;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.setVisibility(0);
                }
                RemoteImageView remoteImageView4 = this.u;
                if (remoteImageView4 != null) {
                    remoteImageView4.setVisibility(8);
                }
                C1104030ej8 c1104030ej87 = this.q;
                if (c1104030ej87 != null && (c1108170epoLIZJ5 = c1104030ej87.LIZJ()) != null) {
                    strLJIIJ = c1108170epoLIZJ5.LJIIJ();
                } else {
                    strLJIIJ = null;
                }
                C1104030ej8 c1104030ej88 = this.q;
                if (c1104030ej88 != null && (c1108170epoLIZJ4 = c1104030ej88.LIZJ()) != null) {
                    strLJIIIIZZ = c1108170epoLIZJ4.LJIIIIZZ();
                } else {
                    strLJIIIIZZ = null;
                }
                C1104030ej8 c1104030ej89 = this.q;
                if (c1104030ej89 != null && (c1108170epoLIZJ3 = c1104030ej89.LIZJ()) != null) {
                    numValueOf = Integer.valueOf(c1108170epoLIZJ3.LJIIIZ());
                }
                LJJIIZI(numValueOf, strLJIIJ, strLJIIIIZZ);
                return;
            }
            CampaignLogger.INSTANCE.d("CountDownTimerFloatView", "show image");
            RemoteImageView remoteImageView5 = this.u;
            if (remoteImageView5 != null) {
                remoteImageView5.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView4 = this.f12890t;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.setVisibility(8);
            }
            RemoteImageView remoteImageView6 = this.u;
            C1104030ej8 c1104030ej810 = this.q;
            if (c1104030ej810 == null || (c1108170epoLIZJ2 = c1104030ej810.LIZJ()) == null || (strLJIIJJI = c1108170epoLIZJ2.LJIIJJI()) == null || remoteImageView6 == null) {
                return;
            }
            FrescoHelper.bindImage(remoteImageView6, strLJIIJJI);
            return;
        }
        RemoteImageView remoteImageView7 = this.u;
        if (remoteImageView7 != null) {
            remoteImageView7.setVisibility(4);
        }
        LottieAnimationView lottieAnimationView5 = this.f12890t;
        if (lottieAnimationView5 == null) {
            return;
        }
        lottieAnimationView5.setVisibility(4);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ() {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerFloatView.LJJIIZ():void");
    }

    public void setFoldListener(InterfaceC1104140ejJ interfaceC1104140ejJ) {
        this.H = interfaceC1104140ejJ;
    }

    public final void setMFinishClickCallback(Function1<? super String, Boolean> function1) {
        this.I = function1;
    }

    public void setViewPullStateChangeListener(InterfaceC1104150ejK interfaceC1104150ejK) {
        this.G = interfaceC1104150ejK;
    }

    public void setViewStateChangeListener(InterfaceC1104150ejK interfaceC1104150ejK) {
        this.F = interfaceC1104150ejK;
    }

    private final void setMCurrentState(int i) {
        this.r = i;
        InterfaceC1104150ejK viewStateChangeListener = getViewStateChangeListener();
        if (viewStateChangeListener != null) {
            viewStateChangeListener.onChange(i);
        }
    }

    private final void setMIsFold(boolean z) {
        this.x = z;
        InterfaceC1104140ejJ foldListener = getFoldListener();
        if (foldListener != null) {
            foldListener.LIZ(z);
        }
    }

    public final int LJJIJIIJI(int i) {
        return (int) (getResources().getDisplayMetrics().density * i);
    }

    public void setCountDownText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        DmtTextView dmtTextView = this.s;
        if (dmtTextView != null) {
            dmtTextView.setText(text);
        }
    }

    public final void setMPullLastState(int i) {
        this.A = i;
        InterfaceC1104150ejK viewPullStateChangeListener = getViewPullStateChangeListener();
        if (viewPullStateChangeListener != null) {
            viewPullStateChangeListener.onChange(i);
        }
    }

    public void setFold(boolean z) {
        if (z) {
            if (!this.x) {
                LJJ();
            }
        } else {
            if (!this.x) {
                return;
            }
            LJIL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1104120ejH
    public final void LJII(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.E) {
            return;
        }
        this.E = true;
        if (activity instanceof LifecycleOwner) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) activity;
            AObjectS163S0100000_25 aObjectS163S0100000_25 = new AObjectS163S0100000_25(this, 18);
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            this.l.observe(lifecycleOwner, aObjectS163S0100000_25);
        }
    }

    public final void LJJIJ(String str) {
        if (str != null && str.length() != 0) {
            try {
                ALog.d("CountDownTimerFloatView", "start show dialog");
                SmartRouter.buildRoute(getContext(), str).open();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com36.com37.cou1.im.cou2", "sdi", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("CountDownTimerFloatView", "exception when show dialog " + e);
            }
        }
    }

    @Override // com.ss.android.ugc.campaign.float_pendant.FloatViewLayout, com.bytedance.highperformanceview.fps.FpsControlFrameLayout, com.bytedance.highperformanceview.hpview.HPFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com36.com37.cou1.im.cou2", "com_ss_android_ugc_aweme_task_commonmodule_commontemplate_countdowntimer_impl_CountDownTimerFloatView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static int LJJIII(String str) {
        try {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "0x", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                String strSubstring = str.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com36.com37.cou1.im.cou2", "pacolint1", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Exception when parse color ");
            sb2.append(str);
            sb2.append(' ');
            sb2.append(e);
            campaignLogger.d("CountDownTimerFloatView", StringBuilderCache.release(sb2));
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000");
        }
    }

    @Override // X.InterfaceC1104120ejH
    public final void LJIIIIZZ(long j) {
        String strRelease;
        String string;
        C1108180epp c1108180eppLJFF;
        C1108180epp c1108180eppLJFF2;
        this.y = j;
        long j2 = 3600;
        long j3 = j / j2;
        long j4 = j % j2;
        long j5 = 60;
        long j6 = j4 / j5;
        long j7 = j % j5;
        StringBuilder sb = StringBuilderCache.get();
        if (j3 > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j3);
            sb2.append(':');
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j6)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append(':');
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j7)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        String strRelease2 = StringBuilderCache.release(sb);
        if (!this.x) {
            C1104030ej8 c1104030ej8 = this.q;
            if (c1104030ej8 == null || (c1108180eppLJFF2 = c1104030ej8.LJFF()) == null || (string = c1108180eppLJFF2.LIZIZ()) == null) {
                string = getContext().getString(R.string.__res_0x7f1122f7);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        } else {
            C1104030ej8 c1104030ej82 = this.q;
            if (c1104030ej82 == null || (c1108180eppLJFF = c1104030ej82.LJFF()) == null || (string = c1108180eppLJFF.LJFF()) == null) {
                string = getContext().getString(R.string.__res_0x7f1122f8);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        DmtTextView dmtTextView = this.s;
        if (dmtTextView != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(string);
            sb3.append(strRelease2);
            dmtTextView.setText(StringBuilderCache.release(sb3));
        }
    }

    @Override // X.InterfaceC1104120ejH
    public final void LJJI(int i) {
        C1108170epo c1108170epoLIZJ;
        int iLJFF;
        C1108170epo c1108170epoLIZJ2;
        String strLIZLLL;
        C1108170epo c1108170epoLIZJ3;
        String string;
        C1108170epo c1108170epoLIZJ4;
        C1108170epo c1108170epoLIZJ5;
        setMCurrentState(1);
        if (this.r == 1) {
            ScheduledFuture<?> scheduledFuture = this.z;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            DmtTextView dmtTextView = this.s;
            if (dmtTextView != null) {
                if (!this.x) {
                    C1104030ej8 c1104030ej8 = this.q;
                    if (c1104030ej8 == null || (c1108170epoLIZJ5 = c1104030ej8.LIZJ()) == null || (string = c1108170epoLIZJ5.LJ()) == null) {
                        string = getContext().getString(R.string.__res_0x7f1122f0);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                } else {
                    C1104030ej8 c1104030ej82 = this.q;
                    if (c1104030ej82 == null || (c1108170epoLIZJ4 = c1104030ej82.LIZJ()) == null || (string = c1108170epoLIZJ4.LJI()) == null) {
                        string = getContext().getString(R.string.__res_0x7f1122f1);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                }
                dmtTextView.setText(string);
            }
            if (this.x) {
                LJJIFFI();
            }
            if (this.v != null) {
                C1104030ej8 c1104030ej83 = this.q;
                String strLIZLLL2 = null;
                if (c1104030ej83 != null && (c1108170epoLIZJ2 = c1104030ej83.LIZJ()) != null && (strLIZLLL = c1108170epoLIZJ2.LIZLLL()) != null && strLIZLLL.length() != 0) {
                    RemoteImageView remoteImageView = this.v;
                    C1104030ej8 c1104030ej84 = this.q;
                    if (c1104030ej84 != null && (c1108170epoLIZJ3 = c1104030ej84.LIZJ()) != null) {
                        strLIZLLL2 = c1108170epoLIZJ3.LIZLLL();
                    }
                    FrescoHelper.bindImage(remoteImageView, strLIZLLL2);
                } else {
                    CampaignLogger.INSTANCE.d("CountDownTimerFloatView", "close button icon url is null");
                    RemoteImageView remoteImageView2 = this.v;
                    if (remoteImageView2 != null) {
                        remoteImageView2.setImageResource(R.drawable.__res_0x7f0826d1);
                    }
                }
            }
            LJJIIJ();
            C1104030ej8 c1104030ej85 = this.q;
            if (c1104030ej85 != null && (c1108170epoLIZJ = c1104030ej85.LIZJ()) != null && (iLJFF = c1108170epoLIZJ.LJFF()) > 0) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dismiss in:");
                sb.append(iLJFF);
                campaignLogger.d("CountDownTimerFloatView", StringBuilderCache.release(sb));
                ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
                ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 334);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                threadPoolUtils.getClass();
                ThreadPoolUtils.LIZ(iLJFF, timeUnit, aLambdaS856S0100000_25);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerFloatView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.y = -1L;
    }

    public final void LJIJJLI(int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        DmtTextView dmtTextView = this.s;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (dmtTextView != null) {
            layoutParams = dmtTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = i2;
            DmtTextView dmtTextView2 = this.s;
            if (dmtTextView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, layoutParams);
            }
        }
        ConstraintLayout constraintLayout = this.w;
        if (constraintLayout != null) {
            layoutParams2 = constraintLayout.getLayoutParams();
        }
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams2).width = i;
            ConstraintLayout constraintLayout2 = this.w;
            if (constraintLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams2);
            }
        }
    }

    public final void LJJIIZI(Integer num, String str, String str2) {
        String strLJI;
        if (str != null && str2 != null && num != null) {
            try {
                LottieAnimationView lottieAnimationView = this.f12890t;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setRepeatMode(1);
                }
                if (num.intValue() == 0) {
                    LottieAnimationView lottieAnimationView2 = this.f12890t;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setRepeatCount(-1);
                    }
                } else {
                    LottieAnimationView lottieAnimationView3 = this.f12890t;
                    if (lottieAnimationView3 != null) {
                        lottieAnimationView3.setRepeatCount(1);
                    }
                }
                C1139810feq c1139810feq = new C1139810feq();
                LottieAnimationView lottieAnimationView4 = this.f12890t;
                StringBuilder sb = StringBuilderCache.get();
                C1104030ej8 c1104030ej8 = this.q;
                String strLJI2 = null;
                if (c1104030ej8 != null) {
                    strLJI = c1104030ej8.LJI();
                } else {
                    strLJI = null;
                }
                sb.append(strLJI);
                sb.append("_float_view");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                C1104030ej8 c1104030ej82 = this.q;
                if (c1104030ej82 != null) {
                    strLJI2 = c1104030ej82.LJI();
                }
                sb2.append(strLJI2);
                sb2.append("_float_view");
                C1139810feq.LIZIZ(c1139810feq, lottieAnimationView4, strRelease, StringBuilderCache.release(sb2), CollectionsKt__CollectionsKt.arrayListOf(str), str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com36.com37.cou1.im.cou2", "selotvp", "java/lang/Exception", ProfileManager.VERSION);
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Exception when handle lottie in setLottieViewParams ");
                sb3.append(e);
                campaignLogger.e("CountDownTimerFloatView", StringBuilderCache.release(sb3));
            }
        }
    }
}
