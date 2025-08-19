package com.bytedance.android.window.shop.holder.factory;

import X.C0NOU;
import X.C596680NLr;
import X.C606080Nj9;
import X.C607810Nlw;
import android.content.Context;
import android.graphics.Rect;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHotsaleHolderFactory$windowHolderCreators$3 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C596680NLr> {
    public WindowHotsaleHolderFactory$windowHolderCreators$3(Object obj) {
        super(2, obj, WindowHotsaleHolderFactory.class, "createShopWindowHotsaleOrderHolder", "createShopWindowHotsaleOrderHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowHotsaleOrderHolder;", 0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NLr] */
    @Override // kotlin.jvm.functions.Function2
    public final C596680NLr invoke(final Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new C0NOU<C607810Nlw>(p0) { // from class: X.0NLr
            @Override // X.C0NL6
            public final boolean o2() {
                return true;
            }

            @Override // X.C0NOU
            public final QIPresenter q2(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return new ViewOnClickListenerC607790Nlu(fragment);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(p0, "fragment");
                ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                Context contextRequireContext = p0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                super(p0, IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0e5d, null, false, 4, null));
            }

            @Override // X.C0NL6
            public final Rect m2(int i) {
                return new Rect(C596250NKa.LIZ(12), C596250NKa.LIZ(12), C596250NKa.LIZ(12), C596250NKa.LIZ(8));
            }
        };
    }
}
