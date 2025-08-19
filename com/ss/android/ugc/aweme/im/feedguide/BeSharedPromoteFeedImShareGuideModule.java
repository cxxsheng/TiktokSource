package com.ss.android.ugc.aweme.im.feedguide;

import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.Deprecated;

@Deprecated(message = "新增FeedImShareGuideModuleV2后，这个Module被收敛进去了")
/* loaded from: classes31.dex */
public final class BeSharedPromoteFeedImShareGuideModule extends FeedImShareGuideModule {
    public final BeSharedPromoteFeedImShareGuidePresenter d = new BeSharedPromoteFeedImShareGuidePresenter();

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "BeSharedPromoteFeedImShareGuideModule";
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideModule, com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.d;
    }
}
