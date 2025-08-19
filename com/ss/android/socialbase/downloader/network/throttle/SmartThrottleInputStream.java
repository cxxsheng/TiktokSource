package com.ss.android.socialbase.downloader.network.throttle;

import android.net.TrafficStats;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.network.ExponentialGeometricAverage;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes35.dex */
public class SmartThrottleInputStream extends ThrottleInputStream {
    public long curReadBytes;
    public long curTotalBytes;
    public double lastOtherAvgSpeed;
    public double lastReadAvgSpeed;
    public long lastReadBytes;
    public long lastStatsSpeedTime;
    public double lastTotalAvgSpeed;
    public long lastTotalBytes;
    public long lastUpdateThrottleFactorTime;
    public int otherSpeedDeltaThreshold;
    public long overSleepTime;
    public double pendingOtherAvgSpeedDelta;
    public final ExponentialGeometricAverage readSpeedAverage;
    public long statsSpeedPeriod;
    public float throttleFactor;
    public float throttleFactorMax;
    public final float throttleFactorMiddle;
    public float throttleFactorMin;
    public int throttleFactorMoveTrend;
    public float throttleFactorStep;
    public final ExponentialGeometricAverage totalSpeedAverage;
    public long updateThrottleFactorPeriod;

    private void leftMoveThrottleFactor() {
        float f;
        if (this.throttleFactor > this.throttleFactorMiddle) {
            f = (-this.throttleFactorStep) * 2.0f;
        } else {
            f = -this.throttleFactorStep;
        }
        addThrottleFactor(f);
    }

    private void rightMoveThrottleFactor() {
        float f;
        if (this.throttleFactor < this.throttleFactorMiddle) {
            f = this.throttleFactorStep * 2.0f;
        } else {
            f = this.throttleFactorStep;
        }
        addThrottleFactor(f);
    }

    private void addThrottleFactor(float f) {
        float fMax;
        if (f > 0.0f) {
            if (this.throttleFactor >= this.throttleFactorMax) {
                f = -this.throttleFactorStep;
            }
        } else if (f < 0.0f && this.throttleFactor <= this.throttleFactorMin) {
            f = this.throttleFactorStep;
        }
        float f2 = this.throttleFactor + f;
        this.throttleFactor = f2;
        if (f > 0.0f) {
            this.throttleFactorMoveTrend = 1;
            fMax = Math.min(f2, this.throttleFactorMax);
        } else {
            this.throttleFactorMoveTrend = -1;
            fMax = Math.max(this.throttleFactorMin, f2);
        }
        this.throttleFactor = fMax;
    }

    private void statsSpeed(long j) {
        long j2 = this.lastStatsSpeedTime;
        if (j - j2 >= this.statsSpeedPeriod) {
            double d = j - j2;
            if (j2 > 0 && d > 0.0d) {
                this.lastStatsSpeedTime = j;
                long totalRxBytes = TrafficStats.getTotalRxBytes();
                this.curTotalBytes = totalRxBytes;
                long j3 = this.curReadBytes;
                long j4 = j3 - this.lastReadBytes;
                long j5 = totalRxBytes - this.lastTotalBytes;
                this.lastReadBytes = j3;
                this.lastTotalBytes = totalRxBytes;
                this.readSpeedAverage.addMeasurement(j4 / d);
                this.totalSpeedAverage.addMeasurement(j5 / d);
                return;
            }
            this.lastStatsSpeedTime = j;
            this.lastTotalBytes = TrafficStats.getTotalRxBytes();
            this.lastReadBytes = this.curReadBytes;
        }
    }

