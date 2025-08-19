package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NRB;
import X.C606700Nk9;
import X.C606710NkA;
import X.C606840NkN;
import X.C606850NkO;
import X.C606880NkR;
import X.C606900NkT;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$customSingleTransformers$3 extends FunctionReferenceImpl implements Function1<C606880NkR, C606840NkN> {
    public WindowDataMapper$customSingleTransformers$3(Object obj) {
        super(1, obj, C606850NkO.class, "create", "create(Lcom/bytedance/android/window/shop/repository/tab/entity/WindowToolbarDTO;)Lcom/bytedance/android/window/shop/repository/tab/entity/WindowProductToolBarVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C606840NkN invoke(C606880NkR p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        List<C0NRB> listLIZIZ = p0.LIZIZ();
        if (listLIZIZ == null) {
            listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        C606710NkA c606710NkALIZ = C606700Nk9.LIZ(listLIZIZ);
        C606900NkT c606900NkT = WindowLayoutType.Companion;
        Integer numLIZ = p0.LIZ();
        c606900NkT.getClass();
        WindowLayoutType windowLayoutTypeLIZ = C606900NkT.LIZ(numLIZ);
        if (windowLayoutTypeLIZ == null) {
            windowLayoutTypeLIZ = WindowLayoutType.SINGLECOLUMN;
        }
        return new C606840NkN(c606710NkALIZ, windowLayoutTypeLIZ, null);
    }
}
