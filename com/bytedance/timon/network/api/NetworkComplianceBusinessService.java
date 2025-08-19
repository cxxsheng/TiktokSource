package com.bytedance.timon.network.api;

import X.InterfaceC832770Weu;
import com.bytedance.timon.network.api.model.BaseNetworkMatchConfig;
import com.bytedance.timonbase.ITMBusinessService;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.Deprecated;

@Deprecated(message = "V2 版本已废弃（不会调用），新System请通过SPI形式初始化，Pipeline逻辑转移至TimonNetworkFrame")
/* loaded from: classes21.dex */
public interface NetworkComplianceBusinessService extends ITMBusinessService {
    BaseNetworkMatchConfig LJII(String str, String str2, List<? extends BaseNetworkMatchConfig> list);

    boolean LJIJJLI();

    JsonObject LJJIIJ(String str);

    void LJJIJIL(INetworkComplianceApi iNetworkComplianceApi);

    InterfaceC832770Weu getStore();
}
