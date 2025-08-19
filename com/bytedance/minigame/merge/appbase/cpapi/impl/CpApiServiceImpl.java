package com.bytedance.minigame.merge.appbase.cpapi.impl;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class CpApiServiceImpl extends CpApiService {
    public final Lazy mApiRuntime$delegate;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService
    public CpApiRuntime getApiRuntime() {
        return getMApiRuntime();
    }

    private final CpApiRuntime getMApiRuntime() {
        return (CpApiRuntime) this.mApiRuntime$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpApiServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mApiRuntime$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(context, 331));
    }
}
