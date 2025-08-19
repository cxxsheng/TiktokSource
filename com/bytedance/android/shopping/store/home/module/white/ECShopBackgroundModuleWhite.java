package com.bytedance.android.shopping.store.home.module.white;

import X.C601190NbG;
import X.C601200NbH;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.api.ShopType;
import com.bytedance.android.shopping.store.home.module.ECShopBaseModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes7.dex */
public final class ECShopBackgroundModuleWhite extends ECShopBaseModule {
    public final int c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopBackgroundModuleWhite";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (this.c == ShopType.RED_MAN.getType()) {
            return new C601200NbH(this.a);
        }
        return new C601190NbG(this.a);
    }

    @Override // com.bytedance.android.shopping.store.home.module.ECShopBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ(R.layout.__res_0x7f0d0e4d, null);
    }

    public ECShopBackgroundModuleWhite(Fragment fragment, int i) {
        super(R.id.g8p, fragment);
        this.c = i;
    }
}
