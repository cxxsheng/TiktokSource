package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.AbstractC611300NrZ;
import X.C0NPE;
import X.C606080Nj9;
import X.C607590Nla;
import X.C608240Nmd;
import X.C609020Nnt;
import X.C609050Nnw;
import X.C611330Nrc;
import X.C611340Nrd;
import X.C611560Nrz;
import X.C611590Ns2;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.repository.tab.entity.ProductVideoVO;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$videoSingleTransformers$8 extends FunctionReferenceImpl implements Function1<C611340Nrd, C0NPE> {
    public WindowDataMapper$videoSingleTransformers$8(Object obj) {
        super(1, obj, C607590Nla.class, "playableProductCardDto2Vo", "playableProductCardDto2Vo(Lcom/bytedance/android/window/shop/repository/dto/WindowHangingProductVideoDTO;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(C611340Nrd p0) {
        ProductVideoVO productVideoVO;
        C606080Nj9 c606080Nj9;
        C606080Nj9 c606080Nj92;
        Long lLIZLLL;
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C611330Nrc c611330NrcLJ = p0.LJ();
        C611590Ns2 c611590Ns2LIZ = null;
        if (c611330NrcLJ != null && c611330NrcLJ.LIZ() != null && (lLIZLLL = c611330NrcLJ.LIZLLL()) != null) {
            lLIZLLL.longValue();
            ECUrlModel eCUrlModelLJFF = c611330NrcLJ.LJFF();
            ECUrlModel eCUrlModelLIZ = c611330NrcLJ.LIZ();
            long jLongValue = c611330NrcLJ.LIZLLL().longValue();
            String strLIZJ = c611330NrcLJ.LIZJ();
            Double dLIZIZ = c611330NrcLJ.LIZIZ();
            if (dLIZIZ != null) {
                dDoubleValue = dLIZIZ.doubleValue();
            } else {
                dDoubleValue = 1.0d;
            }
            productVideoVO = new ProductVideoVO(eCUrlModelLJFF, eCUrlModelLIZ, jLongValue, strLIZJ, dDoubleValue, c611330NrcLJ.LJ());
        } else {
            productVideoVO = null;
        }
        if (p0.LIZJ() != null) {
            C609050Nnw c609050NnwLIZJ = p0.LIZJ();
            c611590Ns2LIZ = C611560Nrz.LIZ(p0.LIZJ());
            C609020Nnt.LIZ(c609050NnwLIZJ, c611590Ns2LIZ);
            if (c611590Ns2LIZ != null && (c606080Nj92 = c611590Ns2LIZ.C) != null) {
                c606080Nj92.LIZIZ(C608240Nmd.LJFF, 208);
            }
        }
        Boolean boolLIZLLL = p0.LIZLLL();
        Boolean bool = Boolean.TRUE;
        AbstractC611300NrZ abstractC611300NrZ = new AbstractC611300NrZ(productVideoVO, c611590Ns2LIZ, Intrinsics.areEqual(boolLIZLLL, bool), Intrinsics.areEqual(p0.LIZIZ(), bool)) { // from class: X.0Nry
            public static final /* synthetic */ int n = 0;

            @Override // X.C0NPE
            public final WindowV2ProductItemVO LIZIZ() {
                return this.k;
            }
        };
        if (c611590Ns2LIZ != null && (c606080Nj9 = c611590Ns2LIZ.C) != null) {
            c606080Nj9.LIZIZ(C608240Nmd.LJJIIJ, abstractC611300NrZ);
        }
        return abstractC611300NrZ;
    }
}
