package com.ss.texturerender.effect.vr.director.sensordirector;

import com.ss.texturerender.math.Vector3d;

/* loaded from: classes48.dex */
public class GyroBiasEstimator {
    public LowPassFilter accelLowPass;
    public LowPassFilter gyroBiasLowPass;
    public LowPassFilter gyroLowPass;
    public IsStaticCounter isAccelStatic;
    public IsStaticCounter isGyroStatic;
    public Vector3d smoothedAccelDiff;
    public Vector3d smoothedGyroDiff;

    public GyroBiasEstimator() {
        reset();
    }

    public static class IsStaticCounter {
        public int consecutiveIsStatic;
        public final int minStaticFrames;

        public boolean isRecentlyStatic() {
            if (this.consecutiveIsStatic >= this.minStaticFrames) {
                return true;
            }
            return false;
        }

        public IsStaticCounter(int i) {
            this.minStaticFrames = i;
        }

        public void appendFrame(boolean z) {
            if (!z) {
                this.consecutiveIsStatic = 0;
            } else {
                this.consecutiveIsStatic++;
            }
        }
    }

    public void reset() {
        this.smoothedGyroDiff = new Vector3d();
        this.smoothedAccelDiff = new Vector3d();
        this.accelLowPass = new LowPassFilter(1.0d);
        this.gyroLowPass = new LowPassFilter(10.0d);
        this.gyroBiasLowPass = new LowPassFilter(0.15000000596046448d);
        this.isAccelStatic = new IsStaticCounter(10);
        this.isGyroStatic = new IsStaticCounter(10);
    }

    public void getGyroBias(Vector3d vector3d) {
        if (this.gyroBiasLowPass.getNumSamples() < 30) {
            vector3d.setZero();
        } else {
            vector3d.set(this.gyroBiasLowPass.getFilteredData());
            vector3d.scale(Math.min(1.0d, (this.gyroBiasLowPass.getNumSamples() - 30) / 100.0d));
        }
    }

    private void updateGyroBias(Vector3d vector3d, long j) {
        double length = vector3d.length();
        if (length < 0.30000001192092896d) {
            double dMax = Math.max(0.0d, 1.0d - (length / 0.30000001192092896d));
            this.gyroBiasLowPass.addWeightedSample(this.gyroLowPass.getFilteredData(), j, dMax * dMax);
        }
    }

    public void processAccelerometer(Vector3d vector3d, long j) {
        boolean z;
        this.accelLowPass.addSample(vector3d, j);
        Vector3d.sub(vector3d, this.accelLowPass.getFilteredData(), this.smoothedAccelDiff);
        IsStaticCounter isStaticCounter = this.isAccelStatic;
        if (this.smoothedAccelDiff.length() < 0.5d) {
            z = true;
        } else {
            z = false;
        }
        isStaticCounter.appendFrame(z);
    }

    public void processGyroscope(Vector3d vector3d, long j) {
        boolean z;
        this.gyroLowPass.addSample(vector3d, j);
        Vector3d.sub(vector3d, this.gyroLowPass.getFilteredData(), this.smoothedGyroDiff);
        IsStaticCounter isStaticCounter = this.isGyroStatic;
        if (this.smoothedGyroDiff.length() < 0.00800000037997961d) {
            z = true;
        } else {
            z = false;
        }
        isStaticCounter.appendFrame(z);
        if (this.isGyroStatic.isRecentlyStatic() && this.isAccelStatic.isRecentlyStatic()) {
            updateGyroBias(vector3d, j);
        }
    }
}
