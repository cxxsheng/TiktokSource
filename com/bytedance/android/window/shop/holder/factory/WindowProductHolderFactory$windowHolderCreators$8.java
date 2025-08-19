package com.bytedance.android.window.shop.holder.factory;

import X.C606080Nj9;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.WindowElementGroupProductHolder;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowProductHolderFactory$windowHolderCreators$8 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, WindowElementGroupProductHolder> {
    public WindowProductHolderFactory$windowHolderCreators$8(Object obj) {
        super(2, obj, WindowProductHolderFactory.class, "createDynamicProductHolder", "createDynamicProductHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowElementGroupProductHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final WindowElementGroupProductHolder invoke(Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new WindowElementGroupProductHolder(p0, (WindowLayoutType) p1.LIZ(WindowConstDef.LIZ));
    }
}
