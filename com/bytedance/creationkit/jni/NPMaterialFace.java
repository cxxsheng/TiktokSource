package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPMaterialFace {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public float getBottom() {
        return NLEPresetJNI.NPMaterialFace_getBottom(this.swigCPtr, this);
    }

    public float getLeft() {
        return NLEPresetJNI.NPMaterialFace_getLeft(this.swigCPtr, this);
    }

    public float getRight() {
        return NLEPresetJNI.NPMaterialFace_getRight(this.swigCPtr, this);
    }

    public float getTop() {
        return NLEPresetJNI.NPMaterialFace_getTop(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPMaterialFace(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPMaterialFace nPMaterialFace) {
        if (nPMaterialFace == null) {
            return 0L;
        }
        return nPMaterialFace.swigCPtr;
    }

    public NPMaterialFace(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public NPMaterialFace(float f, float f2, float f3, float f4) {
        this(NLEPresetJNI.new_NPMaterialFace(f, f2, f3, f4), true);
    }
}
