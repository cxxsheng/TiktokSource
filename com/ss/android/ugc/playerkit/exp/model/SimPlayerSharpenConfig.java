package com.ss.android.ugc.playerkit.exp.model;

import X.C13NU;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes16.dex */
public class SimPlayerSharpenConfig {
    public int algType;
    public double batteryPercent;
    public int closeSpFromBegin;
    public int dynamicAdjustSharpenParam;
    public boolean enable;
    public boolean enableDash;
    public int fpsThreshold;
    public int maxHeight;
    public int maxWidth;
    public int useBmfComponent;
    public double vvPercent;
    public Map<Long, Long> qualityTypeDurationThreshold = new HashMap();
    public Map<Long, Long> resolutionDurationThreshold = new HashMap();
    public int poolSize = 6;
    public float weightThresh = 2.0f;
    public float globalThresh = 3.0f;
    public float overFlowRatio = 0.1f;
    public int enableAdaptive = 1;
    public float initialWeight = 1200.0f;
    public float lowWeightThresh = 1.0f;
    public boolean enableHorizontalVideo = true;

    public static boolean enableHorizontalVideoSharpen(SimPlayerSharpenConfig simPlayerSharpenConfig) {
        if (simPlayerSharpenConfig != null && simPlayerSharpenConfig.enableHorizontalVideo) {
            return true;
        }
        return false;
    }

    public static boolean belowFpsThreshold(SimPlayerSharpenConfig simPlayerSharpenConfig, int i) {
        if (simPlayerSharpenConfig == null) {
            return false;
        }
        int i2 = simPlayerSharpenConfig.fpsThreshold;
        if (i2 > 0 && i >= i2) {
            return false;
        }
        return true;
    }

    public static boolean belowDurationThreshold(SimPlayerSharpenConfig simPlayerSharpenConfig, int i, long j) {
        Map<Long, Long> map;
        Long l;
        if (simPlayerSharpenConfig == null || (map = simPlayerSharpenConfig.resolutionDurationThreshold) == null || (l = map.get(Long.valueOf(i))) == null || j >= l.longValue() * 1000) {
            return false;
        }
        return true;
    }

    public static boolean belowDurationThreshold(SimPlayerSharpenConfig simPlayerSharpenConfig, int i, String str, int i2, int i3, long j) {
        Long l;
        if (simPlayerSharpenConfig == null) {
            return false;
        }
        Map<Long, Long> map = simPlayerSharpenConfig.qualityTypeDurationThreshold;
        if (map != null && (l = map.get(Long.valueOf(i))) != null) {
            if (j >= l.longValue() * 1000) {
                return false;
            }
            return true;
        }
        return belowDurationThreshold(simPlayerSharpenConfig, C13NU.LIZ(i, i2, i3, str), j);
    }
}
