package com.bytedance.android.window.shop.holder.factory;

import X.C0NL6;
import X.C0NPE;
import X.C606080Nj9;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.WindowProductVideoHangingHolder;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowVideoHolderFactory$windowHolderCreators$7 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>> {
    public WindowVideoHolderFactory$windowHolderCreators$7(Object obj) {
        super(2, obj, WindowVideoHolderFactory.class, "createVideoProductHangingHolder", "createVideoProductHangingHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/ShopWindowItemHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final C0NL6<? extends C0NPE> invoke(Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new WindowProductVideoHangingHolder(p0, (WindowLayoutType) p1.LIZ(WindowConstDef.LIZ));
    }
}
