package com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds;

import X.C1684710tpi;
import X.C1694220u53;
import X.C960790b06;
import X.C960800b07;
import X.InterfaceC1685090tqK;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedLVideoAdsBlurCoverPresenter extends AbsLVideoAdsPaymentPresenter {
    public SmartImageView E;
    public boolean F;
    public float G = -1.0f;
    public final CompositeDisposable H = new CompositeDisposable();

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1348700l5l
    public final void LJJIZ() {
        super.LJJIZ();
        LJJJJLI("onAsyncUnBind");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 802));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter
    public final void LJJJJ() {
        super.LJJJJ();
        this.G = -1.0f;
        InterfaceC1685090tqK interfaceC1685090tqKLJJJJZ = LJJJJZ();
        if (interfaceC1685090tqKLJJJJZ != null) {
            interfaceC1685090tqKLJJJJZ.LJIL(this.E);
        }
    }

    public final void LJJJLL() {
        this.F = false;
        SmartImageView smartImageView = this.E;
        if (smartImageView != null && smartImageView.getVisibility() == 0) {
            LJJJJLI("hideBlockView");
            SmartImageView smartImageView2 = this.E;
            if (smartImageView2 != null) {
                ViewExtensionsKt.makeGone(smartImageView2);
            }
            SmartImageView smartImageView3 = this.E;
            if (smartImageView3 != null) {
                smartImageView3.setBackground(null);
            }
            this.G = -1.0f;
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJFF(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJJJJLI("onHasFullRight");
        LJJJLL();
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJII(C960790b06 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJJJJLI("onAdAwardTiming");
        LJJJLL();
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.v) {
            return;
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 803));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJIILIIL(C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            LJJJJLI("onBlockShow currentProgress:" + this.G + ", generateBlurBlockView");
            this.G = params.LIZJ;
            this.F = true;
            SmartImageView smartImageView = this.E;
            if (smartImageView != null) {
                TimonTransmit.android_view_View_post(smartImageView, new FeedLVideoAdsBlurCoverPresenter$generateBlurBlockView$1(this, 2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.qp.lvi4.fee281", "onPreviewEnd", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        super.LJJIL(view, videoItemParams);
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS558S0200000_33(this, view, 74));
    }
}
