package com.ss.android.ugc.aweme.helper.ambient;

import X.C1181130gjU;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;

/* loaded from: classes20.dex */
public final class PreLoadViewStateManager {
    public PreLoadViewState LIZ = PreLoadViewState.INITIALIZED;
    public final Map<PreLoadViewChangeStateAction, Function0<Unit>> LIZIZ;

    public PreLoadViewStateManager() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZIZ = linkedHashMap;
        linkedHashMap.put(PreLoadViewChangeStateAction.PRELOAD, new ALambdaS857S0100000_26(this, 308));
        linkedHashMap.put(PreLoadViewChangeStateAction.BIND, new ALambdaS857S0100000_26(this, 309));
        linkedHashMap.put(PreLoadViewChangeStateAction.RESET, new ALambdaS857S0100000_26(this, 310));
    }

    public final void LIZ(PreLoadViewChangeStateAction preLoadViewChangeStateAction, PreLoadViewState preLoadViewState) {
        PreLoadViewState preLoadViewState2 = this.LIZ;
        if (preLoadViewState2 == PreLoadViewState.BIND && preLoadViewChangeStateAction == PreLoadViewChangeStateAction.PRELOAD) {
            this.LIZ = PreLoadViewState.INITIALIZED;
            return;
        }
        if (preLoadViewState.compareTo(preLoadViewState2) < 0) {
            return;
        }
        this.LIZ = preLoadViewState;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cur state is ");
        sb.append(this.LIZ);
        C1181130gjU.LIZJ("PreLoadViewStateManager", StringBuilderCache.release(sb));
    }
}
