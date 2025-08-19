package com.ss.texturerender.effect.vr.director.sensordirector;

import android.hardware.SensorEvent;
import android.view.MotionEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.math.Matrix3x3d;
import com.ss.texturerender.math.Quaternion;
import com.ss.texturerender.math.Vector3d;

/* loaded from: classes48.dex */
public class SensorFusionEkf {
    public final String LOG_TAG;
    public Matrix3x3d mAccMeasureCovariance;
    public Matrix3x3d mAccMeasureJacobian;
    public double mAverageAccNormChange;
    public GyroBiasEstimator mBiasEstimator;
    public int mDisplayRotation;
    public Quaternion mEkfToHeadTracker;
    public Vector3d mGyroBias;
    public boolean mGyroEnableSmoother;
    public Vector3d mGyroSample;
    public TimeFilter mGyroTimeFilter;
    public Vector3d mInnovation;
    public Matrix3x3d mInnovationCovariance;
    public boolean mIsAlignedGravity;
    public Matrix3x3d mKalmanGain;
    public Quaternion mLastRotationFromStart;
    public double mPreviousAccNorm;
    public Quaternion mPreviousRotation;
    public Matrix3x3d mProcessCovariance;
    public Quaternion mRotationFromStart;
    public int mSensorStartPos;
    public Vector3d mStartDirection;
    public Matrix3x3d mStateCovariance;
    public int mTexType;
    public long mGyroTimeStamp = -1;
    public double MAX_GYRO_DELAY = 0.03999999910593033d;
    public double mGyroSmoothFactor = 1.0d;
    public long mAccTimeStamp = -1;
    public Vector3d mAccSample = new Vector3d();
    public boolean mIsDisableZrotation = false;
    public Vector3d mTestZrot = null;
    public double mRadius = 800.0d;

    public int getDisplayRotation() {
        return this.mDisplayRotation;
    }

    public boolean isAlignedGravity() {
        return this.mIsAlignedGravity;
    }

    private void updateMeasurementCovariance() {
        double length = this.mAccSample.length();
        double dAbs = Math.abs(length - this.mPreviousAccNorm);
        this.mPreviousAccNorm = length;
        double d = (this.mAverageAccNormChange + dAbs) / 2.0d;
        this.mAverageAccNormChange = d;
        double dMin = Math.min(7.0d, ((d / 0.15d) * 6.25d) + 0.75d);
        this.mAccMeasureCovariance.setIdentity();
        this.mAccMeasureCovariance.scale(dMin * dMin);
    }

    private void computeMeasurementJacobian() {
        Quaternion quaternionFromAxisAndAngle;
        int i = 0;
        do {
            Vector3d vector3d = new Vector3d(0.0d, 0.0d, 0.0d);
            vector3d.setComponent(i, 1.0E-7d);
            double length = vector3d.length();
            if (length < 1.0E-15d) {
                quaternionFromAxisAndAngle = new Quaternion();
            } else {
                vector3d.normalize();
                quaternionFromAxisAndAngle = Quaternion.fromAxisAndAngle(vector3d, length);
            }
            Vector3d.sub(this.mInnovation, computeInnovation(quaternionFromAxisAndAngle.times(this.mRotationFromStart)), vector3d);
            vector3d.devide(1.0E-7d);
            this.mAccMeasureJacobian.set(0, i, vector3d.x);
            this.mAccMeasureJacobian.set(1, i, vector3d.y);
            this.mAccMeasureJacobian.set(2, i, vector3d.z);
            i++;
        } while (i < 3);
    }

    public void reset() {
        this.mGyroTimeFilter = new TimeFilter();
        this.mBiasEstimator = new GyroBiasEstimator();
        this.mRotationFromStart = new Quaternion();
        Matrix3x3d matrix3x3d = new Matrix3x3d();
        this.mStateCovariance = matrix3x3d;
        matrix3x3d.setIdentity();
        this.mStateCovariance.scale(25.0d);
        this.mGyroSample = new Vector3d();
        this.mGyroBias = new Vector3d();
        Matrix3x3d matrix3x3d2 = new Matrix3x3d();
        this.mProcessCovariance = matrix3x3d2;
        matrix3x3d2.setIdentity();
        this.mIsAlignedGravity = false;
        this.mAccMeasureCovariance = new Matrix3x3d();
        this.mAccMeasureJacobian = new Matrix3x3d();
        this.mKalmanGain = new Matrix3x3d();
        this.mInnovationCovariance = new Matrix3x3d();
        this.mEkfToHeadTracker = null;
        this.mDisplayRotation = 0;
        this.mPreviousRotation = null;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "ekf reset");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.texturerender.math.Quaternion getRotation() {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.vr.director.sensordirector.SensorFusionEkf.getRotation():com.ss.texturerender.math.Quaternion");
    }

