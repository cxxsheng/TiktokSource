package com.bytedance.ies.motion.core;

import android.hardware.SensorEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes48.dex */
public final /* synthetic */ class RealSensor$start$1$1 extends FunctionReferenceImpl implements Function1<SensorEvent, Unit> {
    public RealSensor$start$1$1(RealSensor realSensor) {
        super(1, realSensor, RealSensor.class, "onSensorChanged", "onSensorChanged(Landroid/hardware/SensorEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SensorEvent sensorEvent) {
        invoke2(sensorEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ea  */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke2(android.hardware.SensorEvent r19) {
        /*
            Method dump skipped, instructions count: 831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.motion.core.RealSensor$start$1$1.invoke2(android.hardware.SensorEvent):void");
    }
}
