package com.bytedance.ies.effecteditor.abtest.swig;

/* loaded from: classes47.dex */
public class EEABTestGetter {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean enableExportStickerUseEffectForMET() {
        return EffectEditorABTestJniJNI.EEABTestGetter_enableExportStickerUseEffectForMET(this.swigCPtr, this);
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public EEABTestGetter() {
        this(EffectEditorABTestJniJNI.new_EEABTestGetter(), true);
        EffectEditorABTestJniJNI.EEABTestGetter_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        EffectEditorABTestJniJNI.EEABTestGetter_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        EffectEditorABTestJniJNI.EEABTestGetter_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                EffectEditorABTestJniJNI.delete_EEABTestGetter(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(EEABTestGetter eEABTestGetter) {
        if (eEABTestGetter == null) {
            return 0L;
        }
        return eEABTestGetter.swigCPtr;
    }

    public EEABTestGetter(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
