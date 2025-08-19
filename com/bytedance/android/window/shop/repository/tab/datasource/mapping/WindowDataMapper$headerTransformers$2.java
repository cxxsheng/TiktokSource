package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C607600Nlb;
import X.C609820NpB;
import X.C610110Npe;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$headerTransformers$2 extends FunctionReferenceImpl implements Function1<Object, C0NPE> {
    public WindowDataMapper$headerTransformers$2(Object obj) {
        super(1, obj, C607600Nlb.class, "fansBuyDto2Vo", "fansBuyDto2Vo(Ljava/lang/Object;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C609820NpB dto = (C609820NpB) p0;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C610110Npe c610110Npe = new C610110Npe();
        c610110Npe.j = dto.LIZ();
        c610110Npe.k = dto.LIZIZ();
        return c610110Npe;
    }
}
