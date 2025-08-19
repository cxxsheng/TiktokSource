package com.ss.android.socialbase.downloader.network;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes35.dex */
public class ExponentialGeometricAverage {
    public int mCount;
    public final int mCutover;
    public final double mDecayConstant;
    public volatile double mRealTimeSpeed;
    public double mValue = -1.0d;

    public double getAverage() {
        return this.mValue;
    }

    public double getRealTimeSpeed() {
        return this.mRealTimeSpeed;
    }

    public void reset() {
        this.mValue = -1.0d;
        this.mCount = 0;
    }

    public ExponentialGeometricAverage(double d) {
        int iCeil;
        this.mDecayConstant = d;
        if (d == 0.0d) {
            iCeil = UserPublishActiveness.INVALID_VALUE;
        } else {
            iCeil = (int) Math.ceil(1.0d / d);
        }
        this.mCutover = iCeil;
    }

    public void addMeasurement(double d) {
        this.mRealTimeSpeed = d;
        double d2 = 1.0d - this.mDecayConstant;
        int i = this.mCount;
        if (i > this.mCutover) {
            this.mValue = Math.exp((d2 * Math.log(this.mValue)) + (this.mDecayConstant * Math.log(d)));
        } else if (i > 0) {
            double d3 = (d2 * i) / (i + 1.0d);
            this.mValue = Math.exp((d3 * Math.log(this.mValue)) + ((1.0d - d3) * Math.log(d)));
        } else {
            this.mValue = d;
        }
        this.mCount++;
    }
}
