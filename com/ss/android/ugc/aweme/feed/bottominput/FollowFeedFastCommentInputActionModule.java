package com.ss.android.ugc.aweme.feed.bottominput;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes18.dex */
public final class FollowFeedFastCommentInputActionModule extends FeedBottomActionClientModule {
    public final FollowFeedFastCommentInputPresenter c = new FollowFeedFastCommentInputPresenter();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d04d5;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FollowFeedFastCommentInputActionModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 9250;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }
}
