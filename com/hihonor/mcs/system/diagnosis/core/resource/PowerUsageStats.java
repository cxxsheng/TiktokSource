package com.hihonor.mcs.system.diagnosis.core.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes36.dex */
public class PowerUsageStats implements Parcelable {
    public static final Parcelable.Creator<PowerUsageStats> CREATOR = new Parcelable.Creator<PowerUsageStats>() { // from class: com.hihonor.mcs.system.diagnosis.core.resource.PowerUsageStats.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PowerUsageStats createFromParcel(Parcel parcel) {
            return new PowerUsageStats(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PowerUsageStats[] newArray(int i) {
            return new PowerUsageStats[i];
        }
    };
    public static final int DISPLAY = 4;
    public int count;
    public double[] powerStats;

    public PowerUsageStats(Parcel parcel) {
        int i = parcel.readInt();
        this.count = i;
        this.powerStats = new double[i];
        for (int i2 = 0; i2 < this.count; i2++) {
            this.powerStats[i2] = parcel.readDouble();
        }
    }

    public PowerUsageStats(double[] dArr) {
        this.powerStats = dArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getAudio() {
        if (this.count < 0) {
            return -1.0d;
        }
        return this.powerStats[0];
    }

    public double getBluetooth() {
        if (1 > this.count) {
            return -1.0d;
        }
        return this.powerStats[1];
    }

    public double getCamera() {
        if (2 > this.count) {
            return -1.0d;
        }
        return this.powerStats[2];
    }

    public double getCpu() {
        if (3 > this.count) {
            return -1.0d;
        }
        return this.powerStats[3];
    }

    public double getDisplay() {
        if (4 > this.count) {
            return -1.0d;
        }
        return this.powerStats[4];
    }

    public double getGPU() {
        if (9 > this.count) {
            return -1.0d;
        }
        return this.powerStats[9];
    }

    public double getGnss() {
        if (5 > this.count) {
            return -1.0d;
        }
        return this.powerStats[5];
    }

    public double getModem() {
        if (6 > this.count) {
            return -1.0d;
        }
        return this.powerStats[6];
    }

    public double getOthers() {
        if (10 > this.count) {
            return -1.0d;
        }
        return this.powerStats[10];
    }

    public double getSensor() {
        if (7 > this.count) {
            return -1.0d;
        }
        return this.powerStats[7];
    }

    public double getWifi() {
        if (8 > this.count) {
            return -1.0d;
        }
        return this.powerStats[8];
    }

    public void setPowerStats(double[] dArr) {
        this.powerStats = dArr;
    }

    public String toString() {
        return "PowerUsageStats{Audio:" + getAudio() + ",Bluetooth:" + getBluetooth() + ",Camera:" + getCamera() + ",Cpu:" + getCpu() + ",Display:" + getDisplay() + ",Gnss:" + getGnss() + ",Modem:" + getModem() + ",Sensor:" + getSensor() + ",Wifi:" + getWifi() + ",Gpu:" + getGPU() + ",Other:" + getOthers() + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int length = this.powerStats.length;
        parcel.writeInt(length);
        for (int i2 = 0; i2 < length; i2++) {
            parcel.writeDouble(this.powerStats[i2]);
        }
    }
}
