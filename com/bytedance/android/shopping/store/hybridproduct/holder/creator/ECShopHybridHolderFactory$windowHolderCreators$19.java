package com.bytedance.android.shopping.store.hybridproduct.holder.creator;

import X.C597820NQb;
import X.C597840NQd;
import X.C605070NhW;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECShopHybridHolderFactory$windowHolderCreators$19 extends FunctionReferenceImpl implements Function5<Fragment, ViewGroup, C605070NhW, ECShopHybridProductViewModel, ECStoreViewModel, C597820NQb> {
    public ECShopHybridHolderFactory$windowHolderCreators$19(Object obj) {
        super(5, obj, C597840NQd.class, "makeSingleHolder", "makeSingleHolder(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;Lcom/bytedance/android/ec/store/common/typeddata/TypedDataCache;Lcom/bytedance/android/shopping/store/hybridproduct/ECShopHybridProductViewModel;Lcom/bytedance/android/shopping/store/viewmodel/ECStoreViewModel;)Lcom/bytedance/android/shopping/store/hybridproduct/holder/ECShopSlcProductCardHolderV2;", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public final C597820NQb invoke(Fragment p0, ViewGroup p1, C605070NhW p2, ECShopHybridProductViewModel p3, ECStoreViewModel p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        Intrinsics.checkNotNullParameter(p4, "p4");
        this.receiver.getClass();
        return C597840NQd.LIZ(p0, p1, p4, LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE);
    }
}
