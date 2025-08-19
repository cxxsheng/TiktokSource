package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPConfigFetcher {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public static NPConfigFetcher obtain() {
        long jNPConfigFetcher_obtain = NLEPresetJNI.NPConfigFetcher_obtain();
        if (jNPConfigFetcher_obtain == 0) {
            return null;
        }
        return new NPConfigFetcher(jNPConfigFetcher_obtain, false);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPConfigFetcher(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NPConfigFetcher nPConfigFetcher) {
        if (nPConfigFetcher == null) {
            return 0L;
        }
        return nPConfigFetcher.swigCPtr;
    }

    public static void setupConfigFetcher(NPInjectParams nPInjectParams) {
        NLEPresetJNI.NPConfigFetcher_setupConfigFetcher(NPInjectParams.getCPtr(nPInjectParams), nPInjectParams);
    }

    public NPConfig fetchConfig(NPConfigType nPConfigType) {
        long jNPConfigFetcher_fetchConfig = NLEPresetJNI.NPConfigFetcher_fetchConfig(this.swigCPtr, this, nPConfigType.swigValue());
        if (jNPConfigFetcher_fetchConfig == 0) {
            return null;
        }
        return new NPConfig(jNPConfigFetcher_fetchConfig, true);
    }

    public NPConfigFetcher(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
