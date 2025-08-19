package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class DeviceInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public float getBattery_() {
        return ILAMaterialSDKJNI.DeviceInfo_battery__get(this.swigCPtr, this);
    }

    public float getCpu_process_usage_() {
        return ILAMaterialSDKJNI.DeviceInfo_cpu_process_usage__get(this.swigCPtr, this);
    }

    public float getCpu_usage_() {
        return ILAMaterialSDKJNI.DeviceInfo_cpu_usage__get(this.swigCPtr, this);
    }

    public float getMemory_() {
        return ILAMaterialSDKJNI.DeviceInfo_memory__get(this.swigCPtr, this);
    }

    public float getMemory_usage_() {
        return ILAMaterialSDKJNI.DeviceInfo_memory_usage__get(this.swigCPtr, this);
    }

    public float getTemp_() {
        return ILAMaterialSDKJNI.DeviceInfo_temp__get(this.swigCPtr, this);
    }

    public DeviceInfo() {
        this(ILAMaterialSDKJNI.new_DeviceInfo(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_DeviceInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return 0L;
        }
        return deviceInfo.swigCPtr;
    }

    public void setBattery_(float f) {
        ILAMaterialSDKJNI.DeviceInfo_battery__set(this.swigCPtr, this, f);
    }

    public void setCpu_process_usage_(float f) {
        ILAMaterialSDKJNI.DeviceInfo_cpu_process_usage__set(this.swigCPtr, this, f);
    }

    public void setCpu_usage_(float f) {
        ILAMaterialSDKJNI.DeviceInfo_cpu_usage__set(this.swigCPtr, this, f);
    }

    public void setMemory_(float f) {
        ILAMaterialSDKJNI.DeviceInfo_memory__set(this.swigCPtr, this, f);
    }

    public void setMemory_usage_(float f) {
        ILAMaterialSDKJNI.DeviceInfo_memory_usage__set(this.swigCPtr, this, f);
    }

    public void setTemp_(float f) {
        ILAMaterialSDKJNI.DeviceInfo_temp__set(this.swigCPtr, this, f);
    }

    public DeviceInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
