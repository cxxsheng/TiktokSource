package com.ss.android.ugc.aweme.feed.quick.uimodule.poi;

import X.C1674790tZi;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.poi.FeedTradeInnerCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBasePoiCardModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.poi.model.PoiFeedDouInnerCardConf;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedTradeInnerCardModuleV1 extends FeedBasePoiCardModule<FeedTradeInnerCardPresenter> {
    public final FeedTradeInnerCardPresenter a = new FeedTradeInnerCardPresenter();

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedTradeInnerCardModuleV1";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBasePoiCardModule
    public final FeedKtAsyncPresenter LJIJ() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBasePoiCardModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C1674790tZi.LIZ.getClass();
        return C1674790tZi.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        FeedParam feedParamLJJ;
        PoiFeedParam poiFeedParam;
        PoiFeedDouInnerCardConf mTradeInnerCardConf;
        super.visibility(qModel);
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (feedParamLJJ = videoItemParams.LJJ()) != null && (poiFeedParam = feedParamLJJ.getPoiFeedParam()) != null && (mTradeInnerCardConf = poiFeedParam.getMTradeInnerCardConf()) != null && Intrinsics.areEqual(mTradeInnerCardConf.getCanCloseCard(), Boolean.TRUE)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBasePoiCardModule
    public final void LJIIZILJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d09d5, viewGroup);
    }
}
