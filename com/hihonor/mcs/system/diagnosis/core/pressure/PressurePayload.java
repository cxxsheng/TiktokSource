package com.hihonor.mcs.system.diagnosis.core.pressure;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes36.dex */
public class PressurePayload implements Parcelable {
    public static final Parcelable.Creator<PressurePayload> CREATOR = new Parcelable.Creator<PressurePayload>() { // from class: com.hihonor.mcs.system.diagnosis.core.pressure.PressurePayload.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PressurePayload createFromParcel(Parcel parcel) {
            return new PressurePayload(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PressurePayload[] newArray(int i) {
            return new PressurePayload[i];
        }
    };
    public CpuWatchPoint cpuWatchPoint;
    public IoWatchPoint ioWatchPoint;
    public MemoryWatchPoint memoryWatchPoint;
    public TemperatureWatchPoint temperatureWatchPoint;

    public PressurePayload() {
        this.temperatureWatchPoint = new TemperatureWatchPoint();
        this.memoryWatchPoint = new MemoryWatchPoint();
        this.cpuWatchPoint = new CpuWatchPoint();
        this.ioWatchPoint = new IoWatchPoint();
    }

    public PressurePayload(Parcel parcel) {
        this.temperatureWatchPoint = new TemperatureWatchPoint();
        this.memoryWatchPoint = new MemoryWatchPoint();
        this.cpuWatchPoint = new CpuWatchPoint();
        this.ioWatchPoint = new IoWatchPoint();
        this.temperatureWatchPoint = (TemperatureWatchPoint) parcel.readSerializable();
        this.memoryWatchPoint = (MemoryWatchPoint) parcel.readSerializable();
        this.cpuWatchPoint = (CpuWatchPoint) parcel.readSerializable();
        this.ioWatchPoint = (IoWatchPoint) parcel.readSerializable();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CpuWatchPoint getCpuWatchPoint() {
        return this.cpuWatchPoint;
    }

    public IoWatchPoint getIoWatchPoint() {
        return this.ioWatchPoint;
    }

    public MemoryWatchPoint getMemoryWatchPoint() {
        return this.memoryWatchPoint;
    }

    public TemperatureWatchPoint getTemperatureWatchPoint() {
        return this.temperatureWatchPoint;
    }

    public void readFromParcel(Parcel parcel) {
        this.temperatureWatchPoint = (TemperatureWatchPoint) parcel.readSerializable();
        this.memoryWatchPoint = (MemoryWatchPoint) parcel.readSerializable();
        this.cpuWatchPoint = (CpuWatchPoint) parcel.readSerializable();
        this.ioWatchPoint = (IoWatchPoint) parcel.readSerializable();
    }

    public void setCpuWatchPoint(CpuWatchPoint cpuWatchPoint) {
        this.cpuWatchPoint = cpuWatchPoint;
    }

    public void setIoWatchPoint(IoWatchPoint ioWatchPoint) {
        this.ioWatchPoint = ioWatchPoint;
    }

    public void setMemoryMonitor(MemoryWatchPoint memoryWatchPoint) {
        this.memoryWatchPoint = memoryWatchPoint;
    }

    public void setTemperatureMonitor(TemperatureWatchPoint temperatureWatchPoint) {
        this.temperatureWatchPoint = temperatureWatchPoint;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.temperatureWatchPoint);
        parcel.writeSerializable(this.memoryWatchPoint);
        parcel.writeSerializable(this.cpuWatchPoint);
        parcel.writeSerializable(this.ioWatchPoint);
    }
}
