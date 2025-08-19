package com.ss.android.ugc.aweme.payment.qmodule.ads.submodules;

import X.InterfaceC1691740u13;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.FeedAdsPaymentCardPresenterV2;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.subpresenters.FeedPaymentCard2BtnPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedAdsPaymentCard2btnSubModule extends QUIModule {
    public final InterfaceC1691740u13 a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedAdsPaymentCard2btnSubModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedPaymentCard2BtnPresenter(this.a);
    }

    public FeedAdsPaymentCard2btnSubModule(FeedAdsPaymentCardPresenterV2 feedAdsPaymentCardPresenterV2) {
        super(R.id._3mo_res_0x7f0ac05b);
        this.a = feedAdsPaymentCardPresenterV2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d07cd, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
