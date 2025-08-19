package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C21597019Xh;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.quick.uimodule.FeedAnchorModule;

/* loaded from: classes13.dex */
public final class VideoDescMaskLayerAnchor extends FeedAnchorModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VideoDescMaskLayerAnchor";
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
        qGroupPresenter.add(new VideoDescMaskLayerAnchorPresenter());
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.quick.uimodule.FeedAnchorModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        return super.LJJ(qModel);
    }
}
