package com.ss.android.ugc.aweme.feed.uimodule;

import X.C1035710cww;
import X.C1035740cwz;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBasePoiCardModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedPoiKeyUserGuideCardModule extends FeedBasePoiCardModule<C1035710cww> {
    public final C1035710cww a = new C1035710cww();

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPoiKeyUserGuideCardModule";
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
        return 5;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && C1035740cwz.LIZ(aweme)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBasePoiCardModule
    public final void LJIIZILJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d099b, viewGroup);
    }
}
