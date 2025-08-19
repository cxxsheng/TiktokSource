package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPDynamicTemplate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public static String Domain() {
        return NLEPresetJNI.NPDynamicTemplate_Domain();
    }

    public NPDynamicTemplate() {
        this(NLEPresetJNI.new_NPDynamicTemplate(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPDynamicTemplate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPDynamicTemplate nPDynamicTemplate) {
        if (nPDynamicTemplate == null) {
            return 0L;
        }
        return nPDynamicTemplate.swigCPtr;
    }

    public NPDynamicTemplate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
