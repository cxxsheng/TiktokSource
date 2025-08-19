package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLELoggerFunc {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEEditorJniJNI.delete_NLELoggerFunc(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLELoggerFunc nLELoggerFunc) {
        if (nLELoggerFunc == null) {
            return 0L;
        }
        return nLELoggerFunc.swigCPtr;
    }

    public NLELoggerFunc(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
