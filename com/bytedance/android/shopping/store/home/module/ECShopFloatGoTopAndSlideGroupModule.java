package com.bytedance.android.shopping.store.home.module;

import X.C601140NbB;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class ECShopFloatGoTopAndSlideGroupModule extends ECShopBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopFloatGoTopAndSlideGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C601140NbB(this.a);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ECShopFloatGoTopModule(this.a));
        arrayList.add(new ECShopSlideHintModule(this.a));
        return arrayList;
    }

    public ECShopFloatGoTopAndSlideGroupModule(Fragment fragment) {
        super(R.id.g88, fragment);
    }

    @Override // com.bytedance.android.shopping.store.home.module.ECShopBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        View viewLJIJ = LJIJ(R.layout.__res_0x7f0d0e53, null);
        viewLJIJ.setVisibility(0);
        return viewLJIJ;
    }
}
