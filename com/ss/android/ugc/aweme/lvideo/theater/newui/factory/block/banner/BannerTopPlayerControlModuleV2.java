package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner;

import X.C09IL;
import X.C09J1;
import X.C09J4;
import X.C09J5;
import X.C1689230tx0;
import X.C1689320tx9;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BannerTopPlayerControlModuleV2 extends QUIModule {
    public final LVTPlayerViewModel a;
    public final TheaterDataVM b;
    public final TheaterDynamicDataVM c;
    public final C1689230tx0 d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "BannerTopPlayerControlModuleV2";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C09J4(this.a, this.d));
        qGroupPresenter2.add(new C1689320tx9(this.a, this.b, this.c, this.d));
        final LVTPlayerViewModel lVTPlayerViewModel = this.a;
        qGroupPresenter2.add(new C09J5(lVTPlayerViewModel) { // from class: X.09J3
            @Override // X.C09J5
            public final void U() {
                if (!LVTheaterLargeFontAdaptationExp.LIZ()) {
                    return;
                }
                TextView textView = (TextView) getQuery().find(R.id.n6z).viewNullable();
                if (textView != null) {
                    C1111104Gc.LIZJ(textView, 12.0f);
                }
                TextView textView2 = (TextView) getQuery().find(R.id.n6p).viewNullable();
                if (textView2 != null) {
                    C1111104Gc.LIZJ(textView2, 12.0f);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(lVTPlayerViewModel);
                Intrinsics.checkNotNullParameter(lVTPlayerViewModel, "playerVM");
            }
        });
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        EntItemStruct blockItem;
        EntBannerItemType entBannerItemTypeLIZJ;
        EntBannerItemType entBannerItemTypeLIZJ2;
        if (!(qModel instanceof C09J1) || (blockItem = ((C09J1) qModel).getBlockItem()) == null) {
            return 8;
        }
        EntBannerItemType entBannerItemTypeLIZJ3 = C09IL.LIZJ(blockItem);
        if ((entBannerItemTypeLIZJ3 == null || entBannerItemTypeLIZJ3.getValue() != EntFeedItemType.LONG_VIDEO.getValue()) && (((entBannerItemTypeLIZJ = C09IL.LIZJ(blockItem)) == null || entBannerItemTypeLIZJ.getValue() != EntFeedItemType.APPOINT.getValue()) && ((entBannerItemTypeLIZJ2 = C09IL.LIZJ(blockItem)) == null || entBannerItemTypeLIZJ2.getValue() != EntFeedItemType.SERIES.getValue()))) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2379, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerTopPlayerControlModuleV2(LVTPlayerViewModel playerVM, TheaterDataVM dataVM, TheaterDynamicDataVM dynamicDataVM, C1689230tx0 bannerVM) {
        super(R.id.p_t_res_0x7f0a6c29);
        Intrinsics.checkNotNullParameter(playerVM, "playerVM");
        Intrinsics.checkNotNullParameter(dataVM, "dataVM");
        Intrinsics.checkNotNullParameter(dynamicDataVM, "dynamicDataVM");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        this.a = playerVM;
        this.b = dataVM;
        this.c = dynamicDataVM;
        this.d = bannerVM;
    }
}
