package com.bytedance.android.window.shop.holder.factory;

import X.C596700NLt;
import X.C596730NLw;
import X.C606080Nj9;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowProductHolderFactory$windowHolderCreators$15 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C596700NLt> {
    public WindowProductHolderFactory$windowHolderCreators$15(Object obj) {
        super(2, obj, C596730NLw.class, "create", "create(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowAnchorCardHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final C596700NLt invoke(Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new C596700NLt(p0);
    }
}
