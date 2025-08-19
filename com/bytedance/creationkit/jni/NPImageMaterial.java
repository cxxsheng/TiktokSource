package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPImageMaterial extends NPMaterial {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.NPMaterial
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.creationkit.jni.NPMaterial
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_NPImageMaterial(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(NPImageMaterial nPImageMaterial) {
        if (nPImageMaterial == null) {
            return 0L;
        }
        return nPImageMaterial.swigCPtr;
    }

    @Override // com.bytedance.creationkit.jni.NPMaterial
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public NPImageMaterial(long j, boolean z) {
        super(NLEPresetJNI.NPImageMaterial_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }

    public NPImageMaterial(String str, String str2, double d, double d2) {
        this(NLEPresetJNI.new_NPImageMaterial(str, str2, d, d2), true);
    }
}
