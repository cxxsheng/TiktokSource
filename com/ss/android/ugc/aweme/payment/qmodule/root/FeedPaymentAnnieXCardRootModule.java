package com.ss.android.ugc.aweme.payment.qmodule.root;

import X.C1690800tzX;
import X.C1692680u2Z;
import X.C1692800u2l;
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
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.ugc.aweme.ContentChargeStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedPaymentAnnieXCardRootModule extends QUIModule {
    public static final String[] c = {"homepage_hot", "homepage_follow", "homepage_playlet_stream"};
    public final View a;
    public final View b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPaymentAnnieXCardRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QGroupPresenter2();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FeedPaymentAnnieXCardModuleV2(this.a, this.b));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Aweme aweme;
        ContentChargeStruct contentChargeStruct;
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() == null || !C1692680u2Z.LIZ(videoItemParams)) {
                return 8;
            }
            PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
            if (paymentStatusUtils.isPaymentDisable(videoItemParams.getAweme()) || C1693090u3E.LJIIJ(videoItemParams.getAweme())) {
                return 8;
            }
            if ((paymentStatusUtils.LJ(videoItemParams.getAweme()) && paymentStatusUtils.isAwemePreview(videoItemParams.getAweme())) || (C1692800u2l.LJ(videoItemParams.getAweme()) && ((aweme = videoItemParams.getAweme()) == null || (contentChargeStruct = aweme.chargeInfo) == null || !contentChargeStruct.useDemotion))) {
                return 0;
            }
            if (C1693080u3D.LJIILL(videoItemParams.getAweme()) && C1690800tzX.LIZIZ(videoItemParams.getAweme())) {
                return 0;
            }
            if (C1693080u3D.LJIILIIL(videoItemParams.getAweme()) && !C1693090u3E.LJIJI(videoItemParams.getAweme())) {
                return 0;
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d097e, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public FeedPaymentAnnieXCardRootModule(View view, View view2, int i) {
        super(i);
        this.a = view;
        this.b = view2;
    }
}
