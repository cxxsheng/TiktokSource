package com.bytedance.bdp.appbase.service.protocol.device.manager;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public interface ISensorManager {

    public interface AccelerometerListener {
        void onAccelerometerDataChange(float f, float f2, float f3);
    }

    public interface CompassListener {
        void onCompassDataChange(float f);
    }

    public interface GyroscopeListener {
        void onGyroscopeDataChange(GyroscopeResult gyroscopeResult, int i);
    }

    boolean registerAccelerometerListener(AccelerometerListener accelerometerListener);

    boolean registerCompassListener(CompassListener compassListener);

    boolean registerCpApiAccelerometerListener(AccelerometerListener accelerometerListener);

    boolean registerCpApiCompassListener(CompassListener compassListener);

    boolean registerCpApiGyroscopeListener(GyroscopeListener gyroscopeListener);

    boolean registerGyroscopeListener(GyroscopeListener gyroscopeListener);

    void setAccelerometerInterval(int i);

    void setGyroscopeInterval(int i);

    void unregisterAccelerometerListener(AccelerometerListener accelerometerListener);

    void unregisterCompassListener(CompassListener compassListener);

    void unregisterCpApiAccelerometerListener();

    void unregisterCpApiCompassListener();

    void unregisterCpApiGyroscopeListener();

    void unregisterGyroscopeListener(GyroscopeListener gyroscopeListener);

    public static final class GyroscopeResult {
        public double LIZ;
        public double LIZIZ;
        public double LIZJ;
        public double LIZLLL;
        public double LJ;
        public double LJFF;
        public double LJI;

        public final double getPitch() {
            return this.LJ;
        }

        public final double getRoll() {
            return this.LIZLLL;
        }

        public final double getTime() {
            return this.LJI;
        }

        public final double getX() {
            return this.LIZ;
        }

        public final double getY() {
            return this.LIZIZ;
        }

        public final double getYaw() {
            return this.LJFF;
        }

        public final double getZ() {
            return this.LIZJ;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GyroscopeResult(x=");
            sb.append(this.LIZ);
            sb.append(", y=");
            sb.append(this.LIZIZ);
            sb.append(", z=");
            sb.append(this.LIZJ);
            sb.append(", roll=");
            sb.append(this.LIZLLL);
            sb.append(", pitch=");
            sb.append(this.LJ);
            sb.append(", yaw=");
            sb.append(this.LJFF);
            sb.append(", time=");
            sb.append(this.LJI);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setPitch(double d) {
            this.LJ = d;
        }

        public final void setRoll(double d) {
            this.LIZLLL = d;
        }

        public final void setTime(double d) {
            this.LJI = d;
        }

        public final void setX(double d) {
            this.LIZ = d;
        }

        public final void setY(double d) {
            this.LIZIZ = d;
        }

        public final void setYaw(double d) {
            this.LJFF = d;
        }

        public final void setZ(double d) {
            this.LIZJ = d;
        }
    }
}
