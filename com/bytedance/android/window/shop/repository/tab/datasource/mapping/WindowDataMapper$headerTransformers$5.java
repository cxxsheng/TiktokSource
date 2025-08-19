package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C01P2;
import X.C0NPE;
import X.C596290NKe;
import X.C607600Nlb;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$headerTransformers$5 extends FunctionReferenceImpl implements Function1<C01P2, C0NPE> {
    public WindowDataMapper$headerTransformers$5(Object obj) {
        super(1, obj, C607600Nlb.class, "heightToHeaderMarginVo", "heightToHeaderMarginVo(Lcom/bytedance/android/window/shop/repository/dto/WindowHeaderMarginDTO;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(C01P2 p0) {
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        Double dLIZ = p0.LIZ();
        if (dLIZ != null) {
            dDoubleValue = dLIZ.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        return new C596290NKe(dDoubleValue);
    }
}
