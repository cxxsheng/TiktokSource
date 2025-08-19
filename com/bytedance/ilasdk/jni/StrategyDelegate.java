package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class StrategyDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean StopScan() {
        return ILASDKDouyinJNI.StrategyDelegate_StopScan(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_StrategyDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(StrategyDelegate strategyDelegate) {
        if (strategyDelegate == null) {
            return 0L;
        }
        return strategyDelegate.swigCPtr;
    }

    public static long swigRelease(StrategyDelegate strategyDelegate) {
        if (strategyDelegate != null) {
            if (strategyDelegate.swigCMemOwn) {
                long j = strategyDelegate.swigCPtr;
                strategyDelegate.swigCMemOwn = false;
                strategyDelegate.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public StrategyDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
