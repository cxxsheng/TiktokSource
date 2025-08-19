package com.bytedance.android.shopping.store.hybridproduct.module;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.product.module.ECProductCardModule;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopSlcProductCardGroupPresenter;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSlicedProductCardPresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopSlcProductCardModule extends ECProductCardModule {
    public final ECStoreViewModel b;
    public final SlcTemplateViewInfo c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ShopSlcProductCardModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            ECShopSlcProductCardGroupPresenter eCShopSlcProductCardGroupPresenter = new ECShopSlcProductCardGroupPresenter(fragment, this.b);
            eCShopSlcProductCardGroupPresenter.LLJJL(new ShopSlicedProductCardPresenter(fragment, this.c, this.b));
            return eCShopSlcProductCardGroupPresenter;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopSlcProductCardModule(Fragment fragment, ViewGroup itemView, ECStoreViewModel storeViewModel, SlcTemplateViewInfo slcTemplateViewInfo) {
        super(itemView);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.b = storeViewModel;
        this.c = slcTemplateViewInfo;
    }
}
