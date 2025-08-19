package com.ss.android.ugc.aweme.payment.qmodule.lVideoAds;

import X.C1693090u3E;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.FeedLVideoAdsPaymentCardPresenter;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedLVideoAdsPaymentCardDyLiteModule extends QUIModule {
    public final View a;
    public final View b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "FEED_LEFT_CLEAR_AREA";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedLVideoAdsPaymentCardDyLiteModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedLVideoAdsPaymentCardPresenter(this.a, this.b);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null && !PaymentStatusUtils.INSTANCE.isAwemeChargeContent(videoItemParams.getAweme()) && C1693090u3E.LJIILL(videoItemParams.getAweme())) {
                return 0;
            }
        }
        return 8;
    }

    public FeedLVideoAdsPaymentCardDyLiteModule(View view, View view2) {
        super(R.id.idr);
        this.a = view;
        this.b = view2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0981, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
