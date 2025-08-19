package com.bytedance.bdp.appbase.service.protocol.identifier;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class IdentifierService extends ContextService<BdpAppContext> {
    public abstract int getRequestIdentifyId();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdentifierService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
