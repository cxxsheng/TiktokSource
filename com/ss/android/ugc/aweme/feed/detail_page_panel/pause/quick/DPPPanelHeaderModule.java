package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes20.dex */
public final class DPPPanelHeaderModule extends DetailPagePanelAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPPanelHeaderModule";
    }

    public DPPPanelHeaderModule() {
        super(R.id.s18);
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new DPPPanelHeaderPresenter();
    }
}
