package com.ss.texturerender.effect.vr.director.sensordirector;

import com.ss.texturerender.math.Vector3d;

/* loaded from: classes48.dex */
public class LowPassFilter {
    public long mLastTimestampNs;
    public int mNumSamples;
    public final double mTimeConstantSecs;
    public final Vector3d filteredData = new Vector3d();
    public final Vector3d temp = new Vector3d();
    public boolean mIsInit = false;

    public Vector3d getFilteredData() {
        return this.filteredData;
    }

    public int getNumSamples() {
        return this.mNumSamples;
    }

    public long getRecentTime() {
        return this.mLastTimestampNs;
    }

    public boolean isIsInit() {
        return this.mIsInit;
    }

    public LowPassFilter(double d) {
        this.mTimeConstantSecs = 1.0d / (d * 6.283185307179586d);
    }

    public void addSample(Vector3d vector3d, long j) {
        addWeightedSample(vector3d, j, 1.0d);
    }

    public void addWeightedSample(Vector3d vector3d, long j, double d) {
        this.mNumSamples++;
        if (!this.mIsInit) {
            this.filteredData.set(vector3d);
            this.mLastTimestampNs = j;
            this.mIsInit = true;
            return;
        }
        if (j < this.mLastTimestampNs) {
            this.mLastTimestampNs = j;
            return;
        }
        double d2 = d * (j - r0) * 1.0E-9d;
        if (d2 >= 0.001d && d2 <= 1.0d) {
            double d3 = d2 / (this.mTimeConstantSecs + d2);
            this.filteredData.scale(1.0d - d3);
            this.temp.set(vector3d);
            this.temp.scale(d3);
            Vector3d vector3d2 = this.temp;
            Vector3d vector3d3 = this.filteredData;
            Vector3d.add(vector3d2, vector3d3, vector3d3);
            this.mLastTimestampNs = j;
            return;
        }
        this.mLastTimestampNs = j;
    }
}
