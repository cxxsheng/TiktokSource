package com.ss.android.ugc.aweme.ml.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("smart_playtime_predict_config_v2")
/* loaded from: classes36.dex */
public final class SmartPlaytimePredictExperiment {

    @Group(isDefault = true, value = "通用播放时长预测服务配置")
    public static final SmartPlaytimePredictConfig DEFAULT = null;
    public static final SmartPlaytimePredictExperiment INSTANCE = new SmartPlaytimePredictExperiment();
    public static boolean hasInit;
    public static SmartPlaytimePredictConfig serviceConfig;

    public final SmartPlaytimePredictConfig getDEFAULT() {
        return DEFAULT;
    }

    public final SmartPlaytimePredictConfig getPlaytimePredictServiceConfig() {
        if (!hasInit) {
            ABManager aBManager = ABManager.getInstance();
            SmartPlaytimePredictConfig smartPlaytimePredictConfig = DEFAULT;
            SmartPlaytimePredictConfig smartPlaytimePredictConfig2 = (SmartPlaytimePredictConfig) aBManager.getValueSafely(true, "smart_playtime_predict_config_v2", 31744, SmartPlaytimePredictConfig.class, smartPlaytimePredictConfig);
            if (smartPlaytimePredictConfig2 != null) {
                smartPlaytimePredictConfig = smartPlaytimePredictConfig2;
            }
            serviceConfig = smartPlaytimePredictConfig;
            hasInit = true;
        }
        return serviceConfig;
    }
}
