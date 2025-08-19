package com.bytedance.android.window.shop.holder.factory;

import X.C0NKP;
import X.C0NOU;
import X.C606080Nj9;
import X.C609900NpJ;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.window.shop.holder.presenter.WindowHeaderEveryoneTalkItemPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHeaderHolderFactory$windowHolderCreators$6 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C0NKP> {
    public WindowHeaderHolderFactory$windowHolderCreators$6(Object obj) {
        super(2, obj, WindowHeaderHolderFactory.class, "createEveryoneTalkHolder", "createEveryoneTalkHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowHeaderEveryoneTalkHolder;", 0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NKP] */
    @Override // kotlin.jvm.functions.Function2
    public final C0NKP invoke(final Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new C0NOU<C609900NpJ>(p0) { // from class: X.0NKP
            @Override // X.C0NOU
            public final QIPresenter q2(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return new WindowHeaderEveryoneTalkItemPresenter(fragment);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(p0, "fragment");
                ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                Context contextRequireContext = p0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                super(p0, IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0ef9, null, false, 4, null));
            }
        };
    }
}
