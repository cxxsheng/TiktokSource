package com.bytedance.android.shopping.store.hybridproduct.module;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.product.module.ECProductCardModule;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSlicedProductCardPresenterV2;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopSlcProductCardModuleV2 extends ECProductCardModule {
    public final ECStoreViewModel b;
    public final SlcTemplateViewInfo c;
    public final LayoutTypes d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ShopSlcProductCardModuleV2";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            QGroupPresenter qGroupPresenter = new QGroupPresenter();
            qGroupPresenter.add(new ShopSlicedProductCardPresenterV2(fragment, this.c, this.d, this.b));
            return qGroupPresenter;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopSlcProductCardModuleV2(ViewGroup itemView, ECStoreViewModel storeViewModel, SlcTemplateViewInfo slcTemplateViewInfo, LayoutTypes layoutTypes) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        Intrinsics.checkNotNullParameter(layoutTypes, "layoutTypes");
        this.b = storeViewModel;
        this.c = slcTemplateViewInfo;
        this.d = layoutTypes;
    }
}
