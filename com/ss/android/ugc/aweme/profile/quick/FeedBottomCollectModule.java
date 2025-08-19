package com.ss.android.ugc.aweme.profile.quick;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.profile.quick.presenter.ProfileFeedBottomCollectPresenter;

/* loaded from: classes33.dex */
public final class FeedBottomCollectModule extends FeedBottomActionClientModule {
    public final ProfileFeedBottomCollectPresenter c = new ProfileFeedBottomCollectPresenter();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d2a80;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomCollectModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 860000;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }
}
