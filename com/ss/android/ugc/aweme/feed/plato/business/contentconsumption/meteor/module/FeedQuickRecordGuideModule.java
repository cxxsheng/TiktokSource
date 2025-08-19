package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.module;

import X.C1333750khe;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes40.dex */
public final class FeedQuickRecordGuideModule extends FeedBottomActionClientModule {
    public final C1333750khe c = new C1333750khe();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d08b1;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedQuickRecordGuideModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 9075;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }
}
