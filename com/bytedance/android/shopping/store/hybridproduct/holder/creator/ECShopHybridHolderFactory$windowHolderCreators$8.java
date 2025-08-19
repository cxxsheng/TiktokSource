package com.bytedance.android.shopping.store.hybridproduct.holder.creator;

import X.C0NQF;
import X.C0NQT;
import X.C605070NhW;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopDymallRecommenModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECShopHybridHolderFactory$windowHolderCreators$8 extends FunctionReferenceImpl implements Function5<Fragment, ViewGroup, C605070NhW, ECShopHybridProductViewModel, ECStoreViewModel, C0NQF> {
    public ECShopHybridHolderFactory$windowHolderCreators$8(Object obj) {
        super(5, obj, C0NQT.class, "makeHolder", "makeHolder(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;Lcom/bytedance/android/ec/store/common/typeddata/TypedDataCache;Lcom/bytedance/android/shopping/store/hybridproduct/ECShopHybridProductViewModel;Lcom/bytedance/android/shopping/store/viewmodel/ECStoreViewModel;)Lcom/bytedance/android/shopping/store/hybridproduct/holder/ECShopRecommendDymallHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public final C0NQF invoke(Fragment p0, ViewGroup p1, C605070NhW p2, ECShopHybridProductViewModel p3, ECStoreViewModel p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        Intrinsics.checkNotNullParameter(p4, "p4");
        this.receiver.getClass();
        QUIManager qUIManager = new QUIManager();
        View viewInflate = LayoutInflater.from(p1.getContext()).inflate(R.layout.__res_0x7f0d0ebb, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.cardview.widget.CardView");
        CardView cardView = (CardView) viewInflate;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cardView, new RecyclerView.LayoutParams(-1, -2));
        ECShopDymallRecommenModule eCShopDymallRecommenModule = new ECShopDymallRecommenModule(cardView);
        Context context = p1.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(eCShopDymallRecommenModule, context, p0);
        View viewRootView = qUIManager.rootView();
        Intrinsics.checkNotNull(viewRootView, "null cannot be cast to non-null type androidx.cardview.widget.CardView");
        return new C0NQF(qUIManager, (CardView) viewRootView, p4);
    }
}
