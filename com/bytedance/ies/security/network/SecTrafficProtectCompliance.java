package com.bytedance.ies.security.network;

import X.C1241850iJQ;
import X.C1241910iJW;
import X.C1242280iK7;
import X.C1243010iLI;
import X.InterfaceC1241830iJO;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.timon.network.api.INetworkComplianceApi;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SecTrafficProtectCompliance implements INetworkComplianceApi {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(45));

    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final String name() {
        return "SecTrafficProtect";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final INetworkComplianceApi.Type LIZ() {
        return INetworkComplianceApi.Type.REQUEST_FUSE;
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final INetworkComplianceApi.Priority priority() {
        return INetworkComplianceApi.Priority.MIDDLE;
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final C1243010iLI LIZIZ(C1242280iK7 networkOriginInfo) {
        Intrinsics.checkNotNullParameter(networkOriginInfo, "networkOriginInfo");
        Map<String, String> mapLIZIZ = ((InterfaceC1241830iJO) this.LIZ.getValue()).LIZIZ(networkOriginInfo);
        if (mapLIZIZ.isEmpty()) {
            return null;
        }
        if (mapLIZIZ.keySet().contains("drop")) {
            return new C1243010iLI(null, null, null, null, true, false, 47);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = mapLIZIZ.get("refer");
        if (str != null) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1241910iJW c1241910iJW = C1241850iJQ.LIZ;
            C1241910iJW c1241910iJW2 = (C1241910iJW) settingsManager.getValueSafely("security_net_url_trace_settings", C1241910iJW.class, c1241910iJW);
            if (c1241910iJW2 != null) {
                c1241910iJW = c1241910iJW2;
            }
            linkedHashMap.put(c1241910iJW.LJII(), str);
        }
        return new C1243010iLI(null, linkedHashMap, null, null, false, mapLIZIZ.containsKey("no_cookie"), 29);
    }
}
