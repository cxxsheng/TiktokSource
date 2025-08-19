package com.ss.android.ugc.aweme.longvideoplus.feed.modules;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.manager.FeedBottomBtnManagerModule;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoStyleOptExp;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.ControlVisiblePresenter;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.HistoryReportPresenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class NewCoverLeftRootModule extends QUIModule {
    public final FeedParam a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "NewCoverLeftRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new ControlVisiblePresenter());
        qGroupPresenter2.add(new HistoryReportPresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        if (LongVideoStyleOptExp.LIZIZ()) {
            arrayList.add(new FeedAlbumCoverModule());
        }
        arrayList.add(new LongPlusFeedTitleModule());
        arrayList.add(new FeedAlbumTypeDescModule());
        FeedParam feedParam = this.a;
        if (feedParam != null) {
            arrayList.add(new FeedBottomBtnManagerModule(R.id.p_i_res_0x7f0a6c1e, feedParam));
        }
        arrayList.add(new FeedBottomDescModule());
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
        if (!ILongVideoPlusService.Companion.LIZ().LJJ(videoItemParams.getAweme()) || !LongVideoStyleOptExp.LIZ()) {
            return 8;
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewCoverLeftRootModule(String eventType, FeedParam feedParam) {
        super(R.id.p_j_res_0x7f0a6c1f);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.a = feedParam;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d22dc);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
