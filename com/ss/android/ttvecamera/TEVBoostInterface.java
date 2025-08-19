package com.ss.android.ttvecamera;

import X.C1766350vxO;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CapabilityType;
import android.ss.com.vboost.CustomRequest;
import android.ss.com.vboost.FrequencyLevel;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public final class TEVBoostInterface {

    /* loaded from: classes49.dex */
    public enum VBoostCapabilityType {
        UNKNOWN,
        CPU_FREQ_MIN,
        CPU_FREQ_MAX,
        CPU_CORE_MIN,
        CPU_CORE_MAX,
        GPU_FREQ_MIN,
        GPU_FREQ_MAX,
        BUS_FREQ_MIN,
        BUS_FREQ_MAX,
        UFS_FREQ_MIN,
        UFS_FREQ_MAX,
        TASK_PRIORITY,
        CPU_AFFINITY,
        IDLE_STATE,
        IO_PRELOAD,
        NETWORK_ENHANCE,
        PRESET_SCENE,
        THUMB_FETCH,
        VIBRATE_ENHANCE
    }

    public static boolean LIZIZ(VBoostCapabilityType vBoostCapabilityType) {
        return CapabilityScheduler.isSupportCapability(CapabilityType.valueOf(vBoostCapabilityType.ordinal()));
    }

    public static void LIZ(VBoostCapabilityType vBoostCapabilityType) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelRequest ");
        sb.append(vBoostCapabilityType.ordinal());
        C1766350vxO.LIZ("TEVBoostInterface", StringBuilderCache.release(sb));
        CustomRequest customRequest = new CustomRequest(CapabilityType.valueOf(vBoostCapabilityType.ordinal()), FrequencyLevel.LEVEL_0, 0L);
        customRequest.restore = true;
        CapabilityScheduler.requestCustomBoost(customRequest);
    }

    public static void LIZJ(VBoostCapabilityType vBoostCapabilityType, long j) {
        CustomRequest customRequest = new CustomRequest(CapabilityType.valueOf(vBoostCapabilityType.ordinal()), FrequencyLevel.valueOf(9), j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestCustomBoost ");
        sb.append(vBoostCapabilityType.ordinal());
        C1766350vxO.LIZ("TEVBoostInterface", StringBuilderCache.release(sb));
        CapabilityScheduler.requestCustomBoost(customRequest);
    }
}
