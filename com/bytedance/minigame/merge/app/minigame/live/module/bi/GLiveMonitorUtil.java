package com.bytedance.minigame.merge.app.minigame.live.module.bi;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS31S1201000_11;
import kotlin.jvm.internal.ALambdaS33S1100100_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GLiveMonitorUtil {
    public static final GLiveMonitorUtil INSTANCE = new GLiveMonitorUtil();

    public final void duration(BdpAppContext bdpAppCtx, String cost, long j) {
        Intrinsics.checkNotNullParameter(bdpAppCtx, "bdpAppCtx");
        Intrinsics.checkNotNullParameter(cost, "cost");
        BdpPool.runOnAsyncIfMain(new ALambdaS33S1100100_11(bdpAppCtx, cost, j, 1));
    }

    public final void event(BdpAppContext bdpAppCtx, String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(bdpAppCtx, "bdpAppCtx");
        Intrinsics.checkNotNullParameter(event, "event");
        BdpPool.runOnAsyncIfMain(new ALambdaS140S1200000_11(jSONObject, event, bdpAppCtx, 8));
    }

    public final void statusRate(BdpAppContext bdpAppCtx, String serviceName, int i, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(bdpAppCtx, "bdpAppCtx");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        BdpPool.runOnAsyncIfMain(new ALambdaS31S1201000_11(bdpAppCtx, serviceName, i, jSONObject, 0));
    }
}
