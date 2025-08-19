package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.AbstractC616920O1n;
import X.C0NPE;
import X.C607580NlZ;
import X.C611570Ns0;
import X.C611580Ns1;
import X.C614900NxN;
import X.C614910NxO;
import com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$dynamicTransformers$1$1$1 extends FunctionReferenceImpl implements Function1<C611570Ns0, C0NPE> {
    public WindowDataMapper$dynamicTransformers$1$1$1(Object obj) {
        super(1, obj, C607580NlZ.class, "dynamicDto2Vo", "dynamicDto2Vo(Lcom/bytedance/android/window/shop/repository/tab/entity/WindowDynamicItemVO$ShopWindowDynamicItemDTO;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(C611570Ns0 p0) {
        AbstractC616920O1n abstractC616920O1nLIZJ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        Integer numLIZIZ = p0.LIZIZ();
        if (numLIZIZ != null) {
            int iIntValue = numLIZIZ.intValue();
            String strLIZJ = p0.LIZJ();
            if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
                WindowDynamicViewCache windowDynamicViewCache = WindowDynamicViewCache.a;
                abstractC616920O1nLIZJ = WindowDynamicViewCache.LIZIZ(p0.LIZJ());
            } else {
                WindowDynamicViewCache windowDynamicViewCache2 = WindowDynamicViewCache.a;
                abstractC616920O1nLIZJ = WindowDynamicViewCache.LIZJ(p0.LJ());
            }
            if (abstractC616920O1nLIZJ != null) {
                return new C611580Ns1(iIntValue, abstractC616920O1nLIZJ, C614910NxO.LIZ(p0.LIZLLL()), C614900NxN.LIZ(p0.LIZ()));
            }
            return null;
        }
        return null;
    }
}
