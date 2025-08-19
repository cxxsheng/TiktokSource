package com.bytedance.android.window.shop.holder;

import X.C0NOU;
import X.C596250NKa;
import X.C607670Nli;
import X.C607730Nlo;
import X.C608660NnJ;
import X.C608850Nnc;
import X.C609300NoL;
import X.C611240NrT;
import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.window.base.product.presenter.element.mainimage.ECWindowProductCardMainImagePresenter;
import com.bytedance.android.ec.window.base.product.presenter.element.price.ECWindowProductCardPriceElementPresenterExp;
import com.bytedance.android.ec.window.base.product.presenter.element.recommend.ECWindowProductCardRecommendInfoElementPresenter;
import com.bytedance.android.window.shop.product.presenter.discover.ECWindowGuessYouLickPCGPresenter;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowExploreProductHolder extends C0NOU<C607670Nli> {
    public static final C607730Nlo w = new Object() { // from class: X.0Nlo
    };

    @Override // X.C0NL6
    public final boolean o2() {
        return false;
    }

    /* renamed from: com.bytedance.android.window.shop.holder.WindowExploreProductHolder$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C607670Nli, C608850Nnc> {
        public AnonymousClass1(Object obj) {
            super(1, obj, C607730Nlo.class, "transformer", "transformer(Lcom/bytedance/android/window/shop/repository/tab/entity/WindowExploreFeedProductItemVO;)Lcom/bytedance/android/window/shop/repository/tab/entity/explore/WindowExploreFeedProductVO;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final C608850Nnc invoke(C607670Nli p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            this.receiver.getClass();
            return p0.j;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WindowExploreProductHolder(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0f0e, null, false, 4, null), fragment, new AnonymousClass1(w));
    }

    @Override // X.C0NOU
    public final QIPresenter q2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ECWindowGuessYouLickPCGPresenter eCWindowGuessYouLickPCGPresenter = new ECWindowGuessYouLickPCGPresenter(fragment, WindowLayoutType.DOUBLECOLUMN);
        eCWindowGuessYouLickPCGPresenter.LLJJL(new ECWindowProductCardMainImagePresenter(fragment));
        eCWindowGuessYouLickPCGPresenter.LLJJL(new C608660NnJ(fragment));
        eCWindowGuessYouLickPCGPresenter.LLJJL(new ECWindowProductCardPriceElementPresenterExp(fragment));
        eCWindowGuessYouLickPCGPresenter.LLJJL(new ECWindowProductCardRecommendInfoElementPresenter(fragment));
        eCWindowGuessYouLickPCGPresenter.LLJJL(new C609300NoL(fragment));
        eCWindowGuessYouLickPCGPresenter.LLJJL(new C611240NrT(fragment));
        return eCWindowGuessYouLickPCGPresenter;
    }

    @Override // X.C0NL6
    public final Rect m2(int i) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        int spanIndex = ((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex();
        int iLIZ = C596250NKa.LIZ(12);
        Double dValueOf = Double.valueOf(4.5d);
        int iLIZ2 = C596250NKa.LIZ(dValueOf);
        int iLIZ3 = C596250NKa.LIZ(9);
        if (spanIndex % 2 == 1) {
            iLIZ2 = C596250NKa.LIZ(12);
            iLIZ = C596250NKa.LIZ(dValueOf);
        }
        return new Rect(iLIZ, 0, iLIZ2, iLIZ3);
    }
}
