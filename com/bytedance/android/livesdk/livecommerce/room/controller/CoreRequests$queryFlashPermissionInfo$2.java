package com.bytedance.android.livesdk.livecommerce.room.controller;

import X.InterfaceC1902420zUr;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public final /* synthetic */ class CoreRequests$queryFlashPermissionInfo$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    public CoreRequests$queryFlashPermissionInfo$2(Object obj) {
        super(1, obj, InterfaceC1902420zUr.class, "onError", "onError(Ljava/lang/Throwable;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th) {
        ((InterfaceC1902420zUr) this.receiver).onError(th);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke2(th);
        return Unit.INSTANCE;
    }
}
