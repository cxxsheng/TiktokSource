package com.bytedance.android.livesdk.revenue.util;

import X.InterfaceC1630080sPb;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [T, U] */
/* loaded from: classes27.dex */
public /* synthetic */ class DataContextUtilsKt$transform$4<T, U> extends FunctionReferenceImpl implements Function1<U, T> {
    public DataContextUtilsKt$transform$4(Object obj) {
        super(1, obj, InterfaceC1630080sPb.class, "transformInv", "transformInv(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final T invoke(U p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return (T) ((InterfaceC1630080sPb) this.receiver).LIZIZ(p0);
    }
}
