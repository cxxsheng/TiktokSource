package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C606080Nj9;
import X.C607580NlZ;
import X.C607700Nll;
import X.C608240Nmd;
import X.C609020Nnt;
import X.C609050Nnw;
import X.C611560Nrz;
import X.C611590Ns2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$productSingleTransformers$1 extends FunctionReferenceImpl implements Function1<C609050Nnw, C0NPE> {
    public WindowDataMapper$productSingleTransformers$1(Object obj) {
        super(1, obj, C607580NlZ.class, "productDto2Vo", "productDto2Vo(Lcom/bytedance/android/window/shop/repository/dto/WindowDynamicProductDTO;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(C609050Nnw p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C611590Ns2 c611590Ns2LIZ = C611560Nrz.LIZ(p0);
        C609020Nnt.LIZ(p0, c611590Ns2LIZ);
        C607700Nll c607700Nll = new C607700Nll(c611590Ns2LIZ);
        C606080Nj9 c606080Nj9 = c607700Nll.j.C;
        c606080Nj9.LIZIZ(C608240Nmd.LIZLLL, "product_card");
        c606080Nj9.LIZIZ(C608240Nmd.LIZ, "product_card");
        c606080Nj9.LIZIZ(C608240Nmd.LJJIIJ, c607700Nll);
        return c607700Nll;
    }
}
