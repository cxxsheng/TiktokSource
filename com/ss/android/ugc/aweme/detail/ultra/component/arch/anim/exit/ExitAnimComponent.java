package com.ss.android.ugc.aweme.detail.ultra.component.arch.anim.exit;

import X.AbstractC551370Ld6;
import X.AbstractC551380Ld7;
import X.C1296630jjm;
import X.C546670LPi;
import X.C551230Lcs;
import X.C551240Lct;
import X.C551300Lcz;
import X.C841900Wtd;
import X.InterfaceC551310Ld0;
import X.InterfaceC551390Ld8;
import android.animation.Animator;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.experiment.PhotoAndVideoDetailExitAnimWithMaskExp;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.ScreenAdaptionComponent;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes6.dex */
public final class ExitAnimComponent extends AbstractC551370Ld6 {
    public InterfaceC551390Ld8 d;
    public boolean e;
    public final Lazy f = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 197));

    @Override // X.C0LOB
    public final boolean LJIILJJIL() {
        return true;
    }

    public final void LJJIFFI() {
        LJIJJLI();
        LJIILL().getActivity().finish();
        LJIILL().getActivity().overridePendingTransition(R.anim.__res_0x7f0101ce, R.anim.__res_0x7f0101cf);
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        InterfaceC551310Ld0 interfaceC551310Ld0 = LJIILL().getConfig().LIZ.LJII;
        if (interfaceC551310Ld0 instanceof C551230Lcs) {
            LJIJJLI();
        }
        if (interfaceC551310Ld0 instanceof C551300Lcz) {
            InterfaceC551310Ld0 interfaceC551310Ld02 = ((C551300Lcz) interfaceC551310Ld0).b;
            if (interfaceC551310Ld02 instanceof AbstractC551380Ld7) {
                Intrinsics.checkNotNull(interfaceC551310Ld02, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ultra.config.style.AbsTransitionComponent");
                FlowKt.launchIn(FlowKt.onEach(((AbstractC551380Ld7) interfaceC551310Ld02).c, new ExitAnimComponent$onPageInitCompleted$1(this, null)), LJIILL().LLJIJIL());
            }
        }
        if (LJIILL().getConfig().LIZ.LJIIIIZZ.LIZ && LJIILL().getConfig().LIZ.LJIIIIZZ.LIZJ) {
            FlowKt.launchIn(FlowKt.onEach(((AbstractC551380Ld7) LJIILL().XR0(Reflection.getOrCreateKotlinClass(C1296630jjm.class))).c, new ExitAnimComponent$onPageInitCompleted$2(this, null)), LJIILL().LLJIJIL());
        }
    }

    @Override // X.AbstractC551370Ld6
    public final void LJIL(C551300Lcz customized) {
        Intrinsics.checkNotNullParameter(customized, "customized");
        LJJI(customized.b);
    }

    @Override // X.AbstractC551370Ld6, X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC551390Ld8 interfaceC551390Ld8 = this.d;
        if (interfaceC551390Ld8 != null) {
            interfaceC551390Ld8.LJJL(null);
        }
        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
        SlidesStaggerScaleAnimStore.LIZ(LJIILL().LJJIL().getAid());
    }

    @Override // X.AbstractC551370Ld6
    public final void LJJ(C551240Lct config) {
        String aid;
        Intrinsics.checkNotNullParameter(config, "config");
        if (LJIILL().getConfig().LIZ.LJIIIIZZ.LIZJ) {
            ((AbstractC551380Ld7) LJIILL().XR0(Reflection.getOrCreateKotlinClass(C1296630jjm.class))).LJIJJ();
            return;
        }
        Aweme awemeLJIJJ = LJIILL().Iw().LJIJJ();
        View viewFindViewById = null;
        if (awemeLJIJJ != null) {
            aid = awemeLJIJJ.getAid();
        } else {
            aid = null;
        }
        if (this.d == null) {
            this.d = PhotosService.LIZIZ.LJJJJ();
        }
        if (TextUtils.isEmpty(aid)) {
            LJJIFFI();
            return;
        }
        if (this.e) {
            return;
        }
        this.e = true;
        if (((Boolean) this.f.getValue()).booleanValue()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(LJIILL().getActivity().getWindow(), 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ul.com3.arc.ani2.exi1.ExitAnimComponent", "resetNavBarTransparent", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        if (this.d != null && !((ScreenAdaptionComponent) LJIILL().XR0(Reflection.getOrCreateKotlinClass(ScreenAdaptionComponent.class))).c && !IPadMultiScreenDelegate.INSTANCE.isMultiSplitScreenOpen(LJIILL().getActivity())) {
            InterfaceC551390Ld8 interfaceC551390Ld8 = this.d;
            if (interfaceC551390Ld8 != null) {
                String aid2 = LJIILL().LJJIL().getAid();
                ImageView imageView = (ImageView) LJIILL().getActivity().findViewById(R.id.i7o);
                View viewFindViewById2 = LJIILL().getActivity().findViewById(R.id.hkp);
                ImageView imageView2 = (ImageView) LJIILL().getActivity().findViewById(R.id.i7n);
                if (PhotoAndVideoDetailExitAnimWithMaskExp.LIZ()) {
                    viewFindViewById = LJIILL().getActivity().findViewById(R.id.giw);
                }
                interfaceC551390Ld8.LIZLLL(aid2, imageView, viewFindViewById2, imageView2, viewFindViewById);
            }
            InterfaceC551390Ld8 interfaceC551390Ld82 = this.d;
            if (interfaceC551390Ld82 != null && interfaceC551390Ld82.LIZJ()) {
                InterfaceC551390Ld8 interfaceC551390Ld83 = this.d;
                if (interfaceC551390Ld83 != null) {
                    interfaceC551390Ld83.LJ(250L);
                }
                InterfaceC551390Ld8 interfaceC551390Ld84 = this.d;
                if (interfaceC551390Ld84 == null) {
                    return;
                }
                interfaceC551390Ld84.LIZIZ(new Animator.AnimatorListener() { // from class: X.0Ld9
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.LJIJJLI();
                        this.a.LJIILL().getActivity().finish();
                        this.a.LJIILL().getActivity().overridePendingTransition(0, R.anim.__res_0x7f0103b9);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.LJIJJLI();
                        this.a.LJIILL().getActivity().finish();
                        this.a.LJIILL().getActivity().overridePendingTransition(0, R.anim.__res_0x7f0103b9);
                    }
                });
                return;
            }
            C546670LPi.LIZIZ("ExitAnim", "详情页默认退出动效  getCanUseAnim = false");
            LJJIFFI();
            return;
        }
        C546670LPi.LIZIZ("ExitAnim", "详情页默认退出动效");
        LJJIFFI();
    }
}
