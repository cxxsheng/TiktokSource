package com.bytedance.android.shopping.store.home.module.kol;

import X.C0NVV;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.api.ShopType;
import com.bytedance.android.shopping.store.home.module.ECShopBaseModule;
import com.bytedance.android.shopping.store.home.module.white.ECShopInfoFirstModuleWhite;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes7.dex */
public final class ECShopTopBarModuleRed extends ECShopBaseModule {
    public final boolean c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopTopBarModuleRed";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C0NVV(this.a);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsJVMKt.listOf(new ECShopInfoFirstModuleWhite(R.id.g4u, ShopType.RED_MAN.getType(), this.a, this.c));
    }

    @Override // com.bytedance.android.shopping.store.home.module.ECShopBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ(R.layout.__res_0x7f0d0e8c, null);
    }

    public ECShopTopBarModuleRed(Fragment fragment, boolean z) {
        super(R.id.g_m, fragment);
        this.c = z;
    }
}
