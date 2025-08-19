package com.ss.android.ugc.aweme.feed.quick.uimodule.poi;

import X.C1674790tZi;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.poi.FeedPoiSpuCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBasePoiCardModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedPoiSpuCardModule extends FeedBasePoiCardModule<FeedPoiSpuCardPresenter> {
    public final FeedPoiSpuCardPresenter a = new FeedPoiSpuCardPresenter();

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPoiSpuCardModule";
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
        return C1674790tZi.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        PoiStruct poiStruct;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        String spuCardLynxUrl = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (poiStruct = aweme.getPoiStruct()) != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null) {
            spuCardLynxUrl = poiItemExtStruct.getSpuCardLynxUrl();
        }
        if (TextUtils.isEmpty(spuCardLynxUrl)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBasePoiCardModule
    public final void LJIIZILJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d099c, viewGroup);
    }
}
