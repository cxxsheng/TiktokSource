package defpackage;

import X.C598160NRj;
import X.ViewOnClickListenerC600080NYt;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.module.ECShopBaseModule;
import com.bytedance.android.shopping.store.home.module.ECShopSliceTopInfoModule;
import com.bytedance.android.shopping.store.home.module.ECShopTopInfoModule;
import com.bytedance.android.shopping.store.home.presenter.ECShopTopBarBackPresenterV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes7.dex */
public final class ECShopTopBarModuleV2 extends ECShopBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopTopBarModuleV2";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ECShopBaseModule[]{new ECShopTopInfoModule(this.a), new ECShopSliceTopInfoModule(this.a)});
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new ECShopTopBarBackPresenterV2(this.a));
        qGroupPresenter.add(new ViewOnClickListenerC600080NYt(this.a));
        qGroupPresenter.add(new C598160NRj(this.a));
        return qGroupPresenter;
    }

    public ECShopTopBarModuleV2(Fragment fragment) {
        super(R.id.g_m, fragment);
    }

    @Override // com.bytedance.android.shopping.store.home.module.ECShopBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ(R.layout.__res_0x7f0d0ec6, null);
    }
}
