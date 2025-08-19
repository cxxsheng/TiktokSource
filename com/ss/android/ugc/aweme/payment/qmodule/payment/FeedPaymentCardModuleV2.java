package com.ss.android.ugc.aweme.payment.qmodule.payment;

import X.C0V4J;
import X.C1692680u2Z;
import X.C1693080u3D;
import X.InterfaceC1691740u13;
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
import com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentCardPresenterV2;
import com.ss.android.ugc.aweme.payment.repurchase.bottom.IAPRePurchaseBtnModule;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedPaymentCardModuleV2 extends QUIModule {
    public final FeedPaymentCardPresenterV2 a;
    public final QGroupPresenter2 b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "FEED_LEFT_CLEAR_AREA";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPaymentCardModuleV2";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        QUIModule[] qUIModuleArr = new QUIModule[2];
        qUIModuleArr[0] = new IAPRePurchaseBtnModule(R.id.v3b, "payment_card");
        FeedPaymentCardPresenterV2 feedPaymentCardPresenterV2 = this.a;
        if (!(feedPaymentCardPresenterV2 instanceof InterfaceC1691740u13)) {
            feedPaymentCardPresenterV2 = null;
        }
        qUIModuleArr[1] = new FeedPaymentCard2BtnSubModule(feedPaymentCardPresenterV2);
        return CollectionsKt__CollectionsKt.listOf((Object[]) qUIModuleArr);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        EntertainmentProductStruct entertainmentProductStruct;
        String str;
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() == null || C1692680u2Z.LIZ(videoItemParams)) {
                return 8;
            }
            PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
            if (!paymentStatusUtils.isPaymentDisable(videoItemParams.getAweme()) && videoItemParams.getAweme().entertainmentProductInfo != null && (entertainmentProductStruct = videoItemParams.getAweme().entertainmentProductInfo) != null && (str = entertainmentProductStruct.title) != null && str.length() != 0 && C1693080u3D.LIZLLL(videoItemParams.getAweme()) && paymentStatusUtils.LJ(videoItemParams.getAweme())) {
                return 0;
            }
        }
        return 8;
    }

    public FeedPaymentCardModuleV2(View view, View view2) {
        super(R.id.ii0);
        FeedPaymentCardPresenterV2 feedPaymentCardPresenterV2 = new FeedPaymentCardPresenterV2(view, view2);
        this.a = feedPaymentCardPresenterV2;
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(feedPaymentCardPresenterV2);
        qGroupPresenter2.add(new C0V4J());
        this.b = qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0983, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
