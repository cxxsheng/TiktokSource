package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1225190hsY;
import X.C16ZJ;
import X.C21597019Xh;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.quick.uimodule.FeedAnchorModule;

/* loaded from: classes13.dex */
public final class DetailPagePanelAnchorModule extends FeedAnchorModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DetailPagePanelAnchorModule";
    }

    @Override // com.ss.android.ugc.aweme.quick.uimodule.FeedAnchorModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final QUIModuleBusinessScene LJIJ() {
        return QUIModuleBusinessScene.FEED_LAYER_MASK;
    }

    @Override // com.ss.android.ugc.aweme.quick.uimodule.FeedAnchorModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        C21597019Xh c21597019Xh = this.b;
        if (c21597019Xh != null) {
            qGroupPresenter.add(c21597019Xh);
        }
        qGroupPresenter.add(new C1225190hsY() { // from class: X.0Vrp
            @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJJL(QModel qModel) {
                super.LJJJJJL(qModel);
            }
        });
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.quick.uimodule.FeedAnchorModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        VideoItemParams videoItemParams;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            Fragment fragment = videoItemParams.fragment;
            if (fragment != null && fragment.getContext() != null) {
                if (C16ZJ.LIZJ(videoItemParams.getAweme()) || C16ZJ.LIZLLL(videoItemParams.getAweme()) || C16ZJ.LIZIZ(videoItemParams.getAweme())) {
                    return 0;
                }
                return 8;
            }
            return 8;
        }
        return super.LJJ(qModel);
    }
}