    public void setIsDisableZrotation(boolean z) {
        this.mIsDisableZrotation = z;
    }

    public void setSensorStartPos(int i) {
        this.mSensorStartPos = i;
    }

    public void setRotationFromStart(Quaternion quaternion) {
        this.mLastRotationFromStart = quaternion;
        this.mPreviousRotation = null;
    }

    private Vector3d computeInnovation(Quaternion quaternion) {
        Quaternion quaternionRotateInto = Quaternion.rotateInto(Quaternion.applyToVector(this.mStartDirection, quaternion), this.mAccSample);
        Vector3d axis = quaternionRotateInto.getAxis();
        axis.scale(quaternionRotateInto.getAngle());
        return axis;
    }

    private Quaternion rotationFromVector(Vector3d vector3d) {
        double length = vector3d.length();
        if (length < 1.0E-15d) {
            return new Quaternion();
        }
        vector3d.normalize();
        return Quaternion.fromAxisAndAngle(vector3d, length);
    }

    private void updateStateCovariance(Matrix3x3d matrix3x3d) {
        this.mStateCovariance = Matrix3x3d.mult(Matrix3x3d.mult(matrix3x3d, this.mStateCovariance), matrix3x3d.transpose());
    }

    public SensorFusionEkf(int i) {
        this.mTexType = -1;
        String logTag = TextureRenderLog.getLogTag(this);
        this.LOG_TAG = logTag;
        this.mTexType = i;
        reset();
        TextureRenderLog.i(this.mTexType, logTag, "new SensorFusionEkf");
    }

    public void setDisplayRotation(int i) {
        int i2 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("display rotation:");
        sb.append(i);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        if (this.mDisplayRotation != i) {
            this.mPreviousRotation = null;
        }
        this.mDisplayRotation = i;
    }

