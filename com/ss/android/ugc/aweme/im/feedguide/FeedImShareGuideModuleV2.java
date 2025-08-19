package com.ss.android.ugc.aweme.im.feedguide;

import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes31.dex */
public final class FeedImShareGuideModuleV2 extends FeedImShareGuideModule {
    public final FeedImShareGuidePresenterV2 d = new FeedImShareGuidePresenterV2();

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedImShareGuideModuleV2";
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideModule, com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.d;
    }
}
