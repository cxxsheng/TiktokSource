package com.bytedance.ug.sdk.lucky.service.motion;

import android.hardware.SensorManager;

/* loaded from: classes19.dex */
public final class MotionServiceDownGradeImpl implements IMotionService {
    @Override // com.bytedance.ug.sdk.lucky.service.motion.IMotionService
    public final boolean registerMotionListener(IMotionListenerConfig iMotionListenerConfig, String str) {
        return false;
    }

    @Override // com.bytedance.ug.sdk.lucky.service.motion.IMotionService
    public final void startShakeSensor(SensorManager sensorManager) {
    }

    @Override // com.bytedance.ug.sdk.lucky.service.motion.IMotionService
    public final void stopShakeSensor() {
    }

    @Override // com.bytedance.ug.sdk.lucky.service.motion.IMotionService
    public final boolean unRegisterMotionListener(String str) {
        return false;
    }
}
