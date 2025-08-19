package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module;

import X.C1225190hsY;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;

/* loaded from: classes20.dex */
public final class DppOptModule extends DetailPagePanelAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DppOptModule";
    }

    public DppOptModule() {
        super(R.id.gf9);
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1225190hsY() { // from class: X.0hsh
            @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJJL(QModel qModel) {
                QArchLiveData<Boolean> qArchLiveData;
                super.LJJJJJL(qModel);
                DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
                if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ.y) != null) {
                    qArchLiveData.postValue(Boolean.TRUE);
                }
            }
        };
    }
}
