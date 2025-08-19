package com.bytedance.android.livesdk.livecommerce.room.controller;

import X.InterfaceC1902420zUr;
import com.bytedance.android.livesdk.livecommerce.network.response.ECFlashPermissionInfoResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public final /* synthetic */ class CoreRequests$queryFlashPermissionInfo$1 extends FunctionReferenceImpl implements Function1<ECFlashPermissionInfoResponse, Unit> {
    public CoreRequests$queryFlashPermissionInfo$1(Object obj) {
        super(1, obj, InterfaceC1902420zUr.class, "onSuccess", "onSuccess(Ljava/lang/Object;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ECFlashPermissionInfoResponse eCFlashPermissionInfoResponse) {
        ((InterfaceC1902420zUr) this.receiver).onSuccess(eCFlashPermissionInfoResponse);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ECFlashPermissionInfoResponse eCFlashPermissionInfoResponse) {
        invoke2(eCFlashPermissionInfoResponse);
        return Unit.INSTANCE;
    }
}
