package com.ss.android.ugc.aweme.goldbooster.motion;

import X.C1138000fbv;
import X.InterfaceC1138020fbx;
import android.hardware.SensorManager;
import com.bytedance.ug.sdk.lucky.service.motion.IMotionListenerConfig;
import com.bytedance.ug.sdk.lucky.service.motion.IMotionService;
import com.bytedance.ug.sdk.lucky.service.motion.MotionLevel;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.motion.GBMotionLevel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MotionServiceImpl implements IMotionService {
    @Override // com.bytedance.ug.sdk.lucky.service.motion.IMotionService
    public void stopShakeSensor() {
        GoldBoosterDowngradeImpl.LIZ().stopShakeSensor();
    }

    @Override // com.bytedance.ug.sdk.lucky.service.motion.IMotionService
    public void startShakeSensor(SensorManager sensorManager) {
        Intrinsics.checkNotNullParameter(sensorManager, "sensorManager");
        GoldBoosterDowngradeImpl.LIZ().startShakeSensor(sensorManager);
    }

    @Override // com.bytedance.ug.sdk.lucky.service.motion.IMotionService
    public boolean unRegisterMotionListener(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        GoldBoosterDowngradeImpl.LIZ().unRegisterMotionListener(key);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0fbw] */
    @Override // com.bytedance.ug.sdk.lucky.service.motion.IMotionService
    public boolean registerMotionListener(final IMotionListenerConfig config, String key) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(key, "key");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        GBMotionLevel gBMotionLevel = GBMotionLevel.MOTION_LEVEL_NORMAL;
        MotionLevel motionLevel = MotionLevel.MOTION_LEVEL_HIGH;
        MotionLevel motionLevel2 = config.LIZ;
        if (motionLevel == motionLevel2) {
            gBMotionLevel = GBMotionLevel.MOTION_LEVEL_HIGH;
        } else if (MotionLevel.MOTION_LEVEL_LOW == motionLevel2) {
            gBMotionLevel = GBMotionLevel.MOTION_LEVEL_LOW;
        }
        iGoldBoosterServiceLIZ.registerMotionListener(new C1138000fbv(gBMotionLevel, new InterfaceC1138020fbx() { // from class: X.0fbw
            @Override // X.InterfaceC1138020fbx
            public final void onShake() {
                config.LIZIZ.onShake();
            }
        }), key);
        return true;
    }
}
