package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C607030Nkg;
import X.C607040Nkh;
import X.C607570NlY;
import X.C608240Nmd;
import X.C608870Nne;
import X.C608970Nno;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$liveHotSingleTransformers$1 extends FunctionReferenceImpl implements Function1<Object, C0NPE> {
    public WindowDataMapper$liveHotSingleTransformers$1(Object obj) {
        super(1, obj, C607570NlY.class, "liveHotProductDto2Vo", "liveHotProductDto2Vo(Ljava/lang/Object;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C607040Nkh c607040Nkh = (C607040Nkh) p0;
        C608970Nno c608970NnoLIZ = C608870Nne.LIZ(c607040Nkh);
        c608970NnoLIZ.y = c607040Nkh.LIZIZ();
        c608970NnoLIZ.C.LIZIZ(C608240Nmd.LJJIII, Integer.valueOf(c607040Nkh.LIZIZ()));
        return new C607030Nkg(c608970NnoLIZ);
    }
}
