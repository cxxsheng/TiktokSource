package com.ss.android.ugc.aweme.payment.repurchase.bottom;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes13.dex */
public final class IAPRePurchaseBottomActionModule extends FeedBottomActionClientModule {
    public final IAPRePurchaseBottomActionPresenter c = new IAPRePurchaseBottomActionPresenter();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 46;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d098a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "IAPRePurchaseBottomActionModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 200600;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsJVMKt.listOf(new IAPRePurchaseBtnModule(R.id.s7u, "feed_bottom"));
    }
}
