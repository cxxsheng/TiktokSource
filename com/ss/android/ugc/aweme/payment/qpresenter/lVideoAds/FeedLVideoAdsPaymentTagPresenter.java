package com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds;

import X.C1684710tpi;
import X.C1692470u2E;
import X.C1694220u53;
import X.C16EO;
import X.C555120Lj9;
import X.C960790b06;
import X.C960800b07;
import X.RunnableC1689960tyB;
import Y.ACListenerS40S0100000_2;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.experiment.LongVideoPreviewTagExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.payment.experiment.LongVideoPlusAdsBtnStyleExp;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.FeedLVideoAdsPaymentTagPresenter;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedLVideoAdsPaymentTagPresenter extends AbsLVideoAdsPaymentPresenter {
    public View E;
    public DuxTextView F;

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJI(Long l) {
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter
    public final void LJJJJ() {
        super.LJJJJ();
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1348700l5l
    public final void LJJIZ() {
        super.LJJIZ();
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 812));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter
    public final void LJJJIL() {
        super.LJJJIL();
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 810));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJII(C960790b06 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ < 0) {
            return;
        }
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS558S0200000_33(this, params, 76));
    }

    public static boolean LJJJLL(Aweme aweme) {
        if (((Boolean) LongVideoPreviewTagExperiment.LIZ.getValue()).booleanValue() && C1692470u2E.LJII(aweme) && !PaymentStatusUtils.INSTANCE.isAwemeChargeContent(aweme) && !C1692470u2E.LIZIZ(aweme) && !C1692470u2E.LIZ(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJFF(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C16EO.LJJJJJL(this.u)) {
            this.w.post(new RunnableC1689960tyB(this));
            View view = this.E;
            if (view != null) {
                view.setClickable(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(view, 3338));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJIILIIL(final C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("试看结束 blockType: ");
        sb.append(params.LIZ);
        LJJJJLI(StringBuilderCache.release(sb));
        this.w.post(new Runnable() { // from class: X.0tyA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (params.LIZ == 1) {
                    if (FeedLVideoAdsPaymentTagPresenter.LJJJLL(this.u)) {
                        this.LJJJZ("");
                        return;
                    } else if (params.LIZIZ) {
                        FeedLVideoAdsPaymentTagPresenter feedLVideoAdsPaymentTagPresenter = this;
                        feedLVideoAdsPaymentTagPresenter.LJJJZ(feedLVideoAdsPaymentTagPresenter.getQContext().context().getString(R.string.__res_0x7f111b83));
                        return;
                    } else {
                        this.LJJJZ("");
                        return;
                    }
                }
                FeedLVideoAdsPaymentTagPresenter feedLVideoAdsPaymentTagPresenter2 = this;
                feedLVideoAdsPaymentTagPresenter2.LJJJZ(feedLVideoAdsPaymentTagPresenter2.getQContext().context().getString(R.string.__res_0x7f111b80));
            }
        });
    }

    public final void LJJJZ(String str) {
        View view;
        if (!this.v) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            View view2 = this.E;
            if (view2 != null) {
                ViewExtensionsKt.makeGone(view2);
            }
        } else {
            View view3 = this.E;
            if ((view3 == null || !CJPayKotlinExtensionsKt.isVisible(view3)) && (view = this.E) != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
            }
        }
        DuxTextView duxTextView = this.F;
        if (duxTextView != null) {
            duxTextView.setText(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ < 0) {
            return;
        }
        if (LJJJLL(this.u)) {
            if (LongVideoPlusAdsBtnStyleExp.LIZ() != 3 && LongVideoPlusAdsBtnStyleExp.LIZ() != 5) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (timeUnit.toSeconds(params.LIZ) <= 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(timeUnit.toSeconds(params.LIZ));
                    sb.append("s后即将结束试看");
                    LJJJZ(StringBuilderCache.release(sb));
                }
            } else {
                LJJJZ("");
            }
        } else {
            LJJJZ(getQContext().context().getString(R.string.__res_0x7f111b82, C555120Lj9.LIZ(params.LIZ, Boolean.FALSE)));
        }
        LJJJJLL("试看剩余时间:" + C555120Lj9.LIZ(params.LIZ, Boolean.FALSE) + "  " + params.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        super.LJJIL(view, videoItemParams);
        if (this.u != null && videoItemParams != null && C1692470u2E.LJII(videoItemParams.getAweme())) {
            AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 811));
        }
    }
}
