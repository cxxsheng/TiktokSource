package com.bytedance.timon.network.impl;

import X.C1242710iKo;
import X.C1242950iLC;
import X.C1243230iLe;
import X.C489501og;
import X.InterfaceC832770Weu;
import com.bytedance.timon.network.api.INetworkComplianceApi;
import com.bytedance.timon.network.api.NetworkComplianceBusinessService;
import com.bytedance.timon.network.api.model.BaseNetworkMatchConfig;
import com.bytedance.timon.network.impl.config.NetConfigManager;
import com.bytedance.timon.network.impl.config.NetworkMonitorKeva;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

@Deprecated(message = "V2 版本已废弃（不会调用），新Service参考NetworkCoreService，新System请通过SPI形式初始化，Pipeline逻辑转移至TimonNetworkFrame")
/* loaded from: classes21.dex */
public final class NetworkComplianceBusinessServiceImpl implements NetworkComplianceBusinessService {
    public static volatile NetworkComplianceBusinessServiceImpl LIZ;

    public static NetworkComplianceBusinessServiceImpl LJIIJJI() {
        if (LIZ == null) {
            synchronized (NetworkComplianceBusinessServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NetworkComplianceBusinessServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.network.api.NetworkComplianceBusinessService
    public final InterfaceC832770Weu getStore() {
        Lazy lazy = NetworkMonitorKeva.LIZ;
        return (InterfaceC832770Weu) NetworkMonitorKeva.LIZ.getValue();
    }

    public static NetworkComplianceBusinessService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(NetworkComplianceBusinessService.class, false);
        if (serviceFromMap != null) {
            return (NetworkComplianceBusinessService) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.bytedance.timon.network.api.NetworkComplianceBusinessService
    public final boolean LJIJJLI() {
        long j = C1242710iKo.LIZJ;
        if (j == 0) {
            return false;
        }
        if (j != 1 && Random.Default.nextDouble(0.0d, Math.abs(C1242710iKo.LIZJ)) > 1.0d) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.timon.network.api.NetworkComplianceBusinessService
    public final JsonObject LJJIIJ(String str) {
        NetConfigManager.LIZJ.getClass();
        return NetConfigManager.LIZ(str);
    }

    @Override // com.bytedance.timon.network.api.NetworkComplianceBusinessService
    public final void LJJIJIL(INetworkComplianceApi iNetworkComplianceApi) {
        CopyOnWriteArrayList<INetworkComplianceApi> copyOnWriteArrayList = C1242950iLC.LIZ;
        if (!copyOnWriteArrayList.contains(iNetworkComplianceApi)) {
            copyOnWriteArrayList.add(iNetworkComplianceApi);
        }
    }

    @Override // com.bytedance.timon.network.api.NetworkComplianceBusinessService
    public final BaseNetworkMatchConfig LJII(String str, String str2, List<? extends BaseNetworkMatchConfig> list) {
        for (BaseNetworkMatchConfig baseNetworkMatchConfig : list) {
            int i = C1243230iLe.LIZ[baseNetworkMatchConfig.getMatchType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && C489501og.LIZ(str2, baseNetworkMatchConfig.getHosts()) && C489501og.LIZIZ(baseNetworkMatchConfig.getPath(), str)) {
                            return baseNetworkMatchConfig;
                        }
                    } else if (Intrinsics.areEqual(str, baseNetworkMatchConfig.getPath()) && C489501og.LIZ(str2, baseNetworkMatchConfig.getHosts())) {
                        return baseNetworkMatchConfig;
                    }
                } else {
                    List<String> hosts = baseNetworkMatchConfig.getHosts();
                    if (hosts.isEmpty() || hosts.contains(str2)) {
                        if (C489501og.LIZIZ(baseNetworkMatchConfig.getPath(), str)) {
                            return baseNetworkMatchConfig;
                        }
                    }
                }
            } else if (Intrinsics.areEqual(baseNetworkMatchConfig.getPath(), str)) {
                List<String> hosts2 = baseNetworkMatchConfig.getHosts();
                if (hosts2.isEmpty()) {
                    return baseNetworkMatchConfig;
                }
                if (hosts2.contains(str2)) {
                    return baseNetworkMatchConfig;
                }
            } else {
                continue;
            }
        }
        return null;
    }
}
