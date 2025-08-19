package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NM1;
import X.C0NPE;
import X.C2562709uI;
import X.C607570NlY;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$liveHotSingleTransformers$2 extends FunctionReferenceImpl implements Function1<Object, C0NPE> {
    public WindowDataMapper$liveHotSingleTransformers$2(Object obj) {
        super(1, obj, C607570NlY.class, "liveHotTitleDto2Vo", "liveHotTitleDto2Vo(Ljava/lang/Object;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C2562709uI vo = (C2562709uI) p0;
        Intrinsics.checkNotNullParameter(vo, "vo");
        String strLIZ = vo.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        return new C0NM1(strLIZ);
    }
}
