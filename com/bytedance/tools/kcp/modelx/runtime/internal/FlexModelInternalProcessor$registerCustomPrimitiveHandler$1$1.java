package com.bytedance.tools.kcp.modelx.runtime.internal;

import X.C21248617yr;
import X.InterfaceC21250017z5;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class FlexModelInternalProcessor$registerCustomPrimitiveHandler$1$1 extends FunctionReferenceImpl implements Function2<C21248617yr, InterfaceC21250017z5<?>, Unit> {
    public FlexModelInternalProcessor$registerCustomPrimitiveHandler$1$1(Object obj) {
        super(2, obj, C21248617yr.class, "registerCustomPrimitiveHandler", "registerCustomPrimitiveHandler(Lcom/bytedance/tools/kcp/modelx/runtime/CustomPrimitiveHandler;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C21248617yr c21248617yr, InterfaceC21250017z5<?> interfaceC21250017z5) {
        invoke2(c21248617yr, interfaceC21250017z5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C21248617yr p0, InterfaceC21250017z5<?> p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        InterfaceC21250017z5 handler = (InterfaceC21250017z5) p0;
        Intrinsics.checkNotNullParameter(handler, "handler");
        FlexModelInternalProcessor.LIZLLL(handler);
    }
}
