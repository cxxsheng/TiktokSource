package com.ss.texturerender.effect.vr.director.sensordirector;

/* loaded from: classes48.dex */
public class TimeFilter {
    public boolean isFilterValid;
    public double mFilteredTime;
    public boolean mIsInit;
    public int mSampleCount;

    public double getFilteredTime() {
        return this.mFilteredTime;
    }

    public boolean isFilterValid() {
        return this.isFilterValid;
    }

    public void addSample(double d) {
        if (!this.mIsInit) {
            this.mFilteredTime = d;
            this.mIsInit = true;
            this.mSampleCount = 1;
        } else {
            this.mFilteredTime = (this.mFilteredTime * 0.949999988079071d) + (d * 0.050000011920928955d);
            int i = this.mSampleCount + 1;
            this.mSampleCount = i;
            if (i > 10) {
                this.isFilterValid = true;
            }
        }
    }
}
