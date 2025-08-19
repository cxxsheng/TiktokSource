package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DeviceOrientationHandler {
    public final BdpAppContext appContext;
    public final IDeviceOrientationCallback iDeviceOrientationCallback;
    public final Lazy sensorManager$delegate;

    /* loaded from: classes4.dex */
    public interface IDeviceOrientationCallback {
        void onOrientationBack(float[] fArr);
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final IDeviceOrientationCallback getIDeviceOrientationCallback() {
        return this.iDeviceOrientationCallback;
    }

    private final ISensorManager getSensorManager() {
        return (ISensorManager) this.sensorManager$delegate.getValue();
    }

    public final void stopListen() {
        ISensorManager sensorManager = getSensorManager();
        if (sensorManager != null) {
            sensorManager.unregisterCpApiAccelerometerListener();
        }
        ISensorManager sensorManager2 = getSensorManager();
        if (sensorManager2 != null) {
            sensorManager2.setCompassSensorType(3);
        }
        ISensorManager sensorManager3 = getSensorManager();
        if (sensorManager3 != null) {
            sensorManager3.setCompassSensorMode(0);
        }
    }

    public final void startListen(String listenType) {
        int i;
        Intrinsics.checkNotNullParameter(listenType, "listenType");
        if (getSensorManager() == null) {
            return;
        }
        if (Intrinsics.areEqual(listenType, "game")) {
            ISensorManager sensorManager = getSensorManager();
            if (sensorManager != null) {
                sensorManager.setCompassSensorType(1);
            }
            i = 20;
        } else if (Intrinsics.areEqual(listenType, "ui")) {
            ISensorManager sensorManager2 = getSensorManager();
            if (sensorManager2 != null) {
                sensorManager2.setCompassSensorType(2);
            }
            i = 60;
        } else {
            ISensorManager sensorManager3 = getSensorManager();
            if (sensorManager3 != null) {
                sensorManager3.setCompassSensorType(3);
            }
            i = CameraPositionSearchWaitTime.DEFAULT;
        }
        ISensorManager sensorManager4 = getSensorManager();
        if (sensorManager4 != null) {
            sensorManager4.setCompassInterval(i);
        }
        ISensorManager sensorManager5 = getSensorManager();
        if (sensorManager5 != null) {
            sensorManager5.setCompassSensorMode(1);
        }
        ISensorManager sensorManager6 = getSensorManager();
        if (sensorManager6 != null) {
            sensorManager6.registerCpApiCompassListener(new ISensorManager.CompassListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.device.DeviceOrientationHandler.startListen.1
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager.CompassListener
                public void onCompassDataChange(float f) {
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager.CompassListener
                public void onCompassDatasChange(float[] arrays) {
                    Intrinsics.checkNotNullParameter(arrays, "arrays");
                    DeviceOrientationHandler.this.getIDeviceOrientationCallback().onOrientationBack(arrays);
                }
            });
        }
    }

    public DeviceOrientationHandler(BdpAppContext appContext, IDeviceOrientationCallback iDeviceOrientationCallback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(iDeviceOrientationCallback, "iDeviceOrientationCallback");
        this.appContext = appContext;
        this.iDeviceOrientationCallback = iDeviceOrientationCallback;
        this.sensorManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 199));
    }
}
