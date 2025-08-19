package com.ss.android.ugc.aweme.playlet.payment.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PlayletPaymentModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PlayletPaymentModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean isOnly(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        Aweme aweme2;
        if (!(qModel instanceof VideoItemParams) || (aweme = (videoItemParams = (VideoItemParams) qModel).getAweme()) == null || !aweme.isSeriesAweme() || (aweme2 = videoItemParams.getAweme()) == null || !aweme2.isNotPaidSeries()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        Aweme aweme2;
        if ((qModel instanceof VideoItemParams) && (aweme = (videoItemParams = (VideoItemParams) qModel).getAweme()) != null && aweme.isSeriesAweme() && (aweme2 = videoItemParams.getAweme()) != null && aweme2.isNotPaidSeries()) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d2836);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
