package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C607320Nl9;
import X.C607380NlF;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$customSingleTransformers$4 extends FunctionReferenceImpl implements Function1<Object, C607320Nl9> {
    public WindowDataMapper$customSingleTransformers$4(Object obj) {
        super(1, obj, C607380NlF.class, "create", "create(Ljava/lang/Object;)Lcom/bytedance/android/window/shop/repository/tab/entity/WindowProductEmptyVO;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final C607320Nl9 invoke(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return new C607320Nl9();
    }
}
