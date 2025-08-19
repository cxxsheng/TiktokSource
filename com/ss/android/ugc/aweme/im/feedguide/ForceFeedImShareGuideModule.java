package com.ss.android.ugc.aweme.im.feedguide;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ForceFeedImShareGuideModule extends FeedImShareGuideModule {
    public final ForceFeedImShareGuidePresenter d = new ForceFeedImShareGuidePresenter();

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ForceFeedImShareGuideModule";
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideModule, X.InterfaceC792730UwW
    public final int priority() {
        return 7850;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideModule, com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideModule, com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedActionPriorityModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule, com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPriorityModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        return super.handleConflict(conflictModule, qModel);
    }
}
