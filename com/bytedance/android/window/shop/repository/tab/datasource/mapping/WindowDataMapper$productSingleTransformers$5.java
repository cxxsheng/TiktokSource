package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C607580NlZ;
import X.C607610Nlc;
import X.C608260Nmf;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$productSingleTransformers$5 extends FunctionReferenceImpl implements Function1<C607610Nlc, C0NPE> {
    public WindowDataMapper$productSingleTransformers$5(Object obj) {
        super(1, obj, C607580NlZ.class, "storeEntranceDto2Vo", "storeEntranceDto2Vo(Lcom/bytedance/android/window/shop/repository/dto/WindowStoreEntranceDTO;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(C607610Nlc p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return new C608260Nmf(p0.LIZ(), p0.LIZIZ(), p0.LIZJ());
    }
}
