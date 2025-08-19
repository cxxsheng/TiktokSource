package com.bytedance.minigame.merge.appbase.service.protocol.cloud;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class LiteCloudService extends ContextService<BdpAppContext> {
    public abstract Map<String, String> getRequestHeader();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiteCloudService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
