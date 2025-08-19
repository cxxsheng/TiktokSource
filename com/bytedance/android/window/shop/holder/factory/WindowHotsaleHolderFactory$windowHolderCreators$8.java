package com.bytedance.android.window.shop.holder.factory;

import X.C606080Nj9;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.WindowHotsaleLoadMoreHolder;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHotsaleHolderFactory$windowHolderCreators$8 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, WindowHotsaleLoadMoreHolder> {
    public WindowHotsaleHolderFactory$windowHolderCreators$8(Object obj) {
        super(2, obj, WindowHotsaleHolderFactory.class, "createShopWindowHotsaleLoadMoreHolder", "createShopWindowHotsaleLoadMoreHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowHotsaleLoadMoreHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final WindowHotsaleLoadMoreHolder invoke(Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new WindowHotsaleLoadMoreHolder(p0);
    }
}
