package com.minigame.merge.miniapp.base.identifier;

import X.C495570JOu;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.identifier.IdentifierService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class IdentifierServiceImpl extends IdentifierService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.identifier.IdentifierService
    public int getRequestIdentifyId() {
        return C495570JOu.LIZ.incrementAndGet();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdentifierServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
