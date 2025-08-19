package com.ss.android.ugc.aweme.payment.qmodule.ads;

import X.C0V4J;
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
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.experiment.CloseAdPaymentCardExp;
import com.ss.android.ugc.aweme.payment.experiment.IAAWithStandByPaidWayExperiment;
import com.ss.android.ugc.aweme.payment.qmodule.ads.submodules.FeedAdsPaymentCard2btnSubModule;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.FeedAdsPaymentCardPresenterV2;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.EntertainmentVideoPaidWay;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedAdsPaymentCardModuleV2 extends QUIModule {
    public final View a;
    public final View b;
    public final FeedAdsPaymentCardPresenterV2 c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "FEED_LEFT_CLEAR_AREA";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedAdsPaymentCardModuleV2";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsJVMKt.listOf(new FeedAdsPaymentCard2btnSubModule(this.c));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(this.c);
        qGroupPresenter2.add(new C0V4J());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        EntertainmentProductStruct entertainmentProductStruct;
        String str;
        List<EntertainmentButtonInfo> list;
        Aweme aweme;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list2;
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null && !C1692680u2Z.LIZ(videoItemParams) && !PaymentStatusUtils.INSTANCE.isAwemeChargeContent(videoItemParams.getAweme()) && videoItemParams.getAweme().entertainmentProductInfo != null && (entertainmentProductStruct = videoItemParams.getAweme().entertainmentProductInfo) != null && (str = entertainmentProductStruct.title) != null && str.length() != 0) {
                EntertainmentVideoPaidWay entertainmentVideoPaidWay = videoItemParams.getAweme().entertainmentVideoPaidWay;
                if (entertainmentVideoPaidWay != null && entertainmentVideoPaidWay.enableUseNewEntData) {
                    EntertainmentUIConfig entertainmentUIConfig2 = videoItemParams.getAweme().entertainmentUiConfig;
                    if (entertainmentUIConfig2 == null || entertainmentUIConfig2.blockCardInfo == null) {
                        return 8;
                    }
                } else {
                    EntertainmentUIConfig entertainmentUIConfig3 = videoItemParams.getAweme().entertainmentUiConfig;
                    if (entertainmentUIConfig3 == null || (list = entertainmentUIConfig3.blockCardButtons) == null || list.isEmpty()) {
                        return 8;
                    }
                }
                if (((Boolean) CloseAdPaymentCardExp.LIZ.getValue()).booleanValue() && (aweme = videoItemParams.getAweme()) != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig.blockCardButtons) != null) {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((EntertainmentButtonInfo) next).type == CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue()) {
                            if (next != null) {
                                return 8;
                            }
                        }
                    }
                }
                if (C1693090u3E.LJJ(videoItemParams.getAweme()) || C1693090u3E.LJFF(videoItemParams.getAweme()) || C1693090u3E.LJIJJLI(videoItemParams.getAweme())) {
                    return 8;
                }
                if (IAAWithStandByPaidWayExperiment.LIZIZ() && C1692470u2E.LIZJ(videoItemParams.getAweme())) {
                    return 8;
                }
                Aweme aweme2 = videoItemParams.getAweme();
                if ((aweme2 != null && C1693090u3E.LJIILIIL(aweme2)) || C1692470u2E.LJ(videoItemParams.getAweme()) || C1693080u3D.LJIILL(videoItemParams.getAweme()) || C1693080u3D.LJIILJJIL(videoItemParams.getAweme())) {
                    return 0;
                }
            }
        }
        return 8;
    }

    public FeedAdsPaymentCardModuleV2(View view, View view2) {
        super(R.id.idr);
        this.a = view;
        this.b = view2;
        this.c = new FeedAdsPaymentCardPresenterV2(view, view2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d097a, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
