package com.bytedance.android.livesdkapi.service;

import X.InterfaceRunnableC2272951Dr8;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import java.util.Map;

@ServiceLookup("com.bytedance.android.livesdk.summer.SummerService")
/* loaded from: classes46.dex */
public interface ISummerService extends IService, ISummerServiceForSaas {
    void cancelTask(int i);

    InterfaceRunnableC2272951Dr8 findTask(int i);

    int getLiveTheme();

    Map<String, Boolean> getStrategyMap();

    void onHostTrigger();

    void registerTask(int i, InterfaceRunnableC2272951Dr8 interfaceRunnableC2272951Dr8);

    void setLiveTheme(int i);
}
