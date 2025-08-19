package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.behavior;

import X.C03K3;
import X.C1225190hsY;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.AnimatedConstraintLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* loaded from: classes20.dex */
public final class DPPSysBarColorPresenter extends C1225190hsY {
    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ;
        QArchLiveData<Integer> qArchLiveData;
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData2;
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData3;
        super.LJJJJJL(qModel);
        Fragment fragmentLJJJJLL = LJJJJLL();
        if (fragmentLJJJJLL == null) {
            return;
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData3 = detailPagePanelViewModelLJJJJZ2.b) != null) {
            qArchLiveData3.getValue();
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ3 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ3 != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ3.b) != null) {
            qArchLiveData2.observe(fragmentLJJJJLL, new C03K3(new DPPSysBarColorPresenter$onSyncBind$1(this)));
        }
        AnimatedConstraintLayout animatedConstraintLayout = (AnimatedConstraintLayout) LJJJJLI(R.id.fz8);
        if (animatedConstraintLayout != null && (detailPagePanelViewModelLJJJJZ = LJJJJZ()) != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ.d) != null) {
            qArchLiveData.observe(fragmentLJJJJLL, new C03K3(new ALambdaS888S0100000_4(animatedConstraintLayout, 203)));
        }
    }
}
