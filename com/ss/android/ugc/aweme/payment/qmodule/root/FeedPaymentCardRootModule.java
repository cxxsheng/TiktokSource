package com.ss.android.ugc.aweme.payment.qmodule.root;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.qmodule.ads.FeedAdsPaymentCardModuleV2;
import com.ss.android.ugc.aweme.payment.qmodule.lVideoAds.FeedLVideoAdsPaymentCardDyLiteModule;
import com.ss.android.ugc.aweme.payment.qmodule.payment.FeedPaymentCardModuleV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedPaymentCardRootModule extends QUIModule {
    public final View a;
    public final View b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPaymentCardRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QGroupPresenter2();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FeedPaymentCardModuleV2(this.a, this.b));
        arrayList.add(new FeedAdsPaymentCardModuleV2(this.a, this.b));
        arrayList.add(new FeedLVideoAdsPaymentCardDyLiteModule(this.a, this.b));
        return arrayList;
    }

    public FeedPaymentCardRootModule(View view, View view2) {
        super(R.id.ii1);
        this.a = view;
        this.b = view2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0980, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
