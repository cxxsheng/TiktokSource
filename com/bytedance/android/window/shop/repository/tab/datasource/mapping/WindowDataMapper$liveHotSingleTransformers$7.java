package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NM4;
import X.C0NM6;
import X.C0NPE;
import X.C607570NlY;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$liveHotSingleTransformers$7 extends FunctionReferenceImpl implements Function1<Object, C0NPE> {
    public WindowDataMapper$liveHotSingleTransformers$7(Object obj) {
        super(1, obj, C607570NlY.class, "anchorItemDto2Vo", "anchorItemDto2Vo(Ljava/lang/Object;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C0NM6 dto = (C0NM6) p0;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C0NM4 c0nm4 = new C0NM4();
        dto.getClass();
        c0nm4.j = dto.LIZJ();
        c0nm4.k = dto.LIZLLL();
        c0nm4.l = dto.LIZIZ();
        c0nm4.f1831m = dto.LIZ();
        return c0nm4;
    }
}
