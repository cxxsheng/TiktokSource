package com.ss.android.ugc.aweme.miniapp_api.services;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class InvokeHandlerDefault implements IInvokeHandler {
    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IInvokeHandler
    public void invoke() {
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IInvokeHandler
    public void invoke(int i, Function1<? super String, Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        runnable.invoke(null);
    }
}
