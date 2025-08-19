package com.bytedance.android.shopping.store.hybridproduct.holder.creator;

import X.C0NNH;
import X.C0NO8;
import X.C0NQY;
import X.C597810NQa;
import X.C597870NQg;
import X.C605070NhW;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopSlcCommonCardModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECShopHybridHolderFactory$windowHolderCreators$20 extends FunctionReferenceImpl implements Function5<Fragment, ViewGroup, C605070NhW, ECShopHybridProductViewModel, ECStoreViewModel, C597810NQa> {
    public ECShopHybridHolderFactory$windowHolderCreators$20(Object obj) {
        super(5, obj, C0NQY.class, "makeSingleHolder", "makeSingleHolder(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;Lcom/bytedance/android/ec/store/common/typeddata/TypedDataCache;Lcom/bytedance/android/shopping/store/hybridproduct/ECShopHybridProductViewModel;Lcom/bytedance/android/shopping/store/viewmodel/ECStoreViewModel;)Lcom/bytedance/android/shopping/store/hybridproduct/holder/ECShopSlcCommonCardHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public final C597810NQa invoke(Fragment p0, ViewGroup p1, C605070NhW p2, ECShopHybridProductViewModel p3, ECStoreViewModel p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        Intrinsics.checkNotNullParameter(p4, "p4");
        this.receiver.getClass();
        LayoutTypes layoutTypes = LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE;
        ECLogService.INSTANCE.tag("测试轻览").d("ECShopSlcCommonCardHolder.create:$");
        QUIManager qUIManager = new QUIManager();
        FrameLayout frameLayout = new FrameLayout(p1.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-2, -2));
        C597870NQg c597870NQg = new C597870NQg();
        C0NNH c0nnh = new C0NNH();
        ECShopSlcCommonCardModule eCShopSlcCommonCardModule = new ECShopSlcCommonCardModule(frameLayout, p4, c597870NQg, c0nnh);
        Context context = p1.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0NO8.LIZ(qUIManager, eCShopSlcCommonCardModule, context, p0);
        return new C597810NQa(qUIManager, frameLayout, p4, layoutTypes, c597870NQg, c0nnh);
    }
}
