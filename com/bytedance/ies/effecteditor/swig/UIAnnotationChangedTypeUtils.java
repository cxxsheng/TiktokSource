package com.bytedance.ies.effecteditor.swig;

/* loaded from: classes47.dex */
public class UIAnnotationChangedTypeUtils {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public synchronized void delete() {
        if (this.swigCPtr != 0) {
            if (!this.swigCMemOwn) {
                this.swigCPtr = 0L;
            } else {
                this.swigCMemOwn = false;
                throw new UnsupportedOperationException("C++ destructor does not have public access");
            }
        }
    }

    public static long getCPtr(UIAnnotationChangedTypeUtils uIAnnotationChangedTypeUtils) {
        if (uIAnnotationChangedTypeUtils == null) {
            return 0L;
        }
        return uIAnnotationChangedTypeUtils.swigCPtr;
    }

    public static UIAnnotationChangedType fromAssetType(UIAnnotationAssetType uIAnnotationAssetType) {
        return UIAnnotationChangedType.swigToEnum(EffectEditorJniJNI.UIAnnotationChangedTypeUtils_fromAssetType(uIAnnotationAssetType.swigValue()));
    }

    public UIAnnotationChangedTypeUtils(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
