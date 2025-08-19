package com.bytedance.bdp.appbase.service.protocol.locate;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class LocateReporterService extends ContextService<BdpAppContext> {
    public abstract void report();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocateReporterService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
