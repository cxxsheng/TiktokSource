package com.bytedance.ies.motion.config;

import X.C2361651HQa;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes48.dex */
public enum AccelerationSensorStrategy {
    ORIGIN_ACCELEROMETER("origin_accelerometer", "非线性-原始数据", CollectionsKt__CollectionsJVMKt.listOf(1)),
    ORIGIN_LINEAR("origin_linear", "线性-原始数据", CollectionsKt__CollectionsJVMKt.listOf(10)),
    ACCELEROMETER_GRAVITY_LINEAR("accelerometer_gravity_linear", "线性-[非线性加速-重力]", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 9})),
    ACCELEROMETER_ORIENTATION_LINEAR("accelerometer_orientation_linear", "线性-[非线性加速-旋转重力拆解]", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 3})),
    LOW_PASS_FILTER_LINEAR("lpf_linear", "线性-低通滤波", CollectionsKt__CollectionsJVMKt.listOf(1));

    public static final C2361651HQa Companion = new Object() { // from class: X.1HQa
    };
    public final String desc;
    public final String id;
    public final List<Integer> requiredSensors;

    public final String getDesc() {
        return this.desc;
    }

    public final String getId() {
        return this.id;
    }

    public final List<Integer> getRequiredSensors() {
        return this.requiredSensors;
    }

    AccelerationSensorStrategy(String str, String str2, List list) {
        this.id = str;
        this.desc = str2;
        this.requiredSensors = list;
    }
}