    public synchronized void processGyro(SensorEvent sensorEvent) {
        long j = this.mGyroTimeStamp;
        if (j > sensorEvent.timestamp) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "lastTime > curTime, return");
            return;
        }
        if (j > 0) {
            double filteredTime = (r3 - j) * 9.999999717180685E-10d;
            if (this.mGyroTimeFilter == null) {
                this.mGyroTimeFilter = new TimeFilter();
            }
            if (filteredTime > this.MAX_GYRO_DELAY) {
                if (this.mGyroTimeFilter.isFilterValid()) {
                    filteredTime = this.mGyroTimeFilter.getFilteredTime();
                } else {
                    filteredTime = 0.009999999776482582d;
                }
            } else {
                this.mGyroTimeFilter.addSample(filteredTime);
            }
            Vector3d vector3d = this.mGyroSample;
            float[] fArr = sensorEvent.values;
            vector3d.set(fArr[0], fArr[1], fArr[2]);
            this.mBiasEstimator.processGyroscope(this.mGyroSample, sensorEvent.timestamp);
            this.mBiasEstimator.getGyroBias(this.mGyroBias);
            if (this.mIsAlignedGravity) {
                Quaternion rotationFromGyro = getRotationFromGyro(this.mGyroSample.sub(this.mGyroBias), filteredTime);
                this.mRotationFromStart = rotationFromGyro.times(this.mRotationFromStart);
                updateStateCovariance(Matrix3x3d.rotationMatrix3x3(rotationFromGyro));
                this.mStateCovariance.plusEquals(this.mProcessCovariance.mult(filteredTime * filteredTime));
            }
        }
        this.mGyroTimeStamp = sensorEvent.timestamp;
    }

    public synchronized void processAcc(SensorEvent sensorEvent) {
        if (this.mAccTimeStamp > sensorEvent.timestamp) {
            return;
        }
        Vector3d vector3d = this.mAccSample;
        float[] fArr = sensorEvent.values;
        vector3d.set(fArr[0], fArr[1], fArr[2]);
        long j = sensorEvent.timestamp;
        this.mAccTimeStamp = j;
        this.mBiasEstimator.processAccelerometer(this.mAccSample, j);
        if (!this.mIsAlignedGravity) {
            this.mIsAlignedGravity = true;
            if (this.mSensorStartPos == 2) {
                this.mStartDirection = new Vector3d(this.mAccSample);
            } else {
                int i = this.mDisplayRotation;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                this.mStartDirection = new Vector3d(-1.0d, 0.0d, 0.0d);
                            }
                        } else {
                            this.mStartDirection = new Vector3d(0.0d, -1.0d, 0.0d);
                        }
                    } else {
                        this.mStartDirection = new Vector3d(1.0d, 0.0d, 0.0d);
                    }
                } else {
                    this.mStartDirection = new Vector3d(0.0d, 1.0d, 0.0d);
                }
            }
            this.mRotationFromStart = Quaternion.rotateInto(this.mStartDirection, this.mAccSample);
            int i2 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rotation start:");
            sb.append(this.mRotationFromStart);
            sb.append(";acc:");
            sb.append(this.mAccSample.toString());
            TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
            this.mPreviousAccNorm = this.mAccSample.length();
            return;
        }
        updateMeasurementCovariance();
        this.mInnovation = computeInnovation(this.mRotationFromStart);
        computeMeasurementJacobian();
        Matrix3x3d matrix3x3dTranspose = this.mAccMeasureJacobian.transpose();
        Matrix3x3d.mult(this.mAccMeasureJacobian, this.mStateCovariance, this.mInnovationCovariance);
        Matrix3x3d matrix3x3d = this.mInnovationCovariance;
        Matrix3x3d.mult(matrix3x3d, matrix3x3dTranspose, matrix3x3d);
        Matrix3x3d matrix3x3d2 = this.mInnovationCovariance;
        Matrix3x3d.add(matrix3x3d2, this.mAccMeasureCovariance, matrix3x3d2);
        Matrix3x3d matrix3x3d3 = new Matrix3x3d();
        this.mInnovationCovariance.invert(matrix3x3d3);
        Matrix3x3d.mult(this.mStateCovariance, matrix3x3dTranspose, this.mKalmanGain);
        Matrix3x3d matrix3x3d4 = this.mKalmanGain;
        Matrix3x3d.mult(matrix3x3d4, matrix3x3d3, matrix3x3d4);
        Vector3d vector3d2 = new Vector3d();
        Matrix3x3d.mult(this.mKalmanGain, this.mInnovation, vector3d2);
        Matrix3x3d matrix3x3d5 = new Matrix3x3d();
        Matrix3x3d.mult(this.mKalmanGain, this.mAccMeasureJacobian, matrix3x3d5);
        Matrix3x3d matrix3x3d6 = new Matrix3x3d();
        matrix3x3d6.setIdentity();
        matrix3x3d6.minusEquals(matrix3x3d5);
        Matrix3x3d matrix3x3d7 = this.mStateCovariance;
        Matrix3x3d.mult(matrix3x3d6, matrix3x3d7, matrix3x3d7);
        Quaternion quaternionRotationFromVector = rotationFromVector(vector3d2);
        this.mRotationFromStart = quaternionRotationFromVector.times(this.mRotationFromStart);
        updateStateCovariance(Matrix3x3d.rotationMatrix3x3(quaternionRotationFromVector));
    }

    private Quaternion getRotationFromGyro(Vector3d vector3d, double d) {
        double length = vector3d.length();
        if (length < 1.0E-15d) {
            return new Quaternion();
        }
        vector3d.devide(length);
        return Quaternion.fromAxisAndAngle(vector3d, (-d) * length);
    }

    public void setGyroSmootherParam(boolean z, double d) {
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable smoother:");
        sb.append(z);
        sb.append(",factor:");
        sb.append(d);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        this.mGyroEnableSmoother = z;
        this.mGyroSmoothFactor = d;
    }

    private Quaternion slerp(Quaternion quaternion, Quaternion quaternion2, double d) {
        double x0 = quaternion.getX0();
        double x1 = quaternion.getX1();
        double x2 = quaternion.getX2();
        double x3 = quaternion.getX3();
        double x02 = quaternion2.getX0();
        double x12 = quaternion2.getX1();
        double x22 = quaternion2.getX2();
        double x32 = quaternion2.getX3();
        double d2 = (x3 * x32) + (x0 * x02) + (x1 * x12) + (x2 * x22);
        if (Math.abs(d2) >= 1.0d) {
            return new Quaternion(x0, x1, x2, x3);
        }
        double dAcos = Math.acos(d2);
        double dSqrt = Math.sqrt(1.0d - (d2 * d2));
        if (Math.abs(dSqrt) < 0.001d) {
            return new Quaternion((x0 * 0.5d) + (x02 * 0.5d), (x1 * 0.5d) + (x12 * 0.5d), (x2 * 0.5d) + (x22 * 0.5d), (x3 * 0.5d) + (x32 * 0.5d));
        }
        double dSin = Math.sin((1.0d - d) * dAcos) / dSqrt;
        double dSin2 = Math.sin(dAcos * d) / dSqrt;
        return new Quaternion((x0 * dSin) + (x02 * dSin2), (x1 * dSin) + (x12 * dSin2), (x2 * dSin) + (x22 * dSin2), (x3 * dSin) + (x32 * dSin2));
    }

    public boolean processScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.mRotationFromStart = Quaternion.rotateInto(new Vector3d(0.0d, 0.0d, -this.mRadius), new Vector3d(-f, f2, -this.mRadius)).times(this.mRotationFromStart);
        return true;
    }
}
