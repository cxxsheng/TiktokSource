package com.bytedance.timon.network.impl.v2;

import com.bytedance.timon.network.api.v2.service.IEstimateService;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public final class EstimateService implements IEstimateService {
    public static volatile EstimateService LIZ;

    public static EstimateService LIZ() {
        if (LIZ == null) {
            synchronized (EstimateService.class) {
                if (LIZ == null) {
                    LIZ = new EstimateService();
                }
            }
        }
        return LIZ;
    }

    public EstimateService() {
        new ConcurrentHashMap();
    }
}
