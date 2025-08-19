package com.bytedance.android.shopping.store.hybridproduct.presenter;

import X.C08N2;
import X.C597950NQo;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.utils.ECImageHelper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECShopRecommendDividerLinePresenter extends QFragmentPresenter {
    public final C08N2 a;
    public final Lazy b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C597950NQo c597950NQo;
        if ((qModel instanceof C597950NQo) && (c597950NQo = (C597950NQo) qModel) != null) {
            Lazy lazy = ECImageHelper.LIZ;
            ECImageHelper.LIZIZ(this.a.getImageView(), c597950NQo.a);
        }
        TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0NQn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                String str;
                C602430NdG<C598020NQv> c602430NdG;
                C598020NQv value;
                List<C0NR2> list;
                Object parent = this.a.getView().getParent();
                if (!(parent instanceof View) || (view = (View) parent) == null) {
                    view = this.a.getView();
                }
                C613820Nvd c613820Nvd = (C613820Nvd) this.a.b.getValue();
                if (c613820Nvd != null) {
                    PageFinder pageFinderVia = PageFinder.via(view);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("tab_name", "products");
                    ECShopHybridProductViewModel eCShopHybridProductViewModel = (ECShopHybridProductViewModel) this.a.b.getValue();
                    if (eCShopHybridProductViewModel != null && (c602430NdG = eCShopHybridProductViewModel.A) != null && (value = c602430NdG.getValue()) != null && (list = value.a) != null && (!list.isEmpty())) {
                        str = "shop_recommend";
                    } else {
                        str = "feed_product";
                    }
                    pairArr[1] = TuplesKt.to("module_name", str);
                    c613820Nvd.doAnyEventActionWithBtm("a1.b6269.c2429.d63444", pageFinderVia, "show_ecom_component", MapsKt__MapsKt.mapOf(pairArr), new Pair[0]);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopRecommendDividerLinePresenter(Fragment fragment, C08N2 dividerView) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(dividerView, "dividerView");
        this.a = dividerView;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 101));
    }
}
