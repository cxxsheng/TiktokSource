package com.bytedance.android.window.shop.holder.factory;

import X.C0NL6;
import X.C596450NKu;
import X.C606080Nj9;
import X.C607320Nl9;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowProductHolderFactory$windowHolderCreators$1 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C596450NKu> {
    public WindowProductHolderFactory$windowHolderCreators$1(Object obj) {
        super(2, obj, WindowProductHolderFactory.class, "createNoProductNoticeHolder", "createNoProductNoticeHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowProductEmptyNoticeHolder;", 0);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0NKu] */
    @Override // kotlin.jvm.functions.Function2
    public final C596450NKu invoke(Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = p0.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final View view$default = IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0e86, null, false, 4, null);
        return new C0NL6<C607320Nl9>(view$default) { // from class: X.0NKu
            @Override // X.C0NL6
            public final boolean o2() {
                return true;
            }

            @Override // X.C0NL6
            public final void l2(C0NPE vo) {
                Intrinsics.checkNotNullParameter(vo, "vo");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view$default);
                Intrinsics.checkNotNullParameter(view$default, "view");
            }
        };
    }
}
