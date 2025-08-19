package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C595990NJa;
import X.C607600Nlb;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$headerTransformers$7 extends FunctionReferenceImpl implements Function1<Object, C0NPE> {
    public WindowDataMapper$headerTransformers$7(Object obj) {
        super(1, obj, C607600Nlb.class, "whateverToEmptyVo", "whateverToEmptyVo(Ljava/lang/Object;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return new C595990NJa();
    }
}
