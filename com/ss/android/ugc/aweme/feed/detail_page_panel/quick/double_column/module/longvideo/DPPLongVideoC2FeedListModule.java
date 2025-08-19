package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.module.longvideo;

import X.C1225190hsY;
import Y.AObjectS164S0100000_26;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelFeedPreloadCountConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed.DPPLongVideoC2FeedKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DPPLongVideoC2FeedListModule extends DetailPagePanelAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPLongVideoC2FeedListModule";
    }

    public DPPLongVideoC2FeedListModule() {
        super(R.id.gf9);
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C1225190hsY() { // from class: X.0hzk
            @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJJL(QModel qModel) {
                Fragment fragmentLJJJJLL;
                FragmentManager childFragmentManager;
                DetailPagePanelParams detailPagePanelParams;
                DetailPagePanelViewModel detailPagePanelViewModelLLIIJI;
                QArchLiveData<Boolean> qArchLiveData;
                super.LJJJJJL(qModel);
                Fragment fragmentLJJJJLL2 = LJJJJLL();
                if (fragmentLJJJJLL2 == null || !fragmentLJJJJLL2.isAdded() || (fragmentLJJJJLL = LJJJJLL()) == null || (childFragmentManager = fragmentLJJJJLL.getChildFragmentManager()) == null || (detailPagePanelParams = this.q) == null) {
                    return;
                }
                ((C2ComposerImpl) C1231290i2O.LIZ(C2Scene.FEED_RECOMMEND_PAGE, DPPLongVideoC2FeedKt.LIZ(detailPagePanelParams))).LJFF(childFragmentManager, R.id.gf9);
                C1229360hzH.LIZIZ(LJJJJLL());
                if (DetailPagePanelFeedPreloadCountConfig.LIZ() == 0 && (detailPagePanelViewModelLLIIJI = detailPagePanelParams.LLIIJI()) != null && (qArchLiveData = detailPagePanelViewModelLLIIJI.o) != null) {
                    C979103lS.LIZ(qArchLiveData, getQContext().lifecycleOwner(), new AObjectS164S0100000_26(detailPagePanelParams, 4));
                }
            }
        });
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule
    public final int LJIIZILJ(DetailPagePanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (DetailPagePanelProxy.LJIIJJI(params.getAweme())) {
            return 0;
        }
        return 8;
    }
}
