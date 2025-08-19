package com.bytedance.ies.effecteditor.swig;

/* loaded from: classes47.dex */
public class UIAnnotationCategory {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getIconPath() {
        return EffectEditorJniJNI.UIAnnotationCategory_getIconPath(this.swigCPtr, this);
    }

    public String getName() {
        return EffectEditorJniJNI.UIAnnotationCategory_getName(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                EffectEditorJniJNI.delete_UIAnnotationCategory(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(UIAnnotationCategory uIAnnotationCategory) {
        if (uIAnnotationCategory == null) {
            return 0L;
        }
        return uIAnnotationCategory.swigCPtr;
    }

    public UIAnnotationCategory(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public UIAnnotationCategory(String str, String str2) {
        this(EffectEditorJniJNI.new_UIAnnotationCategory(str, str2), true);
    }
}
