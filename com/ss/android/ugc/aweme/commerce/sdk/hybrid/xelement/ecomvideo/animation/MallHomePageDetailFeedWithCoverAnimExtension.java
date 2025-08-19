package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation;

import X.AnonymousClass1463;
import X.C019S;
import X.C0O2J;
import X.C14HE;
import X.C20279914Gs;
import X.C490510J5i;
import X.C816340VtV;
import X.C816350VtW;
import android.animation.Animator;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation.MallHomePageDetailFeedWithCoverAnimExtension;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class MallHomePageDetailFeedWithCoverAnimExtension extends DetailFeedAnimExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customExitingAnim() {
        C0O2J.LIZ.getClass();
        C0O2J.LIZ();
        C816350VtW.LIZ();
        return false;
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customEnteringAnim() throws Throwable {
        AnonymousClass1463 anonymousClass1463;
        final FrameLayout frameLayoutC0;
        Video video;
        String str;
        List<String> urlList;
        List<String> urlList2;
        KeyEventDispatcher.Component activity = getActivity();
        String str2 = null;
        if (activity instanceof AnonymousClass1463) {
            anonymousClass1463 = (AnonymousClass1463) activity;
        } else {
            anonymousClass1463 = null;
        }
        if (anonymousClass1463 == null || (frameLayoutC0 = anonymousClass1463.C0()) == null) {
            return false;
        }
        C0O2J.LIZ.getClass();
        Aweme aweme = C0O2J.LIZIZ;
        if (aweme == null || (video = aweme.getVideo()) == null) {
            return false;
        }
        frameLayoutC0.setVisibility(0);
        TimonTransmit.android_view_View_postDelayed(frameLayoutC0, new Runnable() { // from class: X.07lX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (frameLayoutC0.getVisibility() == 0) {
                    frameLayoutC0.setVisibility(8);
                }
            }
        }, 3500L);
        getActivity().overridePendingTransition(0, 0);
        getActivity().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        C490510J5i.LIZIZ(getActivity(), null);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getDetailFeedContext().getActivity()), R.layout.__res_0x7f0d07b8, frameLayoutC0, true);
        final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4kk_res_0x7f0ac653);
        C14HE.LIZ(frameLayout, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4kp_res_0x7f0ac658), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4kj_res_0x7f0ac652), getActivity(), null);
        final SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zee);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4d5_res_0x7f0ac54e);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
        if (frameLayout != null) {
            frameLayout.setTag("transfer_cover");
        }
        new C20279914Gs().LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), aweme, null, simpleDraweeView, aweme.getOcrLocation(), frameLayout.getHeight(), frameLayout.getWidth(), getFeedParam().getEventType());
        UrlModel cover = video.getCover();
        if (cover == null || (urlList2 = cover.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList2, 0)) == null) {
            str = "";
        }
        Integer numValueOf = Integer.valueOf(simpleDraweeView.getLayoutParams().width);
        Integer numValueOf2 = Integer.valueOf(simpleDraweeView.getLayoutParams().height);
        ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(frameLayoutC0, 221);
        if (C019S.LIZ()) {
            C816340VtV.r = true;
            C816340VtV.s = str;
            C816340VtV.f2350t = numValueOf;
            C816340VtV.u = numValueOf2;
            C816340VtV.v = aLambdaS860S0100000_29;
        }
        UrlModel cover2 = video.getCover();
        if (cover2 != null && (urlList = cover2.getUrlList()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
        }
        simpleDraweeView.setImageURI(str2);
        simpleDraweeView.setVisibility(4);
        ViewTreeObserver viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getViewTreeObserver();
        if (viewTreeObserver != null) {
            final AnonymousClass1463 anonymousClass14632 = anonymousClass1463;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0O5z
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ViewTreeObserver viewTreeObserver2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    simpleDraweeView.setVisibility(0);
                    C0O2H c0o2h = C0O2H.LIZ;
                    FragmentActivity activity2 = this.getActivity();
                    SimpleDraweeView simpleDraweeView2 = simpleDraweeView;
                    View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    final MallHomePageDetailFeedWithCoverAnimExtension mallHomePageDetailFeedWithCoverAnimExtension = this;
                    final AnonymousClass1463 anonymousClass14633 = anonymousClass14632;
                    final FrameLayout frameLayout2 = frameLayout;
                    Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0LiG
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
                            FragmentManager supportFragmentManager = mallHomePageDetailFeedWithCoverAnimExtension.getActivity().getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            if (!supportFragmentManager.isStateSaved()) {
                                anonymousClass14633.LLLLIILL(mallHomePageDetailFeedWithCoverAnimExtension.getDetailFeedContext().LJJIL());
                                C490510J5i.LIZ(mallHomePageDetailFeedWithCoverAnimExtension.getActivity());
                            } else {
                                mallHomePageDetailFeedWithCoverAnimExtension.getActivity().finish();
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            FragmentManager supportFragmentManager = mallHomePageDetailFeedWithCoverAnimExtension.getActivity().getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            if (!supportFragmentManager.isStateSaved()) {
                                anonymousClass14633.LLLLIILL(mallHomePageDetailFeedWithCoverAnimExtension.getDetailFeedContext().LJJIL());
                                C490510J5i.LIZ(mallHomePageDetailFeedWithCoverAnimExtension.getActivity());
                                if (ABManager.getInstance().getBooleanValue(true, "ec_mall_video_card_enter_detail_loading_enable", 31744, false)) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id._4gh_res_0x7f0ac5b0).setVisibility(0);
                                    return;
                                }
                                return;
                            }
                            mallHomePageDetailFeedWithCoverAnimExtension.getActivity().finish();
                        }
                    };
                    c0o2h.getClass();
                    C0O2H.LIZ(activity2, simpleDraweeView2, view, animatorListener);
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
            return true;
        }
        return true;
    }
}
