package com.bytedance.ies.ugc.aweme.commercialize.splash.core.state;

import X.AbstractC21338218Vt;
import X.AnonymousClass0125;
import X.C01AM;
import X.C18V1;
import X.C18V6;
import X.C18V8;
import X.C18VE;
import X.C18Y5;
import X.C20263014Af;
import X.C21337918Vq;
import X.C21346618Yz;
import X.C21350718aE;
import X.InterfaceC21338518Vw;
import X.InterfaceC21352818aZ;
import Y.ACallableS117S0200000_22;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.DependProvider;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashBottomLayerManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.TopViewMaskManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.TransitState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ad.splash.core.ui.interact.SplashAdInteractView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class TransitState extends C18V6 {
    public C18V8 LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public ValueAnimator LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final String LJIILIIL() {
        return "TransitState";
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlin.Unit] */
    public final void LJIJ() {
        AwemeSplashMask awemeSplashMask;
        AwemeSplashInfo splashInfo;
        C21346618Yz c21346618Yz;
        final AwemeSplashMask awemeSplashMask2;
        SplashAdLogger splashAdLogger = SplashAdLogger.TRANSIT;
        splashAdLogger.i("SSM:TransitState", "fadeOut2Feed");
        C18V8 c18v8 = this.LJIIIZ;
        if (c18v8 != null && c18v8.LIZJ != null) {
            if (AnonymousClass0125.LIZ && (awemeSplashMask2 = c18v8.LIZIZ) != null) {
                awemeSplashMask2.setEnabled(true);
                awemeSplashMask2.setStyleListener(new InterfaceC21338518Vw() { // from class: X.18Vo
                    @Override // X.InterfaceC21338518Vw
                    public final void LIZJ(float f, float f2) {
                    }

                    @Override // X.InterfaceC21338518Vw
                    public final void LIZ() {
                        SplashAdLogger.TRANSIT.i("SSM:TransitState", "TopView展示落地页特效");
                        this.LIZ.LJIILIIL = true;
                        awemeSplashMask2.animate().cancel();
                        awemeSplashMask2.setAlpha(1.0f);
                    }

                    @Override // X.InterfaceC21338518Vw
                    public final void LIZIZ() {
                        AwemeRawAd awemeRawAdLIZIZ;
                        AwemeSplashInfo splashInfo2;
                        SplashAdLogger splashAdLogger2 = SplashAdLogger.TRANSIT;
                        splashAdLogger2.i("SSM:TransitState", "TopView落地页");
                        TransitState transitState = this.LIZ;
                        AwemeSplashMask awemeSplashMask3 = awemeSplashMask2;
                        transitState.getClass();
                        awemeSplashMask3.LIZIZ();
                        splashAdLogger2.i("SSM:TransitState", "TopView点击跳转");
                        C21335318Uq c21335318Uq = transitState.LIZJ;
                        Fragment fragment = (Fragment) transitState.LJIIJ.getValue();
                        Aweme aweme = c21335318Uq.LIZIZ.LJI;
                        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo2 = awemeRawAdLIZIZ.getSplashInfo()) != null) {
                            splashInfo2.isClickEnterLanding = true;
                        }
                        c21335318Uq.LIZIZ(8, fragment);
                        transitState.LJIJI(null, "click");
                    }
                });
            }
            C18V8 c18v82 = this.LJIIIZ;
            if (c18v82 != null && (awemeSplashMask = c18v82.LIZIZ) != null) {
                awemeSplashMask.d = new InterfaceC21352818aZ() { // from class: X.08gw
                    @Override // X.InterfaceC21352818aZ
                    public final void onEnd() {
                        TransitState transitState = this.LIZ;
                        if (!transitState.LJIILIIL) {
                            transitState.LJIJI(null, LiveAudienceAvatarConfig.DEFAULT);
                        }
                    }

                    @Override // X.InterfaceC21352818aZ
                    public final void LIZ(long j, long j2, final boolean z) {
                        final List<? extends View> list;
                        final View view;
                        final TransitState transitState = this.LIZ;
                        C18V8 c18v83 = transitState.LJIIIZ;
                        if (c18v83 != null && (list = c18v83.LIZLLL) != null && (view = c18v83.LIZJ) != null) {
                            ThreadUtils.LIZJ(j, (Runnable) transitState.LJIIJJI.getValue());
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(list, 74));
                            valueAnimatorOfFloat.setStartDelay(j);
                            valueAnimatorOfFloat.setDuration(j2);
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08gv
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    if (z) {
                                        TransitState transitState2 = transitState;
                                        if (!transitState2.LJIILIIL) {
                                            transitState2.LJIJI(null, LiveAudienceAvatarConfig.DEFAULT);
                                        }
                                    }
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    if (z) {
                                        TransitState transitState2 = transitState;
                                        if (!transitState2.LJIILIIL) {
                                            transitState2.LJIJI(null, LiveAudienceAvatarConfig.DEFAULT);
                                        }
                                    }
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    C1673830tYA<C21401518iQ> c1673830tYA;
                                    C21401518iQ value;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ((Fragment) transitState.LJIIJ.getValue());
                                    if ((adFeedUIControlVMLIZ == null || (c1673830tYA = adFeedUIControlVMLIZ.f) == null || (value = c1673830tYA.getValue()) == null || !value.LIZ) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p___res_0x7f0a6c65)) != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                                    }
                                    for (View view2 : list) {
                                        view2.setVisibility(0);
                                        view2.setAlpha(0.0f);
                                    }
                                }
                            });
                            transitState.LJIIL = valueAnimatorOfFloat;
                            valueAnimatorOfFloat.start();
                        }
                    }
                };
                awemeSplashMask.a = true;
                TopViewMaskManager topViewMaskManager = awemeSplashMask.b;
                if (topViewMaskManager != null) {
                    AwemeSplashBottomLayerManager awemeSplashBottomLayerManager = (AwemeSplashBottomLayerManager) topViewMaskManager.LJI.getValue();
                    awemeSplashBottomLayerManager.getClass();
                    if (C01AM.LIZ && (c21346618Yz = awemeSplashBottomLayerManager.LJ) != null) {
                        c21346618Yz.LIZ.LIZ();
                        SplashAdInteractView splashAdInteractView = c21346618Yz.LIZ;
                        if (splashAdInteractView != null) {
                            splashAdInteractView.setVisibility(8);
                        }
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashBottomLayerManager.LIZ, R.id.bjd);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                    View view = awemeSplashBottomLayerManager.LIZIZ;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    View view2 = awemeSplashBottomLayerManager.LIZLLL;
                    if (view2 != null) {
                        view2.animate().alpha(0.0f).setDuration(260L).start();
                    }
                    AbstractC21338218Vt abstractC21338218Vt = (AbstractC21338218Vt) topViewMaskManager.LJFF.getValue();
                    if (abstractC21338218Vt != null) {
                        C18Y5 styleContext = topViewMaskManager.LIZ();
                        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                        splashAdLogger.i(abstractC21338218Vt.LIZJ(), "transit");
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(styleContext.LIZIZ);
                        if (awemeRawAdLIZIZ != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null && splashInfo.isForbidSplashTransfer) {
                            C20263014Af c20263014Af = new C20263014Af();
                            abstractC21338218Vt.LIZIZ = c20263014Af;
                            c20263014Af.LJIIIZ(styleContext);
                        } else {
                            C21350718aE c21350718aE = abstractC21338218Vt.LIZ;
                            if (c21350718aE != null) {
                                c21350718aE.LJI(styleContext);
                            } else {
                                abstractC21338218Vt.LJI(styleContext);
                            }
                        }
                    }
                    Context context = topViewMaskManager.LIZ.getContext();
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = null;
                    }
                    callScope.getCallResult();
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        CallResult callResult = callScope2.getCallResult();
                        Task.callInBackground(new ACallableS117S0200000_22(context, topViewMaskManager, 5));
                        callResult.value = Unit.INSTANCE;
                    }
                    callScope2.getCallResult();
                    return;
                }
                return;
            }
            return;
        }
        this.LJ.LIZ(9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransitState(C18VE provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 28));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 29));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b A[PHI: r1
      0x008b: PHI (r1v4 java.lang.String) = (r1v2 java.lang.String), (r1v3 java.lang.String), (r1v5 java.lang.String) binds: [B:34:0x0088, B:31:0x007f, B:28:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.C18UI r6) {
        /*
            r5 = this;
            X.18V8 r6 = (X.C18V8) r6
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5.LJIIIZ = r6
            java.lang.String r4 = r6.LIZ
            int r1 = r4.hashCode()
            r0 = -1268426512(0xffffffffb46558f0, float:-2.1359642E-7)
            java.lang.String r2 = "transit_type"
            java.lang.String r3 = "normal"
            if (r1 == r0) goto L4a
            r0 = -1039745817(0xffffffffc206bce7, float:-33.684475)
            if (r1 == r0) goto L38
            r0 = 96784904(0x5c4d208, float:1.8508905E-35)
            if (r1 != r0) goto L98
            java.lang.String r1 = "error"
            boolean r0 = r4.equals(r1)
            if (r0 == 0) goto L98
            X.18Cn r0 = new X.18Cn
            r0.<init>(r2, r1)
            X.C18NE.LIZ(r0)
            java.lang.Integer r0 = r6.LJ
            r5.LJIJI(r0, r1)
            return
        L38:
            boolean r0 = r4.equals(r3)
            if (r0 == 0) goto L98
            X.18Cn r0 = new X.18Cn
            r0.<init>(r2, r3)
            X.C18NE.LIZ(r0)
            r5.LJIJ()
            return
        L4a:
            java.lang.String r0 = "fast_transit"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L98
            X.18Cn r1 = new X.18Cn
            java.lang.String r0 = r6.LJFF
            if (r0 != 0) goto L5a
            java.lang.String r0 = ""
        L5a:
            r1.<init>(r2, r0)
            X.C18NE.LIZ(r1)
            java.lang.String r2 = r6.LJFF
            if (r2 == 0) goto L6b
            int r0 = r2.hashCode()
            switch(r0) {
                case -2077031716: goto L70;
                case 3532159: goto L79;
                case 94750088: goto L82;
                case 2110256827: goto L8d;
                default: goto L6b;
            }
        L6b:
            r0 = 0
            r5.LJIJI(r0, r3)
            return
        L70:
            java.lang.String r1 = "time_out"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L8b
            goto L6b
        L79:
            java.lang.String r1 = "skip"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L8b
            goto L6b
        L82:
            java.lang.String r1 = "click"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L8b
            goto L6b
        L8b:
            r3 = r1
            goto L6b
        L8d:
            java.lang.String r0 = "no_show"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L6b
            java.lang.String r3 = "noShowState"
            goto L6b
        L98:
            r5.LJIJ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.TransitState.LJIILL(X.18UI):void");
    }

    public final void LJIJI(Integer num, String str) {
        this.LJIILJJIL = Intrinsics.areEqual(str, FreeSpaceBox.TYPE);
        this.LJ.LJIIIZ(new C18V1(str, num, 4));
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final void LJIILLIIL(SplashStateMachine.SplashState toStateName, long j) {
        List<? extends View> list;
        AwemeSplashMask awemeSplashMask;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(toStateName, "toStateName");
        ThreadUtils.LIZ((Runnable) this.LJIIJJI.getValue());
        DependProvider dependProviderLJIIJJI = LJIIJJI();
        if (dependProviderLJIIJJI != null && dependProviderLJIIJJI.LIZLLL.getValue() != null) {
            C21337918Vq.LIZ((Fragment) this.LJIIJ.getValue());
        }
        ValueAnimator valueAnimator = this.LJIIL;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.LJIIL;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        SplashAdLogger.END.i("SSM:TransitState", "removeSplashMask: 移除topview蒙层");
        C18V8 c18v8 = this.LJIIIZ;
        if (c18v8 != null && (awemeSplashMask = c18v8.LIZIZ) != null) {
            boolean z = this.LJIILJJIL;
            awemeSplashMask.a = true;
            awemeSplashMask.d = null;
            awemeSplashMask.c = null;
            TopViewMaskManager topViewMaskManager = awemeSplashMask.b;
            if (topViewMaskManager != null) {
                topViewMaskManager.LIZIZ(z);
            }
            WeakReference<ViewGroup> weakReferenceLIZ = this.LIZLLL.LIZ();
            if (weakReferenceLIZ != null && (viewGroup = weakReferenceLIZ.get()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, awemeSplashMask);
            }
        }
        C18V8 c18v82 = this.LJIIIZ;
        if (c18v82 != null && (list = c18v82.LIZLLL) != null) {
            for (View view : list) {
                view.setVisibility(0);
                view.setAlpha(1.0f);
            }
        }
    }
}
