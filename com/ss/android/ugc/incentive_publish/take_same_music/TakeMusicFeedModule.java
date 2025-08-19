package com.ss.android.ugc.incentive_publish.take_same_music;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes19.dex */
public final class TakeMusicFeedModule extends FeedBottomActionClientModule {
    public final TakeMusicPresenter c = new TakeMusicPresenter();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d14da;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TakeMusicFeedModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 7900;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }
}
