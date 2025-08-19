package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.reply;

import X.C1333730khc;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes40.dex */
public final class FeedVideoReplyQuickRecordGuideModule extends FeedBottomActionClientModule {
    public final C1333730khc c = new C1333730khc();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d08c3;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedVideoReplyQuickRecordGuideModule";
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
