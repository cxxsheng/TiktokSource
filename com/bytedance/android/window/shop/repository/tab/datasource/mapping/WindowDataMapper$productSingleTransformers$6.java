package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C605410Ni4;
import X.C607070Nkk;
import X.C607580NlZ;
import X.C610010NpU;
import X.C611120NrH;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$productSingleTransformers$6 extends FunctionReferenceImpl implements Function1<C610010NpU, C0NPE> {
    public WindowDataMapper$productSingleTransformers$6(Object obj) {
        super(1, obj, C607580NlZ.class, "couponBarDto2Vo", "couponBarDto2Vo(Lcom/bytedance/android/window/shop/repository/dto/WindowCouponItemDTO;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(C610010NpU p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C605410Ni4<C607070Nkk> c605410Ni4 = C607070Nkk.k;
        List<C611120NrH> listLIZ = p0.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            return new C607070Nkk(listLIZ);
        }
        return new C607070Nkk(CollectionsKt__CollectionsKt.emptyList());
    }
}
