package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeActivityErrorModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeActivityErrorModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public LandscapeActivityErrorModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new LandscapeActivityBasePresenter() { // from class: X.09A9
            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
            public final void Z() {
                getView().setVisibility(8);
                getQuery().find(R.id.cc5).clickListener(new ACListenerS40S0100000_2(this, 3079));
                V().q.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 152));
                U().u.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 153));
                getQuery().find(R.id.mq__res_0x7f0a55e2).clickListener(new ACListenerS40S0100000_2(this, 3080));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d22f0, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
