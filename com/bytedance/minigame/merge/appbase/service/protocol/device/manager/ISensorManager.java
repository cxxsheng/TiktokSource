package com.bytedance.minigame.merge.appbase.service.protocol.device.manager;

import X.C1799310woY;

/* loaded from: classes30.dex */
public interface ISensorManager {

    public interface AccelerometerListener {
        void onAccelerometerDataChange(float f, float f2, float f3);
    }

    public interface CompassListener {
        void onCompassDataChange(float f);

        void onCompassDatasChange(float[] fArr);
    }

    public interface GyroscopeListener {
        void onGyroscopeDataChange(C1799310woY c1799310woY, int i);
    }

    boolean registerAccelerometerListener(AccelerometerListener accelerometerListener);

    boolean registerCompassListener(CompassListener compassListener);

    boolean registerCpApiAccelerometerListener(AccelerometerListener accelerometerListener);

    boolean registerCpApiCompassListener(CompassListener compassListener);

    boolean registerCpApiGyroscopeListener(GyroscopeListener gyroscopeListener);

    boolean registerGyroscopeListener(GyroscopeListener gyroscopeListener);

    void setAccelerometerInterval(int i);

    void setCompassInterval(int i);

    void setCompassSensorMode(int i);

    void setCompassSensorType(int i);

    void setGyroscopeInterval(int i);

    void unregisterAccelerometerListener(AccelerometerListener accelerometerListener);

    void unregisterCompassListener(CompassListener compassListener);

    void unregisterCpApiAccelerometerListener();

    void unregisterCpApiCompassListener();

    void unregisterCpApiGyroscopeListener();

    void unregisterGyroscopeListener(GyroscopeListener gyroscopeListener);
}
