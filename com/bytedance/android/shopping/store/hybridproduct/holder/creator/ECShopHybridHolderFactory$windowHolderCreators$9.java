package com.bytedance.android.shopping.store.hybridproduct.holder.creator;

import X.C08N2;
import X.C0NQC;
import X.C0NQS;
import X.C605070NhW;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopRecommendDividerLineModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECShopHybridHolderFactory$windowHolderCreators$9 extends FunctionReferenceImpl implements Function5<Fragment, ViewGroup, C605070NhW, ECShopHybridProductViewModel, ECStoreViewModel, C0NQC> {
    public ECShopHybridHolderFactory$windowHolderCreators$9(Object obj) {
        super(5, obj, C0NQS.class, "makeHolder", "makeHolder(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;Lcom/bytedance/android/ec/store/common/typeddata/TypedDataCache;Lcom/bytedance/android/shopping/store/hybridproduct/ECShopHybridProductViewModel;Lcom/bytedance/android/shopping/store/viewmodel/ECStoreViewModel;)Lcom/bytedance/android/shopping/store/hybridproduct/holder/ECShopRecommendDividerViewHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public final C0NQC invoke(Fragment p0, ViewGroup p1, C605070NhW p2, ECShopHybridProductViewModel p3, ECStoreViewModel p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        Intrinsics.checkNotNullParameter(p4, "p4");
        this.receiver.getClass();
        QUIManager qUIManager = new QUIManager();
        Context context = p1.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECShopRecommendDividerLineModule eCShopRecommendDividerLineModule = new ECShopRecommendDividerLineModule(p0, new C08N2(context));
        Context context2 = p1.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        qUIManager.init(eCShopRecommendDividerLineModule, context2);
        return new C0NQC(qUIManager, qUIManager.rootView(), p4);
    }
}
