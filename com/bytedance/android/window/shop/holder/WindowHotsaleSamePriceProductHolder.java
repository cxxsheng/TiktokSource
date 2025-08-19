package com.bytedance.android.window.shop.holder;

import X.C0NOU;
import X.C0O47;
import X.C596250NKa;
import X.C608660NnJ;
import X.C608880Nnf;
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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowHotsaleSamePriceProductHolder extends C0NOU<C608880Nnf> {
    @Override // X.C0NL6
    public final boolean o2() {
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WindowHotsaleSamePriceProductHolder(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0f0c, null, false, 4, null), fragment, AFLambdaS368S0000000_14.get$arr$(192));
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
        WindowReplayStructElementPresenter windowReplayStructElementPresenter = new WindowReplayStructElementPresenter(fragment, 307);
        C608960Nnn c608960Nnn = new C608960Nnn(CollectionsKt__CollectionsJVMKt.listOf(windowReplayStructElementPresenter));
        C612210Nt2 c612210Nt2 = new C612210Nt2();
        C608950Nnm c608950Nnm = new C608950Nnm(fragment, c608960Nnn);
        c608950Nnm.LLJJL(new C608660NnJ(fragment));
        c608950Nnm.LLJJL(new ECWindowProductCardPriceElementPresenterExp(fragment));
        c608950Nnm.LLJJL(new ECWindowProductCardRecommendInfoElementPresenter(fragment));
        c608950Nnm.LLJJL(new ECWindowProductCardTagInfoElementPresenter(fragment));
        c608950Nnm.LLJJL(new C609210NoC(fragment));
        c608950Nnm.LLJJL(new C611240NrT(fragment));
        c612210Nt2.LIZIZ(c608950Nnm, AFLambdaS368S0000000_14.get$arr$(193));
        c612210Nt2.LIZ(new PriceDiscountElementPresenter());
        AFLambdaS368S0000000_14 transformer = AFLambdaS368S0000000_14.get$arr$(194);
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        c612210Nt2.LIZJ(windowReplayStructElementPresenter, transformer);
        return c612210Nt2;
    }

    public static final class PriceDiscountElementPresenter extends C0O47<C608880Nnf> {
        public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 565));
        public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 564));

        /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00e6 A[PHI: r2
          0x00e6: PHI (r2v1 java.lang.Long) = (r2v0 java.lang.Long), (r2v3 java.lang.Long) binds: [B:43:0x00e2, B:11:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0106  */
        /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
        @Override // X.C0O47
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void T(com.ss.android.ugc.aweme.kiwi.model.QModel r20) {
            /*
                Method dump skipped, instructions count: 266
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.holder.WindowHotsaleSamePriceProductHolder.PriceDiscountElementPresenter.T(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
        }
    }
}
