package com.minigame.merge.miniapp.base.performance;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.performance.MiniProgramPerformanceService;
import com.minigame.merge.miniapp.debug.PerformanceService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class MiniProgramPerformanceServiceImpl extends MiniProgramPerformanceService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.performance.MiniProgramPerformanceService
    public JSONArray getPerformanceTimingArray() {
        JSONArray performanceTimingArray = ((PerformanceService) getAppContext().getService(PerformanceService.class)).getPerformanceTimingArray();
        Intrinsics.checkNotNullExpressionValue(performanceTimingArray, "appContext.getService(Pe…a).performanceTimingArray");
        return performanceTimingArray;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniProgramPerformanceServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
