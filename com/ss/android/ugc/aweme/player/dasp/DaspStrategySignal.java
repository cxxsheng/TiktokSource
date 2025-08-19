package com.ss.android.ugc.aweme.player.dasp;

import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.dasp.DaspPlayerListeners;
import com.ss.android.ugc.aweme.player.sdk.api.IStrategyCenterEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DaspStrategySignal implements IStrategyCenterEvent {
    @Override // com.ss.android.ugc.aweme.player.sdk.api.IStrategyCenterEvent
    public void onDaspStrategy(int i, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("simp ctl: onDaspStrategy key | ");
        sb.append(i);
        sb.append(" : ");
        sb.append(obj);
        Log.i("[DASP-SL]", StringBuilderCache.release(sb));
        DaspControlDispatcher.LIZ.onStrategyEvent("", i, obj);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IStrategyCenterEvent
    public void onEvent(String str, int i, int i2, String str2) {
        if (i != 2501) {
            if (i == 2504) {
                DaspPlayerListeners.LIZ(DaspPlayerListeners.PlayerDemandListener.DemandType.Multi, i2);
                return;
            }
            return;
        }
        DaspPlayerListeners.LIZ(DaspPlayerListeners.PlayerDemandListener.DemandType.Label, i2);
    }
}
