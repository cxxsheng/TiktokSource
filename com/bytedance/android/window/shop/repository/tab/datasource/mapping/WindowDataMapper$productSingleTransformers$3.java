package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C606080Nj9;
import X.C607580NlZ;
import X.C607700Nll;
import X.C608240Nmd;
import X.C609020Nnt;
import X.C611590Ns2;
import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$productSingleTransformers$3 extends FunctionReferenceImpl implements Function1<WindowV2ProductItemDTO, C0NPE> {
    public WindowDataMapper$productSingleTransformers$3(Object obj) {
        super(1, obj, C607580NlZ.class, "syncProductDto2Vo", "syncProductDto2Vo(Lcom/bytedance/android/ec/window/base/repository/dto/WindowV2ProductItemDTO;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(WindowV2ProductItemDTO p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C611590Ns2 c611590Ns2 = new C611590Ns2(p0.LIZLLL());
        C609020Nnt.LIZ(p0, c611590Ns2);
        C607700Nll c607700Nll = new C607700Nll(c611590Ns2);
        C606080Nj9 c606080Nj9 = c607700Nll.j.C;
        c606080Nj9.LIZIZ(C608240Nmd.LIZLLL, "product_card");
        c606080Nj9.LIZIZ(C608240Nmd.LIZ, "product_card");
        c606080Nj9.LIZIZ(C608240Nmd.LJIJ, Boolean.TRUE);
        return c607700Nll;
    }
}
