package com.minigame.merge.miniapp.host;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedServiceCn;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class HostRelatedServiceCnImpl extends HostRelatedServiceCn {
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedServiceCn
    public long getUseDuration() {
        return 1000L;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostRelatedServiceCnImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
