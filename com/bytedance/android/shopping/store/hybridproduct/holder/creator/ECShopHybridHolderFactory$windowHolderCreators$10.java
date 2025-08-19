package com.bytedance.android.shopping.store.hybridproduct.holder.creator;

import X.C046P;
import X.C0NQI;
import X.C0NQR;
import X.C605070NhW;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopFooterModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECShopHybridHolderFactory$windowHolderCreators$10 extends FunctionReferenceImpl implements Function5<Fragment, ViewGroup, C605070NhW, ECShopHybridProductViewModel, ECStoreViewModel, C0NQI> {
    public ECShopHybridHolderFactory$windowHolderCreators$10(Object obj) {
        super(5, obj, C0NQR.class, "makeHolder", "makeHolder(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;Lcom/bytedance/android/ec/store/common/typeddata/TypedDataCache;Lcom/bytedance/android/shopping/store/hybridproduct/ECShopHybridProductViewModel;Lcom/bytedance/android/shopping/store/viewmodel/ECStoreViewModel;)Lcom/bytedance/android/shopping/store/hybridproduct/holder/ECShopFooterHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public final C0NQI invoke(Fragment p0, ViewGroup p1, C605070NhW p2, ECShopHybridProductViewModel p3, ECStoreViewModel p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        Intrinsics.checkNotNullParameter(p4, "p4");
        this.receiver.getClass();
        QUIManager qUIManager = new QUIManager();
        Context context = p1.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C046P c046p = new C046P(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c046p, new RecyclerView.LayoutParams(-1, -2));
        ECShopFooterModule eCShopFooterModule = new ECShopFooterModule(c046p);
        Context context2 = p1.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        qUIManager.init(eCShopFooterModule, context2);
        View viewRootView = qUIManager.rootView();
        Intrinsics.checkNotNull(viewRootView, "null cannot be cast to non-null type com.bytedance.android.shopping.store.recommend.widget.ShopBottomDividerView");
        return new C0NQI(qUIManager, (C046P) viewRootView, p4);
    }
}
