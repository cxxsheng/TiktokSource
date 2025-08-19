package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C606080Nj9;
import X.C607590Nla;
import X.C608240Nmd;
import X.C609020Nnt;
import X.C609050Nnw;
import X.C611310Nra;
import X.C611330Nrc;
import X.C611340Nrd;
import X.C611560Nrz;
import X.C611590Ns2;
import X.C613200Nud;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$videoSingleTransformers$7 extends FunctionReferenceImpl implements Function1<C611340Nrd, C0NPE> {
    public WindowDataMapper$videoSingleTransformers$7(Object obj) {
        super(1, obj, C607590Nla.class, "videoCartHangingPlayableCardDto2Vo", "videoCartHangingPlayableCardDto2Vo(Lcom/bytedance/android/window/shop/repository/dto/WindowHangingProductVideoDTO;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(C611340Nrd p0) {
        C613200Nud c613200Nud;
        C606080Nj9 c606080Nj9;
        Long lLIZLLL;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C611330Nrc c611330NrcLJ = p0.LJ();
        C611590Ns2 c611590Ns2LIZ = null;
        if (c611330NrcLJ != null && c611330NrcLJ.LJFF() != null && c611330NrcLJ.LIZ() != null && (lLIZLLL = c611330NrcLJ.LIZLLL()) != null) {
            lLIZLLL.longValue();
            c613200Nud = new C613200Nud(c611330NrcLJ.LJFF(), c611330NrcLJ.LIZ(), c611330NrcLJ.LIZLLL().longValue(), c611330NrcLJ.LIZJ());
        } else {
            c613200Nud = null;
        }
        if (p0.LIZJ() != null) {
            C609050Nnw c609050NnwLIZJ = p0.LIZJ();
            c611590Ns2LIZ = C611560Nrz.LIZ(p0.LIZJ());
            C609020Nnt.LIZ(c609050NnwLIZJ, c611590Ns2LIZ);
        }
        if (c611590Ns2LIZ != null && (c606080Nj9 = c611590Ns2LIZ.C) != null) {
            c606080Nj9.LIZIZ(C608240Nmd.LJFF, 207);
        }
        Boolean boolLIZLLL = p0.LIZLLL();
        Boolean bool = Boolean.TRUE;
        return new C611310Nra(c613200Nud, c611590Ns2LIZ, Intrinsics.areEqual(boolLIZLLL, bool), Intrinsics.areEqual(p0.LIZIZ(), bool), p0.LIZ());
    }
}
