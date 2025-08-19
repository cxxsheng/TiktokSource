package com.ss.android.ugc.aweme.longvideoplus.feed.modules;

import X.AnonymousClass1454;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedMLVideoMidAdsBottomGroupPresenter;
import com.ss.android.ugc.aweme.longvideoplus.settings.MLVideoMidAdsSetting;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeedMLVideoMidAdsBottomGroupModule extends QUIModule {
    public final boolean a;
    public final FeedParam b;
    public final View c;
    public final View d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedMLVideoMidAdsBottomGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedMLVideoMidAdsBottomGroupPresenter(this.d);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        if (!MLVideoMidAdsSetting.LIZ().LIZJ()) {
            arrayList.add(new FeedMLVideoMidAdsCardModule(this.c));
        }
        if (this.a && this.b != null && !MLVideoMidAdsSetting.LIZ().LIZLLL()) {
            arrayList.add(new FeedLVideoMidAdsBtnModule());
        }
        return CollectionsKt___CollectionsKt.filterNotNull(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams == null) {
            return 8;
        }
        if (!AnonymousClass1454.LIZIZ.LJIIJJI(videoItemParams.getAweme(), videoItemParams.getEventType())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d095a);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    public FeedMLVideoMidAdsBottomGroupModule(boolean z, FeedParam feedParam, View view, View view2) {
        super(R.id.ih__res_0x7f0a3ad4);
        this.a = z;
        this.b = feedParam;
        this.c = view;
        this.d = view2;
    }
}
