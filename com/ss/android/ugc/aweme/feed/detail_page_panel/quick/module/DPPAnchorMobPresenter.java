package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module;

import X.C03K2;
import X.C1225190hsY;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.ALambdaS903S0100000_19;

/* loaded from: classes13.dex */
public final class DPPAnchorMobPresenter extends C1225190hsY {
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        super.LJJJJJL(qModel);
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ.b) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), new C03K2(new ALambdaS903S0100000_19(this, 456)));
        }
    }
}
