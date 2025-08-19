package com.bytedance.bdp.appbase.service.protocol.domains;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class DomainService extends ContextService<BdpAppContext> {
    public abstract Map<String, List<String>> getDomainMap();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DomainService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
