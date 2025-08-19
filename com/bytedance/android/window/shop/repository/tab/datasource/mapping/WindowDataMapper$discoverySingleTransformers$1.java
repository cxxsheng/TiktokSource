package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C606080Nj9;
import X.C607560NlX;
import X.C607670Nli;
import X.C608240Nmd;
import X.C608850Nnc;
import X.C609020Nnt;
import X.C609070Nny;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$discoverySingleTransformers$1 extends FunctionReferenceImpl implements Function1<C609070Nny, C0NPE> {
    public WindowDataMapper$discoverySingleTransformers$1(Object obj) {
        super(1, obj, C607560NlX.class, "feedProductDto2Vo", "feedProductDto2Vo(Lcom/bytedance/android/window/shop/repository/dto/WindowExploreFeedProductDTO;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(C609070Nny p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C608850Nnc c608850Nnc = new C608850Nnc(p0.LJJJJ());
        C609020Nnt.LIZ(p0, c608850Nnc);
        C607670Nli c607670Nli = new C607670Nli(c608850Nnc);
        c608850Nnc.C.LIZLLL(C608240Nmd.LJJIIJ, c607670Nli);
        C606080Nj9 c606080Nj9 = c607670Nli.j.C;
        c606080Nj9.LIZIZ(C608240Nmd.LIZLLL, "discover");
        c606080Nj9.LIZIZ(C608240Nmd.LJ, String.valueOf(402));
        return c607670Nli;
    }
}
