package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPBaseSlotInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getSlotID() {
        return NLEPresetJNI.NPBaseSlotInfo_slotID_get(this.swigCPtr, this);
    }

    public NPBaseSlotInfo() {
        this(NLEPresetJNI.new_NPBaseSlotInfo(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPBaseSlotInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPBaseSlotInfo nPBaseSlotInfo) {
        if (nPBaseSlotInfo == null) {
            return 0L;
        }
        return nPBaseSlotInfo.swigCPtr;
    }

    public void setSlotID(String str) {
        NLEPresetJNI.NPBaseSlotInfo_slotID_set(this.swigCPtr, this, str);
    }

    public NPBaseSlotInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static String appendProperty(String str, String str2, String str3) {
        return NLEPresetJNI.NPBaseSlotInfo_appendProperty(str, str2, str3);
    }
}
