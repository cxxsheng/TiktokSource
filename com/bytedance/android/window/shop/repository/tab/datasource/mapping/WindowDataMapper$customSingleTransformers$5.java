package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C607330NlA;
import X.C607390NlG;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$customSingleTransformers$5 extends FunctionReferenceImpl implements Function1<Object, C607330NlA> {
    public WindowDataMapper$customSingleTransformers$5(Object obj) {
        super(1, obj, C607390NlG.class, "create", "create(Ljava/lang/Object;)Lcom/bytedance/android/window/shop/repository/tab/entity/WindowProductEmptyWithCategoryAnchorVO;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final C607330NlA invoke(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return new C607330NlA();
    }
}
