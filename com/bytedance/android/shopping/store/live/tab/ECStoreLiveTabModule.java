package com.bytedance.android.shopping.store.live.tab;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.live.viewmodel.ECShopLiveTabViewModel;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECStoreLiveTabModule extends QUIModule {
    public final ECStoreViewModel a;
    public final ECShopLiveTabViewModel b;
    public final View c;
    public final ECStoreLiveContainerFragment d;
    public final StoreTabConfig e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECStoreLiveTabModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ECStoreLiveTabPresenter(this.d, this.a, this.b, this.e);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECStoreLiveTabModule(ECStoreViewModel storeViewModel, ECShopLiveTabViewModel liveTabViewModel, View rootView, ECStoreLiveContainerFragment fragment, StoreTabConfig storeTabConfig) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        Intrinsics.checkNotNullParameter(liveTabViewModel, "liveTabViewModel");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = storeViewModel;
        this.b = liveTabViewModel;
        this.c = rootView;
        this.d = fragment;
        this.e = storeTabConfig;
    }
}
