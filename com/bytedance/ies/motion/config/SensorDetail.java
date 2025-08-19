package com.bytedance.ies.motion.config;

import X.C01ZF;
import X.C1HQU;
import com.bytedance.ies.motion.MotionAlgorithm;
import com.bytedance.ies.motion.SensitivityParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class SensorDetail {
    public static final C1HQU Companion = new C1HQU();

    @SerializedName("sensitivity_param")
    public SensitivityParam sensitivityParam;
    public transient AccelerationSensorStrategy sensorStrategy = AccelerationSensorStrategy.ORIGIN_LINEAR;
    public transient MotionAlgorithm algorithm = MotionAlgorithm.UTurn;

    public final MotionAlgorithm getAlgorithm() {
        return this.algorithm;
    }

    public final SensitivityParam getSensitivityParam() {
        return this.sensitivityParam;
    }

    public final AccelerationSensorStrategy getSensorStrategy() {
        return this.sensorStrategy;
    }

    public final boolean isCheckUTurn() {
        if (this.algorithm == MotionAlgorithm.UTurn) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("strategy: ");
        sb2.append(this.sensorStrategy.getId());
        sb2.append(", ");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("algorithm: ");
        sb3.append(this.algorithm.getKey());
        sb3.append(", ");
        sb.append(StringBuilderCache.release(sb3));
        sb.append("sensitivity_param: ");
        sb.append(C01ZF.LIZ(this.sensitivityParam));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "stringBuilder.toString()");
        return string;
    }

    public final void setSensitivityParam(SensitivityParam sensitivityParam) {
        this.sensitivityParam = sensitivityParam;
    }

    public final void setAlgorithm(MotionAlgorithm motionAlgorithm) {
        Intrinsics.checkNotNullParameter(motionAlgorithm, "<set-?>");
        this.algorithm = motionAlgorithm;
    }

    public final void setSensorStrategy(AccelerationSensorStrategy accelerationSensorStrategy) {
        Intrinsics.checkNotNullParameter(accelerationSensorStrategy, "<set-?>");
        this.sensorStrategy = accelerationSensorStrategy;
    }
}
