package com.bytedance.android.shopping.store.home.module.white;

import X.ViewOnClickListenerC600610NaK;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.api.ShopType;
import com.bytedance.android.shopping.store.home.module.ECShopBaseModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes7.dex */
public final class ECShopInfoFirstModuleWhite extends ECShopBaseModule {
    public final int c;
    public final boolean d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopInfoFirstModuleWhite";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ViewOnClickListenerC600610NaK(this.a);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        if (this.c == ShopType.RED_MAN.getType() && !this.d) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new ECShopInfoFollowModuleWhite(R.id.g4g, this.a));
    }

    @Override // com.bytedance.android.shopping.store.home.module.ECShopBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ(R.layout.__res_0x7f0d0e60, null);
    }

    public ECShopInfoFirstModuleWhite(int i, int i2, Fragment fragment, boolean z) {
        super(i, fragment);
        this.c = i2;
        this.d = z;
    }
}
