package com.bytedance.android.livesdkapi.service.gamecp;

import java.util.Map;

/* loaded from: classes35.dex */
public interface ILiveMonitorService {
    Double getCpuRate();

    Double getGpuUsed();

    Float getTemperature();

    void onModuleStart(String str, Map<String, String> map);

    void onModuleStop(String str);
}
