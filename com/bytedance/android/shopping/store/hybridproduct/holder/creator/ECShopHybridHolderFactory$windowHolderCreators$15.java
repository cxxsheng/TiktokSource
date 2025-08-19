package com.bytedance.android.shopping.store.hybridproduct.holder.creator;

import X.C0NQA;
import X.C0NQD;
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
public /* synthetic */ class ECShopHybridHolderFactory$windowHolderCreators$15 extends FunctionReferenceImpl implements Function5<Fragment, ViewGroup, C605070NhW, ECShopHybridProductViewModel, ECStoreViewModel, C0NQD> {
    public ECShopHybridHolderFactory$windowHolderCreators$15(Object obj) {
        super(5, obj, C0NQA.class, "makeSingleHolder", "makeSingleHolder(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;Lcom/bytedance/android/ec/store/common/typeddata/TypedDataCache;Lcom/bytedance/android/shopping/store/hybridproduct/ECShopHybridProductViewModel;Lcom/bytedance/android/shopping/store/viewmodel/ECStoreViewModel;)Lcom/bytedance/android/shopping/store/hybridproduct/holder/ECShopMemberCardHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public final C0NQD invoke(Fragment p0, ViewGroup p1, C605070NhW p2, ECShopHybridProductViewModel p3, ECStoreViewModel p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        Intrinsics.checkNotNullParameter(p4, "p4");
        this.receiver.getClass();
        C0NQA c0nqa = C0NQD.s;
        LayoutTypes layoutTypes = LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE;
        c0nqa.getClass();
        return C0NQA.LIZ(p1, p3, p4, p0, layoutTypes);
    }
}
