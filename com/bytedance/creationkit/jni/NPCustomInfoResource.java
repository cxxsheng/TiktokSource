package com.bytedance.creationkit.jni;

/* loaded from: classes5.dex */
public class NPCustomInfoResource {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean getEditable() {
        return NLEPresetJNI.NPCustomInfoResource_getEditable(this.swigCPtr, this);
    }

    public String getKeyID() {
        return NLEPresetJNI.NPCustomInfoResource_getKeyID(this.swigCPtr, this);
    }

    public String getStringValue() {
        return NLEPresetJNI.NPCustomInfoResource_getStringValue(this.swigCPtr, this);
    }

    public boolean getVisible() {
        return NLEPresetJNI.NPCustomInfoResource_getVisible(this.swigCPtr, this);
    }

    public NPCustomInfoResource() {
        this(NLEPresetJNI.new_NPCustomInfoResource(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPCustomInfoResource(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPCustomInfoResource nPCustomInfoResource) {
        if (nPCustomInfoResource == null) {
            return 0L;
        }
        return nPCustomInfoResource.swigCPtr;
    }

    public void setEditable(boolean z) {
        NLEPresetJNI.NPCustomInfoResource_setEditable(this.swigCPtr, this, z);
    }

    public void setKeyID(String str) {
        NLEPresetJNI.NPCustomInfoResource_setKeyID(this.swigCPtr, this, str);
    }

    public void setStringValue(String str) {
        NLEPresetJNI.NPCustomInfoResource_setStringValue(this.swigCPtr, this, str);
    }

    public void setVisible(boolean z) {
        NLEPresetJNI.NPCustomInfoResource_setVisible(this.swigCPtr, this, z);
    }

    public NPCustomInfoResource(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
