package com.bytedance.android.window.shop.holder.factory;

import X.C606080Nj9;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.WindowDynamicHolder;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDynamicHolderFactory$windowHolderCreators$1$1 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, WindowDynamicHolder> {
    public WindowDynamicHolderFactory$windowHolderCreators$1$1(Object obj) {
        super(2, obj, WindowDynamicHolderFactory.class, "createWindowDynamicHolder", "createWindowDynamicHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowDynamicHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final WindowDynamicHolder invoke(Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new WindowDynamicHolder(p0);
    }
}
