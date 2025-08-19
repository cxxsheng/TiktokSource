package com.bytedance.android.window.shop.holder.factory;

import X.C606080Nj9;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.WindowHotsaleTopSellingProductHolder;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHotsaleHolderFactory$windowHolderCreators$7 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, WindowHotsaleTopSellingProductHolder> {
    public WindowHotsaleHolderFactory$windowHolderCreators$7(Object obj) {
        super(2, obj, WindowHotsaleHolderFactory.class, "createWindowHotsaleTopSellingProductHolder", "createWindowHotsaleTopSellingProductHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowHotsaleTopSellingProductHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final WindowHotsaleTopSellingProductHolder invoke(Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new WindowHotsaleTopSellingProductHolder(p0);
    }
}
