package com.bytedance.android.shopping.store.hybridproduct.module;

import X.C0NNH;
import X.C597870NQg;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.product.module.ECProductCardModule;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSliceCommonCardPresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopSlcCommonCardModule extends ECProductCardModule {
    public final ECStoreViewModel b;
    public final C597870NQg c;
    public final C0NNH d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopSlcCommonCardModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new ShopSliceCommonCardPresenter(fragment, this.c, this.b, this.d.e);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopSlcCommonCardModule(ViewGroup itemView, ECStoreViewModel storeViewModel, C597870NQg c597870NQg, C0NNH playableProxy) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        Intrinsics.checkNotNullParameter(playableProxy, "playableProxy");
        this.b = storeViewModel;
        this.c = c597870NQg;
        this.d = playableProxy;
    }
}
