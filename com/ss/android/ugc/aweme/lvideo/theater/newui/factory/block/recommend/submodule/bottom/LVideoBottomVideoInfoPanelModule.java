package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom;

import X.C09FN;
import X.C09FO;
import X.C2383509Fm;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.BaseLVRecommendModule;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LVideoBottomVideoInfoPanelModule extends BaseLVRecommendModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LVideoBottomVideoInfoPanelModule";
    }

    public LVideoBottomVideoInfoPanelModule() {
        super(R.id._4ct_res_0x7f0ac51a, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C09FN());
        qGroupPresenter2.add(new BottomEntertainmentCollectPresenter());
        qGroupPresenter2.add(new BottomAppointBtnPresenter());
        qGroupPresenter2.add(new C09FO());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.BaseLVRecommendModule
    public final int LJIIZILJ(C2383509Fm model) {
        Intrinsics.checkNotNullParameter(model, "model");
        EntFeedItemType entFeedItemType = model.a;
        if (entFeedItemType != EntFeedItemType.LONG_VIDEO && entFeedItemType != EntFeedItemType.APPOINT) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2398, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
