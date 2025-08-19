package com.bytedance.minigame.merge.appbase.service.protocol.performance;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public abstract class MiniProgramPerformanceService extends ContextService<BdpAppContext> {
    public abstract JSONArray getPerformanceTimingArray();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniProgramPerformanceService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
