package com.bytedance.sdk.bridge.auth;

import X.C817770Vvo;
import com.bytedance.sdk.bridge.BridgeMethodInfo;

/* loaded from: classes13.dex */
public abstract class AbsBridgeAuthFilter<T> implements BridgeAuthFilter<T> {
    public abstract boolean auth(T t2, BridgeMethodInfo bridgeMethodInfo);

    @Override // com.bytedance.sdk.bridge.auth.BridgeAuthFilter
    public boolean doAuthFilter(T t2, BridgeMethodInfo bridgeMethodInfo, C817770Vvo<T> c817770Vvo) {
        if (auth(t2, bridgeMethodInfo)) {
            return true;
        }
        return c817770Vvo.LIZ(t2, bridgeMethodInfo);
    }
}
