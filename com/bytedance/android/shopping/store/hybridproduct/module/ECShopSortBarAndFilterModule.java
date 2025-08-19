package com.bytedance.android.shopping.store.hybridproduct.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopSortBarAndFilterModule extends QUIModule {
    public final ViewGroup a;
    public final ECStoreViewModel b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopSortBarAndFilterModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        final Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            final ECStoreViewModel eCStoreViewModel = this.b;
            qGroupPresenter.add(new ECShopBasePresenter(fragment, eCStoreViewModel) { // from class: X.0NOC
                public final ECStoreViewModel r;

                @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                public final void onBind(QModel qModel) {
                    View viewLIZ;
                    if (Intrinsics.areEqual(this.r.n.getValue(), Boolean.TRUE) && (viewLIZ = C0NMO.LIZ(getQuery().find(R.id.ix__res_0x7f0a3d50))) != null) {
                        viewLIZ.setPadding(0, 0, 0, 0);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "frgment");
                    Intrinsics.checkNotNullParameter(eCStoreViewModel, "storeViewModel");
                    this.r = eCStoreViewModel;
                }
            });
        }
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ECStoreViewModel eCStoreViewModel = this.b;
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECStoreViewModel eCStoreViewModel2 = this.b;
        Context context2 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new ECShopHorizonSortBarModule(eCStoreViewModel, IAsyncInflater.DefaultImpls.getView$default(companion.get(context), R.layout.__res_0x7f0d349c, this.a, false, 4, null)), new ECShopDiscountFilterModule(eCStoreViewModel2, IAsyncInflater.DefaultImpls.getView$default(companion.get(context2), R.layout.__res_0x7f0d3590, null, false, 6, null))});
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopSortBarAndFilterModule(ViewGroup rootView, ECStoreViewModel storeViewModel) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.a = rootView;
        this.b = storeViewModel;
    }
}
