package com.bytedance.timon.network.api;

import com.google.gson.JsonObject;
import kotlin.Deprecated;

@Deprecated(message = "V2 版本已废弃（不会调用），新System请通过SPI形式初始化，Pipeline逻辑转移至TimonNetworkFrame")
/* loaded from: classes21.dex */
public interface INetworkComplianceApiService {
    String LIZ();

    String LIZIZ();

    void LIZJ(JsonObject jsonObject);

    void init();
}
