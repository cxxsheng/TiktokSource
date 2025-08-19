package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C369201Ot;
import X.C597910NQk;
import X.C597920NQl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$productSingleTransformers$4 extends FunctionReferenceImpl implements Function1<C369201Ot, C597910NQk> {
    public WindowDataMapper$productSingleTransformers$4(Object obj) {
        super(1, obj, C597920NQl.class, "transFromDto", "transFromDto(Lcom/bytedance/android/window/shop/repository/dto/WindowHintTextDTO;)Lcom/bytedance/android/window/shop/repository/tab/entity/product/WindowHintTextVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C597910NQk invoke(C369201Ot p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        String strLIZ = p0.LIZ();
        if (strLIZ == null) {
            return null;
        }
        return new C597910NQk(strLIZ);
    }
}
