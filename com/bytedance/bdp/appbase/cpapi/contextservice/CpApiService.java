package com.bytedance.bdp.appbase.cpapi.contextservice;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class CpApiService extends ContextService<BdpAppContext> {
    public abstract IApiRuntime getApiRuntime();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpApiService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
