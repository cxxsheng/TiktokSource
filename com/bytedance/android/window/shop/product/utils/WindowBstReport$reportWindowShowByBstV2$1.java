package com.bytedance.android.window.shop.product.utils;

import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.BstSDK;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowBstReport$reportWindowShowByBstV2$1 extends FunctionReferenceImpl implements Function1<BstItem, Unit> {
    public WindowBstReport$reportWindowShowByBstV2$1(Object obj) {
        super(1, obj, BstSDK.class, "autoShowTrack", "autoShowTrack(Lcom/bytedance/android/bst/api/BstItem;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BstItem bstItem) {
        invoke2(bstItem);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(BstItem p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((BstSDK) this.receiver).autoShowTrack(p0);
    }
}
