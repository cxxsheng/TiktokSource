package com.bytedance.android.shopping.store.hybridproduct.holder.creator;

import X.C0NO8;
import X.C0NQ9;
import X.C0NQB;
import X.C605070NhW;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopSortBarAndFilterModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECShopHybridHolderFactory$windowHolderCreators$1 extends FunctionReferenceImpl implements Function5<Fragment, ViewGroup, C605070NhW, ECShopHybridProductViewModel, ECStoreViewModel, C0NQB> {
    public ECShopHybridHolderFactory$windowHolderCreators$1(Object obj) {
        super(5, obj, C0NQ9.class, "makeHolder", "makeHolder(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;Lcom/bytedance/android/ec/store/common/typeddata/TypedDataCache;Lcom/bytedance/android/shopping/store/hybridproduct/ECShopHybridProductViewModel;Lcom/bytedance/android/shopping/store/viewmodel/ECStoreViewModel;)Lcom/bytedance/android/shopping/store/hybridproduct/holder/ECShopSortBarAndFilterHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public final C0NQB invoke(Fragment p0, ViewGroup p1, C605070NhW p2, ECShopHybridProductViewModel p3, ECStoreViewModel p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        Intrinsics.checkNotNullParameter(p4, "p4");
        this.receiver.getClass();
        Context contextRequireContext = p0.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        QUIManager qUIManager = new QUIManager();
        View view$default = IAsyncInflater.DefaultImpls.getView$default(ShoppingAsyncInflater.Companion.get(contextRequireContext), R.layout.__res_0x7f0d0e7d, null, false, 4, null);
        Intrinsics.checkNotNull(view$default, "null cannot be cast to non-null type android.view.ViewGroup");
        C0NO8.LIZ(qUIManager, new ECShopSortBarAndFilterModule((ViewGroup) view$default, p4), contextRequireContext, p0);
        return new C0NQB(qUIManager, qUIManager.rootView(), p3, p4);
    }
}
