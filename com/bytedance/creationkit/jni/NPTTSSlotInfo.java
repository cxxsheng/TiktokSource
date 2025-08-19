package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPTTSSlotInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getKeyUUID() {
        return NLEPresetJNI.NPTTSSlotInfo_getKeyUUID(this.swigCPtr, this);
    }

    public String getSpeakerID() {
        return NLEPresetJNI.NPTTSSlotInfo_getSpeakerID(this.swigCPtr, this);
    }

    public float getSpeed() {
        return NLEPresetJNI.NPTTSSlotInfo_getSpeed(this.swigCPtr, this);
    }

    public String getText() {
        return NLEPresetJNI.NPTTSSlotInfo_getText(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPTTSSlotInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPTTSSlotInfo nPTTSSlotInfo) {
        if (nPTTSSlotInfo == null) {
            return 0L;
        }
        return nPTTSSlotInfo.swigCPtr;
    }

    public NPTTSSlotInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public NPTTSSlotInfo(String str, String str2, String str3, float f) {
        this(NLEPresetJNI.new_NPTTSSlotInfo(str, str2, str3, f), true);
    }
}
