package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse;

import X.C1178504cW;
import X.C1225190hsY;
import X.C957203hv;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.FixedNestedScrollView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DPPAIParseContentPresenter extends C1225190hsY {
    public AIParseContentContainer s;

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        DetailPagePanelParams detailPagePanelParams;
        QArchLiveData<Pair<Float, Float>> qArchLiveData;
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData2;
        super.LJJJJJL(qModel);
        if (LJJIZ().getAweme() != null && (detailPagePanelParams = this.q) != null && !C957203hv.LIZ(detailPagePanelParams)) {
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ.b) != null) {
                qArchLiveData2.observe(getQContext().lifecycleOwner(), new C1178504cW(new ALambdaS910S0100000_26(this, 156)));
            }
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ2.i) != null) {
                qArchLiveData.observe(getQContext().lifecycleOwner(), new C1178504cW(new ALambdaS910S0100000_26(this, 157)));
            }
        }
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        DetailPagePanelParams detailPagePanelParams;
        SearchExtraStruct searchExtraStruct;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJJIL(view, qModel);
        if (LJJIZ().getAweme() != null && (detailPagePanelParams = this.q) != null && !C957203hv.LIZ(detailPagePanelParams)) {
            this.s = (AIParseContentContainer) getQuery().LJIIJ(R.id._8_res_0x7f0a0675).LJJIJL();
            View viewLJJJJLI = LJJJJLI(R.id.fz8);
            FixedNestedScrollView fixedNestedScrollView = (FixedNestedScrollView) LJJJJLI(R.id.f0a);
            AIParseContentContainer aIParseContentContainer = this.s;
            if (aIParseContentContainer != null) {
                VideoItemParams videoItemParams = LJJIZ();
                DetailPagePanelParams detailPagePanelParams2 = this.q;
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                aIParseContentContainer.a = videoItemParams;
                aIParseContentContainer.b = detailPagePanelParams2;
                aIParseContentContainer.n = viewLJJJJLI;
                aIParseContentContainer.o = fixedNestedScrollView;
                Aweme aweme = videoItemParams.getAweme();
                if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.getGeneralAbstract() != null) {
                    aIParseContentContainer.LJI();
                }
            }
        }
    }
}
