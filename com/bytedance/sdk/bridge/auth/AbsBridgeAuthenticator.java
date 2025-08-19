package com.bytedance.sdk.bridge.auth;

import X.C817770Vvo;
import com.bytedance.sdk.bridge.BridgeMethodInfo;
import com.bytedance.sdk.bridge.IBridgeAuthenticator;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public abstract class AbsBridgeAuthenticator<T> implements IBridgeAuthenticator<T> {
    public final C817770Vvo<T> LIZ = new C817770Vvo<>();

    public AbsBridgeAuthenticator<T> add(BridgeAuthFilter<T> bridgeAuthFilter) {
        ((ArrayList) this.LIZ.LIZ).add(bridgeAuthFilter);
        return this;
    }

    @Override // com.bytedance.sdk.bridge.IBridgeAuthenticator
    public final boolean auth(T t2, BridgeMethodInfo bridgeMethodInfo) {
        boolean zLIZ = this.LIZ.LIZ(t2, bridgeMethodInfo);
        this.LIZ.LIZIZ = 0;
        return zLIZ;
    }
}
