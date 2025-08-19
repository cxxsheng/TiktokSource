package com.ss.android.ugc.aweme.payment.qmodule.root;

import X.C1692470u2E;
import X.C1693080u3D;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.qmodule.FeedBlurCoverModule;
import com.ss.android.ugc.aweme.payment.qmodule.FeedPaymentDeviceOverModule;
import com.ss.android.ugc.aweme.payment.qmodule.ads.FeedAdsPaymentBlockModuleV2;
import com.ss.android.ugc.aweme.payment.qmodule.lVideoAds.FeedLVideoAdsPaymentBlockDyLiteModule;
import com.ss.android.ugc.aweme.payment.qmodule.lVideoAds.FeedLVideoBlurCoverModule;
import com.ss.android.ugc.aweme.payment.qmodule.payment.FeedPaymentBlockModuleV2;
import com.ss.android.ugc.aweme.payment.qpresenter.FeedPaymentMaskLayoutPresenter;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedPaymentMaskRootModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPaymentMaskRootModule";
    }

    public FeedPaymentMaskRootModule() {
        super(R.id.ii4);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new FeedPaymentMaskLayoutPresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FeedBlurCoverModule());
        arrayList.add(new FeedLVideoBlurCoverModule());
        arrayList.add(new FeedPaymentBlockModuleV2());
        arrayList.add(new FeedAdsPaymentBlockModuleV2());
        arrayList.add(new FeedLVideoAdsPaymentBlockDyLiteModule());
        arrayList.add(new FeedPaymentDeviceOverModule());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null) {
                if (PaymentStatusUtils.INSTANCE.isAwemeChargeContent(videoItemParams.getAweme()) || C1692470u2E.LJ(videoItemParams.getAweme()) || C1693080u3D.LJIILL(videoItemParams.getAweme()) || C1692470u2E.LJII(videoItemParams.getAweme()) || C1693080u3D.LJIILJJIL(videoItemParams.getAweme())) {
                    return 0;
                }
                return 8;
            }
            return 8;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0982, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
