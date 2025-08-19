package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation;

import X.AnonymousClass1463;
import X.C019S;
import X.C0O2J;
import X.C20279914Gs;
import X.C816340VtV;
import X.C816350VtW;
import android.animation.Animator;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class MallHomePageDetailFeedWithCoverAnimExtensionV2 extends DetailFeedAnimExtension<FeedParam> {
    public final void clearData() {
        C0O2J.LIZ.getClass();
        C0O2J.LIZ();
        C816350VtW.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customScaleExitTransition() {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        long jLongValue;
        float fFloatValue;
        Lazy lazy = TransitionAnimationHelper.LIZ;
        FragmentActivity activity = getActivity();
        C0O2J.LIZ.getClass();
        ImageView imageViewLIZLLL = TransitionAnimationHelper.LIZLLL(activity, C0O2J.LJIIJ, true);
        ImageView imageViewLIZLLL2 = TransitionAnimationHelper.LIZLLL(getActivity(), C0O2J.LJIIJJI, false);
        Integer num = C0O2J.LIZJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer num2 = C0O2J.LIZLLL;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        Integer num3 = C0O2J.LJ;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        Integer num4 = C0O2J.LJFF;
        if (num4 != null) {
            iIntValue4 = num4.intValue();
        } else {
            iIntValue4 = 0;
        }
        if (TransitionAnimationHelper.LIZ(imageViewLIZLLL2, iIntValue, iIntValue2, iIntValue3, iIntValue4) && imageViewLIZLLL != null) {
            Long l = C0O2J.LJII;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = C0O2J.LJI;
            }
            Float f = C0O2J.LJIIIZ;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = C0O2J.LJIIIIZZ;
            }
            TransitionAnimationHelper.LJI(getActivity(), imageViewLIZLLL2, imageViewLIZLLL, iIntValue, iIntValue2, iIntValue3, iIntValue4, jLongValue, fFloatValue, new Animator.AnimatorListener() { // from class: X.0LiN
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
                    this.a.clearData();
                    this.a.getActivity().finish();
                    this.a.getActivity().overridePendingTransition(0, R.anim.__res_0x7f010418);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.clearData();
                    this.a.getActivity().finish();
                    this.a.getActivity().overridePendingTransition(0, R.anim.__res_0x7f010418);
                }
            });
            return true;
        }
        clearData();
        return false;
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customEnteringAnim() throws Throwable {
        final AnonymousClass1463 anonymousClass1463;
        final FrameLayout frameLayoutC0;
        Video video;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        String str;
        String str2;
        int iIntValue5;
        int iIntValue6;
        float f;
        Integer width;
        Integer height;
        List<String> urlList;
        List<String> urlList2;
        KeyEventDispatcher.Component activity = getActivity();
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
        Lazy lazy = TransitionAnimationHelper.LIZ;
        ImageView imageViewLIZLLL = TransitionAnimationHelper.LIZLLL(getActivity(), C0O2J.LJIIJ, true);
        ImageView imageViewLIZLLL2 = TransitionAnimationHelper.LIZLLL(getActivity(), C0O2J.LJIIJJI, false);
        Integer num = C0O2J.LIZJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer num2 = C0O2J.LIZLLL;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        Integer num3 = C0O2J.LJ;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        Integer num4 = C0O2J.LJFF;
        if (num4 != null) {
            iIntValue4 = num4.intValue();
        } else {
            iIntValue4 = 0;
        }
        long j = C0O2J.LJI;
        float f2 = C0O2J.LJIIIIZZ;
        if (!TransitionAnimationHelper.LIZ(imageViewLIZLLL2, iIntValue, iIntValue2, iIntValue3, iIntValue4)) {
            return false;
        }
        frameLayoutC0.setVisibility(0);
        TimonTransmit.android_view_View_postDelayed(frameLayoutC0, new Runnable() { // from class: X.07lY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (frameLayoutC0.getVisibility() == 0) {
                    frameLayoutC0.setVisibility(8);
                }
            }
        }, 3500L);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getActivity()), R.layout.__res_0x7f0d07b8, frameLayoutC0, true);
        final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4kk_res_0x7f0ac653);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zee);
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
        ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(frameLayoutC0, 222);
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
        } else {
            str2 = null;
        }
        simpleDraweeView.setImageURI(str2);
        UrlModel cover3 = video.getCover();
        if (cover3 != null && (height = cover3.getHeight()) != null) {
            iIntValue5 = height.intValue();
        } else {
            iIntValue5 = 0;
        }
        UrlModel cover4 = video.getCover();
        if (cover4 != null && (width = cover4.getWidth()) != null) {
            iIntValue6 = width.intValue();
        } else {
            iIntValue6 = 0;
        }
        if (iIntValue5 > 0 && iIntValue6 > 0) {
            f = iIntValue5 / iIntValue6;
        } else {
            f = 1.0f;
        }
        simpleDraweeView.getLayoutParams().height = (int) (UIUtils.getScreenWidth(getActivity()) * f);
        TransitionAnimationHelper.LJ(f2, iIntValue, iIntValue2, iIntValue3, iIntValue4, j, new Animator.AnimatorListener() { // from class: X.0LiE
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
                FragmentManager supportFragmentManager = this.a.getActivity().getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                if (!supportFragmentManager.isStateSaved()) {
                    anonymousClass1463.LLLLIILL(this.a.getDetailFeedContext().LJJIL());
                } else {
                    this.a.getActivity().finish();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                FragmentManager supportFragmentManager = this.a.getActivity().getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                if (!supportFragmentManager.isStateSaved()) {
                    anonymousClass1463.LLLLIILL(this.a.getDetailFeedContext().LJJIL());
                    if (ABManager.getInstance().getBooleanValue(true, "ec_mall_video_card_enter_detail_loading_enable", 31744, false)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._4gh_res_0x7f0ac5b0).setVisibility(0);
                        return;
                    }
                    return;
                }
                this.a.getActivity().finish();
            }
        }, getActivity(), frameLayoutC0, null, imageViewLIZLLL2, imageViewLIZLLL);
        return true;
    }
}
