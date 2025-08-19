package com.bytedance.android.window.shop.holder;

import X.C0NOU;
import X.C596250NKa;
import X.C608660NnJ;
import X.C608890Nng;
import X.C608950Nnm;
import X.C608960Nnn;
import X.C609210NoC;
import X.C611240NrT;
import X.C612210Nt2;
import android.content.Context;
import android.graphics.Rect;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.window.base.product.presenter.element.price.ECWindowProductCardPriceElementPresenterExp;
import com.bytedance.android.ec.window.base.product.presenter.element.recommend.ECWindowProductCardRecommendInfoElementPresenter;
import com.bytedance.android.window.shop.holder.presenter.WindowReplayStructElementPresenter;
import com.bytedance.android.window.shop.product.presenter.others.ECWindowProductCardTagInfoElementPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowHotsaleTopSellingProductHolder extends C0NOU<C608890Nng> {
    @Override // X.C0NL6
    public final boolean o2() {
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WindowHotsaleTopSellingProductHolder(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(fragment, IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0f0d, null, false, 4, null));
    }

    @Override // X.C0NL6
    public final Rect m2(int i) {
        if (getLayoutPosition() == 0) {
            return new Rect(C596250NKa.LIZ(12), C596250NKa.LIZ(4), C596250NKa.LIZ(12), C596250NKa.LIZ(8));
        }
        return new Rect(C596250NKa.LIZ(12), 0, C596250NKa.LIZ(12), C596250NKa.LIZ(8));
    }

    @Override // X.C0NOU
    public final QIPresenter q2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        WindowReplayStructElementPresenter windowReplayStructElementPresenter = new WindowReplayStructElementPresenter(fragment, 308);
        C608960Nnn c608960Nnn = new C608960Nnn(CollectionsKt__CollectionsJVMKt.listOf(windowReplayStructElementPresenter));
        C612210Nt2 c612210Nt2 = new C612210Nt2();
        C608950Nnm c608950Nnm = new C608950Nnm(fragment, c608960Nnn);
        c608950Nnm.LLJJL(new C608660NnJ(fragment));
        c608950Nnm.LLJJL(new ECWindowProductCardPriceElementPresenterExp(fragment));
        c608950Nnm.LLJJL(new ECWindowProductCardRecommendInfoElementPresenter(fragment));
        c608950Nnm.LLJJL(new ECWindowProductCardTagInfoElementPresenter(fragment));
        c608950Nnm.LLJJL(new C611240NrT(fragment));
        c608950Nnm.LLJJL(new C609210NoC(fragment));
        c612210Nt2.LIZIZ(c608950Nnm, AFLambdaS368S0000000_14.get$arr$(195));
        AFLambdaS368S0000000_14 transformer = AFLambdaS368S0000000_14.get$arr$(196);
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        c612210Nt2.LIZJ(windowReplayStructElementPresenter, transformer);
        return c612210Nt2;
    }
}
