package com.bytedance.android.livesdk.livecommerce.room.controller;

import X.InterfaceC1902420zUr;
import com.bytedance.android.livesdk.livecommerce.network.response.ECFlashResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public /* synthetic */ class CoreRequests$queryFlashAuth$1 extends FunctionReferenceImpl implements Function1<ECFlashResponse, Unit> {
    public CoreRequests$queryFlashAuth$1(Object obj) {
        super(1, obj, InterfaceC1902420zUr.class, "onSuccess", "onSuccess(Ljava/lang/Object;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ECFlashResponse eCFlashResponse) {
        ((InterfaceC1902420zUr) this.receiver).onSuccess(eCFlashResponse);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ECFlashResponse eCFlashResponse) {
        invoke2(eCFlashResponse);
        return Unit.INSTANCE;
    }
}
