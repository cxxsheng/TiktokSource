package com.ss.android.ugc.aweme.feed.plato.business.pad.continue_play;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.presenter.PadContinuePlayToastPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes18.dex */
public final class ContinuePlayToastModule extends FeedBottomActionClientModule {
    public final PadContinuePlayToastPresenter c = new PadContinuePlayToastPresenter();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 19;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d0828;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ContinuePlayToastModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return -6001;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }
}
