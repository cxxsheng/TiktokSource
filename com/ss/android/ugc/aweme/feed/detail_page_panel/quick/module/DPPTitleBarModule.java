package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedEnableFollowAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPFollowTitleBarPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPSCTitleBarPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes20.dex */
public final class DPPTitleBarModule extends DetailPagePanelAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPTitleBarModule";
    }

    public DPPTitleBarModule() {
        super(R.id.ggz);
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        if (DetailPagePanelC2FeedEnableFollowAB.LIZ()) {
            qGroupPresenter2.add(new DPPFollowTitleBarPresenter());
            return qGroupPresenter2;
        }
        qGroupPresenter2.add(new DPPSCTitleBarPresenter());
        return qGroupPresenter2;
    }
}
