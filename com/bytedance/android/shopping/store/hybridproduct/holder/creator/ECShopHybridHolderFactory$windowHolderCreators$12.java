package com.bytedance.android.shopping.store.hybridproduct.holder.creator;

import X.C0NQG;
import X.C0NQQ;
import X.C605070NhW;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECShopHybridHolderFactory$windowHolderCreators$12 extends FunctionReferenceImpl implements Function5<Fragment, ViewGroup, C605070NhW, ECShopHybridProductViewModel, ECStoreViewModel, C0NQG> {
    public ECShopHybridHolderFactory$windowHolderCreators$12(Object obj) {
        super(5, obj, C0NQQ.class, "makeHolder", "makeHolder(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;Lcom/bytedance/android/ec/store/common/typeddata/TypedDataCache;Lcom/bytedance/android/shopping/store/hybridproduct/ECShopHybridProductViewModel;Lcom/bytedance/android/shopping/store/viewmodel/ECStoreViewModel;)Lcom/bytedance/android/shopping/store/hybridproduct/holder/ECShopEndHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public final C0NQG invoke(Fragment p0, ViewGroup p1, C605070NhW p2, ECShopHybridProductViewModel p3, ECStoreViewModel p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        Intrinsics.checkNotNullParameter(p4, "p4");
        this.receiver.getClass();
        View view = new View(p0.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new RecyclerView.LayoutParams(-1, ExtensionsKt.getDp(0)));
        return new C0NQG(view, p4);
    }
}
