package com.bytedance.android.window.shop.holder.factory;

import X.C596300NKf;
import X.C606080Nj9;
import android.view.View;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHeaderHolderFactory$windowHolderCreators$4 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C596300NKf> {
    public WindowHeaderHolderFactory$windowHolderCreators$4(Object obj) {
        super(2, obj, WindowHeaderHolderFactory.class, "createHeaderMarginHolder", "createHeaderMarginHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowMarginHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final C596300NKf invoke(Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new C596300NKf(new View(p0.requireContext()));
    }
}
