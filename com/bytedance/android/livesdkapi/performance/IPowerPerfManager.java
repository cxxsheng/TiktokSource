package com.bytedance.android.livesdkapi.performance;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import java.util.HashMap;

@ServiceLookup("com.bytedance.android.livesdk.performance.PowerPerfManager")
/* loaded from: classes16.dex */
public interface IPowerPerfManager extends IService {
    void doJatoBigCore();

    void doJatoBoostCpu(long j);

    void doJatoRestCore();

    void threadPerfStart();

    HashMap<String, Double> threadPerfStop(HashMap<String, Integer> map);
}
