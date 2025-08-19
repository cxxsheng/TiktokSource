package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C607570NlY;
import X.C607800Nlv;
import X.C607810Nlw;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$liveHotSingleTransformers$3 extends FunctionReferenceImpl implements Function1<Object, C0NPE> {
    public WindowDataMapper$liveHotSingleTransformers$3(Object obj) {
        super(1, obj, C607570NlY.class, "liveAppointmentDto2Vo", "liveAppointmentDto2Vo(Ljava/lang/Object;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C607800Nlv dto = (C607800Nlv) p0;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C607810Nlw c607810Nlw = new C607810Nlw();
        dto.getClass();
        c607810Nlw.j = dto.LIZLLL();
        c607810Nlw.k = dto.LIZ();
        c607810Nlw.l = dto.LIZJ();
        c607810Nlw.f1885m = dto.LIZIZ();
        return c607810Nlw;
    }
}
