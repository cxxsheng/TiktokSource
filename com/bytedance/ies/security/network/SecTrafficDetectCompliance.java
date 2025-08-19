package com.bytedance.ies.security.network;

import X.C1242280iK7;
import X.C1243010iLI;
import X.InterfaceC1241830iJO;
import com.bytedance.timon.network.api.INetworkComplianceApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SecTrafficDetectCompliance implements INetworkComplianceApi {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(44));

    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final String name() {
        return "SecTrafficDetect";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final INetworkComplianceApi.Type LIZ() {
        return INetworkComplianceApi.Type.TRAFFIC_GUARD;
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final INetworkComplianceApi.Priority priority() {
        return INetworkComplianceApi.Priority.MIDDLE;
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final C1243010iLI LIZIZ(C1242280iK7 networkOriginInfo) {
        Intrinsics.checkNotNullParameter(networkOriginInfo, "networkOriginInfo");
        ((InterfaceC1241830iJO) this.LIZ.getValue()).LIZ(networkOriginInfo);
        return null;
    }
}
