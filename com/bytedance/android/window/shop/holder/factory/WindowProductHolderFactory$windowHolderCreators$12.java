package com.bytedance.android.window.shop.holder.factory;

import X.C0NOU;
import X.C596720NLv;
import X.C606080Nj9;
import X.C607070Nkk;
import android.content.Context;
import android.graphics.Rect;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.window.shop.holder.presenter.WindowCouponPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowProductHolderFactory$windowHolderCreators$12 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C596720NLv> {
    public WindowProductHolderFactory$windowHolderCreators$12(Object obj) {
        super(2, obj, WindowProductHolderFactory.class, "createCouponHolder", "createCouponHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowCouponHolder;", 0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NLv] */
    @Override // kotlin.jvm.functions.Function2
    public final C596720NLv invoke(final Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new C0NOU<C607070Nkk>(p0) { // from class: X.0NLv
            @Override // X.C0NL6
            public final boolean o2() {
                return true;
            }

            @Override // X.C0NOU
            public final QIPresenter q2(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return new WindowCouponPresenter(fragment);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(p0, "fragment");
                ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                Context contextRequireContext = p0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                super(p0, IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0efe, null, false, 6, null));
            }

            @Override // X.C0NL6
            public final Rect m2(int i) {
                return new Rect(C596250NKa.LIZ(12), C596250NKa.LIZ(6), C596250NKa.LIZ(12), C596250NKa.LIZ(12));
            }
        };
    }
}
