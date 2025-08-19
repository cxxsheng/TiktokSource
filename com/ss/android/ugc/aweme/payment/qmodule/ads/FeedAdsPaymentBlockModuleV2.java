package com.ss.android.ugc.aweme.payment.qmodule.ads;

import X.C1692470u2E;
import X.C1692680u2Z;
import X.C1693080u3D;
import X.C1693090u3E;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.FeedAdsPaymentBlockPresenterV2;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedAdsPaymentBlockModuleV2 extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedAdsPaymentBlockModuleV2";
    }

    public FeedAdsPaymentBlockModuleV2() {
        super(R.id.s6l);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedAdsPaymentBlockPresenterV2();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Aweme aweme;
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() == null || C1692680u2Z.LIZ(videoItemParams) || PaymentStatusUtils.INSTANCE.isAwemeChargeContent(videoItemParams.getAweme())) {
                return 8;
            }
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 != null && C1693090u3E.LJIILIIL(aweme2)) {
                return 0;
            }
            if (C1693090u3E.LJJ(videoItemParams.getAweme()) || C1693090u3E.LJFF(videoItemParams.getAweme()) || C1693090u3E.LJIJJLI(videoItemParams.getAweme()) || ((aweme = videoItemParams.getAweme()) != null && C1693090u3E.LJIJI(aweme))) {
                return 8;
            }
            if (C1692470u2E.LJ(videoItemParams.getAweme()) || C1693080u3D.LJIILL(videoItemParams.getAweme()) || C1693080u3D.LJIILJJIL(videoItemParams.getAweme())) {
                return 0;
            }
            Aweme aweme3 = videoItemParams.getAweme();
            if (aweme3 != null && C1693080u3D.LJIILIIL(aweme3)) {
                return 0;
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d097f, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
