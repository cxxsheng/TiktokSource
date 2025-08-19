package com.ss.android.ugc.aweme.feed.quick.uimodule;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomRewardPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.BottomActionViewPriority;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes33.dex */
public final class FeedBottomRewardModule extends FeedBottomActionClientModule {
    public final FeedBottomRewardPresenter c = new FeedBottomRewardPresenter();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d09b2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomRewardModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        int i = BottomActionViewPriority.LIZ;
        return BottomActionViewPriority.LIZJ;
    }
}
