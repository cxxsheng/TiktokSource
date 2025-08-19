package com.ss.android.ugc.aweme.search.op.standard;

import X.C1184760gpL;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchColdLaunchOptExperiment;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class DeviceScoreCacheManager {
    public static final DeviceScoreCacheManager INSTANCE = new DeviceScoreCacheManager();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(780));

    @JvmStatic
    public static final float getOrUpdateDeviceScore() {
        INSTANCE.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = LIZ;
        long j = jCurrentTimeMillis - ((Keva) lazy.getValue()).getLong("last_update_time", 0L);
        if ((((Keva) lazy.getValue()).getInt("update_count", 0) <= ((C1184760gpL) SearchColdLaunchOptExperiment.LIZIZ.getValue()).LIZIZ() || j <= 86400) && ((Keva) lazy.getValue()).getFloat("device_score", -1.0f) > 0.0f) {
            return ((Keva) lazy.getValue()).getFloat("device_score", -1.0f);
        }
        float byteBenchDeviceScore = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).benchmarkService().getByteBenchDeviceScore();
        ((Keva) lazy.getValue()).storeLong("last_update_time", System.currentTimeMillis());
        ((Keva) lazy.getValue()).storeFloat("device_score", byteBenchDeviceScore);
        return byteBenchDeviceScore;
    }
}
