package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1349790l7W;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes40.dex */
public final class FeedBottomWatchLaterBtnModule extends FeedBottomActionClientModule {
    public final C1349790l7W c;

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 32;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d09f5;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomWatchLaterBtnModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 100099;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }

    public FeedBottomWatchLaterBtnModule(String str) {
        this.c = new C1349790l7W(str);
    }
}
