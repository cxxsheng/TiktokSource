package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPTemplateInfoContext {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean getEnableCloneSlots() {
        return NLEPresetJNI.NPTemplateInfoContext_enableCloneSlots_get(this.swigCPtr, this);
    }

    public int getExpectSlotCount() {
        return NLEPresetJNI.NPTemplateInfoContext_expectSlotCount_get(this.swigCPtr, this);
    }

    public NPTemplateInfoContext() {
        this(NLEPresetJNI.new_NPTemplateInfoContext(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPTemplateInfoContext(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPTemplateInfoContext nPTemplateInfoContext) {
        if (nPTemplateInfoContext == null) {
            return 0L;
        }
        return nPTemplateInfoContext.swigCPtr;
    }

    public void setEnableCloneSlots(boolean z) {
        NLEPresetJNI.NPTemplateInfoContext_enableCloneSlots_set(this.swigCPtr, this, z);
    }

    public void setExpectSlotCount(int i) {
        NLEPresetJNI.NPTemplateInfoContext_expectSlotCount_set(this.swigCPtr, this, i);
    }

    public NPTemplateInfoContext(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
