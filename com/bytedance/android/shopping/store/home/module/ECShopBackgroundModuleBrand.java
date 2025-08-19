package com.bytedance.android.shopping.store.home.module;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.presenter.ECShopBackgroundPresenterBrand;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes7.dex */
public final class ECShopBackgroundModuleBrand extends ECShopBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopBackgroundModuleBrand";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ECShopBackgroundPresenterBrand(this.a);
    }

    public ECShopBackgroundModuleBrand(Fragment fragment) {
        super(R.id.g8q, fragment);
    }

    @Override // com.bytedance.android.shopping.store.home.module.ECShopBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ(R.layout.__res_0x7f0d0e4c, null);
    }
}
