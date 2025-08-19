package com.ss.android.ugc.aweme.longvideoplus.feed.modules;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.manager.FeedBottomBtnManagerModule;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBellowDescTimeModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedDescRootModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPostRootModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedTitleModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoPlusFeedStyleExp;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.CoverLeftRootPresenter;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.DescExpandWithAnimPresenter;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.HistoryReportPresenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CoverLeftRootModule extends QUIModule {
    public final String a;
    public final FeedParam b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CoverLeftRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new CoverLeftRootPresenter());
        qGroupPresenter2.add(new DescExpandWithAnimPresenter());
        qGroupPresenter2.add(new HistoryReportPresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FeedAlbumCoverModule());
        arrayList.add(new FeedTitleModule(R.id.p___res_0x7f0a6c14));
        if (((Boolean) LongVideoPlusFeedStyleExp.LJI.getValue()).booleanValue()) {
            arrayList.add(new FeedLVideoTitleTagModule(R.id.p___res_0x7f0a6c15));
        }
        arrayList.add(new LVideoWrapperVerifyTagModule());
        if (!Intrinsics.areEqual(this.a, "homepage_hot")) {
            arrayList.add(new LVideoWrapperModule(new FeedPostRootModule(), R.id.p_b_res_0x7f0a6c17));
        }
        arrayList.add(new FeedDescRootModule(null, R.id.p_c_res_0x7f0a6c18));
        arrayList.add(new LVideoWrapperModule(new FeedBellowDescTimeModule(), R.id.p___res_0x7f0a6c12));
        arrayList.add(new FeedAlbumTypeDescModule());
        FeedParam feedParam = this.b;
        if (feedParam != null) {
            arrayList.add(new FeedBottomBtnManagerModule(R.id.p_i_res_0x7f0a6c1e, feedParam));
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
        ILongVideoPlusService.LIZ.getClass();
        if (!ILongVideoPlusService.Companion.LIZ().LJJ(videoItemParams.getAweme()) || !((Boolean) LongVideoPlusFeedStyleExp.LJFF.getValue()).booleanValue()) {
            return 8;
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverLeftRootModule(String eventType, FeedParam feedParam) {
        super(R.id.p_j_res_0x7f0a6c1f);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.a = eventType;
        this.b = feedParam;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d22d7);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
