package com.ss.android.ugc.aweme.following.fans.module;

import X.C1066660dkr;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes18.dex */
public final class FansToolsPostActionModule extends FeedBottomActionClientModule {
    public final C1066660dkr c = new C1066660dkr();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d11fa;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FansToolsPostActionModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 9055;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }
}