    private void updateThrottleFactor(long j) {
        long j2 = this.lastUpdateThrottleFactorTime;
        if (j - j2 >= this.updateThrottleFactorPeriod) {
            if (j2 == 0) {
                this.lastUpdateThrottleFactorTime = j;
                return;
            }
            this.lastUpdateThrottleFactorTime = j;
            double average = this.readSpeedAverage.getAverage();
            double average2 = this.totalSpeedAverage.getAverage();
            double d = average2 - average;
            double d2 = average - this.lastReadAvgSpeed;
            double d3 = average2 - this.lastTotalAvgSpeed;
            double d4 = d - this.lastOtherAvgSpeed;
            this.lastReadAvgSpeed = average;
            this.lastTotalAvgSpeed = average2;
            this.lastOtherAvgSpeed = d;
            int iCalculatorThrottleFactorTrend = calculatorThrottleFactorTrend(d2, d3, d4);
            if (iCalculatorThrottleFactorTrend > 0) {
                rightMoveThrottleFactor();
                return;
            }
            if (iCalculatorThrottleFactorTrend < 0) {
                leftMoveThrottleFactor();
            } else if (this.throttleFactor < this.throttleFactorMiddle) {
                addThrottleFactor(this.throttleFactorStep);
            } else {
                addThrottleFactor(-this.throttleFactorStep);
            }
        }
    }

    private int calculatorThrottleFactorTrend(double d, double d2, double d3) {
        double d4 = d3 + this.pendingOtherAvgSpeedDelta;
        this.pendingOtherAvgSpeedDelta = 0.0d;
        if (d4 >= this.otherSpeedDeltaThreshold || d4 < (-r4)) {
            return -1;
        }
        this.pendingOtherAvgSpeedDelta = d4;
        if (d4 > (-r4) / 2.0f) {
            return 1;
        }
        return 0;
    }

    public SmartThrottleInputStream(InputStream inputStream, float f, float f2) {
        super(inputStream);
        this.throttleFactorMin = 0.1f;
        this.throttleFactorMax = 0.7f;
        this.throttleFactor = 0.1f;
        this.throttleFactorStep = 0.1f;
        this.statsSpeedPeriod = 1000L;
        this.updateThrottleFactorPeriod = 2000L;
        this.readSpeedAverage = new ExponentialGeometricAverage(0.1d);
        this.totalSpeedAverage = new ExponentialGeometricAverage(0.1d);
        this.throttleFactorMoveTrend = 1;
        this.otherSpeedDeltaThreshold = 60;
        if (f < f2) {
            if (f >= 0.0f && f < 1.0f) {
                this.throttleFactorMin = f;
            }
            if (f2 > 0.0f && f2 <= 1.0f) {
                this.throttleFactorMax = f2;
            }
        }
        this.throttleFactorMiddle = (this.throttleFactorMin + this.throttleFactorMax) / 2.0f;
    }

    @Override // com.ss.android.socialbase.downloader.network.throttle.ThrottleInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        if (this.throttleNetSpeed == -1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.periodStartTime > this.throttlePeriod) {
                this.periodStartTime = jCurrentTimeMillis;
                statsSpeed(jCurrentTimeMillis);
                updateThrottleFactor(jCurrentTimeMillis);
                long j = (long) (this.throttlePeriod * (1.0f - this.throttleFactor));
                long j2 = this.overSleepTime;
                if (j2 >= j) {
                    this.overSleepTime = j2 - j;
                } else {
                    if (j2 > 0) {
                        j -= j2;
                        this.overSleepTime = 0L;
                    }
                    if (j > 0) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        try {
                            Thread.sleep(j);
                            long jCurrentTimeMillis3 = (System.currentTimeMillis() - jCurrentTimeMillis2) - j;
                            if (jCurrentTimeMillis3 > 0) {
                                this.overSleepTime = jCurrentTimeMillis3;
                            }
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.n.throttle.SmartThrottleInputStream", "rea", "java/lang/InterruptedException", ProfileManager.VERSION);
                            throw new IOException(e);
                        }
                    }
                }
            }
            int iSuperRead = superRead(bArr, i, i2);
            if (iSuperRead != -1) {
                this.curReadBytes += iSuperRead;
            }
            return iSuperRead;
        }
        return super.read(bArr, i, i2);
    }
}
