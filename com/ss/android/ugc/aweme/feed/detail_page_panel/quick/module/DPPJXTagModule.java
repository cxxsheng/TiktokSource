package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module;

import X.C20276414Fj;
import X.C20276514Fk;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPJXBrandExposePresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DPPJXTagModule extends DetailPagePanelAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean asyncUIOperated() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPJXTagModule";
    }

    public DPPJXTagModule() {
        super(R.id.oa6);
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C20276414Fj());
        if (JXBrandExposeServiceImpl.LJ().isEnable()) {
            qGroupPresenter2.add(new DPPJXBrandExposePresenter());
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule
    public final int LJIIZILJ(DetailPagePanelParams params) {
        String eventType;
        Intrinsics.checkNotNullParameter(params, "params");
        FeedParam feedParamLJJ = params.LJJ();
        if (feedParamLJJ != null) {
            eventType = feedParamLJJ.getEventType();
        } else {
            eventType = null;
        }
        if (!Intrinsics.areEqual("homepage_mediumvideo", eventType) || !C20276514Fk.LIZIZ(params.getAweme().getFeedLabelCandidate())) {
            return 8;
        }
        return 0;
    }
}
