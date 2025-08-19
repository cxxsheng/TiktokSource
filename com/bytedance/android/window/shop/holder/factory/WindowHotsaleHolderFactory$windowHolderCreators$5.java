package com.bytedance.android.window.shop.holder.factory;

import X.C0NOU;
import X.C606080Nj9;
import X.C607620Nld;
import X.C608670NnK;
import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.window.base.product.presenter.element.mainimage.ECWindowProductCardMainImagePresenter;
import com.bytedance.android.ec.window.base.product.presenter.element.recommend.ECWindowProductCardRecommendInfoElementPresenter;
import com.bytedance.android.window.shop.product.presenter.hotsale.ECWindowHotsaleRecommendPCGPresenter;
import com.bytedance.android.window.shop.product.presenter.others.ECWindowProductCardLiveHotPlayBackElementPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHotsaleHolderFactory$windowHolderCreators$5 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C608670NnK> {
    public WindowHotsaleHolderFactory$windowHolderCreators$5(Object obj) {
        super(2, obj, WindowHotsaleHolderFactory.class, "createShopWindowHotsaleRecommendProductHolder", "createShopWindowHotsaleRecommendProductHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowHotsaleRecommendProductHolder;", 0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NnK] */
    @Override // kotlin.jvm.functions.Function2
    public final C608670NnK invoke(final Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new C0NOU<C607620Nld>(p0) { // from class: X.0NnK
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(p0, "fragment");
                ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                Context contextRequireContext = p0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                super(p0, IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0e58, null, false, 4, null));
            }

            @Override // X.C0NOU
            public final QIPresenter q2(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                ECWindowHotsaleRecommendPCGPresenter eCWindowHotsaleRecommendPCGPresenter = new ECWindowHotsaleRecommendPCGPresenter(fragment);
                eCWindowHotsaleRecommendPCGPresenter.LLJJL(new ECWindowProductCardLiveHotPlayBackElementPresenter(fragment));
                eCWindowHotsaleRecommendPCGPresenter.LLJJL(new C608650NnI(fragment));
                eCWindowHotsaleRecommendPCGPresenter.LLJJL(new ECWindowProductCardMainImagePresenter(fragment));
                eCWindowHotsaleRecommendPCGPresenter.LLJJL(new ECWindowProductCardRecommendInfoElementPresenter(fragment));
                eCWindowHotsaleRecommendPCGPresenter.LLJJL(new C608990Nnq(fragment));
                eCWindowHotsaleRecommendPCGPresenter.LLJJL(new ViewOnClickListenerC611230NrS(fragment));
                return eCWindowHotsaleRecommendPCGPresenter;
            }

            @Override // X.C0NL6
            public final Rect m2(int i) {
                ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
                int spanIndex = ((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex() % 2;
                Double dValueOf = Double.valueOf(4.5d);
                if (spanIndex == 1) {
                    return new Rect(C596250NKa.LIZ(dValueOf), 0, C596250NKa.LIZ(12), C596250NKa.LIZ(9));
                }
                return new Rect(C596250NKa.LIZ(12), 0, C596250NKa.LIZ(dValueOf), C596250NKa.LIZ(9));
            }
        };
    }
}
